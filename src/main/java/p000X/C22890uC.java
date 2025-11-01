package p000X;

import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0uC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22890uC {
    public static Set A00;
    public static boolean A01;

    public static void A00(String str, String str2, Throwable th) {
        if (A00 == null) {
            synchronized (C22890uC.class) {
                if (A00 == null) {
                    try {
                        C16880jH c16880jH = new C16880jH();
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        for (Field field : C16880jH.class.getDeclaredFields()) {
                            if (Modifier.isPublic(field.getModifiers()) && Modifier.isStatic(field.getModifiers()) && Modifier.isFinal(field.getModifiers())) {
                                hashSetA0x.add(field.get(c16880jH));
                            }
                        }
                        A00 = hashSetA0x;
                    } catch (Exception e) {
                        AbstractC23000uN.A00().C3q("DirectSoftErrorAllowList", e, null);
                        A00 = AnonymousClass001.A0x();
                    }
                }
            }
        }
        Set set = A00;
        if ((set == null || !set.contains(str)) && !str.startsWith("[Native] ")) {
            return;
        }
        if (th == null) {
            DirectReports.A01(str, str2);
        } else {
            DirectReports.A02(null, null, null, null, str, str2, th);
        }
    }
}
