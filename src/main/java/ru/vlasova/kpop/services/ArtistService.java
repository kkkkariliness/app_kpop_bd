package ru.vlasova.kpop.services;

import ru.vlasova.kpop.models.*;
import ru.vlasova.kpop.repositories.ArtistRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ArtistService {
    private final ArtistRepository artistRepository;

    /**
     * Получает список всех артистов из базы данных, отсортированных по имени.
     * @return Список всех артистов.
     */
    // TODO: Получить всех артистов
    @Transactional(readOnly = true)
    public List<Artist> getAllArtists() {
        return artistRepository.findAll(Sort.by("name"));
    }

    /**
     * Получает артиста по его уникальному идентификатору.
     * @param id Уникальный идентификатор артиста.
     * @return {@link Optional}, содержащий артиста, если он найден,
     * или пустой {@link Optional}, если не найден.
     */
    // TODO: Получить артиста по ID
    @Transactional(readOnly = true)
    public Optional<Artist> getArtistById(Long id) {
        return artistRepository.findById(id);
    }

    /**
     * Добавляет нового артиста в базу данных.
     * @param artist Объект {@link Artist}, который нужно добавить.
     */
    // TODO: Добавить нового артиста
    @Transactional
    public void addArtist(Artist artist) {
        artistRepository.save(artist);
    }

    /**
     * Обновляет существующего артиста в базе данных.
     * Находит артиста по ID и обновляет его данные (имя, пол, дата рождения, группа).
     * @param id Уникальный идентификатор артиста, который нужно обновить.
     * @param artistDetails Объект {@link Artist} с обновленными данными.
     * @throws IllegalArgumentException если артист с указанным ID не найден.
     */
    // TODO: Обновить существующего артиста
    @Transactional
    public void updateArtist(Long id, Artist artistDetails) {
        Artist artist = artistRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid artist Id: " + id));
        artist.setName(artistDetails.getName());
        artist.setGender(artistDetails.getGender());
        artist.setBirthdate(artistDetails.getBirthdate());
        artist.setGroup(artistDetails.getGroup());
        artistRepository.save(artist);
    }

    /**
     * Удаляет артиста из базы данных по его уникальному идентификатору.
     * @param id Уникальный идентификатор артиста, который нужно удалить.
     */
    // TODO: Удалить артиста по ID
    @Transactional
    public void deleteArtist(Long id) {
        artistRepository.deleteById(id);
    }
}