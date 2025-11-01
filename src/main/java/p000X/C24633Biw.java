package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Biw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24633Biw extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public C45761zk A02;
    public MigColorScheme A03;
    public InterfaceC36401HRb A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C114015Wm c114015WmA0m;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C41681s6 c41681s6 = new C41681s6(c41681s6A0N, c41681s6A0N.A07);
        String strA08 = AbstractC480029j.A08(c479229a, 2132027088);
        C273418w c273418wA01 = C273318u.A01(C41681s6.A00(c41681s6), 66204);
        if (this.A05) {
            C141436jZ c141436jZ = new C141436jZ(strA08);
            AbstractC22353AkE.A1E(EnumC34131dQ.A65, this.A02, c141436jZ);
            c141436jZ.A00(this.A03);
            c114015WmA0m = AbstractC22354AkF.A0m(new DS3(c273418wA01, this, 35), c141436jZ);
        } else {
            c114015WmA0m = null;
        }
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2T(this.A03);
        AbstractC22354AkF.A1W(c93934aXA05, c479229a, 2132027528);
        c93934aXA05.A2b(true);
        c93934aXA05.A2Q();
        c93934aXA05.A2V(this.A04);
        c93934aXA05.A01.A01 = -1;
        c93934aXA05.A2W(c114015WmA0m);
        c93934aXA05.A2Z(false);
        c93934aXA05.A2a(false);
        return c93934aXA05.A2N();
    }
}
