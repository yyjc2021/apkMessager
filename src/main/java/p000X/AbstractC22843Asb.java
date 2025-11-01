package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Asb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22843Asb {
    @NeverInline
    public static int A00(HTZ htz) {
        String string = htz.getString(42);
        if (string == null || string.equals("column")) {
            return 1;
        }
        if (string.equals("row")) {
            return 0;
        }
        throw AbstractC10760Rg.A04("Unknown direction: ", string);
    }
}
