# info

## Running the client selector in libClient

download jline and compile everything

```sh
mkdir -p lib
curl -fL https://repo.maven.apache.org/maven2/org/jline/jline/3.27.1/jline-3.27.1.jar \
  -o lib/jline-3.27.1.jar
javac --release 25 -cp lib/jline-3.27.1.jar -d out -sourcepath . \
  libClient/SelectorMain.java libServer/Main.java
```

start server:

```sh
java -cp out libServer.Main
```

start selector:

```sh
java -cp "out:lib/jline-3.27.1.jar" libClient.SelectorMain
```

move with up/down arrows and select with enter
