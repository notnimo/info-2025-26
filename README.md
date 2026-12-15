# info-2025-26

## Running the client selector in libClient

From the repository root, download the JLine standalone JAR and compile the client and server:

```sh
mkdir -p lib
curl -fL https://repo.maven.apache.org/maven2/org/jline/jline/3.27.1/jline-3.27.1.jar \
  -o lib/jline-3.27.1.jar
javac --release 25 -cp lib/jline-3.27.1.jar -d out -sourcepath . \
  libClient/SelectorMain.java libServer/Main.java
```

In one terminal, start the server:

```sh
java -cp out libServer.Main
```

In another terminal, start the selector:

```sh
java -cp "out:lib/jline-3.27.1.jar" libClient.SelectorMain
```

Use the Up/Down arrow keys and Enter to choose a query or Exit.
