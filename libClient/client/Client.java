package libClient.client;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.net.Socket;

public class Client {
  private Socket socket;
  private Writer writer;
  private Reader reader;

  public void start(int port, String address) throws IOException{
    this.socket = new Socket(ip, port);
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

    this.writer.println(request + "bye");

    String response = "";
    String line = "";

    do{
      line = this.reader.readLine();
      if(line.contains("@@@"))
        break;
      response.concat(line).concat("\n");
    }while(true);

    System.out.println("[Client " + socket + "]");
    System.out.println(" [RX] " + response);

    return response;
  }
}