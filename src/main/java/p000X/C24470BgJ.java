package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BgJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24470BgJ extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public Function0 A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1);
        long jA04 = AbstractC165617oR.A04();
        Integer num = C0RG.A01;
        C29X c29xA00 = AbstractC120875mq.A00(AbstractC165637oT.A0Q(C61682qx.A00(c29xA01, num, 1, jA04), C0RG.A00, -16777216, 2), 0.7f);
        C41681s6 c41681s6 = c2h4A0V.A00;
        c2h4A0V.A00(AbstractC22358AkJ.A0U(new C196549Nx(), c29xA00, C2GL.A00(c41681s6)));
        FbUserSession fbUserSession = this.A00;
        AnonymousClass271 anonymousClass271A0T = C2H5.A0T(c41681s6, AbstractC165627oS.A0V(c41681s6));
        MigColorScheme migColorScheme = this.A01;
        DKT dkt = new DKT(this);
        long j = C24967BoK.A04;
        C18O.A1L(fbUserSession, 1, migColorScheme);
        C24967BoK c24967BoK = new C24967BoK();
        c24967BoK.A00 = fbUserSession;
        c24967BoK.A01 = anonymousClass271A0T;
        c24967BoK.A03 = migColorScheme;
        c24967BoK.A02 = dkt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24967BoK);
        C29X c29xA0O = AbstractC22361AkM.A0O(null, num, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2q(this.A02);
        c2heA05.A2Z();
        c2heA05.A2p(migColorScheme);
        c2heA05.A2n(EnumC84673wg.A0C);
        AbstractC93744aC.A1H(c2h4A0V2, c2heA05);
        C114035Wo c114035WoA06 = C114025Wn.A06(c41681s62);
        c114035WoA06.A2Q(fbUserSession);
        c114035WoA06.A2P(2132018963);
        c114035WoA06.A2R(migColorScheme);
        c114035WoA06.A01.A01 = DFG.A00(this, 33);
        c114035WoA06.A0s(16.0f);
        AbstractC22358AkJ.A1C(c114035WoA06.A2N(), c41681s6, c2h4A0V2, c2h4A0V, c29xA0O);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
