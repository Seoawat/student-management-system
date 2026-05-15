package ru.hogwarts.hogwarts_backend.controller; // Пакет контроллеров

import ru.hogwarts.hogwarts_backend.model.Student; // Импорт модели
import ru.hogwarts.hogwarts_backend.service.StudentService; // Импорт сервиса
import org.springframework.http.ResponseEntity; // Импорт ResponseEntity
import org.springframework.web.bind.annotation.*; // Импорт аннотаций MVC
import java.util.List; // Импорт списка

@RestController // REST контроллер
@RequestMapping("/students") // Базовый путь /students
public class StudentController { // Класс контроллера студентов

    private final StudentService studentService; // Поле сервиса

    public StudentController(StudentService studentService) { // Конструктор
        this.studentService = studentService; // Инициализация
    }

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student student) { // Прием JSON тела
        return ResponseEntity.ok(studentService.createStudent(student)); // Ответ с созданным студентом
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) { // Получение id из URL
        Student student = studentService.getStudent(id); // Поиск в сервисе
        return student != null ? ResponseEntity.ok(student) : ResponseEntity.notFound().build(); // Тернарный оператор: если есть -> 200, иначе -> 404
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAll() { // Метод
        return ResponseEntity.ok(studentService.getAllStudents()); // Ответ списком
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student student) { // Параметры
        student.setId(id); // Установка ID
        return ResponseEntity.ok(studentService.updateStudent(student)); // Ответ
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { // Параметр id
        studentService.deleteStudent(id); // Удаление
        return ResponseEntity.ok().build(); // Ответ 200
    }

    @GetMapping("/count")
    public int getCount() { // Метод
        return studentService.getCountOfAllStudents(); // Возврат числа
    }

    @GetMapping("/average-age") // GET: эндпоинт среднего возраста
    public double getAverageAge() { // Метод
        return studentService.getAverageAgeOfStudents(); // Возврат double
    }

    @GetMapping("/last-five") // GET: последние 5 студентов
    public List<Student> getLastFive() { // Метод
        return studentService.getLastFiveStudents(); // Возврат списка
    }

    @GetMapping("/age-range") // GET: фильтр по возрасту
    public List<Student> getByAgeRange(@RequestParam Integer min, @RequestParam Integer max) { // Параметры запроса min и max
        return studentService.getStudentsByAgeRange(min, max); // Вызов сервиса с параметрами
    }
}