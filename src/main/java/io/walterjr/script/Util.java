package io.walterjr.script;


import io.walterjr.entity.Employee;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Util {
    private Util() {
    }

    public static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static List<String> getData(String filename) {
        List<String> data = new ArrayList<>();

        URL resource = GenerateData.class.getClassLoader().getResource(filename);
        if (resource == null) {
            System.out.println("File not found");
            return data;
        }
        try (Stream<String> stream = Files.lines(Path.of(resource.toURI()))) {
            data.addAll(stream.collect(Collectors.toList()));
        } catch (IOException | URISyntaxException e) {
            e.printStackTrace();
        }
        return data;
    }

    public static String getFileContentAsString(String filename) {
        URL resource = GenerateData.class.getClassLoader().getResource(filename);
        if (resource == null) {
            System.out.println("File not found");
            return "";
        }
        StringBuilder content = new StringBuilder();
        try (Stream<String> stream = Files.lines(Path.of(resource.toURI()))) {
            stream.forEach(content::append);
        } catch (IOException | URISyntaxException e) {
            e.printStackTrace();
        }
        return content.toString();
    }

    private static String convertToCSV(String[] data) {
        return Stream.of(data)
                .map(Util::escapeSpecialCharacters)
                .collect(Collectors.joining(","));
    }

    public static void writeToCsv(String filename, List<Employee> data) {
        List<String[]> dataLines = new ArrayList<>();
        dataLines.add(new String[]{"first_name", "last_name", "email", "uuid", "birthdate", "dept_id"});

        data.forEach(e -> dataLines.add(new String[]{
                e.getFirstName(),
                e.getLastName(),
                e.getEmail(),
                e.getUuid().toString(),
                e.getBirthDate().format(DATE_TIME_FORMATTER),
                e.getDeptId().toString()
        }));
        File csvOutputFile = new File(filename);

        try (PrintWriter pw = new PrintWriter(csvOutputFile)) {
            dataLines.forEach(strings -> {
                pw.append(convertToCSV(strings));
                pw.append('\n');
            });
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        System.out.println("Wrote to " + filename);
    }

    public static String escapeSpecialCharacters(String data) {
        String escapedData = data.replaceAll("\\R", " ");
        if (data.contains(",") || data.contains("\"") || data.contains("'")) {
            data = data.replace("\"", "\"\"");
            escapedData = "\"" + data + "\"";
        }
        return escapedData;
    }

}
