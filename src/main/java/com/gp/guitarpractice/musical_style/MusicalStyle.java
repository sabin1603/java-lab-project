package com.gp.guitarpractice.musical_style;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "musical_styles")
public class MusicalStyle {
    @SequenceGenerator(
            name = "musical_style_sequence",
            sequenceName = "musical_style_sequence",
            allocationSize = 1
    )
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "musical_style_sequence"
    )
    private Long id;

    @NotBlank(message = "Style name cannot be blank")
    @Column(nullable = false, unique = true)
    private String styleName;

    @Column(length = 2000)
    private String description;

    public MusicalStyle() {
    }

    public MusicalStyle(Long id, String styleName, String description) {
        this.id = id;
        this.styleName = styleName;
        this.description = description;
    }

    public static MusicalStyleBuilder builder() {
        return new MusicalStyleBuilder();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStyleName() {
        return styleName;
    }

    public void setStyleName(String styleName) {
        this.styleName = styleName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public static class MusicalStyleBuilder {
        private Long id;
        private String styleName;
        private String description;

        MusicalStyleBuilder() {
        }

        public MusicalStyleBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public MusicalStyleBuilder styleName(String styleName) {
            this.styleName = styleName;
            return this;
        }

        public MusicalStyleBuilder description(String description) {
            this.description = description;
            return this;
        }

        public MusicalStyle build() {
            return new MusicalStyle(id, styleName, description);
        }

        @Override
        public String toString() {
            return "MusicalStyle.MusicalStyleBuilder(id=" + this.id + ", styleName=" + this.styleName + ", description=" + this.description + ")";
        }
    }
}
