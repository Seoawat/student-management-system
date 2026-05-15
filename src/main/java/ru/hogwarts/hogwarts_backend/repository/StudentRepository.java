package ru.hogwarts.hogwarts_backend.repository; // Пакет репозиториев

import ru.hogwarts.hogwarts_backend.model.Student; // Импорт модели Student
import org.springframework.data.jpa.repository.JpaRepository; // Импорт JpaRepository
import org.springframework.data.jpa.repository.Query; // Импорт аннотации для написания custom SQL/JPQL запросов
import org.springframework.stereotype.Repository; // Импорт аннотации Repository
import java.util.List; // Импорт списка

@Repository // Маркер слоя данных
public interface StudentRepository extends JpaRepository<Student, Long> { // Интерфейс для работы со студентами

    @Query("SELECT COUNT(s) FROM Student s") // JPQL запрос: выбрать количество всех студентов
    int getCountOfAllStudents(); // Метод возвращает целое число (количество)

    @Query("SELECT AVG(s.age) FROM Student s") // JPQL запрос: вычислить средний возраст студентов
    double getAverageAgeOfStudents(); // Метод возвращает среднее значение (double)

    List<Student> findTop5ByOrderByIdDesc(); // Метод Spring Data: найти топ-5 студентов, отсортировав по ID по убыванию

    List<Student> findByAgeBetween(Integer minAge, Integer maxAge); // Метод: найти студентов в диапазоне возрастов
    List<Student> findByFacultyIsNull(); // Метод: найти студентов, у которых нет факультета
}