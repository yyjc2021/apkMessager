package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BoY */
/* loaded from: classes6.dex */
public final class C24981BoY extends C1H4 {
    public final C29X A00;
    public final U9Q A01;
    public final MigColorScheme A02;
    public final EnumC49622Gn A03;
    public final Float A04;

    public C24981BoY(C29X c29x, U9Q u9q, MigColorScheme migColorScheme, EnumC49622Gn enumC49622Gn, Float f) {
        C24750yX.A0G(migColorScheme, 1);
        this.A02 = migColorScheme;
        this.A04 = f;
        this.A03 = enumC49622Gn;
        this.A01 = u9q;
        this.A00 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Context contextA00 = C41681s6.A00(c41681s6A0N);
        Float f = this.A04;
        int iA00 = C0CS.A00(contextA00, f != null ? f.floatValue() : 20.0f);
        int dimensionPixelSize = contextA00.getResources().getDimensionPixelSize(EnumC45451zD.A04.sizeRes);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A0C, 0.0f, 1)), C0RG.A07, 0, AbstractC165617oR.A07(dimensionPixelSize)).A00(this.A00);
        C28u c28u = C28u.FLEX_START;
        C28u c28u2 = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = this.A03;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        c2h4A0V.A00(new C24936Bnp(null, this.A01, this.A02, Float.valueOf(iA00)));
        return C2H5.A0K(c41681s6A0N, c2h4A0V, c29xA00, c28u, c28u2, enumC49622Gn);
    }
}
