package com.polymershop.pages;

public enum Category {
	
	MENS_OUTERWEAR("mens outerwear"),       //mens_outerwear
	LADIES_OUTERWEAR("ladies outerwear"),   //ladies_outerwear
	MENS_TSHIRTS("men's tshirts"),			//mens_tshirts
	LADIES_TSHIRTS("ladies tshirts");		//ladies_tshirts
	
	private final String categoryName;

	Category(String categoryName) {
		this.categoryName= categoryName.toLowerCase().replace(" ","_");
		
	}
	
	public String getCategoryName() {
		return categoryName;
	}
	
}
