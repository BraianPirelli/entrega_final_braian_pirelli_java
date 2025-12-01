package com.libreria.model;

public class Libro {
	private int serialNumber;
	private String name;
	private int pages;
	private String urlFrontCover;
	private Categoria category;
	
	public Libro(int serialNumber, String name, int pages, String urlFrontCover, Categoria category) {
		super();
		this.serialNumber = serialNumber;
		this.name = name;
		this.pages = pages;
		this.urlFrontCover = urlFrontCover;
		this.category = category;
	}
	
	public Libro() {
		super();
	}
	
	public int getSerialNumber() {
		return serialNumber;
	}
	public void setSerialNumber(int serialNumber) {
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
	public Categoria getCategory() {
		return category;
	}
	public void setCategory(Categoria category) {
		this.category = category;
	}
	
	@Override
	public String toString() {
		return "Libro [serialNumber=" + serialNumber + ", name=" + name + ", pages=" + pages + ", urlFrontCover="
				+ urlFrontCover + ", category=" + category + "]";
	}
}
