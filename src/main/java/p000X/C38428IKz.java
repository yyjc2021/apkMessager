package p000X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IKz */
/* loaded from: classes8.dex */
public final class C38428IKz extends C1H4 {
    public C41774JnK A00;
    public Function1 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43753Kkb.A00(this, c479229a, 44), AbstractC93744aC.A1a(false));
        float fA00 = AbstractC22358AkJ.A00(c479229a, C43743KkR.A00(c479229a, 45), new Object[0]);
        long jA04 = AbstractC165617oR.A04();
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0L(C61672qw.A00(c29xA0d, num2, 100.0f, 0), AbstractC165607oQ.A0r(0, AbstractC165627oS.A0G()), 0, AbstractC165627oS.A0B()), num, drawableA00, 2);
        long jA042 = AbstractC22352AkD.A04(fA00);
        C29X c29xA0U = AbstractC36439HSu.A0U(c29xA01, C0RG.A05, C37262Hm3.A00(c479229a, jA042));
        int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A3F, null);
        Integer numValueOf = Integer.valueOf(iA03);
        C41681s6 c41681s6 = c479229a.A06;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c479229a, anonymousClass277, numValueOf, iA03), anonymousClass277, jA04);
        c1287564uA0K.A04(AbstractC165617oR.A02(c479229a, jA042));
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(c29xA0U, num2, c1287564uA0K.A01(), 1), C43990Kol.A01(this, 20), 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA0r = AbstractC93744aC.A0r(this.A00.A06);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0J;
        c2h4A0V.A00(new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, enumC40028Iys, C39687ItF.A00, strA0r, null, null, null, 1, 0, false));
        return C2H5.A0N(c41681s6, c2h4A0V, c29xA0W, enumC49622Gn);
    }
}
