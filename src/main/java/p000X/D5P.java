package p000X;

import android.content.Context;
import java.util.Calendar;

/* loaded from: classes6.dex */
public final class D5P {
    public final C273418w A00 = AbstractC93734aB.A0d();

    public static final Calendar A00(D5P d5p) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(C273418w.A00(d5p.A00));
        return calendar;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IFC A01(Calendar calendar, Calendar calendar2) {
        boolean z;
        if (calendar.get(6) == calendar2.get(6)) {
            z = calendar.get(1) == calendar2.get(1);
        }
        if (!z) {
            calendar2 = A00(this);
        }
        return new IFC(calendar2.get(11), calendar2.get(12), 3);
    }

    public final String A02(Context context, Calendar calendar) {
        int i;
        C24750yX.A0G(calendar, 0);
        if (calendar.getTimeInMillis() < A00(this).getTimeInMillis()) {
            i = 2132022367;
        } else {
            long timeInMillis = calendar.getTimeInMillis();
            Calendar calendarA00 = A00(this);
            calendarA00.add(1, 2);
            if (timeInMillis <= calendarA00.getTimeInMillis()) {
                return null;
            }
            i = 2132022363;
        }
        return context.getString(i);
    }

    public final String A03(Context context, Calendar calendar, Calendar calendar2) {
        int i;
        C24750yX.A0G(calendar, 0);
        if (calendar2 == null) {
            return null;
        }
        if (calendar2.getTimeInMillis() <= calendar.getTimeInMillis()) {
            i = 2132022366;
        } else {
            long timeInMillis = calendar2.getTimeInMillis();
            Calendar calendar3 = Calendar.getInstance();
            calendar3.setTimeInMillis(calendar.getTimeInMillis());
            calendar3.add(3, 2);
            if (timeInMillis <= calendar3.getTimeInMillis()) {
                return null;
            }
            i = 2132022372;
        }
        return context.getString(i);
    }
}
