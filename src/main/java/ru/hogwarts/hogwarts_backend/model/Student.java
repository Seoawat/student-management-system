package ru.hogwarts.hogwarts_backend.model; // Объявление пакета для моделей данных

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*; // Импорт всех аннотаций JPA

@Entity // Аннотация: класс является сущностью (таблицей) в БД
@Table(name = "student") // Аннотация: имя таблицы в БД будет "student"
public class Student { // Объявление класса Student

    @Id // Аннотация: поле является первичным ключом
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Аннотация: автогенерация ID базой данных
    private Long id; // Поле для уникального идентификатора студента

    @Column(nullable = false) // Аннотация: поле не может быть пустым (NULL)
    private String name; // Поле для хранения имени студента

    @Column(nullable = false) // Аннотация: поле не может быть пустым (NULL)
    private Integer age; // Поле для хранения возраста студента

    @ManyToOne(fetch = FetchType.LAZY) // Аннотация: связь Многие-к-Одному (многие студенты на одном факультете); загрузка ленивая
    @JoinColumn(name = "faculty_id") // Аннотация: имя колонки внешнего ключа в таблице student будет "faculty_id"
    @JsonBackReference
    private Faculty faculty; // Поле для ссылки на объект факультета

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL) // Аннотация: связь Один-к-Одному с аватаркой; каскад операций
    @JoinColumn(name = "avatar_id") // Аннотация: имя колонки внешнего ключа будет "avatar_id"
    private Avatar avatar; // Поле для ссылки на объект аватарки

    public Student() {} // Пустой конструктор для Hibernate

    public Student(String name, Integer age) { // Конструктор с параметрами
        this.name = name; // Установка имени
        this.age = age; // Установка возраста
    }

    public Long getId() { return id; } // Геттер id
    public void setId(Long id) { this.id = id; } // Сеттер id
    public String getName() { return name; } // Геттер имени
    public void setName(String name) { this.name = name; } // Сеттер имени
    public Integer getAge() { return age; } // Геттер возраста
    public void setAge(Integer age) { this.age = age; } // Сеттер возраста
    public Faculty getFaculty() { return faculty; } // Геттер факультета
    public void setFaculty(Faculty faculty) { this.faculty = faculty; } // Сеттер факультета
    public Avatar getAvatar() { return avatar; } // Геттер аватарки
    public void setAvatar(Avatar avatar) { this.avatar = avatar; } // Сеттер аватарки
}