package ru.hogwarts.hogwarts_backend.service; // Пакет сервисов

import ru.hogwarts.hogwarts_backend.model.Faculty; // Импорт модели
import ru.hogwarts.hogwarts_backend.repository.FacultyRepository; // Импорт репозитория
import org.springframework.stereotype.Service; // Импорт аннотации Service
import java.util.List; // Импорт списка
import java.util.Optional; // Импорт Optional

@Service // Аннотация: класс содержит бизнес-логику (Spring создаст бин)
public class FacultyService { // Класс сервиса для факультетов

    private final FacultyRepository facultyRepository; // Поле для хранения ссылки на репозиторий (внедряется Spring)

    public FacultyService(FacultyRepository facultyRepository) { // Конструктор для внедрения зависимости (Dependency Injection)
        this.facultyRepository = facultyRepository; // Инициализация поля репозитория
    }

    public Faculty createFaculty(Faculty faculty) { // Метод создания нового факультета
        return facultyRepository.save(faculty); // Сохранение объекта в БД через репозиторий
    }

    public Optional<Faculty> getFaculty(Long id) { // Метод получения факультета по ID
        return facultyRepository.findById(id); // Поиск в БД, возврат Optional
    }

    public List<Faculty> getAllFaculties() { // Метод получения всех факультетов
        return facultyRepository.findAll(); // Выборка всех записей из БД
    }

    public Faculty updateFaculty(Faculty faculty) { // Метод обновления факультета
        return facultyRepository.save(faculty); // Сохранение измененного объекта (перезапись)
    }

    public void deleteFaculty(Long id) { // Метод удаления факультета
        facultyRepository.deleteById(id); // Удаление записи по ID
    }

    public List<Faculty> findByColor(String color) { // Метод поиска по цвету
        return facultyRepository.findByColor(color); // Делегирование вызова репозиторию
    }
}