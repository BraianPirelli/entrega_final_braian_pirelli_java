package com.libreria.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="libros")
public class Libro {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer serialNumber;
	
	private String name;
	private int pages;
	private String urlFrontCover;
	private int category;

	public Libro() {}
	
	public Libro(Integer serialNumber, String name, int pages, String urlFrontCover, int category) {
		super();
		this.serialNumber = serialNumber;
		this.name = name;
		this.pages = pages;
		this.urlFrontCover = urlFrontCover;
		this.category = category;
	}
	
	
	public Integer getSerialNumber() {
		return serialNumber;
	}
	public void setSerialNumber(Integer serialNumber) {
		this.serialNumber = serialNumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPages() {
		return pages;
	}
	public void setPages(int pages) {
		this.pages = pages;
	}
	public String getUrlFrontCover() {
		return urlFrontCover;
	}
	public void setUrlFrontCover(String urlFrontCover) {
		this.urlFrontCover = urlFrontCover;
	}
	public int getCategory() {
		return category;
	}
	public void setCategory(int category) {
		this.category = category;
	}
	
	@Override
	public String toString() {
		return "Libro [serialNumber=" + serialNumber + ", name=" + name + ", pages=" + pages + ", urlFrontCover="
				+ urlFrontCover + ", category=" + category + "]";
	}
}
