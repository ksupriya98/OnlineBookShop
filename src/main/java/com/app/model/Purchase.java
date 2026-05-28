package com.app.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "purchases")
public class Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "book_id")
    private int book_id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date purchase_date;
    
    public Purchase() {}

	public Purchase(int id, int book_id, Date purchase_date) {
		super();
		this.id = id;
		this.book_id = book_id;
		this.purchase_date = purchase_date;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getBook_id() {
		return book_id;
	}

	public void setBook_id(int book_id) {
		this.book_id = book_id;
	}

	public Date getPurchase_date() {
		return purchase_date;
	}

	public void setPurchase_date(Date purchase_date) {
		this.purchase_date = purchase_date;
	}

	@Override
	public String toString() {
		return "Purchase [id=" + id + ", book_id=" + book_id + ", purchase_date=" + purchase_date + "]";
	}

}