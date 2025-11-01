package p000X;

import java.util.Formatter;
import java.util.Locale;

/* renamed from: X.9mG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203959mG {
    public static final String A00(long j) {
        Object[] objArrA1a;
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Formatter formatter = new Formatter(sbA0k, Locale.getDefault());
        long jA07 = AbstractC93734aB.A07(j);
        long j2 = jA07 % 60;
        long j3 = (jA07 / 60) % 60;
        long j4 = jA07 / 3600;
        sbA0k.setLength(0);
        if (j4 > 0) {
            objArrA1a = new Object[]{Long.valueOf(j4), Long.valueOf(j3), Long.valueOf(j2)};
            str = "%d:%02d:%02d";
        } else {
            objArrA1a = AbstractC93754aD.A1a(j3, j2);
            str = "%d:%02d";
        }
        String string = formatter.format(str, objArrA1a).toString();
        C24750yX.A0F(string);
        return string;
    }
}
