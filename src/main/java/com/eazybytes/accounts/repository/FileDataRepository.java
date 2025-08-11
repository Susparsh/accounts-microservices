package com.eazybytes.accounts.repository;

import com.eazybytes.accounts.entity.FileData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileDataRepository extends JpaRepository<FileData, Long> {
}
