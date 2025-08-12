# Teste Técnico Projedata

## LINUX

Para compilar e gerar o arquivo `bin/Main.class`:

```bash
javac -d bin src/Main.java src/**/*.java
```

Para executar o projeto:

```bash
java -cp bin Main
```

## WINDOWS

Para compilar e gerar o arquivo `bin/Main.class`:

```powershell
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d bin $files
```

Para executar o projeto:

`java -cp bin Main`