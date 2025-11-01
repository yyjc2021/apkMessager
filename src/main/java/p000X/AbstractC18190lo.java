package p000X;

/* renamed from: X.0lo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC18190lo extends AbstractC18200lp {
    public static final Double A0j(String str) {
        C24750yX.A0G(str, 0);
        try {
            if (AbstractC18330m3.A00.A08(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    public static final Float A0k(String str) {
        C24750yX.A0G(str, 0);
        try {
            if (AbstractC18330m3.A00.A08(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }
}
