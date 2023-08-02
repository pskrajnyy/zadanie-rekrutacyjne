package com.nbp.task.nbp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.nbp.task.nbp.domain.RequestInformation;

@Repository
public interface RequestInformationRepository extends JpaRepository<RequestInformation, Long>, JpaSpecificationExecutor<RequestInformation> {
}
