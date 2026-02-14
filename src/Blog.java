import java.util.ArrayList;

public class Blog {

	private ArrayList<Post> posts = new ArrayList<Post>();
	
	public void addPost(Post post) {
		posts.add(post);
	}
	
	public Post getPost(int index) {
		return posts.get(index);
	}
	
	public void removePost(int index) {
		posts.remove(index);
	}
	
}
