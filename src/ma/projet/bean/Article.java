package ma.projet.bean;

public class Article {
	private int id;
	private int code;
	private String designation;
	private Categorie catogorie;
	public static int count ;
	
	
	public Article() {
	}


	public Article(int code, String designation, Categorie catogorie) {
		this.id=++count;
		this.code = code;
		this.designation = designation;
		this.catogorie = catogorie;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public int getCode() {
		return code;
	}


	public void setCode(int code) {
		this.code = code;
	}


	public String getDesignation() {
		return designation;
	}


	public void setDesignation(String designation) {
		this.designation = designation;
	}


	public Categorie getCatogorie() {
		return catogorie;
	}


	public void setCatogorie(Categorie catogorie) {
		this.catogorie = catogorie;
	}


	@Override
	public String toString() {
		  return id + " " + code + " " + designation;
	}
	
	
	
	

}
