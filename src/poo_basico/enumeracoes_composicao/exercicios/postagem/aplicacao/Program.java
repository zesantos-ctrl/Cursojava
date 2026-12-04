package poo_basico.enumeracoes_composicao.exercicios.postagem.aplicacao;

import poo_basico.enumeracoes_composicao.exercicios.postagem.entidades.Comment;
import poo_basico.enumeracoes_composicao.exercicios.postagem.entidades.Post;
import java.text.ParseException;

import java.text.SimpleDateFormat;

public class Program {
    public static void main(String[] args) throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        Comment c1 = new Comment("Have a nice trip!");
        Comment c2 = new Comment("Wow that's awesome!");

        Post p1 = new Post("I'm going to visit this wonderful contry!",
                12,
                sdf.parse("02/12/2026 13:05:44"),
                "Traveling to New Zealand");
        p1.addComment(c1);
        p1.addComment(c2);

        Comment c3 = new Comment("Good night!");
        Comment c4 = new Comment("May the Force be with you!");

        Post p2 = new Post("Good night guys",
                5,
                sdf.parse("01/12/2026 14:30:01"),
                "See you tomorrow");
        p2.addComment(c3);
        p2.addComment(c4);

        System.out.println(p1);
        System.out.println(p2);

    }
}
