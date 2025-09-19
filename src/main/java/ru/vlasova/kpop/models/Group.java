package ru.vlasova.kpop.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * Сущность, представляющая музыкальную группу.
 * Хранит информацию о группе, такую как её название, год дебюта, компанию,
 * а также связанные сущности - артистов, входящих в группу, и выпущенные ею альбомы.
 */
@Entity
@Table(name = "groups")
public class Group {

    /**
     * Уникальный идентификатор группы.
     * Генерируется автоматически при сохранении новой записи в базу данных.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "group_id")
    private Long groupID;

    // fix me: нет проверки входных данных
    /**
     * Название группы.
     * Обязательное поле, длина до 50 символов.
     * Может содержать только буквы (латинские и русские) и пробелы.
     */
    @NotBlank(message = "Название обязательно")
    @Size(max = 50, message = "Название не может превышать 50 символов")
    @Pattern(regexp = "^[a-zA-Zа-яА-ЯёЁ\\s]+$",
            message = "Название может содержать только буквы и пробелы")
    @Column(name = "name", nullable = false)
    private String name;

    // fix me: нет проверки входных данных
    /**
     * Год дебюта группы.
     * Обязательное поле.
     */
    @NotNull(message = "Дата обязательна")
    @Min(value = 1900, message = "Год должен быть не раньше 1900")
    @Column(name = "debut_year", nullable = false)
    private Integer debutYear;

    // fix me: нет проверки входных данных
    /**
     * Название компании, в которой находится группа.
     * Обязательное поле, длина до 50 символов.
     * Может содержать только буквы (латинские и русские) и пробелы.
     */
    @NotBlank(message = "Название обязательно")
    @Size(max = 50, message = "Название не может превышать 50 символов")
    @Pattern(regexp = "^[a-zA-Zа-яА-ЯёЁ\\s]+$",
            message = "Название может содержать только буквы и пробелы")
    @Column(name = "company", nullable = false)
    private String company;

    /**
     * Возвращает уникальный идентификатор группы.
     * @return Уникальный идентификатор группы.
     */
    public Long getGroupID() {
        return groupID;
    }

    /**
     * Устанавливает уникальный идентификатор группы.
     * @param groupID Уникальный идентификатор группы.
     */
    public void setGroupID(Long groupID) {
        this.groupID = groupID;
    }

    /**
     * Возвращает название группы.
     * @return Название группы.
     */
    public String getName() {
        return name;
    }

    /**
     * Устанавливает название группы.
     * @param name Название группы.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Возвращает год дебюта группы.
     * @return Год дебюта группы.
     */
    public Integer getDebutYear() { return debutYear; }

    /**
     * Устанавливает год дебюта группы.
     * @param debutYear Год дебюта группы.
     */
    public void setDebutYear(Integer debutYear) {
        this.debutYear = debutYear;
    }

    /**
     * Возвращает название компании группы.
     * @return Название компании группы.
     */
    public String getCompany() {
        return company;
    }

    /**
     * Устанавливает название компании группы.
     * @param company Название компании группы.
     */
    public void setCompany(String company) {
        this.company = company;
    }
}