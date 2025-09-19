package ru.vlasova.kpop.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

/**
 * Сущность, представляющая артиста в музыкальной индустрии.
 * Хранит информацию об артисте, такую как его имя, пол, дата рождения,
 * а также связанные сущности - группу, в которой состоит артист,
 * и альбомы, выпущенные артистом.
 */
@Entity
@Table(name = "Artists")
public class Artist {
    /**
     * Уникальный идентификатор артиста.
     * Генерируется автоматически при сохранении новой записи в базу данных.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "artist_id", nullable = false)
    private Long artistID;

    // fix me: нет проверки входных данных
    /**
     * Имя артиста.
     * Обязательное поле, длина до 50 символов.
     * Может содержать только буквы (латинские и русские) и пробелы.
     */
    @NotBlank(message = "Имя обязательно")
    @Size(max = 50, message = "Имя не может превышать 50 символов")
    @Pattern(regexp = "^[a-zA-Zа-яА-ЯёЁ\\s]+$",
            message = "Имя может содержать только буквы и пробелы")
    @Column(name = "name", nullable = false)
    private String name;

    /**
     * Пол артиста.
     * Обязательное поле, длина до 10 символов.
     */
    @Column(name = "gender", length = 10, nullable = false)
    private String gender;

    /**
     * Дата рождения артиста.
     * Обязательное поле.
     */
    @NotNull(message = "Дата обязательна")
    @Column(name = "birthdate", nullable = false)
    private LocalDate birthdate;

    /**
     * Группа, в которой состоит артист.
     * Устанавливает отношение многие-к-одному (ManyToOne) с сущностью Group.
     */
    @ManyToOne
    @JoinColumn(name = "group_id")
    private Group group;

    /**
     * Список альбомов, выпущенных этим артистом.
     * Устанавливает отношение один-ко-многим (OneToMany) с сущностью Album.
     * При удалении артиста, связанные альбомы также будут удалены (orphanRemoval = true).
     */
    @OneToMany(mappedBy = "artist", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Album> albums;

    /**
     * Возвращает уникальный идентификатор артиста.
     * @return Уникальный идентификатор артиста.
     */
    public Long getArtistID() {
        return artistID;
    }

    /**
     * Устанавливает уникальный идентификатор артиста.
     * @param artistID Уникальный идентификатор артиста.
     */
    public void setArtistID(Long artistID) {
        this.artistID = artistID;
    }

    /**
     * Возвращает имя артиста.
     * @return Имя артиста.
     */
    public String getName() {
        return name;
    }

    /**
     * Устанавливает имя артиста.
     * @param name Имя артиста.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Возвращает пол артиста.
     * @return Пол артиста.
     */
    public String getGender() {
        return gender;
    }

    /**
     * Устанавливает пол артиста.
     * @param gender Пол артиста.
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    /**
     * Возвращает дату рождения артиста.
     * @return Дата рождения артиста.
     */
    public LocalDate getBirthdate() {
        return birthdate;
    }

    /**
     * Устанавливает дату рождения артиста.
     * @param birthdate Дата рождения артиста.
     */
    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    /**
     * Возвращает группу, в которой состоит артист.
     * @return Объект {@link Group}, связанный с этим артистом.
     */
    public Group getGroup() {
        return group;
    }

    /**
     * Устанавливает группу, в которой состоит артист.
     * @param group Объект {@link Group} для установки.
     */
    public void setGroup(Group group) {
        this.group = group;
    }

    /**
     * Возвращает список альбомов, выпущенных этим артистом.
     * @return Список объектов {@link Album}, связанных с этим артистом.
     */
    public List<Album> getAlbums() {
        return albums;
    }

    /**
     * Устанавливает список альбомов, выпущенных этим артистом.
     * @param albums Список объектов {@link Album} для установки.
     */
    public void setAlbums(List<Album> albums) {
        this.albums = albums;
    }
}