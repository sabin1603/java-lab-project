package com.gp.guitarpractice.brand;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public class BrandRequest {
    @NotBlank(message = "Brand name cannot be blank")
    private String name;

    @URL(message = "Website must be a valid URL")
    private String website;

    @NotBlank(message = "Country cannot be blank")
    private String country;

    public BrandRequest() {
    }

    public BrandRequest(String name, String website, String country) {
        this.name = name;
        this.website = website;
        this.country = country;
    }

    public static BrandRequestBuilder builder() {
        return new BrandRequestBuilder();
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

    public static class BrandRequestBuilder {
        private String name;
        private String website;
        private String country;

        BrandRequestBuilder() {
        }

        public BrandRequestBuilder name(String name) {
            this.name = name;
            return this;
        }

        public BrandRequestBuilder website(String website) {
            this.website = website;
            return this;
        }

        public BrandRequestBuilder country(String country) {
            this.country = country;
            return this;
        }

        public BrandRequest build() {
            return new BrandRequest(name, website, country);
        }

        @Override
        public String toString() {
            return "BrandRequest.BrandRequestBuilder(name=" + this.name + ", website=" + this.website + ", country=" + this.country + ")";
        }
    }
}

