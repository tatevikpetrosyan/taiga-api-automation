package io.taiga.api.models;

public class ProjectExtraInfo {

    public String name;
    public String slug;
    public Object logo_small_url;
    public int id;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public Object getLogo_small_url() {
        return logo_small_url;
    }

    public void setLogo_small_url(Object logo_small_url) {
        this.logo_small_url = logo_small_url;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
