package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BoZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24982BoZ extends C1H4 {
    public final MigColorScheme A00;
    public final Function0 A01;
    public final FbUserSession A02;
    public final C29X A03;
    public final InterfaceC36401HRb A04;

    public C24982BoZ(FbUserSession fbUserSession, C29X c29x, MigColorScheme migColorScheme, InterfaceC36401HRb interfaceC36401HRb, Function0 function0) {
        C18Q.A0W(fbUserSession, migColorScheme, interfaceC36401HRb);
        this.A02 = fbUserSession;
        this.A00 = migColorScheme;
        this.A04 = interfaceC36401HRb;
        this.A01 = function0;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A03;
        MigColorScheme migColorScheme = this.A00;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0a = AbstractC22362AkN.A0a(c29x, c61692qyA0t, num, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        InterfaceC36401HRb interfaceC36401HRb = this.A04;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s62, migColorScheme, false);
        c93934aXA0f.A2b(false);
        AbstractC22354AkF.A1W(c93934aXA0f, c2h4A0V, 2132020803);
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA0f, interfaceC36401HRb);
        C29X c29xA0I = AbstractC22362AkN.A0I(C61672qw.A00(null, C0RG.A01, 1.0f, 1), 12.0d, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s63, migColorScheme, 0);
        AbstractC165607oQ.A1S(c2heA0n, c2h4A0V2, 2132020804);
        c2heA0n.A2X();
        c2heA0n.A2U();
        c2heA0n.A0x(8.0f);
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s63, c2h4A0V2, migColorScheme, c2heA0n, 0);
        AbstractC165607oQ.A1S(c2heA0Y, c2h4A0V2, 2132020801);
        c2heA0Y.A2W();
        C29V c29v = C29V.A0B;
        c2heA0Y.A2n(c29v);
        AbstractC22361AkM.A1E(c41681s62, c2h4A0V2, c2h4A0V, c29xA0I, c2heA0Y);
        return AbstractC165607oQ.A0Y(new C25098BqR(null, c29v, DSI.A01(this, 2), EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132020802), "", null, null, true), c41681s6, c2h4A0V, c29xA0a);
    }
}
