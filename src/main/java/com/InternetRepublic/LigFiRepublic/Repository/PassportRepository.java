package com.InternetRepublic.LigFiRepublic.Repository;


import com.InternetRepublic.LigFiRepublic.Models.Passport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PassportRepository extends JpaRepository<Passport, Long> {
    Optional<Passport> findByNumber(String number);
}
