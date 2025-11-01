package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Blg */
/* loaded from: classes6.dex */
public final class C24803Blg extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        Object objA05 = AbstractC272018e.A05(68400);
        C29Y c29y = C29X.A02;
        int iBHB = this.A02.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC22361AkM.A0d(num, iBHB), num, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        c93934aXA0h.A2b(false);
        c93934aXA0h.A2c(false);
        c93934aXA0h.A2X(this.A09 ? AbstractC22355AkG.A0t(c2h4A0V, this.A00, 2132025077) : AbstractC480029j.A08(c2h4A0V, 2132025063));
        boolean z = this.A09;
        c93934aXA0h.A2U(z ? EnumC34121dP.A03 : EnumC34121dP.A02);
        C28261DSh.A03(c93934aXA0h, this, 28);
        c93934aXA0h.A2a(false);
        c93934aXA0h.A2T(this.A02);
        if (z) {
            int i = AbstractC93944aY.A00;
            C141436jZ c141436jZ = new C141436jZ("");
            c141436jZ.A00 = c45761zkA0K.A01();
            c141436jZ.A09 = C18O.A1T(this.A00);
            c141436jZ.A04 = new DS7(3, c2h4A0V, fbUserSession, this);
            MigColorScheme migColorScheme = this.A02;
            c141436jZ.A00(migColorScheme);
            C114015Wm c114015Wm = new C114015Wm(c141436jZ);
            C141436jZ c141436jZ2 = new C141436jZ("");
            AbstractC22353AkE.A1E(EnumC34131dQ.A2o, c45761zkA0K, c141436jZ2);
            c141436jZ2.A09 = true;
            c141436jZ2.A04 = new DS7(4, c2h4A0V, objA05, this);
            c141436jZ2.A00(migColorScheme);
            c93934aXA0h.A2Y(AbstractC16250gj.A1E(c114015Wm, new C114015Wm(c141436jZ2)));
        } else {
            DBA dbaA01 = DBA.A01(c2h4A0V, 2132025070);
            dbaA01.A05 = this.A08;
            DBA.A07(dbaA01, this, 26);
            dbaA01.A0B(this.A02);
            DBA.A04(c93934aXA0h, dbaA01);
        }
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0h);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0a);
    }
}
