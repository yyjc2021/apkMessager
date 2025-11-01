package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bed, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24366Bed extends C1H4 {
    public FbUserSession A00;
    public C26879Cl3 A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22356AkH.A1R(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(this.A02.BHB()), 2)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        MigColorScheme migColorScheme = this.A02;
        AbstractC22357AkI.A1M(migColorScheme, c93934aXA0h, false);
        AbstractC22353AkE.A1Q(migColorScheme, c93934aXA0h);
        C28261DSh.A03(c93934aXA0h, this, 141);
        int i = AbstractC93944aY.A00;
        DBA dbaA02 = DBA.A02(c2h4A0V, 2132029856);
        dbaA02.A02 = migColorScheme;
        dbaA02.A04 = "TAG_RESTORE_CANCEL";
        DBA.A06(dbaA02, c2h4A0V, 2132022298);
        DBA.A05(c93934aXA0h, dbaA02, this, 65);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0h);
        MigColorScheme migColorScheme2 = this.A02;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132022281);
        CAZ cazA00 = CAZ.A00(COA.A0K, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A24;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132022279);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        List listA1E = AbstractC93734aB.A1E(new BSR[]{BSR.A00(enumC34131dQ, c29v, c29t, strA082), BSR.A00(EnumC34131dQ.A7h, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132022280)), this.A03 ? BSR.A00(EnumC34131dQ.A5S, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132022282)) : null});
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132022278);
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, new BW5(new BT7(DFH.A01(this, 1), this.A03 ? DFH.A01(this, 2) : null, strA083, this.A03 ? AbstractC480029j.A08(c2h4A0V, 2132022299) : null), cazA00, null, null, strA08, listA1E, false, true), null, migColorScheme2, false), c41681s6, c2h4A0V, c29xA00);
    }
}
