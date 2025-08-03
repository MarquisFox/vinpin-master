package ru.vinpin.statisticservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.vinpin.statisticservice.entity.ManagerEntity;

@Repository
public interface ManagerRepository extends JpaRepository<ManagerEntity, Long> {


    @Query("select (count(m) > 0) from ManagerEntity m where m.code = ?1")
    boolean existsByCode(String code);

    @Query("select m from ManagerEntity m where m.code = ?1")
    ManagerEntity findByCode(String code);

}