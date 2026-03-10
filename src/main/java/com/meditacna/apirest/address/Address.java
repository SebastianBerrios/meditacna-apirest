package com.meditacna.apirest.address;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class Address {
    private String street;
    private Integer number;
    private String complemet;
    private String reference;
    private String department;
    private String province;
    private String distric;

    public Address(DataAddress dataAddress) {
        this.street = dataAddress.street();
        this.number = dataAddress.number();
        this.complemet = dataAddress.complemet();
        this.reference = dataAddress.reference();
        this.department = dataAddress.department();
        this.province = dataAddress.province();
        this.distric = dataAddress.district();
    }
}
