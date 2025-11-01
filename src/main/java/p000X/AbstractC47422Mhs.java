package p000X;

import java.util.Arrays;

/* renamed from: X.Mhs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47422Mhs {
    public static String A00(C48068Mt2 c48068Mt2, String str) {
        StringBuilder sbA0l = AnonymousClass001.A0l(32);
        sbA0l.append(str);
        sbA0l.append('{');
        C48068Mt2 c48068Mt22 = c48068Mt2.A00;
        String str2 = "";
        while (c48068Mt22 != null) {
            Object obj = c48068Mt22.A01;
            sbA0l.append(str2);
            String str3 = c48068Mt22.A02;
            if (str3 != null) {
                sbA0l.append(str3);
                sbA0l.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sbA0l.append(obj);
            } else {
                sbA0l.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r1.length() - 1);
            }
            c48068Mt22 = c48068Mt22.A00;
            str2 = ", ";
        }
        return AnonymousClass001.A0f(sbA0l);
    }
}
