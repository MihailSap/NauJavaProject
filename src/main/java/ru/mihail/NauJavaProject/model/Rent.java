package ru.mihail.NauJavaProject.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "rent")
public class Rent extends BasePersonBookEntity{

    @Column(name = "issued_at")
    private Date issuedAt;

    @Column(name = "return_date")
    private Date returnDate;

    @Column(name = "is_returned")
    private Boolean isReturned;

    public Date getIssuedAt() {
        return issuedAt;
    }

    public void setIssuedAt(Date issuedAt) {
        this.issuedAt = issuedAt;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public Boolean getReturned() {
        return isReturned;
    }

    public void setReturned(Boolean returned) {
        isReturned = returned;
    }
}
