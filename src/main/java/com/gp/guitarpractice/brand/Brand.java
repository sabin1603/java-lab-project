package com.gp.guitarpractice.brand;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;

@Entity
@Table(name = "brands")
public class Brand {
    @SequenceGenerator(
            name = "brand_sequence",
            sequenceName = "brand_sequence",
            allocationSize = 1
    )
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "brand_sequence"
    )
    private Long id;

    @NotBlank(message = "Brand name cannot be blank")
    @Column(nullable = false, unique = true)
    private String name;

    @URL(message = "Website must be a valid URL")
    @Column(nullable = false, unique = true)
    private String website;

    @NotBlank(message = "Country cannot be blank")
    @Column(nullable = false)
    private String country;

    public Brand() {
    }

    public Brand(Long id, String name, String website, String country) {
        this.id = id;
        this.name = name;
        this.website = website;
        this.country = country;
    }

    public static BrandBuilder builder() {
        return new BrandBuilder();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }


    public static class BrandBuilder {
        private Long id;
        private String name;
        private String website;
        private String country;

        BrandBuilder() {
        }

        public BrandBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public BrandBuilder name(String name) {
            this.name = name;
            return this;
        }

        public BrandBuilder website(String website) {
            this.website = website;
            return this;
        }

        public BrandBuilder country(String country) {
            this.country = country;
            return this;
        }

        public Brand build() {
            return new Brand(id, name, website, country);
        }

        @Override
        public String toString() {
            return "Brand.BrandBuilder(id=" + this.id + ", name=" + this.name + ", website=" + this.website + ", country=" + this.country + ")";
        }
    }
}
