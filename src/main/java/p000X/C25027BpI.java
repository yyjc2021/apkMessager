package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.BpI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25027BpI extends C1H4 {
    public final C37311jI A00;
    public final FbUserSession A01;
    public final C1GB A02;
    public final C29X A03;
    public final C29B A04;
    public final MigColorScheme A05;

    @NeverInline
    public C25027BpI(FbUserSession fbUserSession, C1GB c1gb, C29X c29x, C37311jI c37311jI, C29B c29b, MigColorScheme migColorScheme) {
        AbstractC22361AkM.A0y(1, fbUserSession, migColorScheme, c37311jI);
        this.A01 = fbUserSession;
        this.A02 = c1gb;
        this.A04 = c29b;
        this.A05 = migColorScheme;
        this.A00 = c37311jI;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1G, zA1b ? 1 : 0, AbstractC22359AkK.A08(EnumC45451zD.A05)).A00(this.A03);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C29B c29b = this.A04;
        MigColorScheme migColorScheme = this.A05;
        TriState triState = c29b.A00;
        TriState triState2 = TriState.YES;
        boolean zA1W = C18O.A1W(triState, triState2);
        c2h4A0V.A00(new C25064Bpt(fbUserSession, AbstractC165607oQ.A0b(new C22400Al0(20, this, c29b, zA1W)), null, AbstractC165637oT.A0U(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), c2h4A0V.A00.A0P(triState == triState2 ? 2132025947 : 2132025940), zA1b ? 1 : 0), migColorScheme, zA1W, true));
        return AbstractC165617oR.A0J(this.A02, c41681s6, c2h4A0V, c29xA00);
    }
}
