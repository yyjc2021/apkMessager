package p000X;

import android.os.Bundle;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.Month;
import java.util.Calendar;

/* renamed from: X.JjW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41554JjW {
    public static final long A01 = AbstractC36440HSv.A0D(Month.A00(1900, 0).A05);
    public static final long A00 = AbstractC36440HSv.A0D(Month.A00(2100, 11).A05);

    public static CalendarConstraints A00(CalendarConstraints.DateValidator dateValidator, Long l, long j, long j2) {
        Month month;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("DEEP_COPY_VALIDATOR_KEY", dateValidator);
        Calendar calendarA02 = AbstractC41945JsE.A02(null);
        calendarA02.setTimeInMillis(j2);
        Month month2 = new Month(calendarA02);
        Calendar calendarA022 = AbstractC41945JsE.A02(null);
        calendarA022.setTimeInMillis(j);
        Month month3 = new Month(calendarA022);
        CalendarConstraints.DateValidator dateValidator2 = (CalendarConstraints.DateValidator) bundleA0G.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        if (l == null) {
            month = null;
        } else {
            long jLongValue = l.longValue();
            Calendar calendarA023 = AbstractC41945JsE.A02(null);
            calendarA023.setTimeInMillis(jLongValue);
            month = new Month(calendarA023);
        }
        return new CalendarConstraints(dateValidator2, month2, month3, month);
    }
}
