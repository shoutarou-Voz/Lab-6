package com.poly.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@NamedQueries({
    @NamedQuery(name = "Video.findByKeyword",
            query = "SELECT DISTINCT o.video FROM Favorite o WHERE o.video.title LIKE :keyword"),
    @NamedQuery(name = "Video.findByUser",
            query = "SELECT o.video FROM Favorite o WHERE o.user.id = :id"),
    @NamedQuery(name = "Video.findInRange",
            query = "SELECT DISTINCT o.video FROM Favorite o WHERE o.likeDate BETWEEN :min AND :max"),
    @NamedQuery(name = "Video.findInMonths",
            query = "SELECT DISTINCT o.video FROM Favorite o WHERE FUNCTION('MONTH', o.likeDate) IN (:months)")
})
@NamedNativeQueries({
    @NamedNativeQuery(name = "Video.random10",
            query = "SELECT TOP 10 * FROM Videos ORDER BY NEWID()",
            resultClass = Video.class)
})
@Entity
@Table(name = "Videos")
public class Video {
    @Id
    private String id;
    private String title;
    private String poster;
    private String description;
    private Integer views = 0;
    private Boolean active = true;

    // Không cascade REMOVE để tránh xóa video khi đã có favorite
    @OneToMany(mappedBy = "video", fetch = FetchType.LAZY)
    private List<Favorite> favorites;

    public Video() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getPoster() { return poster; }
    public void setPoster(String poster) { this.poster = poster; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getViews() { return views; }
    public void setViews(Integer views) { this.views = views; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    public List<Favorite> getFavorites() { return favorites; }
    public void setFavorites(List<Favorite> favorites) { this.favorites = favorites; }
}
