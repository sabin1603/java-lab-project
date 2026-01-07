package com.gp.guitarpractice.brand;

public class BrandResponse {
    private Long id;
    private String name;
    private String website;
    private String country;

    public BrandResponse() {
    }

    public BrandResponse(Long id, String name, String website, String country) {
        this.id = id;
        this.name = name;
        this.website = website;
        this.country = country;
    }

    public static BrandResponseBuilder builder() {
        return new BrandResponseBuilder();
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

    public static class BrandResponseBuilder {
        private Long id;
        private String name;
        private String website;
        private String country;

        BrandResponseBuilder() {
        }

        public BrandResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public BrandResponseBuilder name(String name) {
            this.name = name;
            return this;
        }

        public BrandResponseBuilder website(String website) {
            this.website = website;
            return this;
        }

        public BrandResponseBuilder country(String country) {
            this.country = country;
            return this;
        }

        public BrandResponse build() {
            return new BrandResponse(id, name, website, country);
        }

        @Override
        public String toString() {
            return "BrandResponse.BrandResponseBuilder(id=" + this.id + ", name=" + this.name + ", website=" + this.website + ", country=" + this.country + ")";
        }
    }
}

