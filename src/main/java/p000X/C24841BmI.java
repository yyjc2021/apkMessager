package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BmI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24841BmI extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public String A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C29960E3b.A00(this, 17));
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("TITLE_TRANSITION_KEY");
        c51932RwA0P.A01(0.0f);
        c51932RwA0P.A02(0.0f);
        AbstractC22358AkJ.A14(new C43511vg(), c479229a, c51932RwA0P, 250);
        boolean z = this.A0A;
        MigColorScheme migColorScheme = this.A01;
        int iAlR = z ? migColorScheme.AlR() : migColorScheme.Abf();
        int iBOc = migColorScheme.BOc();
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22360AkL.A0W(AbstractC165637oT.A0L(AbstractC165637oT.A0J(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iAlR), 2)), 68.0d, 0), AbstractC165607oQ.A0r(0, AbstractC165617oR.A06()), 0, AbstractC165627oS.A0G()), function1A01, 2), num, C29960E3b.A00(this, 16));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C29X c29xA0F = AbstractC22362AkN.A0F(null);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s62, c29xA0F, EnumC51922Rv.LOCAL, "TITLE_TRANSITION_KEY");
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V3, 0);
        c2heA0p.A2p(this.A01);
        c2heA0p.A2q(this.A02);
        c2heA0p.A2d();
        C29V c29v = C29V.A0A;
        c2heA0p.A2n(c29v);
        AbstractC93744aC.A1H(c2h4A0V3, c2heA0p);
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(C2H5.A0p(c41681s63, c2h4A0V3, enumC49622Gn), c41681s63, c2h4A0V2);
        C2HE c2heA0p2 = AbstractC165607oQ.A0p(c2h4A0P, 0);
        c2heA0p2.A2p(this.A01);
        c2heA0p2.A2q(this.A04);
        c2heA0p2.A2d();
        c2heA0p2.A2n(C29V.A0D);
        AbstractC93744aC.A1H(c2h4A0P, c2heA0p2);
        c2h4A0V2.A00(C2H5.A0p(c41681s63, c2h4A0P, enumC49622Gn));
        String str = this.A03;
        AnonymousClass271 anonymousClass271A0p = null;
        if (str.length() != 0) {
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
            C2HE c2heA0p3 = AbstractC165607oQ.A0p(c2h4A0V4, 0);
            c2heA0p3.A2p(this.A01);
            c2heA0p3.A2q(str);
            c2heA0p3.A2W();
            c2heA0p3.A2n(c29v);
            AbstractC93744aC.A1H(c2h4A0V4, c2heA0p3);
            anonymousClass271A0p = C2H5.A0p(c41681s63, c2h4A0V4, enumC49622Gn);
        }
        c2h4A0V2.A00(anonymousClass271A0p);
        c2h4A0V.A00(C2H5.A0G(c41681s62, c2h4A0V2, c29xA0X));
        if (this.A0C) {
            c2h4A0V.A00(new C9NP(fbUserSession, EnumC34131dQ.A1c, this.A07, 16.0f, 788529151, this.A0D ? migColorScheme.B98() : iBOc));
        }
        c2h4A0V.A00(new C9NP(fbUserSession, this.A0B ? EnumC34131dQ.A55 : EnumC34131dQ.A57, this.A06, 16.0f, 788529151, iBOc));
        return AbstractC165607oQ.A0c(new C9NP(fbUserSession, EnumC34131dQ.A2J, this.A05, 0.0f, migColorScheme.Ajk(), iBOc), c41681s6, c2h4A0V, c29xA0Y);
    }
}
