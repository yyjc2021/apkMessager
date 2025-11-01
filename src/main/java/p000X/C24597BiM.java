package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BiM */
/* loaded from: classes6.dex */
public final class C24597BiM extends C1H4 {
    public FbUserSession A00;
    public EAB A01;
    public AbstractC26031CPa A02;
    public MigColorScheme A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        AbstractC22356AkH.A1R(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A03)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c2h4A0V.A00, false);
        MigColorScheme migColorScheme = this.A03;
        AbstractC22361AkM.A1O(migColorScheme, c93934aXA0X, false);
        C28261DSh.A03(c93934aXA0X, this, 85);
        if (this.A04) {
            c93934aXA0X.A2P();
        } else {
            c93934aXA0X.A2U(EnumC34121dP.A06);
            int i2 = AbstractC93944aY.A00;
            DBA dbaA02 = DBA.A02(c2h4A0V, 2132023080);
            dbaA02.A02 = migColorScheme;
            dbaA02.A04 = "TAG_RESTORE_SKIP";
            DBA.A06(dbaA02, c2h4A0V, 2132023080);
            DBA.A05(c93934aXA0X, dbaA02, this, 50);
        }
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132023079);
        CAZ cazA00 = CAZ.A00(COA.A0K, null);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132023078);
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132023077);
        DFG dfgA00 = DFG.A00(this, 97);
        AbstractC26031CPa abstractC26031CPa = this.A02;
        if (C24750yX.areEqual(abstractC26031CPa, C25681C3o.A00)) {
            i = 2132031792;
        } else if (C24750yX.areEqual(abstractC26031CPa, C25680C3n.A00)) {
            i = 2132023087;
        } else if (C24750yX.areEqual(abstractC26031CPa, C3p.A00)) {
            i = 2132031794;
        } else if (C24750yX.areEqual(abstractC26031CPa, C25679C3m.A00)) {
            i = 2132031790;
        } else {
            if (!(abstractC26031CPa instanceof C25678C3l)) {
                throw C18N.A16();
            }
            i = 2132031793;
        }
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, null, new BW6(null, BT7.A00(dfgA00, strA083, AbstractC480029j.A08(c2h4A0V, i), this, 98), null, cazA00, strA08, strA082, null, null, null, null, false, true), this.A03, this.A05), c41681s6, c2h4A0V, c29xA00);
    }
}
