package p000X;

import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IM8 extends C1H4 {
    public List A00;
    public Function1 A01;
    public Function1 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C120855mo c120855mo = (C120855mo) C2J4.A00(c479229a, C43728KkC.A00, new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43727KkB.A00);
        int iA05 = AbstractC165637oT.A05(c479229a, 116.0d);
        int iA052 = AbstractC165637oT.A05(c479229a, 132.0d);
        int iA053 = AbstractC165637oT.A05(c479229a, 72.0d);
        long jA0E = AbstractC165627oS.A0E();
        int iA02 = AbstractC165617oR.A02(c479229a, jA0E);
        long jA0H = AbstractC165627oS.A0H();
        int iA022 = AbstractC165617oR.A02(c479229a, jA0H);
        int iA023 = AbstractC165617oR.A02(c479229a, jA0H);
        int iA054 = AbstractC165637oT.A05(c479229a, 1.0d);
        int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A3y, null);
        float f = iA05 / iA053;
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A1G;
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, new C29113DnM(2, c479229a, enumC40032Iyw, null, null), new Object[]{enumC40032Iyw, null, null});
        C2JG c2jgA002 = C2JB.A00(c479229a, C43729KkD.A00);
        List list = (List) C2J4.A00(c479229a, new C43374KeM(c2jgA00, this, f, 6), new Object[0]);
        List list2 = (List) C2J4.A00(c479229a, new HZE(3, this, c2jgA00), new Object[0]);
        C37559Hss c37559Hss = new C37559Hss(c2jgA00, c2jgA002, c120855mo, this, list, list2, f, iA05, iA053, iA02, iA022, iA023);
        C4CK c4ck = (C4CK) C2J4.A00(c479229a, new C29109DnI(f, iA053, iA023, iA02), AbstractC22352AkD.A1a());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC44251wz enumC44251wz = EnumC44251wz.A03;
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        List list3 = this.A00;
        AnonymousClass655.A01(anonymousClass655A0Y, list3, C43964KoH.A00, C43982KoZ.A00(list, 29), new C44008Kp3(drawableA00, c120855mo, this, list, list2, f, iA02, iA053, iA022, iA023, iA052, iA03, iA054));
        c2h4A0V.A00(new C120995n2(c4fk, c4ck, null, c37559Hss, null, null, null, AnonymousClass657.A09(c41681s62, c77983jn, enumC44251wz, 0, 2147483646, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, c120855mo, null, null, null, null, null, null, false, false, null, 2, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
        String str = ((C40333JAc) list3.get(AbstractC165627oS.A08(c2jgA00))).A05;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0S;
        EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0A;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA0E);
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V.A00(new IQY(null, c29xA00, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, str, null, null, null, 0, 0, false));
        String str2 = ((C40333JAc) list3.get(AbstractC165627oS.A08(c2jgA00))).A02;
        if (str2 != null) {
            c2h4A0V.A00(new IQY(null, AbstractC165637oT.A0O(null, num, 12.0d, 0), enumC65342xb, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0f, c39687ItF, str2, null, null, null, 0, 0, false));
        }
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
