package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.IMg */
/* loaded from: classes8.dex */
public final class C38461IMg extends C1H4 {
    public EnumC39730Itz A00;
    public I1L A01;
    public Integer A02;
    public Integer A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float f;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A04;
        float fA01 = z ? this.A02 == C0RG.A01 ? 0.5f : C41922Jrn.A05.A03(c479229a.A06).A01(EnumC40027Iyr.A0B) : 0.0f;
        switch (this.A03.intValue()) {
            case 1:
                f = 12.0f;
                break;
            case 2:
                f = 16.0f;
                break;
            default:
                f = 8.0f;
                break;
        }
        long jA04 = AbstractC22352AkD.A04((2.0f * fA01) + f);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0C, 0, jA04), C0RG.A00, 0, jA04);
        if (this.A02 == C0RG.A01 && z) {
            C41681s6 c41681s6 = c479229a.A06;
            Integer num = C0RG.A0j;
            C24750yX.A0H(c29y, 0, num);
            c29xA00 = c29xA00.A00(AbstractC40395JCm.A00(C41966Jsb.A02(c41681s6), c41681s6, c29y, num, f / 2.0f));
        }
        C41681s6 c41681s62 = c479229a.A06;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C43374KeM(c479229a, this, fA01, 0), new Object[]{this.A00});
        I1L i1l = this.A01;
        return AbstractC41013Jak.A01(AbstractC22354AkF.A0e(c29xA00.A00(i1l != null ? i1l.A01 : null), AbstractC165637oT.A0X(drawable, c41681s62)), c41681s62, "FDSInternalDotBadge");
    }
}
