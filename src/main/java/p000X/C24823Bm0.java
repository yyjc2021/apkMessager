package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bm0 */
/* loaded from: classes6.dex */
public final class C24823Bm0 extends C1H4 {
    public FbUserSession A00;
    public C273418w A01;
    public C89744Gn A02;
    public CJ5 A03;
    public CJZ A04;
    public MigColorScheme A05;
    public ImmutableList A06;
    public String A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;
    public boolean A0B;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1H4 c120995n2;
        C24750yX.A0G(c479229a, 0);
        CJ5 cj5 = this.A03;
        CJ5 cj52 = CJ5.A02;
        if (cj5 == cj52) {
            ((C27571Cxp) C273418w.A0D(this.A01)).A01(C2KS.A0M, this.A04);
        }
        AbstractC76923hg.A01(c479229a, new C22538AnI(31, c479229a, this));
        C03G c03gA0x = AbstractC22352AkD.A0x();
        c03gA0x.element = "";
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, 0), 100.0f, 0);
        MigColorScheme migColorScheme = this.A05;
        C29X c29xA0f = AbstractC22362AkN.A0f(c29xA0S, num, migColorScheme.BHB());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C89744Gn c89744Gn = this.A02;
        Function0 function0 = this.A08;
        AbstractC93764aE.A0k(1, fbUserSession, c89744Gn, function0);
        C24750yX.A0G(cj5, 5);
        C24547BhY c24547BhY = new C24547BhY();
        c24547BhY.A00 = fbUserSession;
        c24547BhY.A03 = migColorScheme;
        c24547BhY.A01 = c89744Gn;
        c24547BhY.A04 = function0;
        c24547BhY.A02 = cj5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24547BhY);
        if (this.A0B) {
            c120995n2 = new C24936Bnp(AbstractC22362AkN.A0J(null, AbstractC22352AkD.A00(EnumC45451zD.A07), 0), EnumC45781zm.A02, migColorScheme, null);
        } else {
            ImmutableList immutableList = this.A06;
            if (immutableList.isEmpty()) {
                C24133Bas c24133Bas = new C24133Bas();
                c24133Bas.A00 = fbUserSession;
                c24133Bas.A01 = migColorScheme;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c120995n2 = c24133Bas;
            } else {
                C29X c29xA00 = C61682qx.A00(AbstractC22362AkN.A0K(null, AbstractC165607oQ.A00(), 0), C0RG.A02, 1, AbstractC22359AkK.A08(EnumC45451zD.A04));
                long jA04 = AbstractC165617oR.A04();
                C4FK c4fk = C120885mr.A0S;
                C41681s6 c41681s62 = c2h4A0V.A00;
                AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z = anonymousClass050.A0Y;
                AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
                if (cj5 == cj52) {
                    String str = this.A07;
                    CJZ cjz = this.A04;
                    AbstractC22360AkL.A1O(str, cjz);
                    C24545BhW c24545BhW = new C24545BhW();
                    c24545BhW.A00 = fbUserSession;
                    c24545BhW.A03 = migColorScheme;
                    c24545BhW.A04 = str;
                    c24545BhW.A02 = cjz;
                    c24545BhW.A01 = C273318u.A00(83149);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AnonymousClass655.A00(c24545BhW, anonymousClass655A0Y, null, false);
                }
                if (!immutableList.isEmpty() && cj5 == cj52) {
                    String strA08 = AbstractC480029j.A08(anonymousClass655A0Y, 2132030408);
                    C29T c29t = C29T.A03;
                    C24421BfW c24421BfW = new C24421BfW();
                    c24421BfW.A00 = fbUserSession;
                    c24421BfW.A02 = migColorScheme;
                    c24421BfW.A03 = strA08;
                    c24421BfW.A01 = c29t;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AnonymousClass655.A00(c24421BfW, anonymousClass655A0Y, null, false);
                }
                AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A11(immutableList), E1N.A00, new C22449Alp(12, c03gA0x, this));
                c120995n2 = new C120995n2(c4fk, null, null, null, null, c29xA00, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
            }
        }
        return AbstractC165607oQ.A0Y(c120995n2, c41681s6, c2h4A0V, c29xA0f);
    }
}
