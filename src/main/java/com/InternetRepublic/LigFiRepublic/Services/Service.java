package com.InternetRepublic.LigFiRepublic.Services;


import com.InternetRepublic.LigFiRepublic.Models.Passport;
import com.InternetRepublic.LigFiRepublic.Repository.PassportRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@org.springframework.stereotype.Service
public class Service {
    @Autowired
    private PassportRepository repo;
    //findByNumbers(String number) return Optional<Passport>
    Optional<Passport> findByNumbers(String number){
        return repo.findByNumber(number);
    }
    //register(Passport passport) void создает нового гражданина
    void register(Passport passport){
        repo.save(passport);
    }
    //existsByNumber(String number) проверяет есть ли пользователь с такими даннвми (опционально)
    boolean existsByNumber(String number){
        return repo.findByNumber(number).isEmpty();
    }
}
