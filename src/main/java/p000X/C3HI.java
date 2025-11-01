package p000X;

import android.content.Context;
import android.content.res.Resources;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* renamed from: X.3HI */
/* loaded from: classes2.dex */
public final class C3HI {
    public Context A00;
    public C56862gg A01;

    public static final String A00(C3HI c3hi, long j) throws Resources.NotFoundException {
        DateFormat timeInstance;
        Date date = new Date(j);
        Resources resources = c3hi.A00.getResources();
        String str = c3hi.A01.A08().format(new Date(j));
        C24750yX.A0C(str);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(12);
        C56862gg c56862gg = c3hi.A01;
        if (i != 0) {
            timeInstance = c56862gg.A00();
        } else {
            C56872gh c56872gh = c56862gg.A00;
            ThreadLocal threadLocal = c56872gh.A0D;
            timeInstance = (DateFormat) threadLocal.get();
            if (timeInstance == null) {
                Context context = c56872gh.A00;
                if (context != null) {
                    String str2 = android.text.format.DateFormat.is24HourFormat(context) ? "Hm" : "h";
                    Locale locale = c56872gh.A0G;
                    timeInstance = new SimpleDateFormat(android.text.format.DateFormat.getBestDateTimePattern(locale, str2), locale);
                } else {
                    timeInstance = DateFormat.getTimeInstance(3, c56872gh.A0G);
                }
                threadLocal.set(timeInstance);
            }
            C24750yX.A0F(timeInstance);
        }
        String string = resources.getString(2132021331, str, timeInstance.format(date));
        C24750yX.A0C(string);
        return string;
    }
}
