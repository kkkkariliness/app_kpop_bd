package ru.vlasova.kpop.controllers;

import ru.vlasova.kpop.models.*;
import ru.vlasova.kpop.services.*;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Controller
@RequestMapping("/artists")
@AllArgsConstructor
public class ArtistController {
    private final ArtistService artistService;
    private final GroupService groupService;

    /**
     * Вспомогательный метод для добавления данных о группах в модель.
     * Используется для выпадающих списков при создании/редактировании артистов.
     * @param model Модель для передачи данных в представление.
     */
    private void addGroupDataToModel(Model model) {
        model.addAttribute("groups", groupService.getAllGroups());
    }

    /**
     * Отображает список всех артистов.
     * @param model Модель для передачи данных в представление.
     * @return Страница "artists".
     */
    // TODO: Отобразить список всех артистов
    @GetMapping
    public String getAllArtists(Model model) {
        List<Artist> artists = artistService.getAllArtists();
        model.addAttribute("artists", artists);
        return "artists";
    }

    /**
     * Отображает форму для создания нового артиста.
     * @param model Модель для передачи данных в представление.
     * @return Страница "artists-new".
     */
    // TODO: Отобразить форму для создания нового артиста
    @GetMapping("/new")
    public String createArtistForm(Model model) {
        model.addAttribute("artist", new Artist());
        addGroupDataToModel(model);
        return "artists-new";
    }

    // fix me: нет поимки ошибок, нет сообщений об ошибках
    /**
     * Сохраняет нового артиста, полученного из формы.
     * @param artist Объект артиста, заполненный данными из формы.
     * @param bindingResult Объект, содержащий результаты валидации.
     * @param model Модель для передачи данных в представление.
     * @return Перенаправление на страницу со списком всех артистов
     * или обратно на форму, если есть ошибки.
     */
    // TODO: Сохранить нового артиста
    @PostMapping("/save")
    public String saveArtist(@Valid @ModelAttribute Artist artist,
                             BindingResult bindingResult,
                             Model model) {
        try {
            if (bindingResult.hasErrors()) {
                Map<String, String> errors = new HashMap<>();
                log.warn("Validation errors occurred when saving artist:");
                for (FieldError error : bindingResult.getFieldErrors()) {
                    errors.put(error.getField(), error.getDefaultMessage());
                    log.warn("Field: {}, Rejected Value: {}, Message: {}",
                            error.getField(), error.getRejectedValue(), error.getDefaultMessage());
                }
                model.addAttribute("errors", errors);

                if (errors.containsKey("name")) {
                    artist.setName(null);
                }
                if (errors.containsKey("birthdate")) {
                    artist.setBirthdate(null);
                }

                addGroupDataToModel(model);
                return "artists-new";
            }

            if (artist.getBirthdate() != null && artist.getBirthdate().isAfter(LocalDate.now())) {
                bindingResult.rejectValue(
                        "birthdate",
                        "birthdate.future",
                        "Дата рождения не может быть в будущем.");
                Map<String, String> errors = new HashMap<>();
                errors.put("birthdate", "Дата рождения не может быть в будущем.");
                model.addAttribute("errors", errors);
                addGroupDataToModel(model);
                return "artists-new";
            }

            artistService.addArtist(artist);
            return "redirect:/artists";

        } catch (Exception e) {
            log.error("Unexpected error while saving artist: {}", e.getMessage(), e);
            model.addAttribute(
                    "errorMessage",
                    "Произошла ошибка при сохранении артиста. Попробуйте еще раз.");
            addGroupDataToModel(model);
            return "artists-new";
        }
    }

