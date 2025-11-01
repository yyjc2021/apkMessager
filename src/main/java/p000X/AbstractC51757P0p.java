package p000X;

/* renamed from: X.P0p, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51757P0p extends AbstractC51759P0r {
    public int A00;
    public C53765Qac A01;

    public static final int A05(C53765Qac c53765Qac) {
        EnumC41571rt enumC41571rt;
        int i = c53765Qac.A01;
        if (i == -16777216 && c53765Qac.A00 != 2) {
            enumC41571rt = EnumC41571rt.A07;
        } else {
            if (c53765Qac.A00 == 2) {
                return i;
            }
            enumC41571rt = EnumC41571rt.A09;
        }
        return enumC41571rt.lightModeFallBackColorInt;
    }

    public static final int A06(C53765Qac c53765Qac) {
        EnumC41571rt enumC41571rt;
        int i = c53765Qac.A01;
        if (i == -16777216 && c53765Qac.A00 == 2) {
            enumC41571rt = EnumC41571rt.A07;
        } else {
            if (c53765Qac.A00 != 2) {
                return i;
            }
            enumC41571rt = EnumC41571rt.A09;
        }
        return enumC41571rt.lightModeFallBackColorInt;
    }

    public void A0C(int i) {
        this.A00 = i;
        invalidateSelf();
    }
}
