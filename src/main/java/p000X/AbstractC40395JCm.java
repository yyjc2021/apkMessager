package p000X;

import android.graphics.Color;

/* renamed from: X.JCm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40395JCm {
    public static final C29X A00(C41922Jrn c41922Jrn, C41681s6 c41681s6, C29X c29x, Integer num, float f) {
        C24750yX.A0G(num, 3);
        IF3 if3A08 = c41922Jrn.A08(num);
        C29Y c29y = C29X.A02;
        long jA04 = AbstractC22352AkD.A04(if3A08.A00);
        C37259Hm0 c37259Hm0 = new C37259Hm0(c41681s6, f, 0);
        Color colorValueOf = Color.valueOf(JCW.A00((EnumC41571rt) if3A08.A01, c41681s6));
        C24750yX.A0C(colorValueOf);
        Color colorValueOf2 = Color.valueOf(colorValueOf.red(), colorValueOf.green(), colorValueOf.blue(), colorValueOf.alpha() / 0.039f);
        C24750yX.A0C(colorValueOf2);
        int argb = colorValueOf2.toArgb();
        Color colorValueOf3 = Color.valueOf(JCW.A00((EnumC41571rt) if3A08.A02, c41681s6));
        C24750yX.A0C(colorValueOf3);
        Color colorValueOf4 = Color.valueOf(colorValueOf3.red(), colorValueOf3.green(), colorValueOf3.blue(), colorValueOf3.alpha() / 0.19f);
        C24750yX.A0C(colorValueOf4);
        return c29x.A00(AbstractC165607oQ.A0d(null, new KA0(c37259Hm0, argb, colorValueOf4.toArgb(), jA04)));
    }
}
