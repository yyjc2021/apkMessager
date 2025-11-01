package p000X;

import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.JsE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41945JsE {
    public static AtomicReference A00 = new AtomicReference();

    public static Calendar A00() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        AbstractC22362AkN.A1W(calendar);
        calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
        return calendar;
    }

    public static Calendar A01(Calendar calendar) {
        Calendar calendarA02 = A02(calendar);
        Calendar calendarA022 = A02(null);
        calendarA022.set(calendarA02.get(1), calendarA02.get(2), calendarA02.get(5));
        return calendarA022;
    }

    public static Calendar A02(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }
}
