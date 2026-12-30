package poo_avancado.generics_set_map.aplicacao;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Generics {
    public static void main(String[] args) {
        /*
        List<Object> mybjs = new ArrayList<Object>();
        List<Integer> myNumbers = new ArrayList<Integer>();

        // List<Integer> não é subtipo de List<Object> (generics são invariantes).
        mybjs = myNumbers;

        Object obj;
        Integer x = 10;
        obj = x;


        List<Integer> myInts = Arrays.asList(5, 2, 10);
        printList(myInts);

        List<String> myStrs = Arrays.asList("Maria", "Alex", "Joao");
        printList(myStrs);
        */
    }

    /*
    // ? aceita qualquer List<T>;
    // lê itens como Object, mas não permite adicionar valores (exceto null).
    public static void printList(List<?> list) {
        for (Object obj : list) {
            System.out.println(obj);
        }
          */
}
