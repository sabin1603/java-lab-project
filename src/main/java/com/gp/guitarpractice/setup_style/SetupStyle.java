package com.gp.guitarpractice.setup_style;

import com.gp.guitarpractice.musical_style.MusicalStyle;
import com.gp.guitarpractice.setup.Setup;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "setup_styles")
public class SetupStyle {

    @SequenceGenerator(
            name = "setup_style_sequence",
            sequenceName = "setup_style_sequence",
            allocationSize = 1
    )
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "setup_style_sequence"
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "setup_id", nullable = false)
    private Setup setup;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "style_id", nullable = false)
    private MusicalStyle musicalStyle;

    public SetupStyle() {
    }

    public SetupStyle(Long id, Setup setup, MusicalStyle musicalStyle) {
        this.id = id;
        this.setup = setup;
        this.musicalStyle = musicalStyle;
    }

    public static SetupStyleBuilder builder() {
        return new SetupStyleBuilder();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Setup getSetup() {
        return setup;
    }

    public void setSetup(Setup setup) {
        this.setup = setup;
    }

    public MusicalStyle getMusicalStyle() {
        return musicalStyle;
    }

    public void setMusicalStyle(MusicalStyle musicalStyle) {
        this.musicalStyle = musicalStyle;
    }

    public static class SetupStyleBuilder {
        private Long id;
        private Setup setup;
        private MusicalStyle musicalStyle;

        SetupStyleBuilder() {
        }

        public SetupStyleBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public SetupStyleBuilder setup(Setup setup) {
            this.setup = setup;
            return this;
        }

        public SetupStyleBuilder musicalStyle(MusicalStyle musicalStyle) {
            this.musicalStyle = musicalStyle;
            return this;
        }

        public SetupStyle build() {
            return new SetupStyle(id, setup, musicalStyle);
        }

        @Override
        public String toString() {
            return "SetupStyle.SetupStyleBuilder(id=" + this.id + ", setup=" + this.setup + ", musicalStyle=" + this.musicalStyle + ")";
        }
    }
}

