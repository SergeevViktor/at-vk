package ru.sergeev.hw9.helper;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.stream.Collectors;

public class ExecuteHelper {

    public static String executeSh(String[] command) throws IOException, ExecutionException, InterruptedException {
        Process process = Runtime.getRuntime().exec(command);
        FutureTask<String> task = new FutureTask<>(() -> {
           return new BufferedReader(new InputStreamReader(process.getInputStream()))
                   .lines()
                   .map(Object::toString)
                   .collect(Collectors.joining("\n"));
        });
        new Thread(task).start();

        return task.get();
    }

    public static String exec(String command) {
        try {
            Process process = Runtime.getRuntime().exec(new String[]{"cmd", "/c", command});

            String result = new BufferedReader(new InputStreamReader(process.getInputStream()))
                    .lines()
                    .collect(Collectors.joining("\n"));

            int exitCode = process.waitFor();
            if (exitCode != 0) {
                String error = new BufferedReader(new InputStreamReader(process.getErrorStream()))
                        .lines()
                        .collect(Collectors.joining("\n"));
                throw new RuntimeException(error);
            }

            return result;
        } catch (Exception e) {
            throw new RuntimeException("Не удалось выполнить команду", e);
        }
    }
}
