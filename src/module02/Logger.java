package module02;

public class Logger {

    private void log(String level, String message) {
        System.out.println(level + ": " + message);
    }

    public void error(String message) {
        log("ERROR", message);
    }

    public void warning(String message) {
        log("WARNING", message);
    }

    public void info(String message) {
        log("INFO", message);
    }
}
