
package com.bhanu.agiletrack.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bhanu.agiletrack.entity.Sprint;
import com.bhanu.agiletrack.enums.SprintStatus;

public interface SprintRepository extends JpaRepository<Sprint, Long> {

    List<Sprint> findByProject_Id(Long projectId);

    boolean existsByProject_IdAndStatusAndIdNot(
            Long projectId,
            SprintStatus status,
            Long sprintId);
}
