package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BnK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24905BnK extends C1H4 {
    public FbUserSession A00;
    public C27218Cqn A01;
    public MigColorScheme A02;

    private final C79053lt A05(FbUserSession fbUserSession, EnumC34141dR enumC34141dR, InterfaceC881248q interfaceC881248q, String str, Function0 function0) {
        C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, interfaceC881248q.AgU());
        c79063luA0f.A2Y(this.A02);
        c79063luA0f.A2L(str);
        c79063luA0f.A2W(EnumC84673wg.A03);
        c79063luA0f.A2S(enumC34141dR);
        c79063luA0f.A2P();
        C29Y c29y = C29X.A02;
        AbstractC22361AkM.A1D(c79063luA0f, AbstractC22361AkM.A0Q(C0RG.A0G, 0, AbstractC22357AkI.A05()), C0RG.A1G, C22557Anc.A01(function0, 1), 2);
        return c79063luA0f.A2O();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("buttons_fade_transition");
        c51932RwA0P.A01(0.0f);
        AbstractC165607oQ.A1R(c51932RwA0P, 500);
        C2S1.A00(c479229a, c51932RwA0P);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        c2h4A0V.A00(A05(fbUserSession, EnumC34141dR.A1u, c2h4A0V, AbstractC480029j.A08(c2h4A0V, 2132018952), new C22396Akw(this, 23)));
        c2h4A0V.A00(A05(fbUserSession, EnumC34141dR.A3l, c2h4A0V, AbstractC480029j.A08(c2h4A0V, 2132018958), new C22396Akw(this, 24)));
        return AbstractC22355AkG.A0K(A05(fbUserSession, EnumC34141dR.A0l, c2h4A0V, AbstractC480029j.A08(c2h4A0V, 2132018966), new C22396Akw(this, 25)), c41681s6, c2h4A0V);
    }
}
