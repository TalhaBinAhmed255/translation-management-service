package com.digitaltolk.translationmanagementservice;

import com.digitaltolk.translationmanagementservice.controller.TranslationController;
import com.digitaltolk.translationmanagementservice.model.Translation;
import com.digitaltolk.translationmanagementservice.service.TranslationService;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.mockito.Mockito.*;
import static org.testng.AssertJUnit.assertEquals;
import static org.testng.AssertJUnit.assertNotNull;
//
//public class TranslationControllerTest {
//
//    @Mock
//    private TranslationService service;
//
//    @InjectMocks
//    private TranslationController controller;
//
//    private AutoCloseable mocks;
//    @BeforeClass
//    public void setup() {
//        MockitoAnnotations.initMocks(this);
//        controller = new TranslationController(service);
//    }
//
//    @Test
//    public void testCreateTranslation() {
//        Translation t = new Translation();
//        t.setKey("hello");
//        t.setText("Hello World");
//        t.setLocale("en");
//        t.setTags("webpage");
//
//        when(service.saveTranslation(any(Translation.class))).thenReturn(t);
//
//        ResponseEntity<Translation> response = controller.create(t);
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        assertEquals("hello", response.getBody().getKey());
//    }
//
//
//    @Test
//    public void testSearchTranslation() {
//        Translation t = new Translation();
//        t.setKey("hello");
//        t.setText("Hello World");
//        t.setLocale("en");
//        t.setTags("webpage");
//
//        when(service.search(anyString(), anyString(), anyString(), anyString()))
//                .thenReturn(Collections.singletonList(t));
//
//        ResponseEntity<List<Translation>> response = controller.search("hello", "en", "webpage", "Hello World");
//
//        assertNotNull(response.getBody());
//        assertEquals(1, response.getBody().size());
//        assertEquals("hello", response.getBody().get(0).getKey());
//
//        verify(service, times(1)).search(anyString(), anyString(), anyString(), anyString());
//    }
//}




public class TranslationControllerTest {

    @Mock
    private TranslationService service;

    @InjectMocks
    private TranslationController controller;

    private AutoCloseable mocks;

    @BeforeClass
    public void setup() {
        mocks = MockitoAnnotations.openMocks(this);
        controller = new TranslationController(service);
    }

    @Test
    public void testCreateTranslation() {
        Translation t = new Translation();
        t.setKey("hello");
        t.setText("Hello World");
        t.setLocale("en");
        t.setTags("webpage");

        when(service.saveTranslation(any(Translation.class))).thenReturn(t);

        ResponseEntity<Translation> response = controller.create(t);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("hello", response.getBody().getKey());

        verify(service, times(1)).saveTranslation(any(Translation.class));
    }

    @Test
    public void testUpdateTranslation() {
        Translation updated = new Translation();
        updated.setId(1L);
        updated.setKey("hello");
        updated.setLocale("en");
        updated.setText("Hi World");
        updated.setTags("webpage");

        when(service.updateTranslation(eq(1L), any(Translation.class))).thenReturn(updated);

        ResponseEntity<Translation> response = controller.update(1L, updated);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Hi World", response.getBody().getText());

        verify(service, times(1)).updateTranslation(eq(1L), any(Translation.class));
    }

    @Test
    public void testSearchTranslation() {
        Translation t = new Translation();
        t.setKey("hello");
        t.setText("Hello World");
        t.setLocale("en");
        t.setTags("webpage");

        when(service.search(anyString(), anyString(), anyString(), anyString()))
                .thenReturn(Collections.singletonList(t));

        ResponseEntity<List<Translation>> response = controller.search("hello", "en", "webpage", "Hello World");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals("hello", response.getBody().get(0).getKey());

        verify(service, times(1)).search(anyString(), anyString(), anyString(), anyString());
    }

    @Test
    public void testExportTranslations() {
        Map<String, Map<String, String>> data = new HashMap<>();
        data.put("en", Collections.singletonMap("hello", "Hello World"));

        when(service.exportTranslations(anyString(), anyString())).thenReturn(data);

        ResponseEntity<Map<String, Map<String, String>>> response = controller.export("en", "webpage");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Hello World", response.getBody().get("en").get("hello"));

        verify(service, times(1)).exportTranslations(anyString(), anyString());
    }

    @Test
    public void testDumpBulkData() {
        doNothing().when(service).dumpBulkData(100_000);

        ResponseEntity<String> response = controller.seedData();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Successfully inserted 100,000 translations into database", response.getBody());

        verify(service, times(1)).dumpBulkData(100_000);
    }
}