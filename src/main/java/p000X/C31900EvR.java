package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EvR */
/* loaded from: classes7.dex */
public final class C31900EvR extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public InterfaceC30146EAg A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA0Y = AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(C0RG.A0G, zA1b ? 1 : 0, jA0G), zA1b ? 1 : 0, jA0G);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        c2heA05.A2q(AbstractC480029j.A08(c2h4A00, 2132027263));
        c2heA05.A2Q();
        c2heA05.A2U();
        MigColorScheme migColorScheme = this.A03;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2a();
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c2h4A002.A00);
        c24067BZoA05.A2P(2132027266);
        c24067BZoA05.A2L("");
        c24067BZoA05.A2R(migColorScheme);
        c24067BZoA05.A0M();
        c24067BZoA05.A0a(48.0f);
        c24067BZoA05.A0h(128.0f);
        c24067BZoA05.A0s(20.0f);
        c24067BZoA05.A0r(8.0f);
        AbstractC165617oR.A1L(c24067BZoA05, new C29959E3a(this, 29));
        c2h4A002.A00(c24067BZoA05.A2N());
        c2h4A00.A00(C2H5.A0g(c41681s62, c2h4A002, null, null, null, null, null, enumC25949CKv, zA1b));
        C22978Aup c22978AupA05 = C22977Auo.A05(c41681s62);
        c22978AupA05.A2P(2132027371);
        c22978AupA05.A2L("");
        c22978AupA05.A2Q(migColorScheme);
        AbstractC165617oR.A1L(c22978AupA05, new C29959E3a(this, 30));
        return AbstractC165607oQ.A0Z(c22978AupA05.A2N(), c41681s6, c2h4A00, c29xA0Y);
    }
}
