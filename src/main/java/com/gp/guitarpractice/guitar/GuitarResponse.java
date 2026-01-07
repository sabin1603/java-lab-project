package com.gp.guitarpractice.guitar;

public class GuitarResponse {
    private Long id;
    private Long userId;
    private Long brandId;
    private String brandName;
    private String name;
    private String model;
    private String type;
    private String pickups;
    private String tuning;

    public GuitarResponse() {
    }

    public GuitarResponse(Long id, Long userId, Long brandId, String brandName, String name, String model, String type, String pickups, String tuning) {
        this.id = id;
        this.userId = userId;
        this.brandId = brandId;
        this.brandName = brandName;
        this.name = name;
        this.model = model;
        this.type = type;
        this.pickups = pickups;
        this.tuning = tuning;
    }

    public static GuitarResponseBuilder builder() {
        return new GuitarResponseBuilder();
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
        GuitarResponse that = (GuitarResponse) o;
        return java.util.Objects.equals(id, that.id) &&
               java.util.Objects.equals(userId, that.userId) &&
               java.util.Objects.equals(brandId, that.brandId) &&
               java.util.Objects.equals(brandName, that.brandName) &&
               java.util.Objects.equals(name, that.name) &&
               java.util.Objects.equals(model, that.model) &&
               java.util.Objects.equals(type, that.type) &&
               java.util.Objects.equals(pickups, that.pickups) &&
               java.util.Objects.equals(tuning, that.tuning);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, userId, brandId, brandName, name, model, type, pickups, tuning);
    }

    @Override
    public String toString() {
        return "GuitarResponse{" +
               "id=" + id +
               ", userId=" + userId +
               ", brandId=" + brandId +
               ", brandName='" + brandName + '\'' +
               ", name='" + name + '\'' +
               ", model='" + model + '\'' +
               ", type='" + type + '\'' +
               ", pickups='" + pickups + '\'' +
               ", tuning='" + tuning + '\'' +
               '}';
    }

    public static class GuitarResponseBuilder {
        private Long id;
        private Long userId;
        private Long brandId;
        private String brandName;
        private String name;
        private String model;
        private String type;
        private String pickups;
        private String tuning;

        GuitarResponseBuilder() {
        }

        public GuitarResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public GuitarResponseBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public GuitarResponseBuilder brandId(Long brandId) {
            this.brandId = brandId;
            return this;
        }

        public GuitarResponseBuilder brandName(String brandName) {
            this.brandName = brandName;
            return this;
        }

        public GuitarResponseBuilder name(String name) {
            this.name = name;
            return this;
        }

        public GuitarResponseBuilder model(String model) {
            this.model = model;
            return this;
        }

        public GuitarResponseBuilder type(String type) {
            this.type = type;
            return this;
        }

        public GuitarResponseBuilder pickups(String pickups) {
            this.pickups = pickups;
            return this;
        }

        public GuitarResponseBuilder tuning(String tuning) {
            this.tuning = tuning;
            return this;
        }

        public GuitarResponse build() {
            return new GuitarResponse(id, userId, brandId, brandName, name, model, type, pickups, tuning);
        }

        @Override
        public String toString() {
            return "GuitarResponse.GuitarResponseBuilder(id=" + this.id + ", userId=" + this.userId + ", brandId=" + this.brandId + ", brandName=" + this.brandName + ", name=" + this.name + ", model=" + this.model + ", type=" + this.type + ", pickups=" + this.pickups + ", tuning=" + this.tuning + ")";
        }
    }
}

