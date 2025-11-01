package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IRF extends C1H4 {
    public C29X A00;
    public AnonymousClass473 A01;
    public C41916Jrg A02;
    public KNV A03;
    public Function1 A04;
    public C4D0 A05;

    public static final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q, long j, long j2, boolean z, boolean z2) {
        EnumC40033Iyx enumC40033Iyx;
        Integer num;
        Integer num2;
        long jA0B;
        Integer num3;
        C1GB c1gbA0e;
        C1GB c1gbA0e2;
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        if (z) {
            C29Y c29y = C29X.A02;
            num = C0RG.A00;
            C29X c29xA00 = C61682qx.A00(null, num, 0, j);
            num2 = C0RG.A0C;
            C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, j);
            jA0B = AbstractC165627oS.A0B();
            num3 = C0RG.A0G;
            C29X c29xA003 = C61682qx.A00(c29xA002, num3, 0, jA0B);
            enumC40033Iyx = EnumC40033Iyx.A2G;
            c1gbA0e = A06(c2h4A0V, c29xA003, C61682qx.A00(C61682qx.A00(null, num, 0, j2), num2, 0, j2), EnumC40032Iyw.A0i, enumC40033Iyx);
        } else {
            C50202Iy c50202Iy = C50202Iy.A01;
            C24750yX.A0C(c50202Iy);
            int iA01 = c50202Iy.A01(C2J0.A08);
            enumC40033Iyx = EnumC40033Iyx.A2G;
            Drawable drawableMutate = AbstractC42038JuL.A08(c2h4A0V, iA01).mutate();
            AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawableMutate, AbstractC42038JuL.A03(c2h4A0V, enumC40033Iyx, null));
            C29Y c29y2 = C29X.A02;
            num = C0RG.A00;
            C29X c29xA004 = C61682qx.A00(null, num, 0, j);
            num2 = C0RG.A0C;
            C29X c29xA005 = C61682qx.A00(c29xA004, num2, 0, j);
            jA0B = AbstractC165627oS.A0B();
            num3 = C0RG.A0G;
            c1gbA0e = AbstractC22354AkF.A0e(C61682qx.A00(c29xA005, num3, 0, jA0B), AbstractC165637oT.A0X(drawableMutate, c2h4A0V.A00));
        }
        c2h4A0V.A00(c1gbA0e);
        if (z2) {
            c1gbA0e2 = A06(c2h4A0V, C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num, 0, j), num2, 0, j), num3, 0, jA0B), C61682qx.A00(C61682qx.A00(null, num, 0, j2), num2, 0, j2), EnumC40032Iyw.A0i, enumC40033Iyx);
        } else {
            C50202Iy c50202Iy2 = C50202Iy.A01;
            C24750yX.A0C(c50202Iy2);
            Drawable drawableMutate2 = AbstractC42038JuL.A08(c2h4A0V, c50202Iy2.A01(C2J0.A09)).mutate();
            AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawableMutate2, AbstractC42038JuL.A03(c2h4A0V, enumC40033Iyx, null));
            c1gbA0e2 = AbstractC22354AkF.A0e(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num, 0, j), num2, 0, j), num3, 0, jA0B), AbstractC165637oT.A0X(drawableMutate2, c2h4A0V.A00));
        }
        return AbstractC22355AkG.A0K(c1gbA0e2, c41681s6AgU, c2h4A0V);
    }

    public static final AnonymousClass271 A06(InterfaceC881248q interfaceC881248q, C29X c29x, C29X c29x2, EnumC40032Iyw enumC40032Iyw, EnumC40033Iyx enumC40033Iyx) {
        C49302Fg c49302FgA0e = AbstractC22354AkF.A0e(c29x2, AbstractC165637oT.A0X(AbstractC42038JuL.A09(interfaceC881248q, enumC40032Iyw, null, AbstractC22354AkF.A0r()), interfaceC881248q.AgU()));
        int iA03 = AbstractC42038JuL.A03(interfaceC881248q, enumC40033Iyx, null);
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        gradientDrawableA0c.setShape(1);
        gradientDrawableA0c.setColor(iA03);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = c29x.A00(AbstractC165637oT.A0V(C0RG.A00, gradientDrawableA0c, 2));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        return C2H5.A0Z(c41681s6AgU, AbstractC22360AkL.A0O(c49302FgA0e, c41681s6AgU), c29xA00);
    }

    public static final AnonymousClass271 A07(InterfaceC881248q interfaceC881248q, C29X c29x, EnumC40032Iyw enumC40032Iyw, long j, long j2) {
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(c29x, num, 0, j);
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C80U.A00(AbstractC22362AkN.A0R(c29xA00, AbstractC165607oQ.A0s(num2, 0, j)), C0RG.A1O, AbstractC165627oS.A0F());
        C49302Fg c49302FgA0e = AbstractC22354AkF.A0e(C61682qx.A00(C61682qx.A00(null, num, 0, j2), num2, 0, j2), AbstractC165637oT.A0X(AbstractC42038JuL.A0A(interfaceC881248q, enumC40032Iyw, EnumC40033Iyx.A2G), interfaceC881248q.AgU()));
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        gradientDrawableA0c.setShape(1);
        gradientDrawableA0c.setColor(-1);
        C29Y c29y = C29X.A02;
        C29X c29xA003 = c29xA002.A00(AbstractC165637oT.A0V(num, gradientDrawableA0c, 2));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        return C2H5.A0Z(c41681s6AgU, AbstractC22360AkL.A0O(c49302FgA0e, c41681s6AgU), c29xA003);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x032f  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        C2H4 c2h4;
        long j;
        boolean z;
        boolean z2;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43621KiR.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C43620KiQ.A00);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, C43619KiP.A00);
        Object objA00 = C2J4.A00(c479229a, C43752Kka.A00(c479229a, this, 23), new Object[0]);
        C0Es c0Es = C0Es.A00;
        C2JI.A00(c479229a, new C22534AnD(42, c1075453gA002, objA00, c479229a, this, c1075453gA00), new Object[]{c0Es});
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43746KkU.A00(c479229a, 27), new Object[]{EnumC39812IvJ.A03});
        KNV knv = this.A03;
        InterfaceC44175KsJ interfaceC44175KsJ = knv.A00;
        InterfaceC44178KsM interfaceC44178KsM = knv.A01;
        boolean z3 = interfaceC44178KsM instanceof C42831KNc;
        Boolean bool = (Boolean) c2jgA00.A00();
        boolean zBooleanValue = bool.booleanValue();
        C2JI.A00(c479229a, new HTQ(this, interfaceC44178KsM, interfaceC44175KsJ, objA00, c2jgA00, 1, zBooleanValue, z3), new Object[]{interfaceC44175KsJ, interfaceC44178KsM, Boolean.valueOf(z3), this.A04, bool});
        C2JI.A00(c479229a, new C22431AlV(27, objA00, c2jgA00, zBooleanValue), new Object[]{c0Es});
        long jA05 = AbstractC42038JuL.A05(c479229a, EnumC40029Iyt.A0l);
        long jA052 = AbstractC42038JuL.A05(c479229a, EnumC40029Iyt.A0k);
        C42836KNh c42836KNh = C42836KNh.A00;
        float f = C24750yX.areEqual(interfaceC44178KsM, c42836KNh) ? 0.0f : 1.0f;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC93754aD.A0S(num, 100.0f, 0);
        Integer num2 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(c29xA0S, num2, 1.0f, 1), num2, C2GD.ABSOLUTE, 1);
        long jA0E = AbstractC165627oS.A0E();
        C1GB c25269BtP = null;
        C29X c29xA0M = AbstractC22361AkM.A0M(C61682qx.A00(null, C0RG.A0H, 0, jA0E), AbstractC165607oQ.A0q(num, 85.0f, 0), num2, 1.0f, 1);
        C29X c29x = this.A00;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(num, 100.0f, 0);
        if (c29x == c29y) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61672qwA0q);
        Integer num3 = C0RG.A01;
        C29X c29xA0d2 = AbstractC165607oQ.A0d(c29xA0d, AbstractC165607oQ.A0q(num3, 100.0f, 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA00 = AbstractC120875mq.A00(AbstractC165647oU.A0Q(null, num, num3, 100.0f, 0), f);
        int iA04 = AbstractC93754aD.A04(c1075453gA002, c1075453gA00, 1);
        IRV irv = new IRV();
        irv.A00 = c1075453gA002;
        irv.A01 = c1075453gA00;
        irv.A02 = c29xA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(irv);
        if (C24750yX.areEqual(interfaceC44178KsM, c42836KNh)) {
            AbstractC22355AkG.A1K(c2h4A0V2.A00, c2h4A0V2, AbstractC165637oT.A0Q(c29xA01, num, -2135048771, iA04));
        }
        c2h4A0V2.A00(new C25272BtS(c29xA01, C43987Koe.A00(interfaceC44175KsJ, c2h4A0V2, 18)));
        boolean z4 = interfaceC44175KsJ instanceof KND;
        if (z4) {
            KND knd = (KND) interfaceC44175KsJ;
            if (!knd.A00) {
                c2h4A0V2.A00(A07(c2h4A0V2, C61672qw.A00(C61672qw.A00(null, C0RG.A15, 40.0f, 1), C0RG.A02, -5.0f, 1), EnumC40032Iyw.A0V, jA05, jA052));
            }
            if (!knd.A01) {
                c2h4A0V2.A00(A07(c2h4A0V2, C61672qw.A00(C61672qw.A00(null, C0RG.A15, 40.0f, 1), C0RG.A03, -5.0f, 1), EnumC40032Iyw.A0X, jA05, jA052));
            }
        }
        AbstractC22353AkE.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA0M);
        long jA0B = AbstractC165627oS.A0B();
        Integer num4 = C0RG.A0G;
        C29X c29xA002 = C61682qx.A00(null, num4, 0, jA0B);
        Integer num5 = C0RG.A0D;
        C29X c29xA003 = C61682qx.A00(c29xA002, num5, 0, jA0B);
        boolean z5 = interfaceC44175KsJ instanceof KNE;
        if (z5 && ((interfaceC44178KsM instanceof C42834KNf) || (interfaceC44178KsM instanceof C42831KNc) || (interfaceC44178KsM instanceof C42832KNd) || (interfaceC44178KsM instanceof C42833KNe) || (interfaceC44178KsM instanceof C42838KNj))) {
            i = 2132025555;
        } else if (interfaceC44175KsJ instanceof KNI) {
            i = 2132025624;
        } else if (z4) {
            KND knd2 = (KND) interfaceC44175KsJ;
            if (!knd2.A00 || !knd2.A01) {
                if (interfaceC44175KsJ instanceof KNG) {
                    i = 2132025613;
                } else if (z4 && ((interfaceC44178KsM instanceof C42834KNf) || (interfaceC44178KsM instanceof C42831KNc) || (interfaceC44178KsM instanceof C42832KNd) || (interfaceC44178KsM instanceof C42833KNe))) {
                    KND knd3 = (KND) interfaceC44175KsJ;
                    i = knd3.A00 ? 2132025623 : knd3.A01 ? 2132025622 : 2132025594;
                } else if (interfaceC44178KsM instanceof C42837KNi) {
                    i = 2132025596;
                } else if (interfaceC44178KsM instanceof C42839KNk) {
                    i = 2132025599;
                } else if (interfaceC44178KsM instanceof C42840KNl) {
                    i = 2132025600;
                } else if (interfaceC44178KsM instanceof C42835KNg) {
                    i = 2132025595;
                } else {
                    i = 2132025597;
                    if (interfaceC44178KsM instanceof C42841KNm) {
                        i = 2132025625;
                    }
                }
            }
        }
        String strA08 = AbstractC480029j.A08(c2h4A0V, i);
        EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0R;
        long jA03 = AbstractC165617oR.A03();
        c2h4A0V.A00(new IQY(null, c29xA003, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, C39688ItG.A00(jA03), strA08, null, null, null, 0, 0, false));
        boolean z6 = interfaceC44175KsJ instanceof KNI;
        if (z6 || (z5 && !C24750yX.areEqual(interfaceC44178KsM, c42836KNh))) {
            c2h4A0V.A00(new IQY(null, C61682qx.A00(null, num4, 0, jA0B), enumC65342xb, null, enumC40033Iyx, EnumC40028Iys.A02, C39688ItG.A00(jA03), z6 ? AbstractC480029j.A08(c2h4A0V, 2132025614) : AbstractC480029j.A08(c2h4A0V, 2132025598), null, null, null, 0, 0, false));
        }
        if (z6 || ((z5 && !C24750yX.areEqual(interfaceC44178KsM, c42836KNh)) || z4 || (interfaceC44175KsJ instanceof KNG))) {
            AbstractC22353AkE.A1J(c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, C61672qw.A00(AbstractC165637oT.A0P(null, num, 0), num3, 1.0f, 1));
            C29X c29xA0M2 = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0q(num, 33.0f, 0), num2, 1.0f, 1);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(120.0d);
            Integer num6 = C0RG.A0j;
            C29X c29xA004 = C61682qx.A00(C61682qx.A00(c29xA0M2, num6, 0, jDoubleToRawLongBits), num5, 0, jA0E);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            if (z5) {
                C50202Iy c50202Iy = C50202Iy.A01;
                C24750yX.A0C(c50202Iy);
                int iA01 = c50202Iy.A01(C2J0.A07);
                EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2G;
                Drawable drawableMutate = AbstractC42038JuL.A08(c2h4A0V3, iA01).mutate();
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawableMutate, AbstractC42038JuL.A03(c2h4A0V3, enumC40033Iyx2, null));
                c25269BtP = AbstractC22354AkF.A0e(AbstractC165647oU.A0P(null, num, 0, jA05), AbstractC165637oT.A0X(drawableMutate, c2h4A0V3.A00));
            } else {
                if (z4) {
                    KND knd4 = (KND) interfaceC44175KsJ;
                    c2h4 = c2h4A0V3;
                    j = jA05;
                    z = knd4.A00;
                    z2 = knd4.A01;
                } else if (interfaceC44175KsJ instanceof KNG) {
                    C24750yX.A0G(this.A01, 0);
                    C1BN.A0A();
                    if (!C18N.A1X(C1CO.A08(), 36324071727912122L)) {
                        c2h4 = c2h4A0V3;
                        j = jA05;
                        z = true;
                        z2 = true;
                    }
                } else {
                    c25269BtP = new C25269BtP(drawableA00, ImageView.ScaleType.CENTER_CROP, C61682qx.A00(AbstractC22361AkM.A0M(null, AbstractC22355AkG.A0f(num, 0), num2, 1.0f, 1), num6, 0, jDoubleToRawLongBits).A00(AbstractC22360AkL.A0W(null, C43987Koe.A00(c1075453gA002, this, 19), iA04)));
                }
                c25269BtP = A05(c2h4, j, jA052, z, z2);
            }
            AbstractC22358AkJ.A1B(c25269BtP, c41681s62, c2h4A0V3, c2h4A0V, c29xA004);
        }
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0d2);
    }
}
