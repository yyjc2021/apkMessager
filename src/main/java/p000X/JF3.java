package p000X;

/* loaded from: classes8.dex */
public abstract class JF3 {
    public static final Integer A00(HTZ htz, int i) {
        Float fA01 = AbstractC36540HXt.A01(htz, i);
        String string = htz.getString(i);
        if (string != null && string.endsWith("%")) {
            if (fA01 == null) {
                return null;
            }
            fA01 = Float.valueOf((C18O.A08(HY0.A00().A00).heightPixels * fA01.floatValue()) / 100.0f);
        }
        if (fA01 != null) {
            return Integer.valueOf((int) fA01.floatValue());
        }
        return null;
    }
}
