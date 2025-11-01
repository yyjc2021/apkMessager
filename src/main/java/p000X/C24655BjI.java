package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BjI */
/* loaded from: classes6.dex */
public final class C24655BjI extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public InterfaceC22548AnS A02;
    public C4H5 A03;
    public List A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        InterfaceC22548AnS interfaceC22548AnS = this.A02;
        C24750yX.A0G(interfaceC22548AnS, 1);
        C24091BaC c24091BaC = new C24091BaC();
        c24091BaC.A00 = interfaceC22548AnS;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24091BaC);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(AbstractC22362AkN.A0g(null, num, true), num, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190063));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        AnonymousClass655.A02(anonymousClass655A0Y, this.A04, C29943E2k.A00, new C22461Am1(this, 30));
        return AbstractC165617oR.A0H(new C120995n2(c4fk, null, null, null, null, c29xA00, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6A0N, c2h4A0V);
    }
}
