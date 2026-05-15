package ru.hogwarts.hogwarts_backend.repository; // Пакет репозиториев

import ru.hogwarts.hogwarts_backend.model.Avatar; // Импорт модели Avatar
import org.springframework.data.domain.Page; // Импорт класса Page для пагинации
import org.springframework.data.domain.Pageable; // Импорт интерфейса Pageable для параметров пагинации
import org.springframework.data.jpa.repository.JpaRepository; // Импорт JpaRepository
import org.springframework.stereotype.Repository; // Импорт аннотации Repository

@Repository // Маркер слоя данных
public interface AvatarRepository extends JpaRepository<Avatar, Long> { // Интерфейс для работы с аватарками

    Page<Avatar> findAll(Pageable pageable); // Метод: найти все аватарки с поддержкой пагинации (возвращает страницу результатов)
}