package org.Cuatrovientos.ed;

public class MainSecuenciaEj8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Blog blog = new Blog();

        
        for (int i = 1; i <= 12; i++) {
            blog.addPost(new Post(i,"Entrada " + i, "Texto de ejemplo " + i));
        }

        System.out.println("Mostrando hasta 10 posts:");
        for (int i = 0; i < 10 && i < blog.size(); i++) {
            Post p = blog.buscarPost(i);
            if (p != null) {
                System.out.println(p);  
            }
        }
	}

}
