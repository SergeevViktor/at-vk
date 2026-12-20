package ru.sergeev.hw9.helper;

import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static ru.sergeev.hw9.helper.ExecuteHelper.executeSh;

public class ApkHelper {
    private String apkInfo;

    public ApkHelper(String app) {
        if (app == null || app.isEmpty()) {
            throw new RuntimeException("Не найдено значение пути 'app' при инициализации драйвера!");
        }
        try {
            String pathToAapt = System.getenv("ANDROID_HOME") + "\\build-tools\\36.0.0\\";
            apkInfo = executeSh(new String[]{pathToAapt + "aapt.exe", "dump", "badging", app});
        } catch (IOException | ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public String getAppPackage() {
        return findGroudValuesFromString(apkInfo, "package: name='\\s*([^']+?)\\s*'");
    }

    public String getAppActivity() {
        return findGroudValuesFromString(apkInfo, "launchable-activity: name='\\s*([^']+?)\\s*'");
    }

    private static String findGroudValuesFromString(String text, String regex) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }
}
