package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bjc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24675Bjc extends C1H4 {
    public FbUserSession A00;
    public EAV A01;
    public C21D A02;
    public MigColorScheme A03;
    public ImmutableList A04;
    public Function0 A05;
    public Function1 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A03));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2T(this.A03);
        c93934aXA05.A2S(2132030347);
        c93934aXA05.A2Q();
        AbstractC22361AkM.A1I(c2h4A0V, c93934aXA05, C28261DSh.A00(this, 148), zA1b);
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A0Y, E3Z.A00(this, 12));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        AnonymousClass050 anonymousClass050 = c41681s63.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        C4GG c4ggA0e = C18N.A0e(this.A04);
        while (c4ggA0e.hasNext()) {
            C22614AoY c22614AoY = (C22614AoY) c4ggA0e.next();
            DNW dnw = new DNW(zA1b ? 1 : 0, fbUserSession, C272118f.A01(82512), this);
            c120905mt.A02(new C25219BsW(fbUserSession, this.A01, c22614AoY, this.A02, dnw, this.A03, C0RG.A0j, -1), c22614AoY.A06);
        }
        AbstractC165627oS.A1I(new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A06(c41681s63, c77983jn, AbstractC165617oR.A02(c2h4A0V2, jA04), z), c120905mt, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b), c41681s62, c2h4A0V2, c2h4A0V, c29xA0Y);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
