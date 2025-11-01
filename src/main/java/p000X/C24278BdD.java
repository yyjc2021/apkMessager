package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;

/* renamed from: X.BdD */
/* loaded from: classes6.dex */
public final class C24278BdD extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public CharSequence A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorSchemeA00 = this.A01;
        if (migColorSchemeA00 == null) {
            migColorSchemeA00 = LightColorScheme.A00();
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0T = AbstractC165637oT.A0T(C61692qy.A01(AbstractC165637oT.A0J(AbstractC93754aD.A0S(num, 100.0f, 0), 36.0d, 0), num, true, 0), C0RG.A0u, true);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C24053BZa c24053BZaA05 = C25476BxE.A05(c2h4A0V.A00);
        c24053BZaA05.A2S(this.A00);
        c24053BZaA05.A0K();
        c24053BZaA05.A2T(this.A02);
        c24053BZaA05.A2P(C2IH.A06.textSizeSp);
        c24053BZaA05.A2R(C2I4.A03.A00(AbstractC480329m.A00(c2h4A0V)));
        c24053BZaA05.A2Q(migColorSchemeA00.BCT());
        c24053BZaA05.A0G();
        c24053BZaA05.A01.A00 = 1;
        AbstractC165617oR.A1H(c24053BZaA05, EnumC45451zD.A03);
        return AbstractC165617oR.A0J(c24053BZaA05.A2N(), c41681s6, c2h4A0V, c29xA0T);
    }
}
