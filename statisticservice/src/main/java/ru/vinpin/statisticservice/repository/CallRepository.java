package ru.vinpin.statisticservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.vinpin.statisticservice.dto.ManagerDto;
import ru.vinpin.statisticservice.dto.StatusDto;
import ru.vinpin.statisticservice.entity.CallEntity;
import ru.vinpin.statisticservice.entity.ManagerEntity;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CallRepository extends JpaRepository<CallEntity, Long> {
    @Query(value = "SELECT * FROM call c WHERE c.status.id IN :statusIds", nativeQuery = true)
    List<CallEntity> findAllByStatusIn(@Param("statusIds") List<Long> statusIds);

    @Query(value = "SELECT * FROM call c WHERE date > :startDate AND date <= :endDate AND status_id IN :statusIds", nativeQuery = true)
    List<CallEntity> findAllByDateAndStatusIn(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("statusIds") List<Long> statusIds
    );

    @Query(value = "SELECT * FROM call c WHERE c.manager.id IN :managerIds", nativeQuery = true)
    List<CallEntity> findAllByManagerIn(@Param("managerIds") List<Long> managerIds);

    @Query(value = "SELECT * FROM call c WHERE date > :startDate AND date <= :endDate", nativeQuery = true)
    List<CallEntity> findAllByDate(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    @Query(value = "SELECT * FROM call c WHERE c.manager.id IN :managerIds AND c.callDate BETWEEN :startDate AND :endDate", nativeQuery = true)
    List<CallEntity> findAllByManagerInAndDate(
            @Param("managerIds") List<Long> managerIds,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query(value = "SELECT * FROM call c WHERE c.manager.id IN :managerIds AND c.callDate BETWEEN :startDate AND :endDate AND c.status.id IN :statusIds", nativeQuery = true)
    List<CallEntity> findAllByManagerInAndDateAndStatusIn(
            @Param("managerIds") List<Long> managerIds,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("statusIds") List<Long> statusIds
    );

    @Query("select c from CallEntity c where upper(c.callName) = upper(?1)")
    CallEntity findByCallNameIgnoreCase(String callName);

    @Query("select (count(c) > 0) from CallEntity c where upper(c.callName) = upper(?1)")
    boolean existsByCallNameIgnoreCase(String callName);

    @Query("select c from CallEntity c where c.manager.id = ?1")
    List<CallEntity> findByManager_Id(Long id);



}