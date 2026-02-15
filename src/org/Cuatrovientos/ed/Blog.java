package org.Cuatrovientos.ed;
import java.util.ArrayList;
import java.util.List;

public class Blog {


    private List<Post> posts;

    public Blog() {
        posts = new ArrayList<>();
    }

    public void addPost(Post post) {
        posts.add(post);
        System.out.println("Post añadido correctamente.");
    }

    public Post buscarPost(int id) {
        for (Post post : posts) {
            if (post.getId() == id) {
                return post;
            }
        }
        return null;
    }

    public void eliminarPost(int id) {
        Post post = buscarPost(id);
        if (post != null) {
            posts.remove(post);
            System.out.println("Post eliminado correctamente.");
        } else {
            System.out.println("El post no existe.");
        }
    }

    public int size() {
        return posts.size();
    }
    public void showFirst10Posts() {
        System.out.println("\n--- PRIMEROS 10 POSTS ---");
        int limit = Math.min(10, posts.size());
        for (int i = 0; i < limit; i++) {
            System.out.println(posts.get(i));
        }
        System.out.println("--------------------------\n");
    }
}
