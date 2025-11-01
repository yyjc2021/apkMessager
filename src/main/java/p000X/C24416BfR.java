package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BfR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24416BfR extends C1H4 {
    public FbUserSession A00;
    public C197359Ri A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66204);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C29X c29xA0Q = null;
        if (!this.A03) {
            C29Y c29y = C29X.A02;
            c29xA0Q = AbstractC22362AkN.A0Q(null, 40.0d, 0);
        }
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A02) {
            C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V);
            AbstractC165617oR.A16(c2ggA0K, EnumC34131dQ.A6c, c45761zkA0O);
            c2ggA0K.A2P(-1);
            AbstractC22357AkI.A1E(c2ggA0K);
            AbstractC165617oR.A17(c2ggA0K, c2h4A0V);
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, false);
        AbstractC22363AkO.A1Q(c2heA0o, 2132032077);
        c2heA0o.A2p(migColorSchemeA0d);
        c2heA0o.A2D(true);
        c2heA0o.A17(2132032077);
        c2heA0o.A0v(8.0f);
        c2heA0o.A2S();
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA0o, 0);
        c2heA0e.A2v(false);
        AbstractC22356AkH.A1N(c2heA0e, 2132032075);
        c2heA0e.A2p(migColorSchemeA0d);
        c2heA0e.A2D(true);
        c2heA0e.A17(2132032075);
        c2heA0e.A0v(8.0f);
        c2heA0e.A2S();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s62);
        c24067BZoA05.A2P(2132032076);
        c24067BZoA05.A2R(migColorSchemeA0d);
        c24067BZoA05.A0v(8.0f);
        return AbstractC165607oQ.A0a(C24067BZo.A06(DFI.A01(c2h4A0V, this, 55), c24067BZoA05), c41681s6, c2h4A0V, c29xA0Q);
    }
}
