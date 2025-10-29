package com.digitaltolk.translationmanagementservice.repository;

import com.digitaltolk.translationmanagementservice.model.Translation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TranslationRepository extends JpaRepository<Translation, Long> {

    @Query("SELECT t FROM Translation t WHERE " +
            "(:key IS NULL OR t.key = :key) " +
            "AND (:locale IS NULL OR t.locale = :locale) " +
            "AND (:tag IS NULL OR t.tags LIKE %:tag%) " +
            "AND (:text IS NULL OR t.text LIKE %:text%)")
    List<Translation> search(@Param("key") String key,
                             @Param("locale") String locale,
                             @Param("tag") String tag,
                             @Param("text") String text);


    @Query(value = "SELECT locale, translation_key, text FROM translations", nativeQuery = true)
    List<Object[]> findAllTranslations();


    @Query("SELECT t FROM Translation t WHERE " +
            "(:locale IS NULL OR t.locale = :locale) " +
            "AND (:tag IS NULL OR t.tags LIKE %:tag%)")
    List<Translation> findByLocaleAndTags(@Param("locale") String locale, @Param("tag") String tags);
}
