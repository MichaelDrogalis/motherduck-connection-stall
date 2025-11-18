# MotherDuck Session Hint Test

## Compile

```bash
mvn clean compile
```

## Run

```bash
mvn exec:java -Dexec.mainClass="MotherDuckTest"
```

Or build and run directly:

```bash
mvn clean package
java -cp target/session-hint-test-1.0.0.jar:target/dependency/* MotherDuckTest
```
