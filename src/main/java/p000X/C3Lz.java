package p000X;

import com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer;
import com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateBasedDeserializer;
import com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateDeserializer;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Lz, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Lz {
    public static final HashSet A00;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A00 = hashSetA0x;
        hashSetA0x.add("java.util.Calendar");
        hashSetA0x.add("java.util.GregorianCalendar");
        hashSetA0x.add("java.util.Date");
    }

    public static DateDeserializers$DateBasedDeserializer A00(Class cls, String str) {
        if (!A00.contains(str)) {
            return null;
        }
        if (cls == Calendar.class) {
            return new DateDeserializers$CalendarDeserializer();
        }
        if (cls == Date.class) {
            return DateDeserializers$DateDeserializer.A00;
        }
        if (cls != GregorianCalendar.class) {
            return null;
        }
        DateDeserializers$CalendarDeserializer dateDeserializers$CalendarDeserializer = new DateDeserializers$CalendarDeserializer(GregorianCalendar.class);
        dateDeserializers$CalendarDeserializer._defaultCtor = C38991mN.A0B(GregorianCalendar.class, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dateDeserializers$CalendarDeserializer;
    }
}
