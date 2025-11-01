package p000X;

import android.content.Context;
import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.IQs */
/* loaded from: classes8.dex */
public final class C38576IQs extends C1H4 {
    public static final Integer A05 = C0RG.A0N;
    public AnonymousClass473 A00;
    public AbstractC189058vW A01;
    public KOS A02;
    public C41780JnQ A03;
    public Function0 A04;

    public static final void A05(C41681s6 c41681s6, C38576IQs c38576IQs) {
        AbstractC189058vW abstractC189058vW = c38576IQs.A01;
        Function0 function0 = c38576IQs.A04;
        if (function0 != null) {
            function0.invoke();
            return;
        }
        JV0 jv0 = C39657Isl.A02;
        Context contextA00 = C41681s6.A00(c41681s6);
        AnonymousClass473 anonymousClass473 = c38576IQs.A00;
        KOS kos = c38576IQs.A02;
        C18P.A1I(anonymousClass473, kos);
        JAD jad = new JAD();
        jad.A00 = anonymousClass473;
        jad.A02 = kos;
        jad.A01 = abstractC189058vW;
        jad.A03 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        jv0.A00(contextA00, jad);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        AbstractC41986JtH.A03(c479229a);
        long jA06 = AbstractC42038JuL.A06(c479229a, EnumC40030Iyu.A0F);
        long jA062 = AbstractC42038JuL.A06(c479229a, EnumC40030Iyu.A0G);
        C41681s6 c41681s6 = c479229a.A06;
        long jA04 = AbstractC22352AkD.A04(((AbstractC165637oT.A05(c479229a, C18O.A08(r8).widthPixels / AbstractC36438HSt.A05(r8)) - AbstractC165617oR.A02(c479229a, jA06)) / 1.77f) / AbstractC36438HSt.A05(c41681s6.A0C));
        EnumC40024Iyo enumC40024Iyo = EnumC40024Iyo.A07;
        long jA042 = AbstractC42038JuL.A04(c479229a, enumC40024Iyo);
        boolean zA0E = AbstractC42038JuL.A0E(c479229a, EnumC40025Iyp.A0U);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43765Kkn.A03(this, 3));
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1)), num, 100.0f, 0);
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jA04);
        Integer num3 = C0RG.A01;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22362AkN.A0Z(C61692qy.A01(c29xA002, num3, true, 2), AbstractC165607oQ.A0t(C0RG.A1G, C43987Koe.A00(c479229a, this, 47), 2), 0, jA062), num, C43987Koe.A00(c479229a, this, 48));
        C24750yX.A0G(this.A00, 0);
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA003 = AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, jA0B), 0, jA0B).A00(c29xA0Y);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (zA0E && AbstractC165627oS.A1Y(c2jgA00)) {
            int i = 0;
            C29X c29xA004 = C61682qx.A00(AbstractC22361AkM.A0M(AbstractC22361AkM.A0L(null, 1), AbstractC165607oQ.A0s(C0RG.A0N, 1, AbstractC165617oR.A04()), num, 100.0f, 0), num2, 0, jA04);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            float[] fArr = new float[8];
            do {
                fArr[i] = AbstractC22358AkJ.A01(c2h4A0V2, jA042);
                i++;
            } while (i < 8);
            RectF rectF = C38574IQq.A05;
            C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA04);
            Float fValueOf = Float.valueOf(100.0f);
            AbstractC165627oS.A1I(new C38574IQq(c2h6A0f, fValueOf, fValueOf, fArr), c41681s62, c2h4A0V2, c2h4A0V, c29xA004);
        }
        if (AbstractC42038JuL.A0E(c2h4A0V, EnumC40025Iyp.A0V)) {
            long jA043 = AbstractC42038JuL.A04(c2h4A0V, enumC40024Iyo);
            boolean zBWM = AbstractC41986JtH.A03(c2h4A0V).BWM();
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1v;
            C41780JnQ c41780JnQ = this.A03;
            AbstractC42038JuL.A03(c2h4A0V, enumC40033Iyx, c41780JnQ != null ? c41780JnQ.A04 : null);
            AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A2S, c41780JnQ != null ? c41780JnQ.A04 : null);
            c2h4A0V.A00(new C25273Bta(AbstractC165637oT.A0R(null, num3, 2, false), this.A01, null, Float.valueOf(AbstractC22358AkJ.A01(c2h4A0V, jA043)), null, this.A02.A03, C43765Kkn.A03(c2jgA00, 2), C43754Kkc.A00(c2h4A0V, this, 48), new C36488HVg(c2h4A0V, 3), zBWM));
        }
        return C2H5.A0C(c41681s6, c2h4A0V, c29xA003);
    }
}
