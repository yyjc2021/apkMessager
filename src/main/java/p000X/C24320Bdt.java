package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bdt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24320Bdt extends C1H4 {
    public FbUserSession A00;
    public C89744Gn A01;
    public C29X A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A03;
        C64X c64x = new C64X(migColorScheme.BHB());
        c64x.D3p(AbstractC165637oT.A05(c479229a, 24.0d));
        C29X c29x = this.A02;
        C61692qy c61692qyA0S = AbstractC165617oR.A0S(C0RG.A00, c64x);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61692qyA0S);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C79063lu c79063luA05 = C79053lt.A05(c41681s62);
        c79063luA05.A2R(this.A00);
        c79063luA05.A2Y(migColorScheme);
        c79063luA05.A2S(EnumC34141dR.A2f);
        c79063luA05.A2Q();
        c79063luA05.A28("android.widget.ImageView");
        c79063luA05.A2W(EnumC41021qm.A0D);
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s62, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c1287564uA0K.A08(anonymousClass277, migColorScheme.BHB());
        c1287564uA0K.A0A(anonymousClass277, 10);
        c1287564uA0K.A02(24.0f);
        c79063luA05.A1U(c1287564uA0K.A01());
        AbstractC22353AkE.A1P(c79063luA05, c2h4A0V, 2132021909);
        c79063luA05.A1a(this.A01);
        AbstractC22353AkE.A1L(c2h4A0V, c79063luA05);
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA0d);
    }
}
