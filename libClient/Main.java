package libClient;

import libClient.client.Client;
import libClient.RequestID;

public class Main {
  public static void main(String[] args) {
    Client c = new Client();
    c.start(1234, "127.0.0.1");

    c.transmitAndReceive(RequestId.AUTHOR.ordinal() + " - Lewis Carroll");
    c.transmitAndReceive(RequestId.TITLE.ordinal() + " - on the road");

    c.transmitAndReceive(RequestId.BYE.ordinal() + " - bye bye");
    c.stop();
  }
}