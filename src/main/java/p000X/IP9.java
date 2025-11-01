package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IP9 extends C1H4 {
    public AnonymousClass473 A00;
    public C41782JnS A01;
    public Function1 A02;
    public boolean A03;

    public static final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q, EnumC40032Iyw enumC40032Iyw, String str, String str2) {
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_AROUND;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0G, 0, AbstractC22358AkJ.A07());
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2P;
        Drawable drawableA0A = AbstractC42038JuL.A0A(c2h4A0V, enumC40032Iyw, enumC40033Iyx);
        long jA0E = AbstractC165627oS.A0E();
        Integer num = C0RG.A00;
        C29X c29xA0O = AbstractC22362AkN.A0O(AbstractC165647oU.A0P(null, num, 0, jA0E), 12.0d, 0);
        C41681s6 c41681s6 = c2h4A0V.A00;
        AbstractC22363AkO.A0w(drawableA0A, c41681s6, c2h4A0V, c29xA0O, 0);
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0Y = AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0m(0, jA0B), 0, jA0B);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C28u c28u = C28u.FLEX_START;
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2Q;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A05;
        long jA03 = AbstractC165617oR.A03();
        C39688ItG c39688ItGA00 = C39688ItG.A00(jA03);
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        c2h4A0V3.A00(new IQY(null, null, enumC65342xb, null, enumC40033Iyx2, enumC40028Iys, c39688ItGA00, str, null, null, null, 2, 0, false));
        c2h4A0V2.A00(C2H5.A0j(c41681s62, c2h4A0V3, c29xA002, c28u));
        C29X c29xA003 = C61672qw.A00(null, num, 100.0f, 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V4.A00(new IQY(null, null, enumC65342xb, null, enumC40033Iyx, EnumC40028Iys.A0E, C39688ItG.A00(jA03), str2, null, null, null, 2, 0, false));
        c2h4A0V.A00(AbstractC22354AkF.A0Z(C2H5.A0j(c41681s62, c2h4A0V4, c29xA003, c28u), c41681s6, c2h4A0V2, c29xA0Y, enumC49622Gn));
        return C2H5.A0n(c41681s6AgU, c2h4A0V, c29xA00, enumC49622Gn);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        KAA kaaA01 = AbstractC41084Jbt.A01(c479229a, "android.permission.CAMERA", AbstractC76923hg.A01(c479229a, C43989Kok.A01(this, 33)));
        C50202Iy c50202Iy = C50202Iy.A01;
        C24750yX.A0C(c50202Iy);
        Drawable drawableA08 = AbstractC42038JuL.A08(c479229a, c50202Iy.A01(C2J0.A05));
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(257.0d);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(163.0d);
        Integer num2 = C0RG.A0C;
        C38525IOs c38525IOs = new C38525IOs(drawableA08, ImageView.ScaleType.CENTER_CROP, C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits2));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_AROUND;
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num3 = C0RG.A01;
        C29X c29xA003 = C61672qw.A00(c29xA002, num3, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c38525IOs, c41681s62);
        long jA05 = AbstractC165617oR.A05();
        Integer num4 = C0RG.A0I;
        C29X c29xA004 = C61682qx.A00(null, num4, 0, jA05);
        String strA08 = AbstractC480029j.A08(c2h4A0O, 2132025562);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0S;
        long jA03 = AbstractC165617oR.A03();
        C39688ItG c39688ItGA00 = C39688ItG.A00(jA03);
        EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
        c2h4A0O.A00(new IQY(null, c29xA004, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39688ItGA00, strA08, null, null, null, 0, 0, false));
        boolean z = this.A03;
        c2h4A0O.A00(z ? new IQY(null, C61682qx.A00(null, num4, 0, jA05), enumC65342xb, null, enumC40033Iyx, EnumC40028Iys.A0a, C39688ItG.A00(jA03), AbstractC480029j.A08(c2h4A0O, 2132025569), null, null, null, 0, 0, false) : null);
        c2h4A0O.A00(!z ? A05(c2h4A0O, EnumC40032Iyw.A2N, AbstractC480029j.A08(c2h4A0O, 2132025564), AbstractC480029j.A08(c2h4A0O, 2132025563)) : null);
        c2h4A0O.A00(!z ? A05(c2h4A0O, EnumC40032Iyw.A2F, AbstractC480029j.A08(c2h4A0O, 2132025568), AbstractC480029j.A08(c2h4A0O, 2132025567)) : null);
        c2h4A0V.A00(new C22828AsM(AbstractC22354AkF.A0Z(!z ? A05(c2h4A0O, EnumC40032Iyw.A0J, AbstractC480029j.A08(c2h4A0O, 2132025566), AbstractC480029j.A08(c2h4A0O, 2132025565)) : null, c41681s62, c2h4A0O, null, enumC49622Gn), null, null, null, null, null, jA04, jA04, false, true, false, false, true, true));
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_END;
        C29X c29xA0G = AbstractC22362AkN.A0G(C61672qw.A00(AbstractC22361AkM.A0M(null, AbstractC22355AkG.A0d(num3), num2, 0.0f, 1), num, 100.0f, 0), 24.0d, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA0g = AbstractC22362AkN.A0g(AbstractC22362AkN.A0b(C61682qx.A00(null, num4, 0, jA05), EnumC49692Gu.A06, C0RG.A0j, 0), C0RG.A0u, true);
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132025571);
        Context contextA00 = AbstractC480329m.A00(c2h4A0V2);
        C41782JnS c41782JnS = this.A01;
        CharSequence charSequenceExpandTemplate = TextUtils.expandTemplate(strA082, JGP.A00(c2h4A0V2, new HK9(contextA00, this, C43989Kok.A01(c2h4A0V2, 30), c41782JnS.A01, 18)), JGP.A00(c2h4A0V2, new HK9(AbstractC480329m.A00(c2h4A0V2), this, C43989Kok.A01(c2h4A0V2, 31), c41782JnS.A04, 18)), JGP.A00(c2h4A0V2, new HK9(AbstractC480329m.A00(c2h4A0V2), this, C43989Kok.A01(c2h4A0V2, 32), c41782JnS.A09, 18)));
        C24750yX.A0C(charSequenceExpandTemplate);
        c2h4A0V2.A00(new IQY(null, c29xA0g, enumC65342xb, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0i, C39688ItG.A00(jA03), charSequenceExpandTemplate, null, null, null, 0, 0, false));
        long jA0C = AbstractC36440HSv.A0C();
        Integer num5 = C0RG.A0G;
        C29X c29xA005 = C61682qx.A00(null, num5, 0, jA0C);
        long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(42.0d);
        C29X c29xA0M = AbstractC22361AkM.A0M(c29xA005, AbstractC165607oQ.A0s(num2, 0, jDoubleToRawLongBits3), num, 100.0f, 0);
        C29X c29xA0M2 = AbstractC22361AkM.A0M(AbstractC22362AkN.A0X(null, AbstractC165607oQ.A0s(num5, 0, jA0C), 0, AbstractC165617oR.A06()), AbstractC165607oQ.A0s(num2, 0, jDoubleToRawLongBits3), num, 100.0f, 0);
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2H;
        EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A2K;
        EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A0G;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA006 = new C29X(null, null).A00(C61682qx.A00(null, num5, 0, jA05));
        String strA083 = AbstractC480029j.A08(c2h4A0V3, 2132025560);
        C43752Kka c43752KkaA00 = C43752Kka.A00(kaaA01, this, 16);
        Integer numA0n = AbstractC36436HSr.A0n();
        c2h4A0V3.A00(new C38563IQe(c29xA006, null, enumC40033Iyx2, enumC40033Iyx3, null, null, enumC40028Iys2, strA083, num3, num, num, numA0n, numA0n, c43752KkaA00, true));
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(C2H5.A0n(c41681s63, c2h4A0V3, c29xA0M, enumC49622Gn), c41681s63, c2h4A0V2);
        c2h4A0P.A00(new C38563IQe(new C29X(null, null).A00(C61682qx.A00(null, num5, 0, jA05)), null, EnumC40033Iyx.A0e, enumC40033Iyx, enumC40033Iyx2, null, enumC40028Iys2, AbstractC480029j.A08(c2h4A0P, 2132025561), num3, num3, num, numA0n, numA0n, C43746KkU.A00(this, 16), true));
        return AbstractC22354AkF.A0Z(AbstractC22354AkF.A0Z(C2H5.A0n(c41681s63, c2h4A0P, c29xA0M2, enumC49622Gn), c41681s62, c2h4A0V2, c29xA0G, enumC49622Gn2), c41681s6, c2h4A0V, c29xA003, enumC49622Gn);
    }
}
