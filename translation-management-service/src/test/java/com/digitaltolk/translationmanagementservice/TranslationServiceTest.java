package com.digitaltolk.translationmanagementservice;

import com.digitaltolk.translationmanagementservice.model.Translation;
import com.digitaltolk.translationmanagementservice.repository.TranslationRepository;
import com.digitaltolk.translationmanagementservice.service.TranslationService;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.*;

import static org.mockito.Mockito.*;
import static org.testng.AssertJUnit.assertEquals;

public class TranslationServiceTest {

    @Mock
    private TranslationRepository repository;

    @InjectMocks
    private TranslationService service;

    private AutoCloseable mocks;

    @BeforeClass
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testSaveTranslation() {
        Translation t = new Translation();
        t.setKey("hello");
        when(repository.save(any(Translation.class))).thenReturn(t);

        Translation result = service.saveTranslation(t);
        assertEquals("hello", result.getKey());
        verify(repository, times(1)).save(t);
    }

    @Test
    public void testUpdateTranslation_Success() {
        Translation existing = new Translation();
        existing.setId(1L);
        existing.setKey("greet");

        Translation newT = new Translation();
        newT.setKey("hello");
        newT.setText("Hello world");
        newT.setLocale("en");
        newT.setTags("webpage");

        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(Translation.class))).thenReturn(existing);

        Translation updated = service.updateTranslation(1L, newT);

        assertEquals("hello", updated.getKey());
        verify(repository, times(1)).save(existing);
    }

    @Test(expectedExceptions = RuntimeException.class)
    public void testUpdateTranslation_NotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());
        service.updateTranslation(1L, new Translation());
    }

    @Test
    public void testSearch() {
        Translation t = new Translation();
        t.setKey("hello");
        when(repository.search("hello", "en", "webpage", "Hello"))
                .thenReturn(Collections.singletonList(t));

        List<Translation> result = service.search("hello", "en", "webpage", "Hello");

        assertEquals(1, result.size());
        assertEquals("hello", result.get(0).getKey());
    }

    @Test
    public void testExportTranslations_WithLocaleTag() {
        Translation t1 = new Translation();
        t1.setLocale("en");
        t1.setKey("hello");
        t1.setText("Hello");

        when(repository.findByLocaleAndTags("en", "webpage"))
                .thenReturn(Collections.singletonList(t1));

        Map<String, Map<String, String>> result = service.exportTranslations("en", "webpage");

        assertEquals("Hello", result.get("en").get("hello"));
    }

    @Test
    public void testExportTranslations_All() {
        Object[] row1 = new Object[]{"en", "hello", "Hello"};
        Object[] row2 = new Object[]{"fr", "hello", "Bonjour"};

        when(repository.findAllTranslations()).thenReturn(Arrays.asList(row1, row2));

        Map<String, Map<String, String>> result = service.exportTranslations();

        assertEquals("Hello", result.get("en").get("hello"));
        assertEquals("Bonjour", result.get("fr").get("hello"));
    }

    @Test
    public void testExportTranslations_NullArgs() {
        Object[] row1 = new Object[]{"en", "hi", "Hi"};
        when(repository.findAllTranslations()).thenReturn(Collections.singletonList(row1));

        Map<String, Map<String, String>> result = service.exportTranslations(null, null);

        assertEquals("Hi", result.get("en").get("hi"));
    }

    @Test
    public void testDumpBulkData() {
        service = new TranslationService(repository);
        service.dumpBulkData(5000);

        verify(repository, atLeastOnce()).saveAll(anyList());
    }
}
