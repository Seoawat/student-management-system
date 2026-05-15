package ru.hogwarts.hogwarts_backend.service; // Пакет сервисов

import ru.hogwarts.hogwarts_backend.model.Student; // Импорт модели
import ru.hogwarts.hogwarts_backend.repository.StudentRepository; // Импорт репозитория
import org.springframework.stereotype.Service; // Импорт аннотации Service
import java.util.List; // Импорт списка

@Service // Бизнес-логика
public class StudentService { // Сервис для студентов

    private final StudentRepository studentRepository; // Поле репозитория

    public StudentService(StudentRepository studentRepository) { // Конструктор внедрения
        this.studentRepository = studentRepository; // Инициализация
    }

    public Student createStudent(Student student) { // Создание студента
        return studentRepository.save(student); // Сохранение в БД
    }

    public Student getStudent(Long id) { // Получение одного студента
        return studentRepository.findById(id).orElse(null); // Поиск по ID, возврат null если не найден
    }

    public List<Student> getAllStudents() { // Получение всех студентов
        return studentRepository.findAll(); // Выборка списка
    }

    public Student updateStudent(Student student) { // Обновление студента
        return studentRepository.save(student); // Сохранение изменений
    }

    public void deleteStudent(Long id) { // Удаление студента
        studentRepository.deleteById(id); // Удаление из БД
    }

    public int getCountOfAllStudents() { // Подсчет количества
        return studentRepository.getCountOfAllStudents(); // Вызов custom запроса
    }

    public double getAverageAgeOfStudents() { // Средний возраст
        return studentRepository.getAverageAgeOfStudents(); // Вызов custom запроса
    }

    public List<Student> getLastFiveStudents() { // Последние 5 студентов
        return studentRepository.findTop5ByOrderByIdDesc(); // Вызов метода репозитория
    }

    public List<Student> getStudentsByAgeRange(Integer min, Integer max) { // Диапазон возрастов
        return studentRepository.findByAgeBetween(min, max); // Вызов метода репозитория
    }
}