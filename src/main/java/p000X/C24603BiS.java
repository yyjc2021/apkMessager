package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BiS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24603BiS extends C1H4 {
    public FbUserSession A00;
    public C26874Cky A01;
    public MigColorScheme A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c2h4A0V.A00, zA1b);
        MigColorScheme migColorScheme = this.A02;
        AbstractC22361AkM.A1O(migColorScheme, c93934aXA0X, zA1b);
        C28261DSh.A03(c93934aXA0X, this, 136);
        if (this.A03) {
            AbstractC22353AkE.A1H(c93934aXA0X, c2h4A0V, 2132029856);
            c93934aXA0X.A2P();
        } else {
            c93934aXA0X.A2U(EnumC34121dP.A06);
        }
        if (this.A05) {
            int i = AbstractC93944aY.A00;
            DBA dba = new DBA(null);
            dba.A02 = migColorScheme;
            dba.A04 = "TAG_RESTORE_SKIP";
            DBA.A06(dba, c2h4A0V, 2132029856);
            DBA.A05(c93934aXA0X, dba, this, 63);
        }
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132029855);
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, null, new BW6(null, BT7.A00(DFG.A00(this, 161), AbstractC480029j.A08(c2h4A0V, 2132029854), AbstractC480029j.A08(c2h4A0V, this.A04 ? 2132031791 : 2132031792), this, 162), null, CAZ.A00(COA.A0F, null), strA08, AbstractC480029j.A08(c2h4A0V, 2132029853), null, null, null, null, zA1b, true), this.A02, zA1b), c41681s6, c2h4A0V, c29xA00);
    }
}
