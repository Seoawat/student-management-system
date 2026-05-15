package ru.hogwarts.hogwarts_backend.model; // Объявление пакета для моделей данных

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*; // Импорт всех аннотаций JPA для работы с БД
import java.util.ArrayList; // Импорт класса ArrayList для создания списков
import java.util.List; // Импорт интерфейса List
import java.util.Objects; // Импорт утилиты Objects для методов equals и hashCode

@Entity // Аннотация: этот класс является сущностью (таблицей) в базе данных
@Table(name = "faculty") // Аннотация: имя таблицы в БД будет "faculty"
public class Faculty { // Объявление класса Faculty

    @Id // Аннотация: это поле является первичным ключом таблицы
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Аннотация: ID генерируется автоматически базой данных (автоинкремент)
    private Long id; // Объявление поля id типа Long (уникальный идентификатор)

    @Column(nullable = false) // Аннотация: колонка в БД не может содержать NULL значения
    private String name; // Объявление поля name для хранения названия факультета

    @Column(nullable = false) // Аннотация: колонка в БД не может содержать NULL значения
    private String color; // Объявление поля color для хранения цвета факультета

    @OneToMany(mappedBy = "faculty", cascade = CascadeType.ALL, fetch = FetchType.LAZY) // Аннотация: связь Один-ко-Многим; mappedBy указывает на поле в классе Student; cascade=ALL передает все операции (save, delete) связанным студентам; fetch=LAZY загружает студентов только по требованию
    @JsonManagedReference
    private List<Student> students = new ArrayList<>(); // Объявление списка студентов, принадлежащих этому факультету

    public Faculty() {} // Пустой конструктор (обязателен для Hibernate)

    public Faculty(String name, String color) { // Конструктор с параметрами для удобного создания объектов
        this.name = name; // Присвоение переданного имени полю name
        this.color = color; // Присвоение переданного цвета полю color
    }

    public Long getId() { return id; } // Геттер: возвращает значение id
    public void setId(Long id) { this.id = id; } // Сеттер: устанавливает значение id
    public String getName() { return name; } // Геттер: возвращает название факультета
    public void setName(String name) { this.name = name; } // Сеттер: устанавливает название факультета
    public String getColor() { return color; } // Геттер: возвращает цвет факультета
    public void setColor(String color) { this.color = color; } // Сеттер: устанавливает цвет факультета
    public List<Student> getStudents() { return students; } // Геттер: возвращает список студентов
    public void setStudents(List<Student> students) { this.students = students; } // Сеттер: устанавливает список студентов

    @Override // Аннотация: переопределение стандартного метода сравнения объектов
    public boolean equals(Object o) { // Метод equals для проверки равенства двух объектов Faculty
        if (this == o) return true; // Если ссылки ведут на один объект, возвращаем true
        if (o == null || getClass() != o.getClass()) return false; // Если объект null или классы разные, возвращаем false
        Faculty faculty = (Faculty) o; // Приведение объекта o к типу Faculty
        return Objects.equals(id, faculty.id); // Сравниваем объекты по полю id
    }

    @Override // Аннотация: переопределение метода вычисления хэш-кода
    public int hashCode() { // Метод hashCode для корректной работы в коллекциях (HashMap, HashSet)
        return Objects.hash(id); // Вычисляем хэш на основе поля id
    }
}