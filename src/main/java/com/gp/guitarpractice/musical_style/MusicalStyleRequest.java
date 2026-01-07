package com.gp.guitarpractice.musical_style;

import jakarta.validation.constraints.NotBlank;

public class MusicalStyleRequest {
    @NotBlank(message = "Style name cannot be blank")
    private String styleName;

    private String description;

    public MusicalStyleRequest() {
    }

    public MusicalStyleRequest(String styleName, String description) {
        this.styleName = styleName;
        this.description = description;
    }

    public static MusicalStyleRequestBuilder builder() {
        return new MusicalStyleRequestBuilder();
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
        MusicalStyleRequest that = (MusicalStyleRequest) o;
        return java.util.Objects.equals(styleName, that.styleName) &&
               java.util.Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(styleName, description);
    }

    @Override
    public String toString() {
        return "MusicalStyleRequest{" +
               "styleName='" + styleName + '\'' +
               ", description='" + description + '\'' +
               '}';
    }

    public static class MusicalStyleRequestBuilder {
        private String styleName;
        private String description;

        MusicalStyleRequestBuilder() {
        }

        public MusicalStyleRequestBuilder styleName(String styleName) {
            this.styleName = styleName;
            return this;
        }

        public MusicalStyleRequestBuilder description(String description) {
            this.description = description;
            return this;
        }

        public MusicalStyleRequest build() {
            return new MusicalStyleRequest(styleName, description);
        }

        @Override
        public String toString() {
            return "MusicalStyleRequest.MusicalStyleRequestBuilder(styleName=" + this.styleName + ", description=" + this.description + ")";
        }
    }
}

