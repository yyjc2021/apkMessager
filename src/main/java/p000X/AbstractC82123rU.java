package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.3rU */
/* loaded from: classes3.dex */
public abstract class AbstractC82123rU {
    public static final Function0 A00 = C82133rV.A00;
    public static final C81973rA A01 = AbstractC82143rW.A05;

    public static final String A00() {
        String strA03;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        C24750yX.A0C(stackTrace);
        int length = stackTrace.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            StackTraceElement stackTraceElement = stackTrace[i];
            int i3 = i2 + 1;
            if (i2 > 4) {
                if (i2 > 5) {
                    sbA0k.append('\n');
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append('|');
                    strA03 = AnonymousClass001.A0Z(stackTraceElement, AbstractC18140lj.A0X(" ", 12), sbA0k2);
                } else {
                    strA03 = C24750yX.A03(stackTraceElement);
                }
                sbA0k.append(strA03);
            }
            i++;
            i2 = i3;
        }
        return sbA0k.toString();
    }
}
