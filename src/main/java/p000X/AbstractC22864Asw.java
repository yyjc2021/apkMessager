package p000X;

/* renamed from: X.Asw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22864Asw {
    public static final int A00(HTZ htz) {
        String string = htz.getString(42);
        if (string == null || string.equals("column")) {
            return 1;
        }
        if (string.equals("row")) {
            return 0;
        }
        throw AbstractC10760Rg.A04("Unknown direction ", string);
    }
}
