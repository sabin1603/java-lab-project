package com.gp.guitarpractice.setup_gear;

import com.gp.guitarpractice.gear.Gear;
import com.gp.guitarpractice.setup.Setup;
import jakarta.persistence.*;

@Entity
@Table(name = "setup_gear")
public class SetupGear {
    @SequenceGenerator(
            name = "setup_gear_sequence",
            sequenceName = "setup_gear_sequence",
            allocationSize = 1
    )
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "setup_gear_sequence"
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "setup_id", nullable = false)
    private Setup setup;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gear_id", nullable = false)
    private Gear gear;

    @Column(name = "position_order")
    private Integer positionOrder;

    @Column(name = "settings_notes", length = 2000)
    private String settingsNotes;

    public SetupGear() {
    }

    public SetupGear(Long id, Setup setup, Gear gear, Integer positionOrder, String settingsNotes) {
        this.id = id;
        this.setup = setup;
        this.gear = gear;
        this.positionOrder = positionOrder;
        this.settingsNotes = settingsNotes;
    }

    public static SetupGearBuilder builder() {
        return new SetupGearBuilder();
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

    public Gear getGear() {
        return gear;
    }

    public void setGear(Gear gear) {
        this.gear = gear;
    }

    public Integer getPositionOrder() {
        return positionOrder;
    }

    public void setPositionOrder(Integer positionOrder) {
        this.positionOrder = positionOrder;
    }

    public String getSettingsNotes() {
        return settingsNotes;
    }

    public void setSettingsNotes(String settingsNotes) {
        this.settingsNotes = settingsNotes;
    }

    public static class SetupGearBuilder {
        private Long id;
        private Setup setup;
        private Gear gear;
        private Integer positionOrder;
        private String settingsNotes;

        SetupGearBuilder() {
        }

        public SetupGearBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public SetupGearBuilder setup(Setup setup) {
            this.setup = setup;
            return this;
        }

        public SetupGearBuilder gear(Gear gear) {
            this.gear = gear;
            return this;
        }

        public SetupGearBuilder positionOrder(Integer positionOrder) {
            this.positionOrder = positionOrder;
            return this;
        }

        public SetupGearBuilder settingsNotes(String settingsNotes) {
            this.settingsNotes = settingsNotes;
            return this;
        }

        public SetupGear build() {
            return new SetupGear(id, setup, gear, positionOrder, settingsNotes);
        }

        @Override
        public String toString() {
            return "SetupGear.SetupGearBuilder(id=" + this.id + ", setup=" + this.setup + ", gear=" + this.gear + ", positionOrder=" + this.positionOrder + ", settingsNotes=" + this.settingsNotes + ")";
        }
    }
}
