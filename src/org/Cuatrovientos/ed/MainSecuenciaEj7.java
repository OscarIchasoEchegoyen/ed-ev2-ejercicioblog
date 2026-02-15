package org.Cuatrovientos.ed;

public class MainSecuenciaEj7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Blog blog = new Blog();
        blog.addPost(new Post(1,"A", "..."));
        blog.addPost(new Post(2,"B", "..."));
        blog.addPost(new Post(3,"C", "..."));

        Post post = blog.buscarPost(1);

        if (post != null) {
            System.out.println("Eliminando post con ID: " + post.getId());
            blog.eliminarPost(1);
            System.out.println("Posts restantes: " + blog.size());
        }
	}

}
