package org.dawidz;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class SmtpClient {

    public static void main(String[] args) throws IOException {
        String server = "localhost";
        int port = 1025;
        String sender = "sender@test.pl";
        String receiver = "receiver@test.pl";
        String subject = "testowy mail2";
        String body = "tresc maila";

        try(Socket socket = new Socket(server, port);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(),StandardCharsets.UTF_8))){

            read(in);
            send(out, "HELO localhost");
            read(in);

            send(out, "MAIL FROM:<"+ sender +">");
            read(in);

            send(out, "RCPT TO:<"+ receiver +">");

            //blok wiadomosci
            send(out, "DATA");
            send(out, subject);
            send(out, "From: " + sender);
            send(out, "To: " + receiver);
            send(out, "");
            send(out, body);
            send(out, ".");
            read(in);

            send(out, "QUIT");
            read(in);
        }
    }

    private static void send(BufferedWriter out, String msg)throws IOException{
        out.write(msg + "\r\n");
        out.flush();
        System.out.println("Sent: " + msg);
    }

    private static void read(BufferedReader in) throws IOException {
        String line = in.readLine();
        System.out.println("Received: " + line);
    }
}
