package org.Cuatrovientos.ed;

import java.util.Scanner;

public class MainDiagramaClases {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Blog blog = new Blog();
        Scanner scanner = new Scanner(System.in);
        int option;
        int idCounter = 1;

        do {
            System.out.println("===== BLOG APP =====");
            System.out.println("1. Crear Post");
            System.out.println("2. Ver Post por ID");
            System.out.println("3. Eliminar Post");
            System.out.println("4. Ver primeros 10 Posts");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            option = scanner.nextInt();
            scanner.nextLine(); 

            switch (option) {

                case 1:
                    System.out.print("Título: ");
                    String title = scanner.nextLine();

                    System.out.print("Contenido: ");
                    String content = scanner.nextLine();

                    Post newPost = new Post(idCounter++, title, content);
                    blog.addPost(newPost);
                    break;

                case 2:
                    System.out.print("Ingrese ID del post: ");
                    int idView = scanner.nextInt();
                    Post post = blog.buscarPost(idView);

                    if (post != null) {
                        post.mostrarPost();
                    } else {
                        System.out.println("❌ Post no encontrado.\n");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese ID del post a eliminar: ");
                    int idDelete = scanner.nextInt();
                    blog.eliminarPost(idDelete);
                    break;

                case 4:
                    blog.showFirst10Posts();
                    break;

                case 0:
                    System.out.println("Saliendo de la aplicación...");
                    break;

                default:
                    System.out.println("Opción inválida.\n");
            }

        } while (option != 0);
	}

}
