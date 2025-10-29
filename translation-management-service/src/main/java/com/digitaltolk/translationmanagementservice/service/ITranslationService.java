package com.digitaltolk.translationmanagementservice.service;

import com.digitaltolk.translationmanagementservice.model.Translation;

import java.util.List;
import java.util.Map;

public interface ITranslationService {
    Translation saveTranslation(Translation t);
    Translation updateTranslation(Long id, Translation t);
    List<Translation> search(String key, String locale, String tag, String text);
    void dumpBulkData(int recordCount);
    Map<String, Map<String, String>> exportTranslations();
    Map<String, Map<String, String>> exportTranslations(String locale, String tag);
}
