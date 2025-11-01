package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BhE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24527BhE extends C1H4 {
    public FbUserSession A00;
    public B5M A01;
    public MigColorScheme A02;
    public String A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C29Y c29y = C29X.A02;
        C114015Wm c114015WmA00 = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93994ad c93994adA05 = C93974ab.A05(c41681s62);
        c93994adA05.A2P(this.A00);
        c93994adA05.A2W(false);
        c93994adA05.A0q(100.0f);
        c93994adA05.A2S(EnumC34121dP.A03);
        c93994adA05.A2T(C28260DSg.A00(this, 21));
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, false);
        c2heA0o.A2q(this.A03);
        AbstractC22358AkJ.A1O(this.A02, c2heA0o);
        c2heA0o.A2S();
        c2heA0o.A0K();
        AbstractC93744aC.A1D(c2heA0o, EnumC45451zD.A06);
        c93994adA05.A2Q(c2heA0o.A2N());
        MigColorScheme migColorScheme = this.A02;
        c93994adA05.A2R(migColorScheme);
        c93994adA05.A01.A0F = true;
        if (this.A04) {
            int i = AbstractC93944aY.A00;
            C141436jZ c141436jZ = new C141436jZ(c41681s62.A0P(2132031126));
            AbstractC22353AkE.A1E(EnumC34131dQ.A2n, c45761zkA0K, c141436jZ);
            c141436jZ.A00(migColorScheme);
            c114015WmA00 = DSI.A00(c141436jZ, this, 79);
        }
        c93994adA05.A2U(c114015WmA00);
        return AbstractC22354AkF.A0b(c93994adA05.A2N(), c41681s6, c2h4A0V, c29xA0d);
    }
}
