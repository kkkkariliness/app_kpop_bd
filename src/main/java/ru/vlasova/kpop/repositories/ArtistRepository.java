package ru.vlasova.kpop.repositories;

import ru.vlasova.kpop.models.*;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Репозиторий для управления сущностями {@link Artist}.
 * Предоставляет методы для выполнения операций CRUD (создание, чтение, обновление, удаление)
 * для артистов в базе данных.
 */
public interface ArtistRepository extends JpaRepository<Artist, Long>{
}