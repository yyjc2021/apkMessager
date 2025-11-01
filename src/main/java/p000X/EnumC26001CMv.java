package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.CMv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC26001CMv {
    DEFAULT(18, 18),
    CAROUSEL_START(18, 8),
    CAROUSEL_END(8, 18),
    CAROUSEL_MIDDLE(8, 8),
    /* JADX INFO: Fake field, exist only in values array */
    MULTI_PHOTOS_GRID(4, 4);

    public final int mLeftRadiusDip;
    public final int mRightRadiusDip;

    EnumC26001CMv(int i, int i2) {
        this.mLeftRadiusDip = i;
        this.mRightRadiusDip = i2;
    }

    public static EnumC26001CMv A00(int i, int i2) {
        return i2 == 1 ? DEFAULT : i == 0 ? CAROUSEL_START : i == i2 - 1 ? CAROUSEL_END : CAROUSEL_MIDDLE;
    }

    public static void A01(C26u c26u, C41681s6 c41681s6, EnumC26001CMv enumC26001CMv, MigColorScheme migColorScheme) {
        int i = enumC26001CMv.mLeftRadiusDip;
        int i2 = enumC26001CMv.mRightRadiusDip;
        C24040BYn c24040BYnA05 = C25393Bvt.A05(c41681s6);
        c24040BYnA05.A01.A01 = migColorScheme.BHB();
        float f = enumC26001CMv.mLeftRadiusDip;
        if (i == i2) {
            c24040BYnA05.A2O(f);
            c24040BYnA05.A0R();
        } else {
            c24040BYnA05.A2O(f);
            C25393Bvt c25393Bvt = c24040BYnA05.A01;
            c25393Bvt.A05 = true;
            c25393Bvt.A03 = true;
            c24040BYnA05.A0R();
            c24040BYnA05.A0Q();
            c26u.A2O(c24040BYnA05);
            c24040BYnA05 = C25393Bvt.A05(c41681s6);
            c24040BYnA05.A01.A01 = migColorScheme.BHB();
            c24040BYnA05.A2O(enumC26001CMv.mRightRadiusDip);
            C25393Bvt c25393Bvt2 = c24040BYnA05.A01;
            c25393Bvt2.A04 = true;
            c25393Bvt2.A02 = true;
            c24040BYnA05.A0R();
        }
        c24040BYnA05.A0Q();
        c26u.A2O(c24040BYnA05);
    }
}
