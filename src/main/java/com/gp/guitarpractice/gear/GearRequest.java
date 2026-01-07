package com.gp.guitarpractice.gear;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class GearRequest {
    @NotNull(message = "User ID cannot be null")
    private Long userId;

    @NotNull(message = "Brand ID cannot be null")
    private Long brandId;

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @NotBlank(message = "Type cannot be blank")
    private String type;

    @NotBlank(message = "Model cannot be blank")
    private String model;

    public GearRequest() {
    }

    public GearRequest(Long userId, Long brandId, String name, String type, String model) {
        this.userId = userId;
        this.brandId = brandId;
        this.name = name;
        this.type = type;
        this.model = model;
    }

    public static GearRequestBuilder builder() {
        return new GearRequestBuilder();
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public static class GearRequestBuilder {
        private Long userId;
        private Long brandId;
        private String name;
        private String type;
        private String model;

        GearRequestBuilder() {
        }

        public GearRequestBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public GearRequestBuilder brandId(Long brandId) {
            this.brandId = brandId;
            return this;
        }

        public GearRequestBuilder name(String name) {
            this.name = name;
            return this;
        }

        public GearRequestBuilder type(String type) {
            this.type = type;
            return this;
        }

        public GearRequestBuilder model(String model) {
            this.model = model;
            return this;
        }

        public GearRequest build() {
            return new GearRequest(userId, brandId, name, type, model);
        }

        @Override
        public String toString() {
            return "GearRequest.GearRequestBuilder(userId=" + this.userId + ", brandId=" + this.brandId + ", name=" + this.name + ", type=" + this.type + ", model=" + this.model + ")";
        }
    }
}

