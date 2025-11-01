package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BkV */
/* loaded from: classes6.dex */
public final class C24730BkV extends C1H4 {
    public FbUserSession A00;
    public EAV A01;
    public C21D A02;
    public MigColorScheme A03;
    public ImmutableList A04;
    public Function0 A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c120995n2;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(migColorScheme));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2T(this.A03);
        c93934aXA05.A2S(2132030347);
        c93934aXA05.A2P();
        AbstractC22361AkM.A1I(c2h4A0V, c93934aXA05, C28261DSh.A00(this, 151), zA1b);
        if (this.A07) {
            c120995n2 = new C24936Bnp(null, EnumC45781zm.A02, migColorScheme, null);
        } else {
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
            C4GG c4ggA0e = C18N.A0e(this.A04);
            while (c4ggA0e.hasNext()) {
                C22614AoY c22614AoY = (C22614AoY) c4ggA0e.next();
                DNV dnv = new DNV(fbUserSession, anonymousClass655A0Y, AbstractC22359AkK.A0V(), this);
                AnonymousClass655.A00(new C25219BsW(fbUserSession, this.A01, c22614AoY, this.A02, dnv, this.A03, C0RG.A0C, -1), anonymousClass655A0Y, c22614AoY.A06, zA1b);
            }
            c120995n2 = new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b);
        }
        return AbstractC165607oQ.A0Y(c120995n2, c41681s6, c2h4A0V, c29xA0d);
    }
}
