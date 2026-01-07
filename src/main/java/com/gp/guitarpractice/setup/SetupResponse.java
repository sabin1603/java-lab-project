package com.gp.guitarpractice.setup;

import java.time.LocalDateTime;
import java.util.List;

public class SetupResponse {
    private Long id;
    private Long userId;
    private String name;
    private String description;
    private LocalDateTime createdAt;
    private Boolean isFavourite;
    private List<SetupGearItemResponse> gearItems;
    private List<StyleResponse> styles;

    public SetupResponse() {
    }

    public SetupResponse(Long id, Long userId, String name, String description, LocalDateTime createdAt, Boolean isFavourite, List<SetupGearItemResponse> gearItems, List<StyleResponse> styles) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.description = description;
        this.createdAt = createdAt;
        this.isFavourite = isFavourite;
        this.gearItems = gearItems;
        this.styles = styles;
    }

    public static SetupResponseBuilder builder() {
        return new SetupResponseBuilder();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public List<SetupGearItemResponse> getGearItems() {
        return gearItems;
    }

    public void setGearItems(List<SetupGearItemResponse> gearItems) {
        this.gearItems = gearItems;
    }

    public List<StyleResponse> getStyles() {
        return styles;
    }

    public void setStyles(List<StyleResponse> styles) {
        this.styles = styles;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SetupResponse that = (SetupResponse) o;
        return java.util.Objects.equals(id, that.id) &&
               java.util.Objects.equals(userId, that.userId) &&
               java.util.Objects.equals(name, that.name) &&
               java.util.Objects.equals(description, that.description) &&
               java.util.Objects.equals(createdAt, that.createdAt) &&
               java.util.Objects.equals(isFavourite, that.isFavourite) &&
               java.util.Objects.equals(gearItems, that.gearItems) &&
               java.util.Objects.equals(styles, that.styles);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, userId, name, description, createdAt, isFavourite, gearItems, styles);
    }

    @Override
    public String toString() {
        return "SetupResponse{" +
               "id=" + id +
               ", userId=" + userId +
               ", name='" + name + '\'' +
               ", description='" + description + '\'' +
               ", createdAt=" + createdAt +
               ", isFavourite=" + isFavourite +
               ", gearItems=" + gearItems +
               ", styles=" + styles +
               '}';
    }

    public static class SetupResponseBuilder {
        private Long id;
        private Long userId;
        private String name;
        private String description;
        private LocalDateTime createdAt;
        private Boolean isFavourite;
        private List<SetupGearItemResponse> gearItems;
        private List<StyleResponse> styles;

        SetupResponseBuilder() {
        }

        public SetupResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public SetupResponseBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public SetupResponseBuilder name(String name) {
            this.name = name;
            return this;
        }

        public SetupResponseBuilder description(String description) {
            this.description = description;
            return this;
        }

        public SetupResponseBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public SetupResponseBuilder isFavourite(Boolean isFavourite) {
            this.isFavourite = isFavourite;
            return this;
        }

        public SetupResponseBuilder gearItems(List<SetupGearItemResponse> gearItems) {
            this.gearItems = gearItems;
            return this;
        }

        public SetupResponseBuilder styles(List<StyleResponse> styles) {
            this.styles = styles;
            return this;
        }

        public SetupResponse build() {
            return new SetupResponse(id, userId, name, description, createdAt, isFavourite, gearItems, styles);
        }

        @Override
        public String toString() {
            return "SetupResponse.SetupResponseBuilder(id=" + this.id + ", userId=" + this.userId + ", name=" + this.name + ", description=" + this.description + ", createdAt=" + this.createdAt + ", isFavourite=" + this.isFavourite + ", gearItems=" + this.gearItems + ", styles=" + this.styles + ")";
        }
    }

    public static class SetupGearItemResponse {
        private Long id;
        private Long gearId;
        private String gearName;
        private String gearType;
        private String gearModel;
        private Integer positionOrder;
        private String settingsNotes;

        public SetupGearItemResponse() {
        }

        public SetupGearItemResponse(Long id, Long gearId, String gearName, String gearType, String gearModel, Integer positionOrder, String settingsNotes) {
            this.id = id;
            this.gearId = gearId;
            this.gearName = gearName;
            this.gearType = gearType;
            this.gearModel = gearModel;
            this.positionOrder = positionOrder;
            this.settingsNotes = settingsNotes;
        }

        public static SetupGearItemResponseBuilder builder() {
            return new SetupGearItemResponseBuilder();
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Long getGearId() {
            return gearId;
        }

        public void setGearId(Long gearId) {
            this.gearId = gearId;
        }

        public String getGearName() {
            return gearName;
        }

        public void setGearName(String gearName) {
            this.gearName = gearName;
        }

        public String getGearType() {
            return gearType;
        }

        public void setGearType(String gearType) {
            this.gearType = gearType;
        }

        public String getGearModel() {
            return gearModel;
        }

        public void setGearModel(String gearModel) {
            this.gearModel = gearModel;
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
            SetupGearItemResponse that = (SetupGearItemResponse) o;
            return java.util.Objects.equals(id, that.id) &&
                   java.util.Objects.equals(gearId, that.gearId) &&
                   java.util.Objects.equals(gearName, that.gearName) &&
                   java.util.Objects.equals(gearType, that.gearType) &&
                   java.util.Objects.equals(gearModel, that.gearModel) &&
                   java.util.Objects.equals(positionOrder, that.positionOrder) &&
                   java.util.Objects.equals(settingsNotes, that.settingsNotes);
        }

        @Override
        public int hashCode() {
            return java.util.Objects.hash(id, gearId, gearName, gearType, gearModel, positionOrder, settingsNotes);
        }

        @Override
        public String toString() {
            return "SetupGearItemResponse{" +
                   "id=" + id +
                   ", gearId=" + gearId +
                   ", gearName='" + gearName + '\'' +
                   ", gearType='" + gearType + '\'' +
                   ", gearModel='" + gearModel + '\'' +
                   ", positionOrder=" + positionOrder +
                   ", settingsNotes='" + settingsNotes + '\'' +
                   '}';
        }

        public static class SetupGearItemResponseBuilder {
            private Long id;
            private Long gearId;
            private String gearName;
            private String gearType;
            private String gearModel;
            private Integer positionOrder;
            private String settingsNotes;

            SetupGearItemResponseBuilder() {
            }

            public SetupGearItemResponseBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public SetupGearItemResponseBuilder gearId(Long gearId) {
                this.gearId = gearId;
                return this;
            }

            public SetupGearItemResponseBuilder gearName(String gearName) {
                this.gearName = gearName;
                return this;
            }

            public SetupGearItemResponseBuilder gearType(String gearType) {
                this.gearType = gearType;
                return this;
            }

            public SetupGearItemResponseBuilder gearModel(String gearModel) {
                this.gearModel = gearModel;
                return this;
            }

            public SetupGearItemResponseBuilder positionOrder(Integer positionOrder) {
                this.positionOrder = positionOrder;
                return this;
            }

            public SetupGearItemResponseBuilder settingsNotes(String settingsNotes) {
                this.settingsNotes = settingsNotes;
                return this;
            }

            public SetupGearItemResponse build() {
                return new SetupGearItemResponse(id, gearId, gearName, gearType, gearModel, positionOrder, settingsNotes);
            }

            @Override
            public String toString() {
                return "SetupGearItemResponse.SetupGearItemResponseBuilder(id=" + this.id + ", gearId=" + this.gearId + ", gearName=" + this.gearName + ", gearType=" + this.gearType + ", gearModel=" + this.gearModel + ", positionOrder=" + this.positionOrder + ", settingsNotes=" + this.settingsNotes + ")";
            }
        }
    }

    public static class StyleResponse {
        private Long id;
        private String styleName;

        public StyleResponse() {
        }

        public StyleResponse(Long id, String styleName) {
            this.id = id;
            this.styleName = styleName;
        }

        public static StyleResponseBuilder builder() {
            return new StyleResponseBuilder();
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

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            StyleResponse that = (StyleResponse) o;
            return java.util.Objects.equals(id, that.id) &&
                   java.util.Objects.equals(styleName, that.styleName);
        }

        @Override
        public int hashCode() {
            return java.util.Objects.hash(id, styleName);
        }

        @Override
        public String toString() {
            return "StyleResponse{" +
                   "id=" + id +
                   ", styleName='" + styleName + '\'' +
                   '}';
        }

        public static class StyleResponseBuilder {
            private Long id;
            private String styleName;

            StyleResponseBuilder() {
            }

            public StyleResponseBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public StyleResponseBuilder styleName(String styleName) {
                this.styleName = styleName;
                return this;
            }

            public StyleResponse build() {
                return new StyleResponse(id, styleName);
            }

            @Override
            public String toString() {
                return "StyleResponse.StyleResponseBuilder(id=" + this.id + ", styleName=" + this.styleName + ")";
            }
        }
    }
}
