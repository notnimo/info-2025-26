/*package libClient.client;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
  private Socket socket;
  private PrintWriter writer;
  private BufferedReader reader;

  public void start(int port, String address) throws IOException{
    this.socket = new Socket(address, port);
    this.writer = new PrintWriter(socket.getOutputStream(), true);
    this.reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
  }

  public void stop() throws IOException {
    this.socket.close();
    this.writer.close();
    this.reader.close();
  }

  public String transmitAndReceive(String request) throws IOException {
    System.out.println("[Client " + socket + "]");
    System.out.println(" [TX] " + request);

    this.writer.println(request);
    System.out.println(" [TX] request sent");

    String response = "";
    String line = "";

    do{
      line = this.reader.readLine();
      System.out.println(" [RX] line:" + line);
      if(line.contains("@@@"))
        break;
      response = response.concat(line).concat("\n");
    }while(true);

    System.out.println("[Client " + socket + "]");
    System.out.println(" [RX] " + response);

    return response;
  }
}*/
package libClient.client;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
  private Socket socket;
  private PrintWriter writer;
  private BufferedReader reader;

  public void start(int port, String address) throws IOException{
    this.socket = new Socket(address, port);
    this.writer = new PrintWriter(socket.getOutputStream(), true);
    this.reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
  }

  public void stop() throws IOException {
    this.socket.close();
    this.writer.close();
    this.reader.close();
  }

  public String transmitAndReceive(String request) throws IOException {
    System.out.println("[Client " + socket + "]");
    System.out.println(" [TX] " + request);

    this.writer.println(request);
    System.out.println(" [TX] request sent");

    StringBuilder response = new StringBuilder();
    String line;
    while ((line = this.reader.readLine()) != null) {
      System.out.println(" [RX] line:" + line);
      if (line.equals("@@@")) {
        break;
      }
      response.append(line).append("\n");
    }

    if (line == null) {
      throw new IOException("Server closed the connection before ending the response.");
    }

    System.out.println("[Client " + socket + "]");
    System.out.println(" [RX] " + response);

    return response.toString();
  }
}