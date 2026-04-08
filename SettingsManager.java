import java.io.*;

public class SettingsManager {
    private static final String FILE_NAME = "highscore.txt";
    
    public static void saveScore(int score) {
        if (score <= loadScore()) return;
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            bw.write(String.valueOf(score)); 
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static int loadScore() {
        File file = new File(FILE_NAME);
        if(!file.exists()) return 0;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            return Integer.parseInt(br.readLine());
        } catch (Exception e) {
            return 0;
        }    
    }
}