    /**
     * Отображает форму для редактирования существующего артиста.
     * @param id Уникальный идентификатор артиста для редактирования.
     * @param model Модель для передачи данных в представление.
     * @return Страница "artists-edit".
     * @throws IllegalArgumentException если артист с указанным ID не найден.
     */
    // TODO: Отобразить форму для редактирования существующего артиста
    @GetMapping("/edit/{id}")
    public String editArtistForm(@PathVariable Long id, Model model) {
        log.info("Attempting to edit artist with ID: {}", id);
        try {
            Artist artist = artistService.getArtistById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid artist Id: " + id));

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String formattedBirthdate = artist.getBirthdate() != null ?
                    artist.getBirthdate().format(formatter) : null;

            model.addAttribute("artist", artist);
            model.addAttribute("formattedBirthdate", formattedBirthdate);
            addGroupDataToModel(model);
            return "artists-edit";
        } catch (IllegalArgumentException e) {
            log.error("Artist with ID {} not found: {}", id, e.getMessage());
            return "redirect:/artists?error=ArtistNotFound";
        }
    }

    // fix me: нет поимки ошибок, нет сообщений об ошибках
    /**
     * Обновляет информацию о существующем артисте.
     * @param id Уникальный идентификатор артиста, который нужно обновить.
     * @param artistDetails Объект артиста с обновленными данными из формы.
     * @param bindingResult Объект, содержащий результаты валидации.
     * @param model Модель для передачи данных в представление.
     * @return Перенаправление на страницу со списком всех артистов
     * или обратно на форму, если есть ошибки.
     */
    // TODO: Обновить информацию об артисте
    @PostMapping("/update/{id}")
    public String updateArtist(@PathVariable Long id,
                               @Valid @ModelAttribute("artist") Artist artistDetails,
                               BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            log.warn("Validation errors occurred when updating artist with ID {}:", id);
            for (FieldError error : bindingResult.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
                log.warn("Field: {}, Rejected Value: {}, Message: {}",
                        error.getField(), error.getRejectedValue(), error.getDefaultMessage());
            }
            model.addAttribute("errors", errors);
            artistDetails.setArtistID(id);

            if (errors.containsKey("name")) {
                artistDetails.setName(null);
            }
            if (errors.containsKey("birthdate")) {
                artistDetails.setBirthdate(null);
            }

            if (artistDetails.getBirthdate() != null) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                model.addAttribute("formattedBirthdate",
                        artistDetails.getBirthdate().format(formatter));
            } else {
                model.addAttribute("formattedBirthdate", null);
            }

            addGroupDataToModel(model);
            return "artists-edit";
        }

        if (artistDetails.getBirthdate() != null &&
                artistDetails.getBirthdate().isAfter(LocalDate.now())) {
            bindingResult.rejectValue(
                    "birthdate",
                    "birthdate.future",
                    "Дата рождения не может быть в будущем.");
            Map<String, String> errors = new HashMap<>();
            errors.put("birthdate", "Дата рождения не может быть в будущем.");
            model.addAttribute("errors", errors);
            artistDetails.setArtistID(id);
            addGroupDataToModel(model);
            return "artists-edit";
        }

        try {
            artistService.updateArtist(id, artistDetails);
            log.info("Artist with ID {} successfully updated.", id);
        } catch (IllegalArgumentException e) {
            log.error("Failed to update artist with ID {}: {}", id, e.getMessage());
            model.addAttribute(
                    "errorMessage",
                    "Ошибка обновления артиста: " + e.getMessage());
            artistDetails.setArtistID(id);
            addGroupDataToModel(model);
            return "artists-edit";
        }
        return "redirect:/artists";
    }

    /**
     * Удаляет артиста по его уникальному идентификатору.
     * @param id Уникальный идентификатор артиста для удаления.
     * @return Перенаправление на страницу со списком всех артистов.
     */
    // TODO: Удалить артиста
    @PostMapping("/delete/{id}")
    public String deleteArtist(@PathVariable Long id) {
        log.info("Attempting to delete artist with ID: {}", id);
        try {
            artistService.deleteArtist(id);
            log.info("Artist with ID {} successfully deleted.", id);
        } catch (Exception e) {
            log.error("Error deleting artist with ID {}: {}", id, e.getMessage(), e);
            return "redirect:/artists?error=DeleteFailed";
        }
        return "redirect:/artists";
    }
}