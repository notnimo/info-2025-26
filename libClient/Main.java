package libClient;

import java.io.IOException;

import libClient.client.Client;
import libClient.client.RequestID;

public class Main {
  public static void main(String[] args) throws IOException{
    Client c = new Client();
    c.start(1234, "127.0.0.1");

    do{
      break;
    }while(true);

    c.transmitAndReceive(RequestID.AUTHOR.ordinal() + " - Lewis Carroll");
    c.transmitAndReceive(RequestID.TITLE.ordinal() + " - on the road");

    c.transmitAndReceive(RequestID.BYE.ordinal() + " - bye bye");
    c.stop();
  }
}