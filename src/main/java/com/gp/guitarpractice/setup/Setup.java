package com.gp.guitarpractice.setup;

import com.gp.guitarpractice.user.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "setups")
public class Setup {
    @SequenceGenerator(
            name = "setup_sequence",
            sequenceName = "setup_sequence",
            allocationSize = 1
    )
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "setup_sequence"
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @NotBlank(message = "Setup name cannot be blank")
    @Column(nullable = false)
    private String name;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(nullable = false)
    private Boolean isFavourite = false;

    public Setup() {
    }

    public Setup(Long id, User user, String name, String description, LocalDateTime createdAt, Boolean isFavourite) {
        this.id = id;
        this.user = user;
        this.name = name;
        this.description = description;
        this.createdAt = createdAt;
        this.isFavourite = isFavourite;
    }

    public static SetupBuilder builder() {
        return new SetupBuilder();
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Boolean getIsFavourite() {
        return isFavourite;
    }

    public void setIsFavourite(Boolean isFavourite) {
        this.isFavourite = isFavourite;
    }

    public static class SetupBuilder {
        private Long id;
        private User user;
        private String name;
        private String description;
        private LocalDateTime createdAt = LocalDateTime.now();
        private Boolean isFavourite = false;

        SetupBuilder() {
        }

        public SetupBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public SetupBuilder user(User user) {
            this.user = user;
            return this;
        }

        public SetupBuilder name(String name) {
            this.name = name;
            return this;
        }

        public SetupBuilder description(String description) {
            this.description = description;
            return this;
        }

        public SetupBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public SetupBuilder isFavourite(Boolean isFavourite) {
            this.isFavourite = isFavourite;
            return this;
        }

        public Setup build() {
            return new Setup(id, user, name, description, createdAt, isFavourite);
        }

        @Override
        public String toString() {
            return "Setup.SetupBuilder(id=" + this.id + ", user=" + this.user + ", name=" + this.name + ", description=" + this.description + ", createdAt=" + this.createdAt + ", isFavourite=" + this.isFavourite + ")";
        }
    }
}
