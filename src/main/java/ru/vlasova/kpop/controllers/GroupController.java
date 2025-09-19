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
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Controller
@RequestMapping("/groups")
@AllArgsConstructor
public class GroupController {
    private final GroupService groupService;

    /**
     * Отображает список всех групп.
     * @param model Модель для передачи данных в представление.
     * @return Страница "groups".
     */
    // TODO: Отобразить список всех групп
    @GetMapping
    public String getAllGroups(Model model) {
        model.addAttribute("groups", groupService.getAllGroups());
        return "groups";
    }

    /**
     * Отображает форму для создания новой группы.
     * @param model Модель для передачи данных в представление.
     * @return Страница "groups-new".
     */
    // TODO: Отобразить форму для создания новой группы
    @GetMapping("/new")
    public String createGroupForm(Model model) {
        model.addAttribute("group", new Group());
        return "groups-new";
    }

    // fix me: нет поимки ошибок, нет сообщений об ошибках
    /**
     * Сохраняет новую группу, полученную из формы.
     * @param group Объект группы, заполненный данными из формы.
     * @param bindingResult Объект, содержащий результаты валидации.
     * @param model Модель для передачи данных в представление.
     * @return Перенаправление на страницу со списком всех групп
     * или обратно на форму, если есть ошибки.
     */
    // TODO: Сохранить новую группу
    @PostMapping("/save")
    public String saveGroup(@Valid @ModelAttribute Group group,
                            BindingResult bindingResult,
                            Model model) {

        if (group.getDebutYear() != null && group.getDebutYear() > LocalDate.now().getYear()) {
            bindingResult.rejectValue(
                    "debutYear",
                    "debutYear.future",
                    "Год дебюта не может быть в будущем.");
        }

        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            log.warn("Validation errors occurred when saving group:");
            for (FieldError error : bindingResult.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
                log.warn("Field: {}, Rejected Value: {}, Message: {}",
                        error.getField(), error.getRejectedValue(), error.getDefaultMessage());
            }
            model.addAttribute("errors", errors);

            if (errors.containsKey("name")) {
                group.setName(null);
            }
            if (errors.containsKey("debutYear")) {
                group.setDebutYear(null);
            }
            if (errors.containsKey("company")) {
                group.setCompany(null);
            }

            return "groups-new";
        }

        try {
            groupService.addGroup(group);
            return "redirect:/groups";
        } catch (Exception e) {
            log.error("Unexpected error while saving group: {}", e.getMessage(), e);
            model.addAttribute(
                    "errorMessage",
                    "Произошла ошибка при сохранении группы. Попробуйте еще раз.");
            return "groups-new";
        }
    }

    // fix me: нет поимки ошибок, нет сообщений об ошибках
    /**
     * Отображает форму для редактирования существующей группы.
     * @param id Уникальный идентификатор группы для редактирования.
     * @param model Модель для передачи данных в представление.
     * @return Страница "groups-edit".
     * @throws IllegalArgumentException если группа с указанным ID не найдена.
     */
    // TODO: Отобразить форму для редактирования существующей группы
    @GetMapping("/edit/{id}")
    public String editGroupForm(@PathVariable Long id, Model model) {
        log.info("Attempting to edit group with ID: {}", id);
        try {
            Group group = groupService.getGroupById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid group Id: " + id));
            model.addAttribute("group", group);
            return "groups-edit";
        } catch (IllegalArgumentException e) {
            log.error("Group with ID {} not found: {}", id, e.getMessage());
            return "redirect:/groups?error=GroupNotFound";
        }
    }

    // fix me: возникает ошибка при сохранении изменений, при сохранении ссылается
    // на несуществующую страницу. Нет поимки ошибок, нет сообщений об ошибках
    /**
     * Обновляет информацию о существующей группе.
     * @param id Уникальный идентификатор группы, которую нужно обновить.
     * @param groupDetails Объект группы с обновленными данными из формы.
     * @param bindingResult Объект, содержащий результаты валидации.
     * @param model Модель для передачи данных в представление.
     * @return Перенаправление на страницу со списком всех групп
     * или обратно на форму, если есть ошибки.
     */
    // TODO: Обновить информацию о существующей группе
    @PostMapping("/update/{id}")
    public String updateGroup(@PathVariable Long id,
                              @Valid @ModelAttribute("group") Group groupDetails,
                              BindingResult bindingResult, Model model) {
        if (groupDetails.getDebutYear() !=
                null && groupDetails.getDebutYear() > LocalDate.now().getYear()) {
            bindingResult.rejectValue(
                    "debutYear",
                    "debutYear.future",
                    "Год дебюта не может быть в будущем.");
        }

        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            log.warn("Validation errors occurred when updating group with ID {}:", id);
            for (FieldError error : bindingResult.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
                log.warn("Field: {}, Rejected Value: {}, Message: {}",
                        error.getField(), error.getRejectedValue(), error.getDefaultMessage());
            }
            model.addAttribute("errors", errors);
            groupDetails.setGroupID(id);

            if (errors.containsKey("name")) {
                groupDetails.setName(null);
            }
            if (errors.containsKey("debutYear")) {
                groupDetails.setDebutYear(null);
            }
            if (errors.containsKey("company")) {
                groupDetails.setCompany(null);
            }

            return "groups-edit";
        }

        try {
            groupService.updateGroup(id, groupDetails);
            log.info("Group with ID {} successfully updated.", id);
            return "redirect:/groups";
        } catch (IllegalArgumentException e) {
            log.error("Failed to update group with ID {}: {}", id, e.getMessage());
            model.addAttribute(
                    "errorMessage",
                    "Ошибка обновления группы: " + e.getMessage());
            groupDetails.setGroupID(id);
            return "groups-edit";
        }
    }

    /**
     * Удаляет группу по её уникальному идентификатору.
     * @param id Уникальный идентификатор группы для удаления.
     * @return Перенаправление на страницу со списком всех групп.
     */
    // TODO: Удалить группу
    @PostMapping("/delete/{id}")
    public String deleteGroup(@PathVariable Long id) {
        log.info("Attempting to delete group with ID: {}", id);
        try {
            groupService.deleteGroup(id);
            log.info("Group with ID {} successfully deleted.", id);
        } catch (Exception e) {
            log.error("Error deleting group with ID {}: {}", id, e.getMessage(), e);
            return "redirect:/groups?error=DeleteFailed";
        }
        return "redirect:/groups";
    }
}
