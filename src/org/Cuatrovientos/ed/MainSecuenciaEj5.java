package org.Cuatrovientos.ed;

public class MainSecuenciaEj5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Blog blog = new Blog();

        Post post = new Post(1,"Primer artículo", "Bienvenidos a mi blog");
        System.out.println("Creado post con ID: " + post.getId());

        blog.addPost(post);

        System.out.println("Post añadido. Total: " + blog.size());
    
	}

}
