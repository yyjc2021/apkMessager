package p000X;

import android.text.style.ClickableSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Beb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24364Beb extends C1H4 {
    public ClickableSpan A00;
    public FbUserSession A01;
    public C26876Cl0 A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(69450);
        MigColorScheme migColorScheme = this.A03;
        C41681s6 c41681s6 = c479229a.A06;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, false);
        MigColorScheme migColorScheme2 = this.A03;
        c93934aXA0X.A2T(migColorScheme2);
        c93934aXA0X.A2a(false);
        C28261DSh.A02(migColorScheme2, c93934aXA0X, this, 138);
        int i = AbstractC93944aY.A00;
        DBA dba = new DBA("");
        DBA.A06(dba, c479229a, 2132031489);
        dba.A0B(this.A03);
        DBA.A05(c93934aXA0X, dba, this, 64);
        C93914aV c93914aVA2N = c93934aXA0X.A2N();
        C29970E3l c29970E3l = new C29970E3l(39, c273418wA00, this);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0T = AbstractC22362AkN.A0T(null, AbstractC165607oQ.A0t(num, c28u, 1), 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        long jA052 = C18O.A05(enumC45451zD);
        C29X c29xA00 = C61682qx.A00(c29xA0T, C0RG.A0G, 0, jA05);
        Integer num2 = C0RG.A0D;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jA052);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c2h4A0V.A00);
        c22824AsIA05.A2Q(2132031763);
        c22824AsIA05.A2L("");
        c22824AsIA05.A2R(this.A03);
        c22824AsIA05.A1o(c28u);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        AbstractC93744aC.A1E(c22824AsIA05, enumC45451zD2);
        AbstractC165617oR.A1L(c22824AsIA05, E3Y.A00(this, 32));
        c22824AsIA05.A27("EncryptedBackupsResetYourRecoveryCodeComponent-enterNewRecoveryCode");
        c2h4A0V.A00(c22824AsIA05.A2N());
        MigColorScheme migColorScheme3 = this.A03;
        return D0V.A00(c93914aVA2N, AbstractC165607oQ.A0a(new C25040BpV(AbstractC165607oQ.A0b(E3Y.A00(this, 33)), AbstractC22363AkO.A0K(AbstractC165637oT.A0T(C61692qy.A01(null, num, c28u, 1), num2, "EncryptedBackupsResetYourRecoveryCodeComponent-cantResetRecoveryCode"), enumC45451zD2, 0), EnumC94054aj.A02, migColorScheme3, AbstractC480029j.A08(c2h4A0V, 2132031764), "", true), c41681s6, c2h4A0V, c29xA002), c479229a, migColorScheme, c29970E3l);
    }
}
