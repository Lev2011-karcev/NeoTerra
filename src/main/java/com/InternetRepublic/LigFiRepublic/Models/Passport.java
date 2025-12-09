package com.InternetRepublic.LigFiRepublic.Models;


import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import lombok.Data;
import jakarta.persistence.*;
@Data
@Entity
public class Passport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String number;
    private String FirstName;
    private String LastName;

    private String Rank;
    private long Ural_Franks;
}
