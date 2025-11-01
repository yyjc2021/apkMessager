package p000X;

import android.graphics.Bitmap;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IRM extends C1H4 {
    public float A00;
    public float A01;
    public long A02;
    public long A03;
    public long A04;
    public C29X A05;
    public Float A06;
    public Function0 A07;
    public Function1 A08;
    public Function2 A09;
    public Function2 A0A;
    public InterfaceC60216UDy A0B;
    public boolean A0C;
    public boolean A0D;

    public static final float A05(C2JG c2jg) {
        return AbstractC36440HSv.A0d(c2jg).floatValue();
    }

    public static final float A06(C2JG c2jg) {
        return AbstractC36440HSv.A0d(c2jg).floatValue();
    }

    public static final int A07(C2JG c2jg) {
        return AbstractC36440HSv.A0d(c2jg).intValue();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long j = this.A03;
        float fA00 = AbstractC22358AkJ.A00(c479229a, C43754Kkc.A00(c479229a, this, 0), new Object[]{AbstractC22352AkD.A0f(j)});
        int iA00 = AbstractC22359AkK.A00(c479229a, C43760Kki.A01(c479229a, 23), new Object[0]);
        float fA05 = AbstractC165637oT.A05(c479229a, 48.0d);
        float fA002 = AbstractC22358AkJ.A00(c479229a, new C43365KeD(this, fA05, iA00), new Object[0]);
        long jA08 = AbstractC22358AkJ.A08();
        float fA003 = AbstractC22358AkJ.A00(c479229a, new C29105DnE(c479229a, jA08, 15), new Object[0]);
        long jA0C = AbstractC36439HSu.A0C(c479229a, new C43361Ke9(AbstractC22358AkJ.A00(c479229a, new C43372KeK(iA00, fA05, fA003, fA002), new Object[0]), 1), new Object[0]);
        long jA0C2 = AbstractC36439HSu.A0C(c479229a, new C29104DnD(this, fA002, 9), new Object[0]);
        int iA002 = AbstractC22359AkK.A00(c479229a, new C29110DnJ(17, jA0C2, this, c479229a), new Object[0]);
        JLD jld = (JLD) C2J4.A00(c479229a, C43641Kil.A00, new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43644Kio.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43642Kim.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C43643Kin.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, new C43361Ke9(fA00, 2));
        C2JG c2jgA005 = C2JB.A00(c479229a, new C43361Ke9(fA002, 3));
        Float f = this.A06;
        int i = 0;
        C2JG c2jgA01 = C2JB.A01(c479229a, new C43393Kef(c479229a, c2jgA005, c2jgA00, c2jgA004, this, fA00, jA0C2), new Object[]{f});
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C43986Kod.A00(c2jgA002, 19));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, C43986Kod.A00(c2jgA003, 20));
        Function1 function1A013 = AbstractC76923hg.A01(c479229a, new C43792KlE(c2jgA004, c2jgA00, this, fA003, fA05, fA00, iA002, 0));
        Function1 function1A014 = AbstractC76923hg.A01(c479229a, new C43792KlE(c2jgA005, c2jgA00, this, fA003, fA05, fA00, iA002, 1));
        Function1 function1A015 = AbstractC76923hg.A01(c479229a, new C43782Kl4(c2jgA00, c2jgA01, this, fA003, fA05, iA002));
        Function3 function3A03 = AbstractC76923hg.A03(c479229a, new C30003E4s(iA002, 2, this, c2jgA00, c2jgA004, c2jgA005));
        KAN kan = (KAN) C2J4.A00(c479229a, C43760Kki.A01(c2jgA002, 24), new Object[0]);
        C29X c29x = this.A05;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iA05 = AbstractC165637oT.A05(c2h4A0V, 12.0d);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        Integer num3 = C0RG.A09;
        C29X c29xA002 = C61682qx.A00(C61672qw.A00(c29xA00, num2, 100.0f, 0), num3, 0, ((int) fA05) | 9221401712017801216L);
        boolean z = this.A0C;
        C43943Knr c43943Knr = C43943Knr.A00;
        Integer num4 = C0RG.A04;
        if (z) {
            c43943Knr = null;
        }
        C29X c29xA01 = C61692qy.A01(c29xA002, num4, c43943Knr, 2);
        long jA0P = AbstractC36437HSs.A0P();
        C22518Amw c22518Amw = function3A03 != null ? new C22518Amw(function3A03, 3) : null;
        long jA05 = AbstractC22352AkD.A05(iA05);
        C29X c29xA003 = C61682qx.A00(C61672qw.A00(null, num2, 100.0f, 0), C0RG.A1G, 0, jA08);
        Integer num5 = C0RG.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61682qx.A00(c29xA003, num5, 0, jA0C), num, C43944Kns.A00);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        long j2 = this.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(Double.longBitsToDouble(j2) + Double.longBitsToDouble(AbstractC165627oS.A0H()));
        InterfaceC60216UDy interfaceC60216UDy = this.A0B;
        for (Object obj : interfaceC60216UDy) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            Bitmap bitmap = (Bitmap) obj;
            InterfaceC162197iL c5m1 = bitmap != null ? new C5M1(bitmap) : C5LL.A02;
            float f2 = i == 0 ? fA00 : 0.0f;
            float f3 = i == AnonymousClass001.A05(interfaceC60216UDy) ? fA00 : 0.0f;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
            i = i2;
            C53V c53vA01 = C53U.A01(f2, f3, f3, f2);
            C29X c29xA0L = AbstractC165637oT.A0L(C61682qx.A00(null, num, 0, jA0C2), AbstractC165607oQ.A0q(num2, 100.0f, 0), 0, jDoubleToRawLongBits);
            int iA03 = AbstractC42038JuL.A03(c2h4A0V2, EnumC40033Iyx.A3l, null);
            if (!z) {
                c29xA0L = AbstractC22362AkN.A0f(c29xA0L, C0RG.A15, iA03);
            }
            c2h4A0V2.A00(new C38594IRl(null, null, null, scaleType, null, c53vA01, c5m1, null, c29xA0L, "TrimmerFilmstrip", 0, false, true));
        }
        if (f != null && !AnonymousClass001.A1U(c2jgA002.A00())) {
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3f;
            long j3 = this.A04;
            long jA02 = C2H6.A02(j3, 2);
            C29X c29xA004 = C61682qx.A00(C61682qx.A00(C61672qw.A00(null, num2, 90.0f, 0), num, 0, j3), num3, 0, jA08);
            long jA0B = AbstractC165627oS.A0B();
            ViewOutlineProvider viewOutlineProvider = ViewOutlineProvider.BOUNDS;
            C24750yX.A0D(viewOutlineProvider);
            C29X c29xA0i = AbstractC36438HSt.A0i(AbstractC22362AkN.A0R(c29xA004, new KA0(viewOutlineProvider, -16777216, -16777216, jA0B)), 1, ((int) C18N.A00(c2jgA01.A00())) | 9221401712017801216L);
            C43987Koe c43987KoeA00 = C43987Koe.A00(c2jgA003, function1A012, 25);
            if (!z) {
                c43987KoeA00 = null;
            }
            C29X c29xA012 = C61692qy.A01(c29xA0i, num5, c43987KoeA00, 2);
            C43780Kl2 c43780Kl2 = new C43780Kl2(c2jgA004, c2jgA005, function1A012, function1A015, fA00, fA05);
            if (!z) {
                c43780Kl2 = null;
            }
            C29X c29xA013 = C61692qy.A01(c29xA012, num4, c43780Kl2, 2);
            EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3w;
            INB inb = new INB();
            inb.A03 = enumC40033Iyx2;
            inb.A04 = enumC40033Iyx;
            inb.A00 = jA02;
            inb.A01 = jA02;
            inb.A05 = z;
            inb.A02 = c29xA013;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(inb);
        }
        c2h4A0V.A00(new BtZ(C2H5.A0c(c41681s62, c2h4A0V2, c29xA0Y), c29xA01, jld, kan, c22518Amw, 1, jA05, jA0P, true, false));
        EnumC40032Iyw enumC40032Iyw = this.A0D ? EnumC40032Iyw.A1Z : EnumC40032Iyw.A1f;
        Function0 function0 = this.A07;
        EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A3w;
        int iA032 = AbstractC42038JuL.A03(c2h4A0V, enumC40033Iyx3, null);
        C29X c29xA0O = AbstractC165637oT.A0O(null, num, 24.0d, 0);
        Integer num6 = C0RG.A0Y;
        C29X c29xA0O2 = AbstractC22361AkM.A0O(c29xA0O, num6, 1);
        C2GD c2gd = C2GD.ABSOLUTE;
        C29X c29xA014 = C61692qy.A01(c29xA0O2, num6, c2gd, 1);
        long jA0C3 = AbstractC165627oS.A0C();
        Integer num7 = C0RG.A0C;
        c2h4A0V.A00(new IQN(C61682qx.A00(c29xA014, num7, 1, jA0C3), enumC40032Iyw, null, null, Integer.valueOf(iA032), "Toggle play/pause", function0, 12, z));
        C29X c29xA015 = C61692qy.A01(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0q(num, 75.0f, 0), num2, 100.0f, 0), num6, c2gd, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA005 = C61682qx.A00(AbstractC165637oT.A0N(C61672qw.A00(null, num2, 100.0f, 0), AbstractC165607oQ.A0s(num, 0, j), num6, c2gd, 1), num7, 1, ((int) AbstractC36440HSv.A0d(c2jgA004).floatValue()) | 9221401712017801216L);
        C43987Koe c43987KoeA002 = C43987Koe.A00(c2jgA002, function1A01, 26);
        if (!z) {
            c43987KoeA002 = null;
        }
        C29X c29xA016 = C61692qy.A01(c29xA005, num5, c43987KoeA002, 2);
        C43781Kl3 c43781Kl3 = new C43781Kl3(c2jgA005, function1A01, function1A013, fA05, fA003, fA00);
        if (!z) {
            c43781Kl3 = null;
        }
        C29X c29xA017 = C61692qy.A01(c29xA016, num4, c43781Kl3, 2);
        EnumC40033Iyx enumC40033Iyx4 = EnumC40033Iyx.A3x;
        long jA04 = AbstractC165617oR.A04();
        INB inb2 = new INB();
        inb2.A03 = enumC40033Iyx3;
        inb2.A04 = enumC40033Iyx4;
        inb2.A00 = j;
        inb2.A01 = jA04;
        inb2.A05 = z;
        inb2.A02 = c29xA017;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V3.A00(inb2);
        C29X c29xA006 = C61682qx.A00(AbstractC165637oT.A0N(C61672qw.A00(null, num2, 100.0f, 0), AbstractC165607oQ.A0s(num, 0, j), num6, c2gd, 1), num7, 1, ((int) AbstractC36440HSv.A0d(c2jgA005).floatValue()) | 9221401712017801216L);
        C43987Koe c43987KoeA003 = C43987Koe.A00(c2jgA002, function1A01, 27);
        if (!z) {
            c43987KoeA003 = null;
        }
        C29X c29xA018 = C61692qy.A01(c29xA006, num5, c43987KoeA003, 2);
        C43787Kl9 c43787Kl9 = new C43787Kl9(c2jgA004, function1A01, function1A014, fA05, fA003, fA00, fA002);
        if (!z) {
            c43787Kl9 = null;
        }
        C29X c29xA019 = C61692qy.A01(c29xA018, num4, c43787Kl9, 2);
        INB inb3 = new INB();
        inb3.A03 = enumC40033Iyx3;
        inb3.A04 = enumC40033Iyx4;
        inb3.A00 = jA04;
        inb3.A01 = j;
        inb3.A05 = z;
        inb3.A02 = c29xA019;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V3.A00(inb3);
        C29X c29xA007 = C61672qw.A00(null, num2, 100.0f, 0);
        int iA033 = AbstractC42038JuL.A03(c479229a, enumC40033Iyx3, null);
        Integer numValueOf = Integer.valueOf(iA033);
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c479229a, anonymousClass277, numValueOf, iA033), anonymousClass277, j2);
        C29X c29xA0N = AbstractC165637oT.A0N(c29xA007, AbstractC165607oQ.A0t(num2, c1287564uA0K.A01(), 1), num6, c2gd, 1);
        int iA034 = AbstractC42038JuL.A03(c2h4A0V3, EnumC40033Iyx.A3l, null);
        if (!z) {
            c29xA0N = AbstractC22362AkN.A0f(c29xA0N, C0RG.A15, iA034);
        }
        AbstractC165627oS.A1H(C2H5.A0q(c2h4A0V3.A00, C61682qx.A00(C61682qx.A00(c29xA0N, num, 0, ((int) ((AbstractC36440HSv.A0d(c2jgA005).floatValue() - AbstractC36440HSv.A0d(c2jgA004).floatValue()) - fA00)) | 9221401712017801216L), num7, 1, ((int) (AbstractC22358AkJ.A01(c2h4A0V3, j) + AbstractC36440HSv.A0d(c2jgA004).floatValue())) | 9221401712017801216L)), c41681s62, c2h4A0V3, c2h4A0V, c29xA015);
        return C2H5.A0Z(c41681s6, c2h4A0V, c29x);
    }
}
