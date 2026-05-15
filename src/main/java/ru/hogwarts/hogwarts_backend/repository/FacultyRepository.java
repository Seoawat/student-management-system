package ru.hogwarts.hogwarts_backend.repository; // Объявление пакета репозиториев

import ru.hogwarts.hogwarts_backend.model.Faculty; // Импорт модели Faculty
import org.springframework.data.jpa.repository.JpaRepository; // Импорт интерфейса JpaRepository для CRUD операций
import org.springframework.stereotype.Repository; // Импорт аннотации Repository (маркер слоя данных)
import java.util.List; // Импорт списка
import java.util.Optional; // Импорт контейнера Optional

@Repository // Аннотация: класс является компонентом доступа к данным (Spring сам создаст реализацию)
public interface FacultyRepository extends JpaRepository<Faculty, Long> { // Интерфейс наследуется от JpaRepository для работы с сущностью Faculty и типом ключа Long

    Optional<Faculty> findByName(String name); // Метод для поиска факультета по имени (возвращает Optional, если не найден)
    List<Faculty> findByColor(String color); // Метод для поиска списка факультетов по цвету
    List<Faculty> findByNameOrColor(String name, String color); // Метод для поиска факультетов по имени ИЛИ цвету
}