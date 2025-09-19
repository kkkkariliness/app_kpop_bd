package ru.vlasova.kpop.repositories;

import ru.vlasova.kpop.models.*;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Репозиторий для управления сущностями {@link Album}.
 * Предоставляет методы для выполнения операций CRUD (создание, чтение, обновление, удаление)
 * для альбомов в базе данных.
 */
public interface AlbumRepository extends JpaRepository<Album, Long>{
}