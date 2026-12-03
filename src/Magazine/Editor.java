package Magazine;

import java.util.ArrayList;

public class Editor {

    String name;
    final String dni;
    static double salary = 1500;
    ArrayList<News> noticesOfEditor = new ArrayList<News>();
    public Editor(String name, String dni) {

        this.name = name;
        this.dni = dni;


    }

    public void addNews(News news) {
        noticesOfEditor.add(news);

    }


    public News removeNews(String thetitle) {
        for (News news : noticesOfEditor) {
            if (news.title.equals(thetitle)){

                noticesOfEditor.remove(news);
                return news;
            }
        }
        System.out.println("Any news find with this title");
        return null;
    }

    public News findNews(String thetitle) {
        for (News news : noticesOfEditor) {
            if (news.title.equals(thetitle)){
                return news;
            }
        }
        System.out.println("Any news find with this title");
        return null;
    }


    public void seeAllNews() {
        if (noticesOfEditor.isEmpty()) {
            System.out.println("The list is empty");
        }
        else {
        for (News news : noticesOfEditor) {
            System.out.println(news.title);
        }
        }
    }


    }

