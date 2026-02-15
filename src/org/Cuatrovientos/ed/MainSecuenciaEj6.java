package org.Cuatrovientos.ed;

public class MainSecuenciaEj6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Blog blog = new Blog();
        blog.addPost(new Post(1,"Nota 1", "Contenido A"));
        blog.addPost(new Post(2,"Nota 2", "Contenido B"));

        Post post = blog.buscarPost(1);  

        if (post != null) {
            System.out.println("Post encontrado - ID: " + post.getId());
            post.mostrarPost();
        } else {
            System.out.println("No existe post en esa posición");
        }
	}

}
