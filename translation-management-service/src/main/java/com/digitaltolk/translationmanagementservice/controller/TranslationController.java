package com.digitaltolk.translationmanagementservice.controller;

import com.digitaltolk.translationmanagementservice.model.Translation;
import com.digitaltolk.translationmanagementservice.service.TranslationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/translations")
@RequiredArgsConstructor
public class TranslationController {


    private final TranslationService service;


    @PostMapping
    public ResponseEntity<Translation> create(@RequestBody Translation translation) {
        return ResponseEntity.ok(service.saveTranslation(translation));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Translation> update(@PathVariable Long id, @RequestBody Translation translation) {
        return ResponseEntity.ok(service.updateTranslation(id, translation));
    }


    @GetMapping("/search")
    public ResponseEntity<List<Translation>> search(@RequestParam(required = false) String key,
                                                    @RequestParam(required = false) String locale,
                                                    @RequestParam(required = false) String tag,
                                                    @RequestParam(required = false) String text) {
        return ResponseEntity.ok(service.search(key, locale, tag, text));
    }


    @GetMapping("/export")
    public ResponseEntity<Map<String, Map<String, String>>> export(@RequestParam(required = false) String locale,
                                                                   @RequestParam(required = false) String tag) {
        return ResponseEntity.ok(service.exportTranslations(locale, tag));
    }

    @PostMapping("/dumpBulkData")
    public ResponseEntity<String> seedData() {
        service.dumpBulkData(100_000);
        return ResponseEntity.ok("Successfully inserted 100,000 translations into database");
    }
}
