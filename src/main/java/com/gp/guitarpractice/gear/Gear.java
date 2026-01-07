package com.gp.guitarpractice.gear;

import com.gp.guitarpractice.brand.Brand;
import com.gp.guitarpractice.user.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "gear")
public class Gear {
    @SequenceGenerator(
            name = "gear_sequence",
            sequenceName = "gear_sequence",
            allocationSize = 1
    )
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "gear_sequence"
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id", nullable = false)
    private Brand brand;

    @NotBlank(message = "Name cannot be blank")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Type cannot be blank")
    @Column(nullable = false)
    private String type;

    @NotBlank(message = "Model cannot be blank")
    @Column(nullable = false, length = 1000)
    private String model;

    public Gear() {
    }

    public Gear(Long id, User user, Brand brand, String name, String type, String model) {
        this.id = id;
        this.user = user;
        this.brand = brand;
        this.name = name;
        this.type = type;
        this.model = model;
    }

    public static GearBuilder builder() {
        return new GearBuilder();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public static class GearBuilder {
        private Long id;
        private User user;
        private Brand brand;
        private String name;
        private String type;
        private String model;

        GearBuilder() {
        }

        public GearBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public GearBuilder user(User user) {
            this.user = user;
            return this;
        }

        public GearBuilder brand(Brand brand) {
            this.brand = brand;
            return this;
        }

        public GearBuilder name(String name) {
            this.name = name;
            return this;
        }

        public GearBuilder type(String type) {
            this.type = type;
            return this;
        }

        public GearBuilder model(String model) {
            this.model = model;
            return this;
        }

        public Gear build() {
            return new Gear(id, user, brand, name, type, model);
        }

        @Override
        public String toString() {
            return "Gear.GearBuilder(id=" + this.id + ", user=" + this.user + ", brand=" + this.brand + ", name=" + this.name + ", type=" + this.type + ", model=" + this.model + ")";
        }
    }
}
