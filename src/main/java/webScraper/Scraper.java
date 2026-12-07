package webScraper;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import webScraper.models.Lesson;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

public class Scraper {

    private static final String TIMETABLE_REQUEST_URL =
            "https://tunniplaan.techno.ee/data/week-";
    private static final String TVA = "M-TVA4-26";

    private final ObjectMapper objectMapper;

    public Scraper() {
        this.objectMapper = new ObjectMapper();
    }

    /**
     * This method to return the first Date of current week.
     * @return Monday String date
     */
    public String getFirstDateOfCurrentWeek() {
        LocalDate today = LocalDate.now();

        LocalDate firstDay = today.with(
                TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)
        );

        return firstDay.toString();
    }

    public String getRequestUrlForCurrentWeek() {
        return TIMETABLE_REQUEST_URL +
                getFirstDateOfCurrentWeek() +
                ".json";
    }

    public List<Lesson> getTimetableForWeek() throws IOException {
        URL url = new URL(getRequestUrlForCurrentWeek());
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");

        connection.setRequestProperty("Content-Type", "application/json");

        BufferedReader in = new BufferedReader(
                new InputStreamReader(connection.getInputStream())
        );
        String inputLine;
        StringBuilder content = new StringBuilder();

        while((inputLine = in.readLine()) != null) {
            content.append(inputLine);
        }
        in.close();
        connection.disconnect();

        JsonNode root = objectMapper.readTree(content.toString());

        List<Lesson> allLessons = objectMapper.readValue(
                root.get("lessons").toString(),
                new TypeReference<List<Lesson>>() {}
        );

        return allLessons
                .stream()
                .filter(l -> l.getClasses().contains(TVA))
                .toList();
    }

    public String getTimetableForWeekFormatted() throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FELLAS! Timetable for current week\n\n");
        for (Lesson lesson : getTimetableForWeek()) {
            stringBuilder.append(
                    String.format(
                            """
                            Day - %s
                            Teacher - %s
                            Room - %s
                            Groups - %s
                            %s - %s
                            
                            """,
                            lesson.getDayName(),
                            lesson.getTeachers().getFirst(),
                            lesson.getRooms().getFirst(),
                            lesson.getClasses(),
                            lesson.getStart(), lesson.getEnd())
            );
        }
        return stringBuilder.toString();
    }
}
