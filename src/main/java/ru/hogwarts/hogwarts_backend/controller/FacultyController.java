package ru.hogwarts.hogwarts_backend.controller; // Пакет контроллеров

import ru.hogwarts.hogwarts_backend.model.Faculty; // Импорт модели
import ru.hogwarts.hogwarts_backend.service.FacultyService; // Импорт сервиса
import org.springframework.http.ResponseEntity; // Импорт класса для формирования HTTP ответа
import org.springframework.web.bind.annotation.*; // Импорт всех аннотаций MVC (@GetMapping, @PostMapping и т.д.)
import java.util.List; // Импорт списка

@RestController // Аннотация: класс является REST контроллером (возвращает JSON/XML)
@RequestMapping("/faculty") // Аннотация: базовый путь для всех методов этого контроллера
public class FacultyController { // Класс контроллера факультетов

    private final FacultyService facultyService; // Поле сервиса (внедряется Spring)

    public FacultyController(FacultyService facultyService) { // Конструктор внедрения зависимости
        this.facultyService = facultyService; // Инициализация
    }

    @PostMapping
    public ResponseEntity<Faculty> create(@RequestBody Faculty faculty) { // Метод принимает JSON в теле запроса и преобразует в объект Faculty
        return ResponseEntity.ok(facultyService.createFaculty(faculty)); // Возврат ответа 200 OK с созданным объектом
    }

    @GetMapping("/{id}")
    public ResponseEntity<Faculty> getById(@PathVariable Long id) { // Метод получает id из URL
        return facultyService.getFaculty(id) // Поиск в сервисе
                .map(ResponseEntity::ok) // Если найден вернуть 200 OK
                .orElse(ResponseEntity.notFound().build()); // Если не найден вернуть 404 Not Found
    }

    @GetMapping // без параметров (получить все)
    public ResponseEntity<List<Faculty>> getAll() { // Метод возврата списка
        return ResponseEntity.ok(facultyService.getAllFaculties()); // Возврат 200 OK со списком всех факультетов
    }

    @PutMapping("/{id}")
    public ResponseEntity<Faculty> update(@PathVariable Long id, @RequestBody Faculty faculty) { // Метод получает id из пути и данные из тела
        faculty.setId(id); // Установка ID из пути в объект (гарантия корректности)
        return ResponseEntity.ok(facultyService.updateFaculty(faculty)); // Возврат обновленного объекта
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { // Метод получает id для удаления
        facultyService.deleteFaculty(id); // Вызов сервиса удаления
        return ResponseEntity.ok().build(); // Возврат 200 OK без тела ответа
    }
}