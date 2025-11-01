package p000X;

import java.util.Date;

/* loaded from: classes6.dex */
public abstract class D13 {
    public static final boolean A00(Date date, Date date2, Date date3) {
        return (date2 == null || date.getTime() - date2.getTime() >= 0) && (date3 == null || date3.getTime() - date.getTime() >= 0);
    }

    public static final boolean A01(Date date, Date date2, Date date3) {
        C18P.A1I(date2, date3);
        return Math.abs(date.getTime() - date2.getTime()) > Math.abs(date.getTime() - date3.getTime());
    }
}
