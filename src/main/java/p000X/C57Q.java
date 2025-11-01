package p000X;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/* renamed from: X.57Q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C57Q {
    public static Object A00(AbstractC38111ku abstractC38111ku) {
        Class cls = abstractC38111ku._class;
        Class clsA01 = C38991mN.A01(cls);
        if (clsA01 == null) {
            if (abstractC38111ku.A0c() || abstractC38111ku.A0A()) {
                return EnumC38671lo.NON_EMPTY;
            }
            if (cls == String.class) {
                return "";
            }
            if (abstractC38111ku.A0d(Date.class)) {
                return new Date(0L);
            }
            if (!abstractC38111ku.A0d(Calendar.class)) {
                return null;
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTimeInMillis(0L);
            return gregorianCalendar;
        }
        if (clsA01 == Integer.TYPE) {
            return 0;
        }
        if (clsA01 == Long.TYPE) {
            return C18O.A0Z();
        }
        if (clsA01 == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (clsA01 == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (clsA01 == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (clsA01 == Byte.TYPE) {
            return (byte) 0;
        }
        if (clsA01 == Short.TYPE) {
            return (short) 0;
        }
        if (clsA01 == Character.TYPE) {
            return (char) 0;
        }
        throw C18O.A0S("Class ", clsA01.getName(), C18M.A00(622));
    }

    public static String A01(AbstractC38111ku abstractC38111ku) {
        String str;
        String str2;
        String name = abstractC38111ku._class.getName();
        if (name.startsWith("java.time.")) {
            if (name.indexOf(46, 10) >= 0) {
                return null;
            }
            str = "Java 8 date/time";
            str2 = "com.fasterxml.jackson.datatype:jackson-datatype-jsr310";
        } else if (name.startsWith("org.joda.time.")) {
            str = "Joda date/time";
            str2 = "com.fasterxml.jackson.datatype:jackson-datatype-joda";
        } else {
            if (!name.startsWith("java.util.Optional")) {
                return null;
            }
            str = "Java 8 optional";
            str2 = "com.fasterxml.jackson.datatype:jackson-datatype-jdk8";
        }
        return String.format("%s type %s not supported by default: add Module \"%s\" to enable handling", str, C38991mN.A04(abstractC38111ku), str2);
    }
}
