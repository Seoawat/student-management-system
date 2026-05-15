package ru.hogwarts.hogwarts_backend.controller; // Пакет контроллеров

import org.springframework.web.multipart.MultipartFile;
import ru.hogwarts.hogwarts_backend.model.Avatar; // Импорт модели
import ru.hogwarts.hogwarts_backend.service.AvatarService; // Импорт сервиса
import org.springframework.data.domain.Page; // Импорт класса страницы
import org.springframework.data.domain.PageRequest; // Импорт фабрики для создания запроса пагинации
import org.springframework.http.MediaType; // Импорт для установки типа контента (image/png и т.д.)
import org.springframework.http.ResponseEntity; // Импорт ответа
import org.springframework.web.bind.annotation.*; // Импорт аннотаций MVC

import java.io.IOException;

@RestController // REST контроллер
@RequestMapping("/avatars") // Базовый путь
public class AvatarController { // Класс контроллера

    private final AvatarService avatarService; // Поле сервиса

    public AvatarController(AvatarService avatarService) { // Конструктор
        this.avatarService = avatarService; // Инициализация
    }

    @PostMapping // POST: создание записи об аватарке бд
    public ResponseEntity<Avatar> create(@RequestBody Avatar avatar) { // Тело запроса
        return ResponseEntity.ok(avatarService.createAvatar(avatar)); // Ответ
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadAvatar(@RequestParam MultipartFile file, @RequestParam Long studentId) {
        try {
            byte[] data = file.getBytes();
            avatarService.uploadAvatar(data, file.getOriginalFilename(), file.getContentType(), file.getSize(), studentId);
            return ResponseEntity.accepted().body("Загрузка аватарки началась в фоновом режиме");
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("Ошибка файла");
        }
    }

    @GetMapping("/{id}") // GET: получение картинки по ID
    public ResponseEntity<byte[]> getById(@PathVariable Long id) { // ID из пути
        return avatarService.getAvatar(id) // Поиск в сервисе
                .map(avatar -> ResponseEntity.ok() // Если найдено формируем ответ 200
                        .contentType(MediaType.parseMediaType(avatar.getMediaType())) // Устанавливаем тип контента (из базы)
                        .body(avatar.getData())) // Тело ответа - байты картинки
                .orElse(ResponseEntity.notFound().build()); // Если не найдено - 404
    }

    @GetMapping // GET: список с пагинацией
    public ResponseEntity<Page<Avatar>> getAll( // Метод
                                                @RequestParam(defaultValue = "0") int page, // Параметр page (страница), по умолчанию 0
                                                @RequestParam(defaultValue = "5") int size) { // Параметр size (размер), по умолчанию 5

        Page<Avatar> avatars = avatarService.getAllAvatars(PageRequest.of(page, size)); // Создание объекта пагинации и запрос в сервис
        return ResponseEntity.ok(avatars); // Возврат страницы с данными
    }

    @DeleteMapping("/{id}") // DELETE: удаление
    public ResponseEntity<Void> delete(@PathVariable Long id) { // ID
        avatarService.deleteAvatar(id); // Удаление
        return ResponseEntity.ok().build(); // Ответ 200
    }

}