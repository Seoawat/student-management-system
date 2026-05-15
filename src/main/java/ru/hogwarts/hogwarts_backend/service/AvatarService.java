package ru.hogwarts.hogwarts_backend.service; // Пакет сервисов

import org.springframework.scheduling.annotation.Async;
import ru.hogwarts.hogwarts_backend.model.Student;
import ru.hogwarts.hogwarts_backend.repository.StudentRepository;
import ru.hogwarts.hogwarts_backend.model.Avatar; // Импорт модели
import ru.hogwarts.hogwarts_backend.repository.AvatarRepository; // Импорт репозитория
import org.springframework.data.domain.Page; // Импорт класса страницы
import org.springframework.data.domain.Pageable; // Импорт параметров пагинации
import org.springframework.stereotype.Service; // Импорт аннотации Service
import java.util.Optional; // Импорт Optional
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@Service // Бизнес-логика
public class AvatarService { // Сервис аватарок

    private final AvatarRepository avatarRepository;
    private final StudentRepository studentRepository;

    public AvatarService(AvatarRepository avatarRepository,
                         StudentRepository studentRepository) {
        this.avatarRepository = avatarRepository;
        this.studentRepository = studentRepository;
    }

    public Avatar createAvatar(Avatar avatar) { // Создание аватарки
        return avatarRepository.save(avatar); // Сохранение
    }

    public Optional<Avatar> getAvatar(Long id) { // Поиск по ID
        return avatarRepository.findById(id); // Возврат Optional
    }

    public Page<Avatar> getAllAvatars(Pageable pageable) { // Получение страницы аватарок
        return avatarRepository.findAll(pageable); // Запрос с пагинацией
    }

    public void deleteAvatar(Long id) { // Удаление
        avatarRepository.deleteById(id); // Удаление из БД
    }

    // Метод загрузки файла (аватарки)
    @Async
    public void uploadAvatar(byte[] data, String name, String type, long size, Long studentId) {
        System.out.println("Поток: " + Thread.currentThread().getName());
        try {
            Student student = studentRepository.findById(studentId).orElseThrow();
            Avatar avatar = new Avatar();
            avatar.setData(data); // Используем переданные байты
            avatar.setFilePath(name);
            avatar.setMediaType(type);
            avatar.setFileSize(size);
            avatar.setStudent(student);

            avatarRepository.save(avatar);
            student.setAvatar(avatar);
            studentRepository.save(student);
            System.out.println("✅ Сохранено");
        } catch (Exception e) {
            System.err.println("❌ " + e.getMessage());
        }
    }
}