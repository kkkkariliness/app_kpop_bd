package ru.vlasova.kpop.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vlasova.kpop.models.*;
import ru.vlasova.kpop.repositories.*;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AlbumService {
    private final AlbumRepository albumRepository;
    private final ArtistRepository artistRepository;
    private final GroupRepository groupRepository;

    /**
     * Получает список всех альбомов из базы данных.
     * @return Список всех альбомов.
     */
    // TODO: Получить все альбомы
    @Transactional(readOnly = true)
    public List<Album> getAllAlbums() {
        return albumRepository.findAll();
    }

    /**
     * Получает альбом по его уникальному идентификатору.
     * @param id Уникальный идентификатор альбома.
     * @return {@link Optional}, содержащий альбом, если он найден,
     * или пустой {@link Optional}, если не найден.
     */
    // TODO: Получить альбом по ID
    @Transactional(readOnly = true)
    public Optional<Album> getAlbumById(Long id) {
        return albumRepository.findById(id);
    }

    /**
     * Добавляет новый альбом в базу данных.
     * Перед сохранением загружает и устанавливает связанные сущности {@link Artist} и {@link Group}.
     * @param album Объект {@link Album}, который нужно добавить.
     */
    // TODO: Добавить новый альбом
    @Transactional
    public void addAlbum(Album album) {
        loadAndSetRelatedEntities(album);
        albumRepository.save(album);
    }

    /**
     * Обновляет существующий альбом в базе данных.
     * Находит альбом по ID, обновляет его название и дату выпуска,
     * а затем загружает и устанавливает новые связанные сущности {@link Artist} и {@link Group}.
     * @param id Уникальный идентификатор альбома, который нужно обновить.
     * @param albumDetails Объект {@link Album} с обновленными данными.
     * @throws IllegalArgumentException если альбом с указанным ID не найден.
     */
    // TODO: Обновить существующий альбом
    @Transactional
    public void updateAlbum(Long id, Album albumDetails) {
        Album albumToUpdate = albumRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid album Id: " + id));

        albumToUpdate.setTitle(albumDetails.getTitle());
        albumToUpdate.setReleaseDate(albumDetails.getReleaseDate());

        loadAndSetRelatedEntities(albumDetails);

        albumToUpdate.setArtist(albumDetails.getArtist());
        albumToUpdate.setGroup(albumDetails.getGroup());

        albumRepository.save(albumToUpdate);
    }

    /**
     * Вспомогательный метод для загрузки и установки управляемых сущностей Artist и Group.
     * Он берет ID из объекта Album, находит соответствующие сущности в базе данных
     * и устанавливает их обратно в объект.
     * Если ID не указаны (или сущности не найдены), соответствующие поля устанавливаются в null.
     * Приоритет отдается группе, связанной с артистом, если артист указан и найден.
     * @param album Объект {@link Album}, для которого нужно загрузить
     *              и установить связанные сущности.
     */
    // TODO: Загрузить и установить связанные сущности (артиста и группу) для альбома
    private void loadAndSetRelatedEntities(Album album) {
        if (album.getArtist() != null && album.getArtist().getArtistID() != null) {
            Artist managedArtist =
                    artistRepository.findById(album.getArtist().getArtistID()).orElse(null);
            album.setArtist(managedArtist);

            if (managedArtist != null && managedArtist.getGroup() != null) {
                album.setGroup(managedArtist.getGroup());
                return;
            }
        } else {
            album.setArtist(null);
        }

        if (album.getGroup() != null && album.getGroup().getGroupID() != null) {
            Group managedGroup =
                    groupRepository.findById(album.getGroup().getGroupID()).orElse(null);
            album.setGroup(managedGroup);
        } else {
            album.setGroup(null);
        }
    }

    /**
     * Удаляет альбом из базы данных по его уникальному идентификатору.
     * @param id Уникальный идентификатор альбома, который нужно удалить.
     */
    // TODO: Удалить альбом по ID
    @Transactional
    public void deleteAlbum(Long id) {
        albumRepository.deleteById(id);
    }
}