package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bid, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24614Bid extends C1H4 {
    public FbUserSession A00;
    public AbstractC26204CYl A01;
    public MigColorScheme A02;
    public Integer A03;
    public String A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0), 100.0f, zA1b ? 1 : 0);
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA0f = AbstractC22362AkN.A0f(c29xA0S, num, migColorScheme.BHB());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new C24946Bnz(null, new C29674DwT(this, 19), null));
        C25265BtL c25265BtL = new C25265BtL();
        c25265BtL.A01 = R.raw.generative_ai_loading_animation;
        c25265BtL.A00 = 60.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c25265BtL);
        C29X c29xA0I = AbstractC165637oT.A0I(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), 0.0d, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str = this.A04;
        AbstractC165627oS.A1H(new C25120Bqn(this.A01, migColorScheme, null, this.A03, str, C17700kr.A00, 8.0f, true, zA1b, this.A05, true, zA1b), c41681s62, c2h4A0V2, c2h4A0V, c29xA0I);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0f);
    }
}
