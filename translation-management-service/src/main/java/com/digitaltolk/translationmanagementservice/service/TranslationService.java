package com.digitaltolk.translationmanagementservice.service;

import com.digitaltolk.translationmanagementservice.model.Translation;
import com.digitaltolk.translationmanagementservice.repository.TranslationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TranslationService implements ITranslationService{
    private final TranslationRepository repository;


    public Translation saveTranslation(Translation translation) {
        return repository.save(translation);
    }

    public Translation updateTranslation(Long id, Translation newTranslation) {
        return repository.findById(id).map(existing -> {
            existing.setText(newTranslation.getText());
            existing.setTags(newTranslation.getTags());
            existing.setLocale(newTranslation.getLocale());
            existing.setKey(newTranslation.getKey());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Translation not found"));
    }


    public List<Translation> search(String key, String locale, String tag, String text) {
        return repository.search(key, locale, tag, text);
    }


    public Map<String, Map<String, String>> exportTranslations(String locale, String tag) {
        List<Translation> translations = null;

        if(locale == null && tag == null){
            return exportTranslations();
        }else{
            translations = repository.findByLocaleAndTags(locale, tag);
        }

        return translations.stream()
                .collect(Collectors.groupingBy(
                        Translation::getLocale,
                        Collectors.toMap(
                                Translation::getKey,
                                Translation::getText,
                                (existing, replacement) -> replacement,
                                LinkedHashMap::new
                        )
                ));
    }


    public Map<String, Map<String, String>> exportTranslations() {

        List<Object[]> results = repository.findAllTranslations();

        Map<String, Map<String, String>> result = new HashMap<>();
        for (Object[] row : results) {
            String locale = (String) row[0];
            String key = (String) row[1];
            String text = (String) row[2];

            if (locale == null || key == null) {
                continue;
            }

            Map<String, String> localeMap = result.get(locale);
            if (localeMap == null) {
                localeMap = new HashMap<>();
                result.put(locale, localeMap);
            }
            localeMap.put(key, text);
        }
        return result;
    }

    public void dumpBulkData(int recordCount) {
        String[] locales = {"en", "fr", "es"};
        String[] tags = {"mobile", "webpage", "desktop"};
        Random random = new Random();

        List<Translation> batch = new ArrayList<>();

        for (int i = 1; i <= recordCount; i++) {
            Translation t = new Translation();
            t.setKey("key_" + i);
            t.setLocale(locales[random.nextInt(locales.length)]);
            t.setText("Sample translation text " + i);
            t.setTags(tags[random.nextInt(tags.length)]);
            t.setUpdatedAt(LocalDateTime.now());
            batch.add(t);

            if (i % 1000 == 0) {
                repository.saveAll(batch);
                batch.clear();
                System.out.println("Inserted " + i + " records...");
            }
        }

        if (!batch.isEmpty()) {
            repository.saveAll(batch);
        }
        System.out.println("Bulk Data Dumping completed with " + recordCount + " records.");
    }
}