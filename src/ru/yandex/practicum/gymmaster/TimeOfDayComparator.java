package ru.yandex.practicum.gymmaster;

import java.util.Comparator;

public class TimeOfDayComparator implements Comparator<TimeOfDay> {
    @Override
    public int compare(TimeOfDay t1, TimeOfDay t2) {
        int cmp = Integer.compare(t1.getHours(), t2.getHours());
        if (cmp == 0) {
            cmp = Integer.compare(t1.getMinutes(), t2.getMinutes());
        }
        return cmp;
    }
}
