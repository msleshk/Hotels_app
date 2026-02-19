package org.example.gp_solutions_hotels.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Address {

    @Column(name = "house_number")
    private Integer houseNumber;

    private String street;

    private String city;

    private String country;

    @Column(name = "post_code")
    private String postCode;
}
