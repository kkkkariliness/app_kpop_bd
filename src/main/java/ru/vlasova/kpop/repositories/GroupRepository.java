package ru.vlasova.kpop.repositories;

import ru.vlasova.kpop.models.*;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Репозиторий для управления сущностями {@link Group}.
 * Предоставляет методы для выполнения операций CRUD (создание, чтение, обновление, удаление)
 * для музыкальных групп в базе данных.
 */
public interface GroupRepository extends JpaRepository<Group, Long> {
}