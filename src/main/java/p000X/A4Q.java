package p000X;

import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes5.dex */
public abstract class A4Q {
    public static final Map A00;
    public static final Map A01;
    public static final Map A02;

    static {
        C03R c03rA17 = C18N.A17("monday", 2);
        Integer numA11 = AbstractC165607oQ.A11();
        A01 = C05A.A0D(c03rA17, C18N.A17("tuesday", numA11), C18N.A17("wednesday", 4), C18N.A17("thursday", 5), C18N.A17("friday", 6), C18N.A17("saturday", 7), C18N.A17("sunday", 1));
        A00 = C05A.A0D(C18O.A0y("january", 0), C18N.A17("february", 1), C18N.A17("march", 2), C18N.A17("april", numA11), C18N.A17("may", 4), C18N.A17("june", 5), C18N.A17("july", 6), C18N.A17("august", 7), C18N.A17("september", 8), C18N.A17("october", 9), C18N.A17("november", 10), C18N.A17("december", 11));
        A02 = C05A.A0D(C18N.A17("one", 1), C18N.A17("two", 2), C18N.A17("three", numA11), C18N.A17("four", 4), C18N.A17("five", 5), C18N.A17("six", 6), C18N.A17("seven", 7), C18N.A17("eight", 8), C18N.A17("nine", 9), C18N.A17("ten", 10), C18N.A17("eleven", 11), C18O.A0y("twelve", 12));
    }

    public static final int A00(String str) {
        Integer numA0e;
        Iterator itA12 = AnonymousClass001.A12(A02);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            int iA01 = AnonymousClass001.A01(entryA13.getValue());
            if (AbstractC18130li.A0V(str, strA0j, false)) {
                return iA01;
            }
        }
        C10610Qo c10610QoA00 = C03L.A00(str, new C03L("\\d+"));
        if (c10610QoA00 == null || (numA0e = AbstractC18180ln.A0e(c10610QoA00.A00())) == null) {
            return 1;
        }
        return numA0e.intValue();
    }

    public static final Date A01(Date date, int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(11, i);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        C24750yX.A0C(time);
        return time;
    }
}
