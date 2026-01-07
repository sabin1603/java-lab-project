package com.gp.guitarpractice.musical_style;

public class MusicalStyleResponse {
    private Long id;
    private String styleName;
    private String description;

    public MusicalStyleResponse() {
    }

    public MusicalStyleResponse(Long id, String styleName, String description) {
        this.id = id;
        this.styleName = styleName;
        this.description = description;
    }

    public static MusicalStyleResponseBuilder builder() {
        return new MusicalStyleResponseBuilder();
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MusicalStyleResponse that = (MusicalStyleResponse) o;
        return java.util.Objects.equals(id, that.id) &&
               java.util.Objects.equals(styleName, that.styleName) &&
               java.util.Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, styleName, description);
    }

    @Override
    public String toString() {
        return "MusicalStyleResponse{" +
               "id=" + id +
               ", styleName='" + styleName + '\'' +
               ", description='" + description + '\'' +
               '}';
    }

    public static class MusicalStyleResponseBuilder {
        private Long id;
        private String styleName;
        private String description;

        MusicalStyleResponseBuilder() {
        }

        public MusicalStyleResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public MusicalStyleResponseBuilder styleName(String styleName) {
            this.styleName = styleName;
            return this;
        }

        public MusicalStyleResponseBuilder description(String description) {
            this.description = description;
            return this;
        }

        public MusicalStyleResponse build() {
            return new MusicalStyleResponse(id, styleName, description);
        }

        @Override
        public String toString() {
            return "MusicalStyleResponse.MusicalStyleResponseBuilder(id=" + this.id + ", styleName=" + this.styleName + ", description=" + this.description + ")";
        }
    }
}

