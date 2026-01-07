package com.gp.guitarpractice.guitar;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class GuitarRequest {
    @NotNull(message = "User ID cannot be null")
    private Long userId;

    @NotNull(message = "Brand ID cannot be null")
    private Long brandId;

    private String name;

    @NotBlank(message = "Model cannot be blank")
    private String model;

    @NotBlank(message = "Type cannot be blank")
    private String type;

    @NotBlank(message = "Pickups cannot be blank")
    private String pickups;

    @NotBlank(message = "Tuning cannot be blank")
    private String tuning;

    public GuitarRequest() {
    }

    public GuitarRequest(Long userId, Long brandId, String name, String model, String type, String pickups, String tuning) {
        this.userId = userId;
        this.brandId = brandId;
        this.name = name;
        this.model = model;
        this.type = type;
        this.pickups = pickups;
        this.tuning = tuning;
    }

    public static GuitarRequestBuilder builder() {
        return new GuitarRequestBuilder();
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getBrandId() {
        return brandId;
    }

    public void setBrandId(Long brandId) {
        this.brandId = brandId;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GuitarRequest that = (GuitarRequest) o;
        return java.util.Objects.equals(userId, that.userId) &&
               java.util.Objects.equals(brandId, that.brandId) &&
               java.util.Objects.equals(name, that.name) &&
               java.util.Objects.equals(model, that.model) &&
               java.util.Objects.equals(type, that.type) &&
               java.util.Objects.equals(pickups, that.pickups) &&
               java.util.Objects.equals(tuning, that.tuning);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(userId, brandId, name, model, type, pickups, tuning);
    }

    @Override
    public String toString() {
        return "GuitarRequest{" +
               "userId=" + userId +
               ", brandId=" + brandId +
               ", name='" + name + '\'' +
               ", model='" + model + '\'' +
               ", type='" + type + '\'' +
               ", pickups='" + pickups + '\'' +
               ", tuning='" + tuning + '\'' +
               '}';
    }

    public static class GuitarRequestBuilder {
        private Long userId;
        private Long brandId;
        private String name;
        private String model;
        private String type;
        private String pickups;
        private String tuning;

        GuitarRequestBuilder() {
        }

        public GuitarRequestBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public GuitarRequestBuilder brandId(Long brandId) {
            this.brandId = brandId;
            return this;
        }

        public GuitarRequestBuilder name(String name) {
            this.name = name;
            return this;
        }

        public GuitarRequestBuilder model(String model) {
            this.model = model;
            return this;
        }

        public GuitarRequestBuilder type(String type) {
            this.type = type;
            return this;
        }

        public GuitarRequestBuilder pickups(String pickups) {
            this.pickups = pickups;
            return this;
        }

        public GuitarRequestBuilder tuning(String tuning) {
            this.tuning = tuning;
            return this;
        }

        public GuitarRequest build() {
            return new GuitarRequest(userId, brandId, name, model, type, pickups, tuning);
        }

        @Override
        public String toString() {
            return "GuitarRequest.GuitarRequestBuilder(userId=" + this.userId + ", brandId=" + this.brandId + ", name=" + this.name + ", model=" + this.model + ", type=" + this.type + ", pickups=" + this.pickups + ", tuning=" + this.tuning + ")";
        }
    }
}
