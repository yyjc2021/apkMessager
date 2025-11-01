package p000X;

import com.facebook.orca.R;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IO3 extends C1H4 {
    public NG9 A00;
    public C57162hE A01;
    public C57162hE A02;
    public C57162hE A03;
    public String A04;
    public String A05;
    public String A06;
    public Function1 A07;
    public Function1 A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C43985Koc(this, 44));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, new C43985Koc(this, 46));
        Function1 function1A013 = AbstractC76923hg.A01(c479229a, new C43985Koc(this, 45));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        long jA0G = AbstractC165627oS.A0G();
        Integer num = C0RG.A04;
        C29X c29xA00 = C61682qx.A00(null, num, 1, jA0G);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        NG9 ng9 = this.A00;
        String strA08 = AbstractC480029j.A08(c2h4A0V3, R.string._name_removed__res_0x7f14009e);
        String str = this.A04;
        Function1 function1 = this.A07;
        C57162hE c57162hE = this.A01;
        C42140JyL c42140JyL = new C42140JyL();
        C42128Jy9 c42128Jy9 = new C42128Jy9();
        boolean z = this.A0D;
        String strA082 = AbstractC480029j.A08(c2h4A0V3, R.string._name_removed__res_0x7f1400e2);
        C43417Kf8 c43417Kf8 = C43417Kf8.A00;
        AbstractC22359AkK.A1H(new C38560IQb(c42128Jy9, c42140JyL, ng9, c57162hE, strA08, str, strA082, c43417Kf8, function1, function1A01, 255, 4, z, true, true), c41681s63, c2h4A0V3, c2h4A0V2);
        C29X c29xA0O = AbstractC165637oT.A0O(null, num, 16.0d, 1);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        long jA04 = AbstractC165617oR.A04();
        Integer num2 = C0RG.A01;
        C29X c29xA0O2 = AbstractC22361AkM.A0O(null, num2, 1);
        Integer num3 = C0RG.A0C;
        C29X c29xA0U = AbstractC22360AkL.A0U(c29xA0O2, num3, 1);
        Integer num4 = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(c29xA0U, num4, 1, jA04);
        C41681s6 c41681s64 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
        String strA083 = AbstractC480029j.A08(c2h4A0V5, R.string._name_removed__res_0x7f140085);
        String str2 = this.A06;
        Function1 function12 = this.A09;
        C57162hE c57162hE2 = this.A03;
        C42142JyN c42142JyN = new C42142JyN();
        AbstractC165627oS.A1I(new C38560IQb(new C42127Jy8(), c42142JyN, ng9, c57162hE2, strA083, str2, AbstractC480029j.A08(c2h4A0V5, R.string._name_removed__res_0x7f1400e1), c43417Kf8, function12, function1A012, 255, 4, this.A0F, false, true), c41681s64, c2h4A0V5, c2h4A0V4, c29xA002);
        C29X c29xA003 = C61682qx.A00(AbstractC22360AkL.A0U(AbstractC22361AkM.A0O(null, num2, 1), num3, 1), num4, 1, jA04);
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s64);
        String strA084 = AbstractC480029j.A08(c2h4A0V6, R.string._name_removed__res_0x7f140093);
        String str3 = this.A05;
        Function1 function13 = this.A08;
        C57162hE c57162hE3 = this.A02;
        C24750yX.A0G(str, 1);
        C42125Jy6 c42125Jy6 = new C42125Jy6();
        c42125Jy6.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(new C38560IQb(c42125Jy6, null, ng9, c57162hE3, strA084, str3, AbstractC480029j.A08(c2h4A0V6, R.string._name_removed__res_0x7f1400e0), c43417Kf8, function13, function1A013, 255, 4, this.A0E, false, true), c41681s64, c2h4A0V6, c2h4A0V4, c29xA003);
        AbstractC165627oS.A1I(C2H5.A0Y(c41681s63, c2h4A0V4, c29xA0O), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
