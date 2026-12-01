package java_moderno.data_hora;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Data {
    public static void main(String[] args) {

        // ==============================
        // FORMATADORES
        // ==============================
        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        // ==============================
        // CRIAR DATAS ATUAIS
        // ==============================
        LocalDate d01 = LocalDate.now();          // Data de hoje
        LocalDateTime d02 = LocalDateTime.now();  // Data e hora local
        Instant d03 = Instant.now();              // Momento em UTC (mostra 3 horas a mais e o Z no final)

        // ==============================
        // CRIAR DATAS A PARTIR DE TEXTO
        // ==============================
        LocalDate d04 = LocalDate.parse("2026-12-01");
        LocalDateTime d05 = LocalDateTime.parse("2026-12-01T01:30:26");
        Instant d06 = Instant.parse("2026-12-01T01:30:26Z");
        Instant d07 = Instant.parse("2026-12-01T01:30:26-03:00");

        LocalDate d08 = LocalDate.parse("01/12/2026", fmt1);
        LocalDateTime d09 = LocalDateTime.parse("01/12/2026 01:30", fmt2);

        // ==============================
        // CRIAR DATAS COM VALORES FIXOS
        // ==============================
        LocalDate d10 = LocalDate.of(2026, 12, 1);
        LocalDateTime d11 = LocalDateTime.of(2026, 12, 1, 1, 30);

        // ==============================
        // IMPRIMIR DATAS CRIADAS
        // ==============================
        System.out.println("d01 = " + d01);
        System.out.println("d02 = " + d02);
        System.out.println("d03 = " + d03);
        System.out.println("d04 = " + d04);
        System.out.println("d05 = " + d05);
        System.out.println("d06 = " + d06);
        System.out.println("d07 = " + d07);
        System.out.println("d08 = " + d08);
        System.out.println("d09 = " + d09);
        System.out.println("d10 = " + d10);
        System.out.println("d11 = " + d11);

        System.out.println();

        // ==============================
        // FORMATAÇÃO (DATA -> TEXTO)
        // ==============================
        System.out.println("Formatação: ");

        DateTimeFormatter fmt3 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter fmt4 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        DateTimeFormatter fmt5 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").withZone(ZoneId.systemDefault());
        DateTimeFormatter fmt6 = DateTimeFormatter.ISO_DATE_TIME;
        DateTimeFormatter fmt7 = DateTimeFormatter.ISO_INSTANT;

        System.out.println("d04 = " + d04.format(fmt3));
        System.out.println("d04 = " + fmt1.format(d04));
        System.out.println();
        System.out.println("d05 = " + d05.format(fmt3));
        System.out.println("d05 = " + d05.format(fmt4));
        System.out.println("d05 = " + d05.format(fmt6));

        System.out.println("d06 = " + fmt5.format(d06));
        System.out.println("d06 = " + fmt7.format(d06));

        System.out.println();

        // ==============================
        // CONVERTER UTC PARA FUSO LOCAL
        // ==============================
        // ZoneId.of("Portugal") não é um fuso válido, por isso usei America/Sao_Paulo
        LocalDate r1 = LocalDate.ofInstant(d06, ZoneId.systemDefault());
        LocalDate r2 = LocalDate.ofInstant(d06, ZoneId.of("America/Sao_Paulo"));
        LocalDateTime r3 = LocalDateTime.ofInstant(d06, ZoneId.systemDefault());
        LocalDateTime r4 = LocalDateTime.ofInstant(d06, ZoneId.of("America/Sao_Paulo"));

        System.out.println("r1 = " + r1);
        System.out.println("r2 = " + r2);
        System.out.println("r3 = " + r3);
        System.out.println("r4 = " + r4);

        System.out.println();

        // ==============================
        // OBTER PARTES DA DATA E HORA
        // ==============================
        System.out.println("d04 dia = " + d04.getDayOfMonth());
        System.out.println("d04 mês = " + d04.getMonthValue());
        System.out.println("d04 ano = " + d04.getYear());

        System.out.println("d05 hora   = " + d05.getHour());
        System.out.println("d05 minuto = " + d05.getMinute());

        System.out.println();

        // ==============================
        // SOMAR E SUBTRAIR DIAS
        // ==============================
        LocalDate passado = d04.minusDays(7);
        LocalDate frente = d04.plusDays(7);

        System.out.println(passado);
        System.out.println(frente);

        LocalDateTime passadoTime = d05.minusDays(7);
        LocalDateTime frenteTime = d05.plusDays(7);

        System.out.println(passadoTime);
        System.out.println(frenteTime);

        Instant Time = d06.minus(7, ChronoUnit.DAYS);
        Instant Time2 = d06.plus(7, ChronoUnit.DAYS);

        System.out.println(Time);
        System.out.println(Time2);

        System.out.println();

        // ==============================
        // DIFERENÇA ENTRE DATAS (EM DIAS)
        // ==============================
        // LocalDate não tem horas, então usa atStartOfDay() para virar LocalDateTime
        Duration t1 = Duration.between(passado.atStartOfDay(), d04.atStartOfDay());
        Duration t2 = Duration.between(passadoTime, d05);
        Duration t3 = Duration.between(Time, d06);
        Duration t4 = Duration.between(d06, Time); // Inversa: resultado negativo

        System.out.println(t1.toDays());
        System.out.println(t2.toDays());
        System.out.println(t3.toDays());
        System.out.println(t4.toDays());
    }
}