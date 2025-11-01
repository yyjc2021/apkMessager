package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bib */
/* loaded from: classes6.dex */
public final class C24612Bib extends C1H4 {
    public FbUserSession A00;
    public CKX A01;
    public C26924Cln A02;
    public C42261tN A03;
    public MigColorScheme A04;
    public List A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c120995n2;
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C29965E3g.A00(this, 4));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, C29965E3g.A00(this, 3));
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A04;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Q = AbstractC165647oU.A0Q(AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB)), C0RG.A01, num, 100.0f, 0);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C272118f.A01(68049);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2T(this.A04);
        c93934aXA05.A2S(2132025517);
        c93934aXA05.A2U(C34831en.A00() ? EnumC34121dP.A02 : EnumC34121dP.A05);
        C28261DSh.A03(c93934aXA05, this, 165);
        C28261DSh c28261DShA00 = C28261DSh.A00(this, 166);
        C93914aV c93914aV = c93934aXA05.A01;
        c93914aV.A07 = c28261DShA00;
        if (this.A01 != CKX.A0G) {
            C42261tN c42261tN = this.A03;
            c93914aV.A03 = c42261tN != null ? ((C4C0) c42261tN).A00 : null;
        }
        c93934aXA05.A2a(false);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        List list = this.A05;
        if (list.isEmpty()) {
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
            AbstractC165607oQ.A1S(c2heA0n, c2h4A0V, 2132025522);
            c2heA0n.A2d();
            c2heA0n.A2g(3);
            c2heA0n.A2R();
            c2heA0n.A2U();
            AbstractC165617oR.A1H(c2heA0n, EnumC45451zD.A03);
            c120995n2 = c2heA0n.A2N();
        } else {
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
            AnonymousClass655.A02(anonymousClass655A0Y, list, E09.A00, new C22608AoS(18, function1A01, this, function1A012));
            c120995n2 = new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
        }
        c2h4A0V.A00(c120995n2);
        return C2H5.A0N(c41681s6, c2h4A0V, c29xA0Q, enumC49622Gn);
    }
}
