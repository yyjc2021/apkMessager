package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bn3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24888Bn3 extends C1H4 {
    public final Function0 A00;
    public final FbUserSession A01;

    public C24888Bn3(FbUserSession fbUserSession, Function0 function0) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C271918d c271918dA0Q = AbstractC22358AkJ.A0Q(c41681s6, 66204);
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC22361AkM.A0Q(C0RG.A06, 0, AbstractC22357AkI.A0A()), C0RG.A00, 100.0f, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, false);
        AbstractC22363AkO.A1Q(c2heA0o, 2132023048);
        c2heA0o.A2p(AbstractC22354AkF.A0j(c271918dA0Q));
        c2heA0o.A2D(true);
        c2heA0o.A17(2132023048);
        c2heA0o.A0v(6.0f);
        c2heA0o.A2S();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0o);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorSchemeA0j = AbstractC22354AkF.A0j(c271918dA0Q);
        C23031Avk c23031Avk = new C23031Avk(6, fbUserSession, c2h4A0V, this);
        C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s62.A0C);
        AbstractC22354AkF.A1A(c0dkA0H, c2h4A0V, 2132023045);
        c0dkA0H.A04(AbstractC480029j.A08(c2h4A0V, 2132023047), "[learn_more_text]", new Object[]{c23031Avk}, 33);
        C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s62, false);
        AbstractC22358AkJ.A1P(c2heA0o2, c0dkA0H.A00());
        c2heA0o2.A2p(migColorSchemeA0j);
        c2heA0o2.A2D(true);
        c2heA0o2.A17(2132023049);
        c2heA0o2.A0v(6.0f);
        c2heA0o2.A2S();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0o2);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s62);
        c24067BZoA05.A2P(2132023046);
        c24067BZoA05.A2R(AbstractC22354AkF.A0j(c271918dA0Q));
        c24067BZoA05.A0v(6.0f);
        AbstractC165617oR.A1L(c24067BZoA05, C22383Akj.A0B(c2h4A0V, this, 3));
        c2h4A0V.A00(c24067BZoA05.A2N());
        return C2H5.A07(c41681s6, c2h4A0V, c29xA0Q);
    }
}
