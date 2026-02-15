package org.Cuatrovientos.ed;

public class Post {

    private int id;
    private String title;
    private String content;

    public Post(int id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }

    public int getId() {
        return id;
    }

    public void mostrarPost() {
        System.out.println("ID: " + id);
        System.out.println("Título: " + title);
        System.out.println("Contenido: " + content);
        System.out.println("---------------------------");
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Título: " + title;
    }
    
}
