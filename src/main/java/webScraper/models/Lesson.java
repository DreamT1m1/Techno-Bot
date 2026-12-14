package webScraper.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;
import java.util.List;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Lesson {

    /*
    example
    * {
            "day": 0,
            "start": "07:45",
            "end": "08:30",
            "subject": "Konsultatsioon",
            "classes": [
                "L-EHT-26E-1",
                "L-EHT-26E-2",
                "L-MTT-26",
                "L-MTT-26E-2",
                "L-SRT-26-1",
                "L-SRT-26-2",
                "L-SRT-26E-1",
                "L-SRT-26E-2"
            ],
            "groups": [],
            "teachers": [
                "Raun Anu"
            ],
            "rooms": [
                "PM - A255"
            ],
            "campus": "L"
        },
    * */

    private int day;
    private String start;
    private String end;
    private String subject;
    private List<String> classes;
    private List<String> groups;
    private List<String> teachers;
    private List<String> rooms;
    private String campus;
    private String note;

    public String getDayName() {
        return DayOfWeek.of(day + 1).toString();
    }

    @Override
    public String toString() {
        return String.format("Day - %s\nTeacher - %s\n%s: Room - %s, %s, %s - %s\n",
                DayOfWeek.of(day + 1),
                teachers,
                subject,
                rooms,
                classes,
                start,
                end);
    }
}
