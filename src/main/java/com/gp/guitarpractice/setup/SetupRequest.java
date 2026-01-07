package com.gp.guitarpractice.setup;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class SetupRequest {
    @NotNull(message = "User ID cannot be null")
    private Long userId;

    @NotBlank(message = "Setup name cannot be blank")
    private String name;

    private String description;

    private Boolean isFavourite = false;

    private List<SetupGearItem> gearItems;
    private List<Long> styleIds;

    public SetupRequest() {
    }

    public SetupRequest(Long userId, String name, String description, Boolean isFavourite, List<SetupGearItem> gearItems, List<Long> styleIds) {
        this.userId = userId;
        this.name = name;
        this.description = description;
        this.isFavourite = isFavourite;
        this.gearItems = gearItems;
        this.styleIds = styleIds;
    }

    public static SetupRequestBuilder builder() {
        return new SetupRequestBuilder();
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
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

    public Boolean getIsFavourite() {
        return isFavourite;
    }

    public void setIsFavourite(Boolean isFavourite) {
        this.isFavourite = isFavourite;
    }

    public List<SetupGearItem> getGearItems() {
        return gearItems;
    }

    public void setGearItems(List<SetupGearItem> gearItems) {
        this.gearItems = gearItems;
    }

    public List<Long> getStyleIds() {
        return styleIds;
    }

    public void setStyleIds(List<Long> styleIds) {
        this.styleIds = styleIds;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SetupRequest that = (SetupRequest) o;
        return java.util.Objects.equals(userId, that.userId) &&
               java.util.Objects.equals(name, that.name) &&
               java.util.Objects.equals(description, that.description) &&
               java.util.Objects.equals(isFavourite, that.isFavourite) &&
               java.util.Objects.equals(gearItems, that.gearItems) &&
               java.util.Objects.equals(styleIds, that.styleIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(userId, name, description, isFavourite, gearItems, styleIds);
    }

    @Override
    public String toString() {
        return "SetupRequest{" +
               "userId=" + userId +
               ", name='" + name + '\'' +
               ", description='" + description + '\'' +
               ", isFavourite=" + isFavourite +
               ", gearItems=" + gearItems +
               ", styleIds=" + styleIds +
               '}';
    }

    public static class SetupRequestBuilder {
        private Long userId;
        private String name;
        private String description;
        private Boolean isFavourite = false;
        private List<SetupGearItem> gearItems;
        private List<Long> styleIds;

        SetupRequestBuilder() {
        }

        public SetupRequestBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public SetupRequestBuilder name(String name) {
            this.name = name;
            return this;
        }

        public SetupRequestBuilder description(String description) {
            this.description = description;
            return this;
        }

        public SetupRequestBuilder isFavourite(Boolean isFavourite) {
            this.isFavourite = isFavourite;
            return this;
        }

        public SetupRequestBuilder gearItems(List<SetupGearItem> gearItems) {
            this.gearItems = gearItems;
            return this;
        }

        public SetupRequestBuilder styleIds(List<Long> styleIds) {
            this.styleIds = styleIds;
            return this;
        }

        public SetupRequest build() {
            return new SetupRequest(userId, name, description, isFavourite, gearItems, styleIds);
        }

        @Override
        public String toString() {
            return "SetupRequest.SetupRequestBuilder(userId=" + this.userId + ", name=" + this.name + ", description=" + this.description + ", isFavourite=" + this.isFavourite + ", gearItems=" + this.gearItems + ", styleIds=" + this.styleIds + ")";
        }
    }

    public static class SetupGearItem {
        @NotNull(message = "Gear ID cannot be null")
        private Long gearId;
        private Integer positionOrder;
        private String settingsNotes;

        public SetupGearItem() {
        }

        public SetupGearItem(Long gearId, Integer positionOrder, String settingsNotes) {
            this.gearId = gearId;
            this.positionOrder = positionOrder;
            this.settingsNotes = settingsNotes;
        }

        public static SetupGearItemBuilder builder() {
            return new SetupGearItemBuilder();
        }

        public Long getGearId() {
            return gearId;
        }

        public void setGearId(Long gearId) {
            this.gearId = gearId;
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

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            SetupGearItem that = (SetupGearItem) o;
            return java.util.Objects.equals(gearId, that.gearId) &&
                   java.util.Objects.equals(positionOrder, that.positionOrder) &&
                   java.util.Objects.equals(settingsNotes, that.settingsNotes);
        }

        @Override
        public int hashCode() {
            return java.util.Objects.hash(gearId, positionOrder, settingsNotes);
        }

        @Override
        public String toString() {
            return "SetupGearItem{" +
                   "gearId=" + gearId +
                   ", positionOrder=" + positionOrder +
                   ", settingsNotes='" + settingsNotes + '\'' +
                   '}';
        }

        public static class SetupGearItemBuilder {
            private Long gearId;
            private Integer positionOrder;
            private String settingsNotes;

            SetupGearItemBuilder() {
            }

            public SetupGearItemBuilder gearId(Long gearId) {
                this.gearId = gearId;
                return this;
            }

            public SetupGearItemBuilder positionOrder(Integer positionOrder) {
                this.positionOrder = positionOrder;
                return this;
            }

            public SetupGearItemBuilder settingsNotes(String settingsNotes) {
                this.settingsNotes = settingsNotes;
                return this;
            }

            public SetupGearItem build() {
                return new SetupGearItem(gearId, positionOrder, settingsNotes);
            }

            @Override
            public String toString() {
                return "SetupGearItem.SetupGearItemBuilder(gearId=" + this.gearId + ", positionOrder=" + this.positionOrder + ", settingsNotes=" + this.settingsNotes + ")";
            }
        }
    }
}
