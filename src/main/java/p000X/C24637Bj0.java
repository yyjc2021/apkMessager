package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bj0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24637Bj0 extends C1H4 {
    public FbUserSession A00;
    public BQJ A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0K = AbstractC22362AkN.A0K(c29xA00, AbstractC165607oQ.A02(enumC45451zD), zA1b ? 1 : 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        BQJ bqj = this.A01;
        if (bqj.A02) {
            C29X c29xA0O = AbstractC22362AkN.A0O(C61672qw.A00(null, C0RG.A01, 1.0f, 1), AbstractC165607oQ.A02(enumC45451zD), zA1b ? 1 : 0);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSession, c2h4A0V3.A00);
            c24068BZpA06.A2P(2132033759);
            c24068BZpA06.A2R(this.A02);
            c24068BZpA06.A01.A05 = EnumC112645Ps.A03;
            AbstractC165617oR.A1L(c24068BZpA06, new C22819AsD(this, 46));
            C25458Bww c25458BwwA2N = c24068BZpA06.A2N();
            C24750yX.A0C(c25458BwwA2N);
            AbstractC165627oS.A1I(c25458BwwA2N, c41681s63, c2h4A0V3, c2h4A0V2, c29xA0O);
        }
        if (bqj.A04) {
            C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
            C41681s6 c41681s64 = c2h4A0V2.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
            C22824AsI c22824AsIA05 = C22825AsJ.A05(c2h4A0V4.A00);
            c22824AsIA05.A2Q(2132033760);
            c22824AsIA05.A2R(this.A02);
            c22824AsIA05.A01.A04 = EnumC112645Ps.A03;
            AbstractC165617oR.A1L(c22824AsIA05, new C22819AsD(this, 47));
            AbstractC165627oS.A1I(c22824AsIA05.A2N(), c41681s64, c2h4A0V4, c2h4A0V2, c29xA002);
        }
        if (bqj.A06) {
            C29X c29xA003 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
            C41681s6 c41681s65 = c2h4A0V2.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
            C22824AsI c22824AsIA052 = C22825AsJ.A05(c2h4A0V5.A00);
            c22824AsIA052.A2Q(2132033761);
            c22824AsIA052.A2R(this.A02);
            c22824AsIA052.A2M(this.A01.A05);
            c22824AsIA052.A01.A04 = EnumC112645Ps.A03;
            AbstractC165617oR.A1L(c22824AsIA052, new C22819AsD(this, 48));
            AbstractC165627oS.A1I(c22824AsIA052.A2N(), c41681s65, c2h4A0V5, c2h4A0V2, c29xA003);
        }
        return AbstractC165607oQ.A0Y(C2H5.A0b(c41681s62, c2h4A0V2, c29xA0K), c41681s6, c2h4A0V, c29xA0d);
    }
}
