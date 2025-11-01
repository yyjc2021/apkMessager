package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Evl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31919Evl extends C1H4 {
    public FbUserSession A00;
    public EAF A01;
    public MigColorScheme A02;
    public String A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C49302Fg c49302FgA2N = null;
        C29X c29xA00 = C61682qx.A00(AbstractC165607oQ.A0d(null, new C61692qy(num, new C480229l(iBHB), 2)), C0RG.A0C, 0, Double.doubleToRawLongBits(56.0d));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(C61692qy.A01(C61692qy.A01(AbstractC22362AkN.A0O(null, 6.0d, 0), num, AbstractC480029j.A06(c2h4A00, R.attr._name_removed__res_0x7f040bca), 2), C0RG.A0N, AbstractC480029j.A08(c2h4A00, 2132023188), 0), C0RG.A1G, new C29974E3p(24, this, c2h4A00), 2), C0RG.A01, "android.widget.Button", 0);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C49312Fh c49312FhA05 = C49302Fg.A05(c2h4A002.A00, 0);
        c49312FhA05.A2S(AbstractC22356AkH.A09(EnumC34131dQ.A0h, c45761zkA0K, migColorScheme));
        c49312FhA05.A0p(32.0f);
        c49312FhA05.A0a(32.0f);
        c49312FhA05.A0w(12.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
        c49312FhA05.A1s(anonymousClass277, 28.0f);
        c49312FhA05.A0v(14.0f);
        AbstractC165627oS.A1H(c49312FhA05.A2N(), c41681s62, c2h4A002, c2h4A00, c29xA01);
        EAF eaf = this.A01;
        String str = this.A03;
        C32041Ey1 c32041Ey1 = new C32041Ey1();
        C31835EuA c31835EuA = new C31835EuA(c32041Ey1, c41681s62, 0, 0);
        c31835EuA.A03 = new String[]{"initialSearchText", "listener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c31835EuA.A02 = bitSetA1D;
        c31835EuA.A01 = c32041Ey1;
        c31835EuA.A00 = c41681s62;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32041Ey1.A00 = eaf;
        bitSetA1D.set(1);
        c32041Ey1.A02 = str;
        bitSetA1D.set(0);
        c31835EuA.A0a(56.0f);
        c31835EuA.A0K();
        C18O.A13(c31835EuA, EnumC45451zD.A03, anonymousClass277);
        c31835EuA.A01.A01 = migColorScheme;
        c31835EuA.A27("omnipicker_search_bar_tag");
        c31835EuA.A2A("omnipicker_search_edittext");
        AbstractC88894Cm.A05(c31835EuA.A02, c31835EuA.A03, 2);
        c31835EuA.A0D();
        C32041Ey1 c32041Ey12 = c31835EuA.A01;
        C24750yX.A0C(c32041Ey12);
        c2h4A00.A00(c32041Ey12);
        if (this.A04) {
            C49312Fh c49312FhA052 = C49302Fg.A05(c41681s62, 0);
            c49312FhA052.A2S(AbstractC22356AkH.A09(EnumC34131dQ.A2J, c45761zkA0K, migColorScheme));
            c49312FhA052.A14(R.attr._name_removed__res_0x7f040bca);
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            c49312FhA052.A0z(AbstractC165607oQ.A02(enumC45451zD));
            AbstractC165617oR.A1J(c49312FhA052, enumC45451zD, anonymousClass277);
            AbstractC165617oR.A1L(c49312FhA052, new C29974E3p(23, this, c2h4A00));
            c49312FhA052.A17(2132029538);
            c49302FgA2N = c49312FhA052.A2N();
        }
        c2h4A00.A00(c49302FgA2N);
        return C3EC.A00(C2H5.A0W(c41681s6, c2h4A00, c29xA00), c41681s6, 4);
    }
}
