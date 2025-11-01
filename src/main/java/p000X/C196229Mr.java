package p000X;

import android.graphics.drawable.RippleDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Mr */
/* loaded from: classes5.dex */
public final class C196229Mr extends C1H4 {
    public int A00;
    public MigColorScheme A01;
    public static final long A03 = AbstractC165617oR.A04();
    public static final int A02 = C09670Ly.A01(127.5f);

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int i = A02;
        MigColorScheme migColorScheme = this.A01;
        int iA05 = AbstractC165647oU.A05(migColorScheme, i);
        long j = A03;
        C41681s6 c41681s6 = c479229a.A06;
        C24750yX.A0C(c41681s6.A0E);
        RippleDrawable rippleDrawableA03 = AbstractC50172Iv.A03(C2H6.A00(r0, j), iA05, migColorScheme.Abe());
        String strA09 = AbstractC480029j.A09(c479229a, Integer.valueOf(this.A00), 2132035617);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61682qx.A00(C61692qy.A01(C61672qw.A00(c29xA00, num2, 100.0f, 0), C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A0N, 1, AbstractC165617oR.A04());
        Integer num3 = C0RG.A0j;
        C29X c29xA0N = AbstractC165637oT.A0N(c29xA002, AbstractC165607oQ.A0t(num3, true, 2), num, rippleDrawableA03, 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA003 = C61672qw.A00(null, num2, 0.0f, 1);
        Integer num4 = C0RG.A0C;
        C29X c29xA0N2 = AbstractC165637oT.A0N(c29xA003, AbstractC165607oQ.A0q(num4, 0.0f, 1), num3, true, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC165627oS.A1I(new C9NZ(C61692qy.A01(null, num, c28u, 1), C29W.A02, strA09, num4, C0RG.A0l, 1, true), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA0N2);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA0N);
    }
}
