package libClient;

import java.io.IOException;

import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Attributes;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

import libClient.client.Client;
import libClient.client.RequestID;

public class SelectorMain {
  private static final RequestID[] OPTIONS = {
    RequestID.AUTHOR,
    RequestID.TITLE,
    RequestID.PUBLISHER,
    RequestID.ISBN,
    RequestID.YEAR,
    RequestID.BYE
  };

  public static void main(String[] args) throws IOException {
    Client client = new Client();
    client.start(1234, "127.0.0.1");

    try (Terminal terminal = TerminalBuilder.builder().system(true).build()) {
      LineReader lineReader = LineReaderBuilder.builder().terminal(terminal).build();

      while (true) {
        RequestID id = selectRequest(terminal);
        if (id == RequestID.BYE) {
          client.transmitAndReceive(id.ordinal() + " - bye");
          break;
        }

        String query = lineReader.readLine(id.name() + " query: ");
        client.transmitAndReceive(id.ordinal() + " - " + query);
      }
    } finally {
      client.stop();
    }
  }

  private static RequestID selectRequest(Terminal terminal) throws IOException {
    int selected = 0;
    Attributes originalAttributes = terminal.enterRawMode();

    try {
      while (true) {
        terminal.writer().print("\033[H\033[2J");
        terminal.writer().println("Select query (Up/Down arrows, Enter to choose):");
        for (int i = 0; i < OPTIONS.length; i++) {
          terminal.writer().print(i == selected ? "> " : "  ");
          terminal.writer().println(OPTIONS[i] == RequestID.BYE ? "Exit" : OPTIONS[i]);
        }
        terminal.writer().flush();

        int key = terminal.reader().read();
        if (key == '\r' || key == '\n') {
          return OPTIONS[selected];
        }

        if (key == 27) {
          int sequenceStart = terminal.reader().read();
          if (sequenceStart == '[' || sequenceStart == 'O') {
            int arrowKey = terminal.reader().read();
            if (arrowKey == 'A') {
              selected = (selected + OPTIONS.length - 1) % OPTIONS.length;
            } else if (arrowKey == 'B') {
              selected = (selected + 1) % OPTIONS.length;
            }
          }
        }
      }
    } finally {
      terminal.setAttributes(originalAttributes);
      terminal.writer().println();
      terminal.writer().flush();
    }
  }
}