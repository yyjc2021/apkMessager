package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IRO extends C1H4 {
    public AnonymousClass473 A00;
    public AbstractC189058vW A01;
    public KOQ A02;
    public C41780JnQ A03;
    public boolean A04;
    public boolean A05;
    public static final Integer A07 = C0RG.A01;
    public static final long A06 = Double.doubleToRawLongBits(600.0d);

    @NeverInline
    public IRO(AnonymousClass473 anonymousClass473, AbstractC189058vW abstractC189058vW, KOQ koq) {
        C18P.A1I(anonymousClass473, koq);
        this.A00 = anonymousClass473;
        this.A02 = koq;
        this.A03 = null;
        this.A01 = abstractC189058vW;
        this.A05 = false;
        this.A04 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C26T A05(InterfaceC881248q interfaceC881248q, IRO iro, Function0 function0, long j, boolean z) {
        C29Y c29y = C29X.A02;
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA0K = AbstractC165637oT.A0K(C61682qx.A00(null, C0RG.A06, 0, jA0G), AbstractC22353AkE.A0l(0, jA0G), 0, AbstractC22352AkD.A05(z ? 0 : 12));
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A0T;
        C41780JnQ c41780JnQ = iro.A03;
        C29X c29xA0f = AbstractC22362AkN.A0f(c29xA0K, C0RG.A00, AbstractC42038JuL.A03(interfaceC881248q, enumC40033Iyx, c41780JnQ != null ? c41780JnQ.A04 : null));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        KOQ koq = iro.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A15, 0, j);
        boolean z2 = iro.A05;
        C24750yX.A0G(koq, 1);
        INU inu = new INU();
        inu.A01 = koq;
        inu.A04 = false;
        inu.A03 = true;
        inu.A00 = c29xA00;
        inu.A05 = false;
        inu.A06 = z2;
        inu.A02 = function0;
        return AbstractC22358AkJ.A0S(inu, c41681s6AgU, c2h4A0V, c29xA0f);
    }

    public static final AnonymousClass271 A06(InterfaceC881248q interfaceC881248q, C29X c29x, IRO iro) {
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1d;
        C41780JnQ c41780JnQ = iro.A03;
        int iA03 = AbstractC42038JuL.A03(interfaceC881248q, enumC40033Iyx, c41780JnQ != null ? c41780JnQ.A04 : null);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num, new C480229l(iA03), 2);
        EnumC40025Iyp enumC40025Iyp = EnumC40025Iyp.A0R;
        long jA05 = AbstractC22352AkD.A05(AbstractC42038JuL.A0E(interfaceC881248q, enumC40025Iyp) ? 56 : 40);
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(C61682qx.A00(c29xA01, num2, 0, jA05), num2, 0.0f, 1);
        long jA0B = AbstractC165627oS.A0B();
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA00, C0RG.A07, 0, jA0B), C0RG.A1G, 0, jA0G);
        Integer num3 = C0RG.A02;
        C29X c29xA003 = C61682qx.A00(c29xA002, num3, 0, jA0G);
        Integer num4 = C0RG.A01;
        C29X c29xA0R = AbstractC165637oT.A0R(c29xA003, num4, 2, true);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6AgU, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        c1287564uA0K.A07(anonymousClass277, AbstractC42038JuL.A01(interfaceC881248q, EnumC40029Iyt.A0g));
        AbstractC42038JuL.A0D(c1287564uA0K, interfaceC881248q, anonymousClass277, EnumC40033Iyx.A1c, c41780JnQ != null ? c41780JnQ.A04 : null);
        C29X c29xA004 = C61692qy.A01(c29xA0R, num4, c1287564uA0K.A01(), 1).A00(c29x);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        if (AbstractC42038JuL.A0E(c2h4A0V, EnumC40025Iyp.A0S)) {
            EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0s;
            String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026377);
            EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A1e;
            C41780JnQ c41780JnQ2 = iro.A03;
            int iA032 = AbstractC42038JuL.A03(c2h4A0V, enumC40033Iyx2, c41780JnQ2 != null ? c41780JnQ2.A04 : null);
            int iA033 = AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A3f, c41780JnQ2 != null ? c41780JnQ2.A04 : null);
            C29X c29xA012 = C61692qy.A01(null, num, c28u, 1);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(38.0d);
            c2h4A0V.A00(new IQN(C61682qx.A00(C61682qx.A00(C61682qx.A00(c29xA012, num, 0, jDoubleToRawLongBits), num2, 0, jDoubleToRawLongBits), num3, 0, jA0G), enumC40032Iyw, null, Integer.valueOf(iA033), Integer.valueOf(iA032), strA08, null, 12, true));
        }
        C29X c29xA0O = AbstractC22361AkM.A0O(null, num4, 1);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        String strA0e = iro.A02.A01;
        if (strA0e.length() > 0) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String strValueOf = String.valueOf(strA0e.charAt(0));
            C24750yX.A0K(strValueOf, "null cannot be cast to non-null type java.lang.String");
            sbA0k.append((Object) AbstractC93754aD.A0t(strValueOf));
            strA0e = AnonymousClass001.A0e(AbstractC93734aB.A18(strA0e, 1), sbA0k);
        }
        String strA09 = AbstractC480029j.A09(c2h4A0V3, strA0e, 2132026467);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0Y;
        EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A1f;
        C28u c28u2 = C28u.FLEX_START;
        C29X c29xA013 = C61692qy.A01(null, num, c28u2, 1);
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V3.A00(new IQY(null, c29xA013, enumC65342xb, null, enumC40033Iyx3, enumC40028Iys, c39687ItF, strA09, null, null, null, 0, 0, false));
        if (AbstractC42038JuL.A0E(c2h4A0V3, enumC40025Iyp)) {
            c2h4A0V3.A00(new IQY(null, C61692qy.A01(null, num, c28u2, 1), enumC65342xb, null, EnumC40033Iyx.A1b, EnumC40028Iys.A0C, c39687ItF, AbstractC480029j.A08(c2h4A0V3, 2132026379), null, null, null, 0, 0, false));
        }
        AbstractC22359AkK.A1J(C2H5.A03(c41681s62, c2h4A0V3), c41681s6, c2h4A0V2, c2h4A0V, c29xA0O);
        if (AbstractC42038JuL.A0E(c2h4A0V, EnumC40025Iyp.A0T)) {
            EnumC40032Iyw enumC40032Iyw2 = EnumC40032Iyw.A0v;
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132026376);
            EnumC40033Iyx enumC40033Iyx4 = EnumC40033Iyx.A1e;
            C41780JnQ c41780JnQ3 = iro.A03;
            int iA034 = AbstractC42038JuL.A03(c2h4A0V, enumC40033Iyx4, c41780JnQ3 != null ? c41780JnQ3.A04 : null);
            int iA035 = AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A3f, c41780JnQ3 != null ? c41780JnQ3.A04 : null);
            C29X c29xA014 = C61692qy.A01(null, num, c28u, 1);
            EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A0i;
            c2h4A0V.A00(new IQN(AbstractC165637oT.A0O(AbstractC165637oT.A0O(c29xA014, num, AbstractC42038JuL.A01(c2h4A0V, enumC40029Iyt), 0), num2, AbstractC42038JuL.A01(c2h4A0V, enumC40029Iyt), 0), enumC40032Iyw2, null, Integer.valueOf(iA035), Integer.valueOf(iA034), strA082, C43754Kkc.A00(c2h4A0V, iro, 46), 12, true));
        }
        return C2H5.A0X(c41681s6AgU, c2h4A0V, c29xA004);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        return new C81573qV(null, new C36488HVg(this, 0));
    }
}
