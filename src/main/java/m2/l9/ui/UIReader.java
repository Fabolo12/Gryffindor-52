package m2.l9.ui;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class UIReader {

    private UIReader() {
    }

    private static final BufferedReader READER = new BufferedReader(new InputStreamReader(System.in));

    private static final UIReader INSTANCE = new UIReader();

    public static UIReader getConsoleReader() {
        return INSTANCE;
    }

    public String readLine() {
        try {
            return READER.readLine();
        } catch (Exception e) {
            throw new RuntimeException("Error reading input", e);
        }
    }

}
