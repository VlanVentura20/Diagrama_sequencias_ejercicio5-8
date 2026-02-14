
public class Post {

	private String title;
	private String content;
	
	public Post() {
		title = "Prueba";
		content = "Ejemplo";
	}
	
	public void showPost() {
		System.out.println(title + ": " + content);
	}
	
	public String toString() {
		return title + " " + content;
	}
	
}
