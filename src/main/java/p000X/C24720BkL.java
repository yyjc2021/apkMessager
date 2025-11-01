package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.BkL */
/* loaded from: classes6.dex */
public final class C24720BkL extends C1H4 {
    public FbUserSession A00;
    public C26806Cjr A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        List listA07;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0L = AbstractC22355AkG.A0L(AbstractC22362AkN.A0m(this.A02));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, zA1b);
        c93934aXA0X.A2T(this.A02);
        c93934aXA0X.A2X(this.A05);
        c93934aXA0X.A2P();
        if (this.A07) {
            String str = this.A04;
            int i = AbstractC93944aY.A00;
            DBA dba = new DBA(c41681s62.A0P(2132033389));
            dba.A0B(this.A02);
            dba.A05 = this.A06;
            dba.A0C(str);
            listA07 = C24750yX.A07(DBA.A03(dba, this, 44));
        } else {
            listA07 = null;
        }
        c93934aXA0X.A2Y(listA07);
        AbstractC22361AkM.A1I(c2h4A0V, c93934aXA0X, this.A03, zA1b);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0L);
    }
}
