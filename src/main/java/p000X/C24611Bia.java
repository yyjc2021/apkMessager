package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bia */
/* loaded from: classes6.dex */
public final class C24611Bia extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public BT7 A02;
    public MigColorScheme A03;
    public InterfaceC36401HRb A04;
    public List A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A03));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c2h4A0V.A00, zA1b);
        c93934aXA0X.A2Q();
        c93934aXA0X.A2T(this.A03);
        AbstractC22361AkM.A1I(c2h4A0V, c93934aXA0X, this.A04, zA1b);
        String strA08 = AbstractC480029j.A08(c2h4A0V, this.A00);
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, BW5.A00(this.A02, CAZ.A00(COA.A0x, null), strA08, this.A05), null, this.A03, zA1b), c41681s6, c2h4A0V, c29xA0d);
    }
}
