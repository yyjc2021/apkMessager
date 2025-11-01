package p000X;

import com.meta.metaai.imagine.service.model.SpotlightItem;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes8.dex */
public final class IN9 extends C1H4 {
    public float A00;
    public C29X A01;
    public List A02;
    public Function0 A03;
    public Function2 A04;
    public Function3 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        long jA0C = AbstractC36439HSu.A0C(c479229a, C43743KkR.A00(c479229a, 41), AbstractC22352AkD.A1b(c479229a));
        C2JG c2jgA00 = C2JB.A00(c479229a, C43607KiD.A00);
        C120855mo c120855mo = (C120855mo) C2J4.A00(c479229a, C43608KiE.A00, new Object[0]);
        C37557Hsq c37557Hsq = new C37557Hsq(1, c2jgA00, c120855mo, this);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        float f = this.A00;
        long jA0B = AbstractC165627oS.A0B();
        int iA02 = AbstractC165617oR.A02(c2h4A0V, jA0B);
        long jA06 = AbstractC165617oR.A06();
        int iA022 = AbstractC165617oR.A02(c2h4A0V, jA06);
        C0CN c0cn = new C0CN();
        c0cn.element = (AbstractC36439HSu.A09(c2h4A0V) - (iA02 * 2)) - iA022;
        int iA023 = AbstractC165617oR.A02(c2h4A0V, jA06);
        float f2 = c0cn.element / f;
        List list = this.A02;
        if (list.size() < 2) {
            c0cn.element += iA022;
        }
        EnumC44251wz enumC44251wz = EnumC44251wz.A03;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(AbstractC36438HSt.A0i(AbstractC165637oT.A0P(null, C0RG.A00, 0), 0, ((int) f2) | 9221401712017801216L), C0RG.A03, 0, iA023 | 9221401712017801216L);
        int i = 0;
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA0B);
        C2H6 c2h6A0f2 = AbstractC22352AkD.A0f(jA0B);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            SpotlightItem spotlightItem = (SpotlightItem) obj;
            AnonymousClass655.A03(anonymousClass655A0Y, spotlightItem, C43990Kol.A01(spotlightItem, 19), C43987Koe.A00(c2jgA00, spotlightItem, 15), C43921KnV.A00, new C44002Kox(c2jgA00, this, spotlightItem, c0cn, iA02, i, jA0C));
            i = i2;
        }
        c2h4A0V.A00(new C120995n2(c4fk, null, null, c37557Hsq, null, c29xA00, null, AnonymousClass657.A09(c41681s62, c77983jn, enumC44251wz, 0, Integer.MAX_VALUE, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, c120855mo, null, c2h6A0f, c2h6A0f2, null, null, null, false, false, null, 2, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026468);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0y;
        return AbstractC165607oQ.A0Y(new IQY(null, AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A0G, 0, jA06), AbstractC22353AkE.A0m(0, AbstractC165617oR.A05()), 0, AbstractC165627oS.A0G()), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, enumC40028Iys, C39687ItF.A00, strA08, null, null, null, 0, 0, false), c41681s6, c2h4A0V, c29x);
    }
}
