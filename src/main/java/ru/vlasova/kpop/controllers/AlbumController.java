package ru.vlasova.kpop.controllers;

/*
* Добавлено TODO
* Строки до 100 символов
* Изменен визуал фронта
* Добавлены поимки ошибок через try-catch, вывод сообщений об ошибках,
проверки на входные данные.
* Изменена логика изменения и сохранения альбомов. Добавлены два отдельных поля: Группа и Артист.
* Исправлена кнопка "сохранить" в форме создания новой группы: ссылалась на несуществующую страницу.
*/

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import ru.vlasova.kpop.models.*;
import ru.vlasova.kpop.services.*;
import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequestMapping("/albums")
@AllArgsConstructor
public class AlbumController {
    private final AlbumService albumService;
    private final ArtistService artistService;
    private final GroupService groupService;

    private final ObjectMapper objectMapper =
            new ObjectMapper().registerModule(new JavaTimeModule());

    // fix me: изменить логику изменения и сохранения альбомов. У альбома должны быть два отдельных
    // поля: Группа и Артист, причём список артистов должен отображаться в зависимости от выбранной группы.
    /**
     * Вспомогательный метод для добавления данных об артистах и группах в модель.
     * Используется для выпадающих списков при создании/редактировании альбомов.
     * @param model Модель для передачи данных в представление.
     */
    private void addArtistAndGroupDataToModel(Model model) {
        List<Artist> artists = artistService.getAllArtists();
        List<Group> groups = groupService.getAllGroups();

        List<Map<String, Object>> simplifiedArtists = artists.stream()
                .map(artist -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("artistID", artist.getArtistID());
                    map.put("name", artist.getName());
                    if (artist.getGroup() != null) {
                        map.put("groupID", artist.getGroup().getGroupID());
                    } else {
                        map.put("groupID", null);
                    }
                    return map;
                })
                .collect(Collectors.toList());

        model.addAttribute("groups", groups);

