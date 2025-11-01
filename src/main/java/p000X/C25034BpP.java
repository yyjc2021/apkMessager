package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BpP */
/* loaded from: classes6.dex */
public final class C25034BpP extends C1H4 {
    public static final CallerContext A06 = CallerContext.A0B("WhatsAppNumberShareComponent");
    public Uri A00;
    public FbUserSession A01;
    public ThreadViewColorScheme A02;
    public String A03;
    public String A04;
    public Function0 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int i = this.A02.A00;
        C64X c64x = new C64X(i);
        c64x.D3p(20.0f);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        Integer num2 = C0RG.A00;
        C29X c29xA0P = AbstractC22362AkN.A0P(C61672qw.A00(c29xA0d, num2, 100.0f, 0), 8.0d, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c1287564uA0K.A08(anonymousClass277, i);
        c1287564uA0K.A07(anonymousClass277, 1.0f);
        C29X c29xA01 = C61692qy.A01(c29xA0P, num, c1287564uA0K.A01(), 1);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0N = AbstractC165637oT.A0N(C61672qw.A00(null, num, 1.0f, 1), AbstractC165607oQ.A0q(num2, 100.0f, 0), num2, c64x, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C53E c53eA06 = C53C.A06(c41681s63);
        c53eA06.A2P(this.A00);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A05 = C53U.A01(20.0f, 0.0f, 0.0f, 20.0f);
        AbstractC22352AkD.A1F(c53gA0E);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A0q(25.0f);
        c53eA06.A0k(1.0f);
        c53eA06.A2T(A06);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V2);
        FbUserSession fbUserSession = this.A01;
        C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0q(num, 1.0f, 1), num2, 100.0f, 0);
        long jA05 = AbstractC165617oR.A05();
        C29X c29xA0U = AbstractC22362AkN.A0U(c29xA0M, AbstractC165607oQ.A0s(C0RG.A1G, 0, jA05), 0, AbstractC165617oR.A03());
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA0I = AbstractC22362AkN.A0I(null, 4.0d, 0);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V4, 2132035536);
        MigColorScheme migColorScheme = this.A02.A0E;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2U();
        c2heA05.A2d();
        c2heA05.A2g(1);
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s63, c2h4A0V4, c2heA05, 0);
        c2heA0e.A2q(this.A04);
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2n(C29V.A0C);
        c2heA0e.A2b();
        c2heA0e.A2g(1);
        C2HE c2heA0e2 = AbstractC22360AkL.A0e(c41681s63, c2h4A0V4, c2heA0e, 0);
        c2heA0e2.A2q(this.A03);
        c2heA0e2.A2p(migColorScheme);
        c2heA0e2.A2V();
        c2heA0e2.A2b();
        c2heA0e2.A2g(1);
        AbstractC22361AkM.A1E(c41681s64, c2h4A0V4, c2h4A0V3, c29xA0I, c2heA0e2);
        C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c41681s63);
        c79063luA0f.A2Y(migColorScheme);
        c79063luA0f.A2S(EnumC34141dR.A15);
        c79063luA0f.A2Q();
        c79063luA0f.A2L("");
        c79063luA0f.A2V(EnumC45781zm.A0K);
        c79063luA0f.A2W(EnumC84673wg.A0B);
        AbstractC22356AkH.A1L(c79063luA0f, C22557Anc.A01(this, 38));
        AbstractC22353AkE.A1L(c2h4A0V3, c79063luA0f);
        AbstractC165627oS.A1H(C2H5.A0X(c41681s63, c2h4A0V3, c29xA0U), c41681s62, c2h4A0V2, c2h4A0V, c29xA0N);
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA01);
    }
}
