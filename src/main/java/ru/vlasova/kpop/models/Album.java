package ru.vlasova.kpop.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Сущность, представляющая альбом в музыкальной индустрии.
 * Хранит информацию об альбоме, такую как его название, дату выпуска,
 * а также связанные сущности - артиста и группу, к которым относится альбом.
 */
@Entity
@Table(name = "Albums")
public class Album {
    /**
     * Уникальный идентификатор альбома.
     * Генерируется автоматически при сохранении новой записи в базу данных.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "album_id", nullable = false)
    private Long albumID;

    // fix me: отсутствует проверка входных данных
    /**
     * Название альбома.
     * Обязательное поле, длина до 50 символов.
     * Может содержать только буквы (латинские и русские) и пробелы.
     */
    @NotBlank(message = "Название обязательно")
    @Size(max = 50, message = "Название не может превышать 50 символов")
    @Pattern(regexp = "^[a-zA-Zа-яА-ЯёЁ\\s]+$",
            message = "Название может содержать только буквы и пробелы")
    @Column(name = "title", nullable = false)
    private String title;

    /**
     * Дата выпуска альбома.
     * Обязательное поле.
     */
    @NotNull(message = "Дата обязательна")
    @Column(name = "release_date", nullable = false)
    private LocalDate releaseDate;

    /**
     * Артист, которому принадлежит этот альбом.
     * Устанавливает отношение многие-к-одному (ManyToOne) с сущностью Artist.
     * Столбец внешнего ключа: artist_id.
     */
    @ManyToOne
    @JoinColumn(name = "artist_id")
    private Artist artist;

    /**
     * Группа, которой принадлежит этот альбом.
     * Устанавливает отношение многие-к-одному (ManyToOne) с сущностью Group.
     * Столбец внешнего ключа: group_id.
     */
    @ManyToOne
    @JoinColumn(name = "group_id")
    private Group group;

    // fix me: лишнее поле, отсутствует в базе данных
    // private String ganre;

    /**
     * Возвращает уникальный идентификатор альбома.
     * @return Уникальный идентификатор альбома.
     */
    public Long getAlbumID() {
        return albumID;
    }

    /**
     * Устанавливает уникальный идентификатор альбома.
     * @param albumID Уникальный идентификатор альбома.
     */
    public void setAlbumID(Long albumID) {
        this.albumID = albumID;
    }

    /**
     * Возвращает название альбома.
     * @return Название альбома.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Устанавливает название альбома.
     * @param title Название альбома.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Возвращает дату выпуска альбома.
     * @return Дата выпуска альбома.
     */
    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    /**
     * Устанавливает дату выпуска альбома.
     * @param releaseDate Дата выпуска альбома.
     */
    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    /**
     * Возвращает артиста, которому принадлежит альбом.
     * @return Объект {@link Artist}, связанный с этим альбомом.
     */
    public Artist getArtist() {
        return artist;
    }

    /**
     * Устанавливает артиста, которому принадлежит альбом.
     * @param artist Объект {@link Artist} для установки.
     */
    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    /**
     * Возвращает группу, которой принадлежит альбом.
     * @return Объект {@link Group}, связанный с этим альбомом.
     */
    public Group getGroup() {
        return group;
    }

    /**
     * Устанавливает группу, которой принадлежит альбом.
     * @param group Объект {@link Group} для установки.
     */
    public void setGroup(Group group) {
        this.group = group;
    }
}