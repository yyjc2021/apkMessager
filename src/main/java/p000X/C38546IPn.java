package p000X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IPn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38546IPn extends C1H4 {
    public String A00;
    public String A01;
    public String A02;
    public Function0 A03;
    public Function0 A04;
    public boolean A05;

    private final C53C A05(Drawable drawable, InterfaceC881248q interfaceC881248q, String str) {
        float f = this.A05 ? 24.0f : 40.0f;
        C53E c53eA06 = C53C.A06(interfaceC881248q.AgU());
        c53eA06.A2T("MetaAISourceAttributionLinkComponent");
        c53eA06.A0p(f);
        c53eA06.A0a(f);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A07(drawable);
        c53gA0E.A01(InterfaceC84623wX.A01);
        ((HTF) c53gA0E).A05 = C53V.A05;
        ((HTF) c53gA0E).A04 = new JZA(1.0f, 1.0f, AbstractC42038JuL.A03(interfaceC881248q, EnumC40033Iyx.A04, null), true);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A00.A09 = str;
        return AbstractC165617oR.A0E(c53eA06);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29Y c29y;
        C1GB c1gbA2N;
        C24750yX.A0G(c479229a, 0);
        C0Es c0Es = C0Es.A00;
        C2JI.A00(c479229a, C43762Kkk.A01(this, 41), new Object[]{c0Es});
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43762Kkk.A01(c479229a, 42), new Object[]{c0Es});
        Integer num = C0RG.A0C;
        Function0 function0 = null;
        KKY kky = new KKY(num, null, 0.8f, 0.98f, false);
        Function0 function02 = this.A03;
        if (this.A05) {
            String str = this.A02;
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
            EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A09;
            EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A0H;
            C53C c53cA05 = A05(drawableA00, c479229a, this.A00);
            c29y = C29X.A02;
            long jA03 = AbstractC165617oR.A03();
            long jA0G = AbstractC165627oS.A0G();
            Integer num2 = C0RG.A04;
            c1gbA2N = new IR4(c53cA05, C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num2, 0, jA03), C0RG.A05, 0, jA0G), num2, 1, jA03), enumC40033Iyx, enumC40033Iyx3, enumC40033Iyx2, str, function0, function02, 1938);
        } else {
            int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A0H, null);
            long jA06 = AbstractC165617oR.A06();
            long jA04 = AbstractC165617oR.A04();
            C41681s6 c41681s6 = c479229a.A06;
            C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s6, true);
            AbstractC22361AkM.A1L(c479229a, c6g4A0O, iA03, jA06);
            AbstractC22360AkL.A1H(c479229a, c6g4A0O, jA04);
            c6g4A0O.A2P();
            c6g4A0O.A2R();
            c6g4A0O.A2Q();
            c6g4A0O.A2a(-1);
            c6g4A0O.A2g(true);
            c6g4A0O.A2h(true);
            c6g4A0O.A2e(false);
            c6g4A0O.A2f(false);
            c29y = C29X.A02;
            long jA0G2 = AbstractC165627oS.A0G();
            long jA0B = AbstractC165627oS.A0B();
            C29X c29xA0T = AbstractC22360AkL.A0T(null, 0, jA0G2);
            Integer num3 = C0RG.A07;
            C29X c29xA00 = C61682qx.A00(c29xA0T, num3, 0, jA0B);
            Integer num4 = C0RG.A04;
            C29X c29xA0U = AbstractC22360AkL.A0U(AbstractC22361AkM.A0I(C61682qx.A00(c29xA00, num4, 1, jA0G2)), num, 1);
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
            C28u c28u = C28u.FLEX_START;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            c2h4A0V.A00(A05(drawableA00, c2h4A0V, this.A00));
            C29X c29xA0O = AbstractC165637oT.A0O(AbstractC165637oT.A0O(null, num3, 4.0d, 0), num4, 6.0d, 1);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            String str2 = this.A02;
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0W;
            EnumC40033Iyx enumC40033Iyx4 = EnumC40033Iyx.A2Q;
            EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
            C39687ItF c39687ItF = C39687ItF.A00;
            c2h4A0V2.A00(new IQY(null, null, enumC65342xb, null, enumC40033Iyx4, enumC40028Iys, c39687ItF, str2, null, null, null, 2, 0, false));
            String str3 = this.A01;
            AbstractC165627oS.A1I(new IQY(null, null, enumC65342xb, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0i, c39687ItF, str3, null, null, null, 1, 0, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA0O);
            c6g4A0O.A2d(C2H5.A0m(c41681s6, c2h4A0V, c29xA0U, c28u, enumC49622Gn));
            c1gbA2N = c6g4A0O.A2N();
        }
        return AbstractC36435HSq.A16(c1gbA2N, c29y, kky, function02, null);
    }
}
