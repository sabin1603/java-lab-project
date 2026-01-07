package com.gp.guitarpractice.gear;

public class GearResponse {
    private Long id;
    private Long userId;
    private Long brandId;
    private String brandName;
    private String name;
    private String type;
    private String model;

    public GearResponse() {
    }

    public GearResponse(Long id, Long userId, Long brandId, String brandName, String name, String type, String model) {
        this.id = id;
        this.userId = userId;
        this.brandId = brandId;
        this.brandName = brandName;
        this.name = name;
        this.type = type;
        this.model = model;
    }

    public static GearResponseBuilder builder() {
        return new GearResponseBuilder();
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

    public Long getBrandId() {
        return brandId;
    }

    public void setBrandId(Long brandId) {
        this.brandId = brandId;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GearResponse that = (GearResponse) o;
        return java.util.Objects.equals(id, that.id) &&
               java.util.Objects.equals(userId, that.userId) &&
               java.util.Objects.equals(brandId, that.brandId) &&
               java.util.Objects.equals(brandName, that.brandName) &&
               java.util.Objects.equals(name, that.name) &&
               java.util.Objects.equals(type, that.type) &&
               java.util.Objects.equals(model, that.model);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, userId, brandId, brandName, name, type, model);
    }

    @Override
    public String toString() {
        return "GearResponse{" +
               "id=" + id +
               ", userId=" + userId +
               ", brandId=" + brandId +
               ", brandName='" + brandName + '\'' +
               ", name='" + name + '\'' +
               ", type='" + type + '\'' +
               ", model='" + model + '\'' +
               '}';
    }

    public static class GearResponseBuilder {
        private Long id;
        private Long userId;
        private Long brandId;
        private String brandName;
        private String name;
        private String type;
        private String model;

        GearResponseBuilder() {
        }

        public GearResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public GearResponseBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public GearResponseBuilder brandId(Long brandId) {
            this.brandId = brandId;
            return this;
        }

        public GearResponseBuilder brandName(String brandName) {
            this.brandName = brandName;
            return this;
        }

        public GearResponseBuilder name(String name) {
            this.name = name;
            return this;
        }

        public GearResponseBuilder type(String type) {
            this.type = type;
            return this;
        }

        public GearResponseBuilder model(String model) {
            this.model = model;
            return this;
        }

        public GearResponse build() {
            return new GearResponse(id, userId, brandId, brandName, name, type, model);
        }

        @Override
        public String toString() {
            return "GearResponse.GearResponseBuilder(id=" + this.id + ", userId=" + this.userId + ", brandId=" + this.brandId + ", brandName=" + this.brandName + ", name=" + this.name + ", type=" + this.type + ", model=" + this.model + ")";
        }
    }
}

