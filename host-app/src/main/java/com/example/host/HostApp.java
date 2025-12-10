package com.example.host;

import com.example.api.Greeting;
import org.pf4j.DefaultPluginManager;
import org.pf4j.PluginManager;
import org.pf4j.PluginState;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class HostApp {

    private static PluginManager pluginManager;

    public static void main(String[] args) {
        Path pluginsDir = Paths.get("runtime/plugins").toAbsolutePath();
        pluginManager = new DefaultPluginManager(pluginsDir);

        pluginManager.loadPlugins();   // 기존 폴더에 있는 플러그인 로드
        pluginManager.startPlugins();  // 모두 start()
        System.out.println("  명령어 종류 ");
        System.out.println("  ADD <jar 파일 경로>");
        System.out.println("  DELETE <pluginId>");
        System.out.println("  LIST");

        System.out.println("  EXIT");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print(">>>>> ");
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;

                String upper = line.toUpperCase();

                if (upper.equals("EXIT")) {
                    break;
                } else if (upper.startsWith("ADD ")) {
                    String jarPath = line.substring(4).trim();
                    addPlugin(jarPath);
                } else if (upper.startsWith("DELETE ")) {
                    String pluginId = line.substring(7).trim();
                    deletePlugin(pluginId);
                } else if (upper.equals("LIST")) {
                    printExtensions();
                }
            }
        }
        pluginManager.stopPlugins(); // 리소스 정리
    }

    private static void addPlugin(String jarPath) {
        Path jar = Paths.get(jarPath).toAbsolutePath();
        String pluginId = pluginManager.loadPlugin(jar);     // 로드
        pluginManager.startPlugin(pluginId);                 // start()
    }

    private static void deletePlugin(String pluginId) {
        var wrapper = pluginManager.getPlugin(pluginId); // 플러그인 정보
        if (wrapper == null) return; // 플러그인이 존재하지 않으면 삭제할 것이 없으므로 종료
        Path jarPath = wrapper.getPluginPath(); // 실제 JAR 파일 경로

        pluginManager.stopPlugin(pluginId);
        pluginManager.unloadPlugin(pluginId);

        try { // 디스크 상의 JAR 파일 삭제
            java.nio.file.Files.deleteIfExists(jarPath);
        } catch (Exception ignored) {}
    }


    private static void printExtensions() {
        List<Greeting> list = pluginManager.getExtensions(Greeting.class);
        System.out.println("=== EXTENSIONS ===");
        for (Greeting g : list) {
            System.out.println(g.getGreeting());
        }
    }

}
