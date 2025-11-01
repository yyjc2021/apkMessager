package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bi6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24581Bi6 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public Function0 A03;
    public Function0 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A05;
        EnumC49622Gn enumC49622Gn = z ? EnumC49622Gn.SPACE_BETWEEN : EnumC49622Gn.FLEX_END;
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0P(AbstractC165607oQ.A0d(null, AbstractC22359AkK.A0n(C0RG.A01)), 16.0d, 0), C0RG.A09, this.A02, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (z) {
            FbUserSession fbUserSession = this.A00;
            C29X c29xA0W = AbstractC22360AkL.A0W(null, C22557Anc.A01(this, 0), 2);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c41681s63);
            MigColorScheme migColorScheme = this.A01;
            c79063luA0f.A2Y(migColorScheme);
            AbstractC22353AkE.A1P(c79063luA0f, c2h4A0V2, 2132018965);
            c79063luA0f.A2W(EnumC84673wg.A0B);
            c79063luA0f.A2S(EnumC34141dR.A3A);
            c79063luA0f.A2P();
            AbstractC22353AkE.A1L(c2h4A0V2, c79063luA0f);
            C2HE c2heA05 = C2H9.A05(c41681s63, 0);
            c2heA05.A2h(2132018965);
            c2heA05.A2W();
            c2heA05.A2p(migColorScheme);
            c2heA05.A2n(EnumC84673wg.A0C);
            AbstractC22359AkK.A1K(c2heA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0W);
        }
        C114035Wo c114035WoA06 = C114025Wn.A06(c2h4A0V.A00);
        c114035WoA06.A2Q(this.A00);
        c114035WoA06.A2P(2132018951);
        c114035WoA06.A2R(this.A01);
        c114035WoA06.A01.A01 = DFG.A00(this, 34);
        c2h4A0V.A00(c114035WoA06.A2N());
        return C2H5.A0n(c41681s6, c2h4A0V, c29xA01, enumC49622Gn);
    }
}
