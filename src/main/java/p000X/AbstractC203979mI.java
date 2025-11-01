package p000X;

/* renamed from: X.9mI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203979mI {
    public static final int[] A00(double d, int i, int i2, int i3, boolean z) {
        int[] iArr;
        int i4;
        int iCeil = i;
        C02M.A05("VideoResizeUtils.deriveSizeWithAspectRatio", -1596145670);
        try {
            if (i <= 0 || i2 <= 0 || d <= 0.0d) {
                iArr = new int[]{0, 0, 0, 0};
                i4 = 956033100;
            } else {
                double d2 = i;
                double d3 = i2;
                double d4 = (d2 * 1.0d) / d3;
                if (i3 != 3 && (!z || i3 != 1)) {
                    if ((d >= d4 || i3 != 2) && (d <= d4 || i3 != 1)) {
                        i2 = (int) Math.ceil(d2 / d);
                    } else {
                        iCeil = (int) Math.ceil(d3 * d);
                    }
                }
                iArr = new int[]{iCeil, i2, i2, i};
                i4 = -672647643;
            }
            C02M.A00(i4);
            return iArr;
        } catch (Throwable th) {
            C02M.A00(-1389645924);
            throw th;
        }
    }
}
