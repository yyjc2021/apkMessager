package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.BbH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24158BbH extends C1H4 {
    public InterfaceC22548AnS A00;
    public Integer A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Drawable drawable = (Drawable) C2J4.A00(c479229a, C29675DwU.A00(this, 32), AbstractC22352AkD.A1b(c479229a));
        Object objA00 = C2J4.A00(c479229a, C29581Duy.A00, new Object[0]);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(c29xA0d, num2, 100.0f, 0), num2, 1.0f, 1);
        C22394Aku c22394Aku = new C22394Aku(13, objA00, this, c479229a);
        Integer num3 = C0RG.A1G;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0T(c29xA00, num3, c22394Aku), num, new C22477AmH(48, this, objA00));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        C28u c28u = C28u.CENTER;
        c53eA06.A1o(c28u);
        c53eA06.A0a(60.0f);
        c53eA06.A0p(60.0f);
        c53eA06.A1R(drawable);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num4 = C0RG.A0Y;
        AbstractC22361AkM.A1D(c53eA06, null, num4, c2gd, 1);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num4, c2gd, 1), num, c28u, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        AbstractC165627oS.A1H(new C9NZ(null, C29W.A08, AbstractC22363AkO.A0n(AbstractC480329m.A01(c2h4A0V2), 2132018993), num3, C0RG.A0c, Integer.MAX_VALUE, true), c41681s62, c2h4A0V2, c2h4A0V, c29xA0N);
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA0Y);
    }
}
