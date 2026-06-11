package com.poly.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedStoredProcedureQueries;
import jakarta.persistence.NamedStoredProcedureQuery;
import jakarta.persistence.StoredProcedureParameter;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@NamedStoredProcedureQueries({
    @NamedStoredProcedureQuery(
        name = "Report.favoriteByYear",
        procedureName = "spFavoriteByYear",
        parameters = {
            @StoredProcedureParameter(name = "year", type = Integer.class)
        },
        resultClasses = {Report.class}
    )
})
public class Report {
    @Id
    @Column(name = "groupName")
    private String groupName;

    private Long likes;

    @Temporal(TemporalType.DATE)
    private Date newest;

    @Temporal(TemporalType.DATE)
    private Date oldest;

    public Report() {}

    public Report(String groupName, Long likes, Date newest, Date oldest) {
        this.groupName = groupName;
        this.likes = likes;
        this.newest = newest;
        this.oldest = oldest;
    }

    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }

    public Long getLikes() { return likes; }
    public void setLikes(Long likes) { this.likes = likes; }

    public Date getNewest() { return newest; }
    public void setNewest(Date newest) { this.newest = newest; }

    public Date getOldest() { return oldest; }
    public void setOldest(Date oldest) { this.oldest = oldest; }
}
