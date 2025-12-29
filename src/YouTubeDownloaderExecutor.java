import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class YouTubeDownloaderExecutor {
    public static void downloadVideo(String videoUrl, String outputDir){

        String format = "bestvideo[height<=1080]+bestaudio/best[height<=1080]";

        String[] command = {
                "yt-dlp",
                "-f", format,
                "--output", outputDir + "/%(title)s.%(ext)s",
                videoUrl
        };

        System.out.println("Iniciando o Download...");

        try {
            ProcessBuilder pb = new ProcessBuilder(command);
            pb.redirectErrorStream(true);
            Process process = pb.start();

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null){
                // yt-dlp
                System.out.println("yt-dlp: " + line);
            }

            int exitCode = process.waitFor();
            if (exitCode == 0){
                System.out.println("✅ Download completo");
            } else {
                System.out.println(" Erro no download. Código de saída: " + exitCode);
            }
        } catch (IOException e) {
            System.out.println("Erro de E/S (Verifique se o 'yt-dlp' está no PATH): " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Download interrompido.");
        }
    }

    public static void main(String[] args) {
        // Certifique-se de preencher a URL e um diretório válido, ex: "." para pasta atual
        String urlDoVideo = "URL_DO_VIDEO_AQUI";
        String diretorioDeSaida = "DIRETORIO_AQUI";

        if(urlDoVideo.isEmpty()) {
            System.out.println("Erro: A URL do vídeo está vazia!");
            return;
        }

        downloadVideo(urlDoVideo, diretorioDeSaida);
    }
}