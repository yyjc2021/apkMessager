package p000X;

import com.facebook.orca.R$drawable.C01892;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IMA extends C1H4 {
    public NG9 A00;
    public Function0 A01;
    public Function0 A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        NG9 ng9 = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        boolean z = this.A03;
        JV7 jv7 = ng9.A0G;
        int i = C01892.fb_ic_square_outline_24;
        if (z) {
            i = C01892.fb_ic_checkmark_square_filled_24;
        }
        int iA00 = JV7.A00(jv7, EnumC41571rt.A01);
        long jA0E = AbstractC165627oS.A0E();
        C49302Fg c49302FgA03 = AbstractC41926Jrr.A03(ng9, c41681s6, Integer.valueOf(iA00), null, 0.0f, i, jA0E, jA0E);
        C29Y c29y = C29X.A02;
        C29X c29xA0W = AbstractC22360AkL.A0W(null, new C43985Koc(this, 37), 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A02, 0, AbstractC165617oR.A05());
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC165627oS.A1I(c49302FgA03, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA00);
        c2h4A0V.A00((C1GB) this.A01.invoke());
        return C2H5.A0f(c41681s6, c2h4A0V, c29xA0W);
    }
}
