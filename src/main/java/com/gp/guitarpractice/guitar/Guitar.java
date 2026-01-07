package com.gp.guitarpractice.guitar;

import com.gp.guitarpractice.brand.Brand;
import com.gp.guitarpractice.user.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "guitars")
public class Guitar {

    @SequenceGenerator(
            name = "guitar_sequence",
            sequenceName = "guitar_sequence",
            allocationSize = 1
    )
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "guitar_sequence"
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id", nullable = false)
    private Brand brand;

    @Column
    private String name;

    @NotBlank(message = "Model cannot be blank")
    @Column(nullable = false)
    private String model;

    @NotBlank(message = "Type cannot be blank")
    @Column(nullable = false)
    private String type;

    @NotBlank(message = "Pickups cannot be blank")
    @Column(nullable = false)
    private String pickups;

    @NotBlank(message = "Tuning cannot be blank")
    @Column(nullable = false)
    private String tuning;

    public Guitar() {
    }

    public Guitar(Long id, User user, Brand brand, String name, String model, String type, String pickups, String tuning) {
        this.id = id;
        this.user = user;
        this.brand = brand;
        this.name = name;
        this.model = model;
        this.type = type;
        this.pickups = pickups;
        this.tuning = tuning;
    }

    public static GuitarBuilder builder() {
        return new GuitarBuilder();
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

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPickups() {
        return pickups;
    }

    public void setPickups(String pickups) {
        this.pickups = pickups;
    }

    public String getTuning() {
        return tuning;
    }

    public void setTuning(String tuning) {
        this.tuning = tuning;
    }

    public static class GuitarBuilder {
        private Long id;
        private User user;
        private Brand brand;
        private String name;
        private String model;
        private String type;
        private String pickups;
        private String tuning;

        GuitarBuilder() {
        }

        public GuitarBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public GuitarBuilder user(User user) {
            this.user = user;
            return this;
        }

        public GuitarBuilder brand(Brand brand) {
            this.brand = brand;
            return this;
        }

        public GuitarBuilder name(String name) {
            this.name = name;
            return this;
        }

        public GuitarBuilder model(String model) {
            this.model = model;
            return this;
        }

        public GuitarBuilder type(String type) {
            this.type = type;
            return this;
        }

        public GuitarBuilder pickups(String pickups) {
            this.pickups = pickups;
            return this;
        }

        public GuitarBuilder tuning(String tuning) {
            this.tuning = tuning;
            return this;
        }

        public Guitar build() {
            return new Guitar(id, user, brand, name, model, type, pickups, tuning);
        }

        @Override
        public String toString() {
            return "Guitar.GuitarBuilder(id=" + this.id + ", user=" + this.user + ", brand=" + this.brand + ", name=" + this.name + ", model=" + this.model + ", type=" + this.type + ", pickups=" + this.pickups + ", tuning=" + this.tuning + ")";
        }
    }
}