        try {
            model.addAttribute(
                    "allArtistsJson",
                    objectMapper.writeValueAsString(simplifiedArtists));
        } catch (Exception e) {
            log.error("Error serializing artists to JSON: {}", e.getMessage(), e);
            model.addAttribute("allArtistsJson", "[]");
        }
    }

    /**
     * Отображает форму для создания нового альбома.
     * @param model Модель для передачи данных в представление.
     * @return Страница "albums-new".
     */
    // TODO: Отобразить форму для создания нового альбома
    @GetMapping("/new")
    public String createAlbumForm(Model model) {
        model.addAttribute("album", new Album());
        addArtistAndGroupDataToModel(model);
        return "albums-new";
    }

    // fix me: нет поимки ошибок, нет сообщений об ошибках
    /**
     * Сохраняет новый альбом, полученный из формы.
     * @param album Объект альбома, заполненный данными из формы.
     * @param bindingResult Объект, содержащий результаты валидации.
     * @param model Модель для передачи данных в представление.
     * @return Перенаправление на страницу со списком всех альбомов
     * или обратно на форму, если есть ошибки.
     */
    // TODO: Сохранить новый альбом
    @PostMapping("/save")
    public String saveAlbum(@Valid @ModelAttribute Album album,
                            BindingResult bindingResult,
                            Model model) {
        try {
            if (bindingResult.hasErrors()) {
                Map<String, String> errors = new HashMap<>();
                log.warn("Validation errors occurred when saving album:");
                for (FieldError error : bindingResult.getFieldErrors()) {
                    errors.put(error.getField(), error.getDefaultMessage());
                    log.warn("Field: {}, Rejected Value: {}, Message: {}",
                            error.getField(), error.getRejectedValue(), error.getDefaultMessage());
                }
                model.addAttribute("errors", errors);

                if (errors.containsKey("title")) {
                    album.setTitle(null);
                }
                if (errors.containsKey("releaseDate")) {
                    album.setReleaseDate(null);
                }

                addArtistAndGroupDataToModel(model);
                return "albums-new";
            }

            albumService.addAlbum(album);
            return "redirect:/albums";

        } catch (Exception e) {
            log.error("Unexpected error while saving album: {}", e.getMessage(), e);
            model.addAttribute(
                    "errorMessage",
                    "Произошла ошибка при сохранении альбома. Попробуйте еще раз.");
            addArtistAndGroupDataToModel(model);
            return "albums-new";
        }
    }


    /**
     * Отображает форму для редактирования существующего альбома.
     * @param id Уникальный идентификатор альбома для редактирования.
     * @param model Модель для передачи данных в представление.
     * @return Страница "albums-edit".
     * @throws IllegalArgumentException если альбом с указанным ID не найден.
     */
    // TODO: Отобразить форму для редактирования существующего альбома
    @GetMapping("/edit/{id}")
    public String editAlbumForm(@PathVariable Long id, Model model) {
        log.info("Attempting to edit album with ID: {}", id);
        try {
            Album album = albumService.getAlbumById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid album Id: " + id));
            model.addAttribute("album", album);
            addArtistAndGroupDataToModel(model);
            return "albums-edit";
        } catch (IllegalArgumentException e) {
            log.error("Album with ID {} not found: {}", id, e.getMessage());
            return "redirect:/albums";
        }
    }

    // fix me: нет поимки ошибок, нет сообщений об ошибках
    /**
     * Обновляет информацию о существующем альбоме.
     * @param id Уникальный идентификатор альбома, который нужно обновить.
     * @param albumDetails Объект альбома с обновленными данными из формы.
     * @param bindingResult Объект, содержащий результаты валидации.
     * @param model Модель для передачи данных в представление.
     * @return Перенаправление на страницу со списком всех альбомов
     * или обратно на форму, если есть ошибки.
     */
    // TODO: Обновить информацию об альбоме
    @PostMapping("/update/{id}")
    public String updateAlbum(@PathVariable Long id,
                              @Valid @ModelAttribute("album") Album albumDetails,
                              BindingResult bindingResult,
                              Model model) {
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            log.warn("Validation errors occurred when updating album with ID {}:", id);
            for (FieldError error : bindingResult.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
                log.warn("Field: {}, Rejected Value: {}, Message: {}",
                        error.getField(),
                        error.getRejectedValue(),
                        error.getDefaultMessage());
            }
            model.addAttribute("errors", errors);
            albumDetails.setAlbumID(id);

            if (errors.containsKey("title")) {
                albumDetails.setTitle(null);
            }
            if (errors.containsKey("releaseDate")) {
                albumDetails.setReleaseDate(null);
            }

            if (albumDetails.getGroup() != null && albumDetails.getGroup().getGroupID() != null) {
                albumDetails.setGroup(groupService.getGroupById(albumDetails.getGroup().getGroupID()).orElse(null));
            }
            if (albumDetails.getArtist() != null && albumDetails.getArtist().getArtistID() != null) {
                albumDetails.setArtist(artistService.getArtistById(albumDetails.getArtist().getArtistID()).orElse(null));
            }

            addArtistAndGroupDataToModel(model);
            return "albums-edit";
        }
        try {
            albumService.updateAlbum(id, albumDetails);
            log.info("Album with ID {} successfully updated.", id);
        } catch (IllegalArgumentException e) {
            log.error("Failed to update album with ID {}: {}", id, e.getMessage());
            model.addAttribute(
                    "errorMessage",
                    "Ошибка обновления альбома: " + e.getMessage());
            albumDetails.setAlbumID(id);
            addArtistAndGroupDataToModel(model);
            return "albums-edit";
        }
        return "redirect:/albums";
    }

    /**
     * Отображает список всех альбомов.
     * @param model Модель для передачи данных в представление.
     * @return Страница "albums".
     */
    // TODO: Отобразить список всех альбомов
    @GetMapping
    public String getAllAlbums(Model model) {
        log.info("Fetching all albums.");
        model.addAttribute("albums", albumService.getAllAlbums());
        return "albums";
    }

    /**
     * Удаляет альбом по его уникальному идентификатору.
     * @param id Уникальный идентификатор альбома для удаления.
     * @return Перенаправление на страницу со списком всех альбомов.
     */
    // TODO: Удалить альбом
    @PostMapping("/delete/{id}")
    public String deleteAlbum(@PathVariable Long id) {
        log.info("Attempting to delete album with ID: {}", id);
        try {
            albumService.deleteAlbum(id);
            log.info("Album with ID {} successfully deleted.", id);
        } catch (Exception e) {
            log.error("Error deleting album with ID {}: {}", id, e.getMessage(), e);
            return "redirect:/albums?error=DeleteFailed";
        }
        return "redirect:/albums";
    }
}