package ru.vlasova.kpop.services;

import ru.vlasova.kpop.models.*;
import ru.vlasova.kpop.repositories.*;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class GroupService {
    private final GroupRepository groupRepository;

    /**
     * Получает список всех музыкальных групп из базы данных, отсортированных по названию.
     * @return Список всех групп.
     */
    // TODO: Получить все группы
    @Transactional
    public List<Group> getAllGroups() {
        return groupRepository.findAll(Sort.by("name"));
    }

    /**
     * Получает музыкальную группу по её уникальному идентификатору.
     * @param id Уникальный идентификатор группы.
     * @return {@link Optional}, содержащий группу, если она найдена,
     * или пустой {@link Optional}, если не найдена.
     */
    // TODO: Получить группу по ID
    @Transactional(readOnly = true)
    public Optional<Group> getGroupById(Long id) {
        return groupRepository.findById(id);
    }

    /**
     * Добавляет новую музыкальную группу в базу данных.
     * @param group Объект {@link Group}, который нужно добавить.
     */
    // TODO: Добавить новую группу
    public void addGroup(Group group) {
        groupRepository.save(group);
    }

    /**
     * Обновляет существующую музыкальную группу в базе данных.
     * Находит группу по ID и обновляет её данные (название, год дебюта, компания).
     * @param id Уникальный идентификатор группы, которую нужно обновить.
     * @param groupDetails Объект {@link Group} с обновленными данными.
     * @throws IllegalArgumentException если группа с указанным ID не найдена.
     */
    // TODO: Обновить существующую группу
    public void updateGroup(Long id, Group groupDetails) {
        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid group Id: " + id));
        group.setName(groupDetails.getName());
        group.setDebutYear(groupDetails.getDebutYear());
        group.setCompany(groupDetails.getCompany());
        groupRepository.save(group);
    }

    /**
     * Удаляет музыкальную группу из базы данных по её уникальному идентификатору.
     * @param id Уникальный идентификатор группы, которую нужно удалить.
     */
    // TODO: Удалить группу по ID
    @Transactional
    public void deleteGroup(Long id) {
        groupRepository.deleteById(id);
    }
}