package niccolomessina.w6d2.entities;
import lombok.Getter;
import lombok.Setter;

import java.util.Random;

@Getter
@Setter
public class BlogPost {
    private long id;
    private String categoria;
    private String titolo;
    private String cover;
    private String contenuto;
    private int tempoDiLettura;

    public BlogPost(String categoria, String titolo, String contenuto, int tempoDiLettura) {
        this.id = new Random().nextLong(1, 1_000_000);
        this.categoria = categoria;
        this.titolo = titolo;
        this.cover = "https://picsum.photos/200/300?random=" + this.id;
        this.contenuto = contenuto;
        this.tempoDiLettura = tempoDiLettura;
    }
}