package libServer.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import libServer.core.Library;

public class ClientHandler extends Thread {
  private final Socket socket;
  private final Library library;
  private final PrintWriter writer;
  private final BufferedReader reader;

  public ClientHandler(Socket socket, Library library) throws IOException {
    this.socket = socket;
    this.library = library;
    this.writer = new PrintWriter(socket.getOutputStream(), true);
    this.reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
  }

  private String handleRequest(String request){
    RequestID requestid = RequestID.values()[Integer.parseInt(request.substring(0, 1))];
    String requestData = request.substring(4, request.length());
    String response = "";

    switch (requestid) {
      case AUTHOR:
        response = library.getBooksByAuthor(requestData);
        System.out.println("[ClientHandler " + socket + "] + Looking for books written by " + requestData);
        break;
      case TITLE:
        response = library.getBooksByTitle(requestData);
        System.out.println("[ClientHandler " + socket + "] + Looking for books with title containing " + requestData);
        break;
      case PUBLISHER:
        response = library.getBooksByPublisher(requestData);
        System.out.println("[ClientHandler " + socket + "] + Looking for books published by " + requestData);
        break;
      case ISBN:
        response = library.getBooksByISBN(requestData);
        System.out.println("[ClientHandler " + socket + "] + Looking for books with ISBN code " + requestData);
        break;
      case YEAR:
        response = library.getBooksByYear(Integer.parseInt(requestData));
        System.out.println("[ClientHandler " + socket + "] + Looking for books published in year " + requestData);
        break;
      case BYE:
        response = "Goodbye!";
        System.out.println("[ClientHandler " + socket + "] + Client requested to close the connection.");
        break;
      default:
        response = "Invalid request ID.";
    }

    return response;
  }

  @Override
  public void run() {
    System.out.println("[ClientHandler " + socket + "]: socket started");
    try{
      String request;
      while ((request = reader.readLine()) != null) {
        System.out.println("[ClientHandler " + socket + "]: started loop");
        System.out.println("[ClientHandler " + socket + "]");
        System.out.println(" [RX] " + request);

        String response = handleRequest(request);
        System.out.println("[ClientHandler " + socket + "]");
        System.out.println(" [TX] " + response);

        writer.println(response);
        writer.println("@@@");

        if (request.startsWith(RequestID.BYE.ordinal() + " - ")) {
          System.out.println("[ClientHandler " + socket + "]");
          System.out.println(" Socket closing");
          break;
        }
      }

      reader.close();
      writer.close();
      socket.close();
    } catch (IOException e) {
      System.err.println("[ClientHandler " + socket + "]");
      System.err.println(" Error: " + e.getMessage());
    }
  }
}