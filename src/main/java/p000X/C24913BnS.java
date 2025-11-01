package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import redex.C$StoreFenceHelper;

/* renamed from: X.BnS */
/* loaded from: classes6.dex */
public final class C24913BnS extends C1H4 {
    public FbUserSession A00;
    public C80113nm A01;
    public boolean A02;

    public C24913BnS(FbUserSession fbUserSession, C80113nm c80113nm) {
        C24750yX.A0H(fbUserSession, 1, c80113nm);
        this.A00 = fbUserSession;
        this.A01 = c80113nm;
        this.A02 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29456Dsv.A00);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66204);
        C29X c29xA0P = AbstractC22361AkM.A0P(C61672qw.A00(AbstractC22362AkN.A0E(), C0RG.A01, 1.0f, 1), new C22667ApT(21, c479229a, this, c2jgA00));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        if (this.A02) {
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C2GG c2ggA05 = C2GF.A05(c41681s62);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A5g, c45761zkA0O);
            c2ggA05.A2P(-1);
            AbstractC22357AkI.A1E(c2ggA05);
            c1gbA2N = AbstractC22352AkD.A0E(c2ggA05);
        } else {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
            c49312FhA05.A2R(C01892.screen_sharing_illustration_dark);
            c1gbA2N = c49312FhA05.A2N();
        }
        c2h4A0V.A00(c1gbA2N);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, false);
        c2heA0o.A2p(migColorSchemeA0d);
        c2heA0o.A2h(2132032189);
        c2heA0o.A2b();
        c2heA0o.A2U();
        c2heA0o.A2Q();
        AbstractC165617oR.A1J(c2heA0o, EnumC45451zD.A05, AnonymousClass277.ALL);
        c2heA0o.A2D(true);
        c2heA0o.A2I(true);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0o);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA0P);
    }
}
