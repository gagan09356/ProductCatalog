package com.scaler.productcatalogserviceevening.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Users")
public class User extends  BaseModel{
    @Column(unique = true)
    String email;
    String password;
    @Enumerated(EnumType.STRING)
    Role role;
}
