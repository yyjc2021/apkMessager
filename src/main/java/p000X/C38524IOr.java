package p000X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.IOr */
/* loaded from: classes8.dex */
public final class C38524IOr extends C1H4 {
    public C29X A00;
    public AnonymousClass473 A01;
    public InspirationViewModel A02;

    public static final C38575IQr A05(Drawable drawable, C479229a c479229a, C29X c29x, C29X c29x2, C38524IOr c38524IOr, C41774JnK c41774JnK, EnumC39811IvI enumC39811IvI, String str, int i, long j) {
        C1GB ir8;
        C29X c29x3 = c29x;
        C43785Kl7 c43785Kl7 = new C43785Kl7(c38524IOr, c41774JnK, enumC39811IvI, str, i);
        Integer num = C0RG.A00;
        C50192Ix c50192Ix = new C50192Ix(num, c43785Kl7);
        if (c29x3 == C29X.A02) {
            c29x3 = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x3, c50192Ix);
        KKY kky = new KKY(C0RG.A0N, null, 0.8f, 0.97f, false);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iOrdinal = enumC39811IvI.ordinal();
        if (iOrdinal == 4 || iOrdinal == 3 || iOrdinal == 1) {
            String str2 = c41774JnK.A03;
            InterfaceC162197iL interfaceC162197iLA02 = str2 != null ? C5LL.A02(str2, null) : null;
            C29X c29xA0N = AbstractC165637oT.A0N(AbstractC22363AkO.A0Q(null, num, 100.0f, 0), AbstractC165607oQ.A0t(C0RG.A0Y, C2GD.ABSOLUTE, 1), num, drawable, 2);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            c2h4A0V2.A00(new IQY(null, C61672qw.A00(C61672qw.A00(C61672qw.A00(null, C0RG.A02, 12.0f, 0), C0RG.A03, 12.0f, 0), C0RG.A04, 32.0f, 0), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2J, EnumC40028Iys.A13, C39687ItF.A00, c41774JnK.A02, null, null, null, 2, 0, false));
            ir8 = new IR8(ImageView.ScaleType.CENTER_CROP, interfaceC162197iLA02, C2H5.A05(c41681s62, c2h4A0V2, c29xA0N), c29x2, interfaceC162197iLA02 != null ? KP0.A00 : C42877KOz.A00, null, null, null, null, null, null, null, MapboxConstants.ANIMATION_DURATION_SHORT, j, true, false);
        } else if (iOrdinal == 0) {
            C43987Koe c43987KoeA00 = C43987Koe.A00(c41774JnK, c38524IOr, 14);
            C24750yX.A0G(c41774JnK, 1);
            C38428IKz c38428IKz = new C38428IKz();
            c38428IKz.A00 = c41774JnK;
            c38428IKz.A01 = c43987KoeA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ir8 = c38428IKz;
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            Uri uri = c41774JnK.A00;
            Bitmap bitmapA00 = (uri == null || c41774JnK.A01 != C0RG.A01) ? null : AbstractC41987JtI.A00(AbstractC480329m.A00(c2h4A0V), uri);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(75.0d);
            C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
            Integer num2 = C0RG.A0C;
            C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits);
            Integer num3 = c41774JnK.A01;
            if (num3 == C0RG.A01 && bitmapA00 != null) {
                Bitmap bitmapA01 = AbstractC41987JtI.A01(bitmapA00, 720);
                C24750yX.A0G(bitmapA01, 0);
                ir8 = new IR8(ImageView.ScaleType.CENTER_CROP, new C5M1(bitmapA01), null, c29xA002, KP0.A00, null, null, null, null, null, null, null, MapboxConstants.ANIMATION_DURATION_SHORT, j, true, false);
            } else if (num3 == num2) {
                C38421IKs c38421IKs = new C38421IKs();
                c38421IKs.A00 = j;
                c38421IKs.A01 = c29xA002;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ir8 = c38421IKs;
            } else {
                ir8 = AbstractC22352AkD.A0P();
            }
        }
        return AbstractC36435HSq.A16(AbstractC22354AkF.A0Z(ir8, c41681s6, c2h4A0V, null, enumC49622Gn), c29xA0d, kky, new C43379KeR(c38524IOr, c41774JnK, enumC39811IvI, str, i), null);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        InspirationViewModel inspirationViewModel = this.A02;
        C41759Jn4 c41759Jn4 = (C41759Jn4) AbstractC51082Nu.A00(c479229a, inspirationViewModel.A0E);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43603Ki9.A00);
        C120855mo c120855mo = (C120855mo) C2J4.A00(c479229a, C43604KiA.A00, new Object[0]);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(34.0d);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(75.0d);
        float fA00 = AbstractC22358AkJ.A00(c479229a, C43743KkR.A00(c479229a, 35), new Object[0]);
        C29Y c29y = C29X.A02;
        long j = ((int) fA00) | 9221401712017801216L;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0j, 0, j);
        long jA0F = AbstractC165627oS.A0F();
        Integer num = C0RG.A0G;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, jA0F);
        float fA002 = AbstractC22358AkJ.A00(c479229a, new C29104DnD(c479229a, fA00, 6), new Object[0]);
        long jA0C = AbstractC36439HSu.A0C(c479229a, C43743KkR.A00(c479229a, 33), new Object[0]);
        float fA003 = AbstractC22358AkJ.A00(c479229a, C43743KkR.A00(c479229a, 40), new Object[0]);
        long jA0C2 = AbstractC36439HSu.A0C(c479229a, C43743KkR.A00(c479229a, 38), new Object[0]);
        long jA0C3 = AbstractC36439HSu.A0C(c479229a, C43743KkR.A00(c479229a, 37), new Object[0]);
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C29110DnJ(12, jA0C, this, c479229a), new Object[0]);
        Drawable drawable2 = (Drawable) C2J4.A00(c479229a, new C29110DnJ(13, jA0C, this, c479229a), new Object[0]);
        C0Es c0Es = C0Es.A00;
        Object objA00 = C2J4.A00(c479229a, C43602Ki8.A00, new Object[]{c0Es});
        C24750yX.A0C(objA00);
        C2JI.A00(c479229a, C43753Kkb.A00(c120855mo, c2jgA00, 42), new Object[]{c2jgA00.A00()});
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        C36749Hce c36749Hce = new C36749Hce(this, 12);
        boolean z = c41759Jn4.A04;
        C2JI.A00(c479229a, new C22430AlU(32, c479229a, z), AbstractC93744aC.A1a(z));
        C4CK c4ck = (C4CK) C2J4.A00(c479229a, C43743KkR.A00(c479229a, 34), new Object[]{c0Es});
        C4CK c4ck2 = (C4CK) C2J4.A00(c479229a, C43743KkR.A00(c479229a, 39), new Object[]{c0Es});
        AbstractC40107J0w abstractC40107J0w = c41759Jn4.A00;
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, C43743KkR.A00(this, 36));
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C43990Kol.A01(this, 12));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, C43990Kol.A01(this, 14));
        Function1 function1A013 = AbstractC76923hg.A01(c479229a, C43990Kol.A01(this, 13));
        Function1 function1A014 = AbstractC76923hg.A01(c479229a, C43990Kol.A01(this, 15));
        boolean z2 = inspirationViewModel.A0K;
        KAM kam = z2 ? new KAM(c479229a, c36894Hf4A00) : null;
        C29X c29x = this.A00;
        C43990Kol c43990KolA01 = C43990Kol.A01(this, 10);
        Integer num2 = C0RG.A00;
        C50192Ix c50192Ix = new C50192Ix(num2, c43990KolA01);
        if (c29x == c29y) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c50192Ix);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (abstractC40107J0w instanceof C39481Ipk) {
            C29X c29xA003 = C61672qw.A00(null, num2, 100.0f, 0);
            Integer num3 = C0RG.A01;
            C29X c29xA004 = C61672qw.A00(c29xA003, num3, 1.0f, 1);
            Integer numA0s = AbstractC22354AkF.A0s();
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s62 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z3 = anonymousClass050.A0Y;
            C120895ms c120895ms = new C120895ms(c41681s62);
            int i = 0;
            do {
                C29X c29xA0Q = AbstractC165647oU.A0Q(null, num2, num3, 100.0f, 0);
                C41681s6 c41681s63 = c120895ms.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                c2h4A0V2.A00(new IQJ(new C29X(null, null).A00(AbstractC22362AkN.A0Y(C61682qx.A00(null, num, 0, AbstractC165617oR.A06()), AbstractC22353AkE.A0m(0, jA0C2), 0, jA0C3)), AbstractC22352AkD.A0f(jA0C), AbstractC22352AkD.A0f(((int) fA002) | 9221401712017801216L), AbstractC22352AkD.A0f(AbstractC22358AkJ.A08()), null, null, null, num2, i));
                C29X c29xA0i = AbstractC36438HSt.A0i(C61672qw.A00(null, num2, 100.0f, 0), 0, j);
                C41681s6 c41681s64 = c2h4A0V2.A00;
                AnonymousClass050 anonymousClass0502 = c41681s64.A03.A01;
                C77983jn c77983jn2 = anonymousClass0502.A02;
                boolean z4 = anonymousClass0502.A0Y;
                C120905mt c120905mt = new C120905mt();
                int i2 = i + 5;
                for (int i3 = i; i3 < i2; i3++) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("glimmer_");
                    AbstractC36440HSv.A1D(sbA0k, i);
                    String strA1A = AbstractC93734aB.A1A(sbA0k, i3);
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
                    C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA0C);
                    Float fValueOf = Float.valueOf(100.0f);
                    c120905mt.A02(AbstractC165617oR.A0H(new IQJ(null, c2h6A0f, null, null, null, fValueOf, fValueOf, num2, i3), c41681s64, c2h4A0V3), strA1A);
                }
                C120895ms.A02(AbstractC165607oQ.A0Y(new C120995n2(c4fk, c4ck, null, null, null, c29xA0i, null, AnonymousClass657.A07(c41681s64, c77983jn2, AbstractC165617oR.A02(c2h4A0V2, jA04), z4), c120905mt, null, null, null, null, null, null, null, false, false, null, numA0s, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s63, c2h4A0V2, c29xA0Q), c120895ms, Integer.valueOf(i));
                i++;
            } while (i < 4);
            c2h4A0V.A00(new C120995n2(c4fk, c4ck2, null, null, null, c29xA004, null, AnonymousClass657.A02(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z3), c120895ms.A01, null, null, null, null, null, null, null, false, false, null, numA0s, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
        } else if (abstractC40107J0w instanceof C39479Ipi) {
            C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num2, 100.0f, 0), 1.0f, 1);
            long jA0B = AbstractC165627oS.A0B();
            Integer num4 = C0RG.A0A;
            C29X c29xA005 = C61682qx.A00(c29xA0S, num4, 0, jA0B);
            Integer numA0s2 = AbstractC22354AkF.A0s();
            C43743KkR c43743KkRA00 = C43743KkR.A00(c2jgA00, 31);
            long jA042 = AbstractC165617oR.A04();
            C4FK c4fk2 = C120885mr.A0S;
            C41681s6 c41681s65 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass0503 = c41681s65.A03.A01;
            C77983jn c77983jn3 = anonymousClass0503.A02;
            boolean z5 = anonymousClass0503.A0Y;
            C120895ms c120895ms2 = new C120895ms(c41681s65);
            if (c41759Jn4.A03) {
                C29X c29xA0I = AbstractC22362AkN.A0I(AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(num4, 0, jA0B), 0, AbstractC165627oS.A0G()), 16.0d, 0);
                C41681s6 c41681s66 = c120895ms2.A00;
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s66);
                C43743KkR c43743KkRA002 = C43743KkR.A00(this, 30);
                AnonymousClass473 anonymousClass473 = this.A01;
                AbstractC165607oQ.A1O(c2h4A0V4.A00);
                C43764Kkm c43764KkmA00 = C43764Kkm.A00(c2h4A0V4, objA00, this, 13);
                C43764Kkm c43764KkmA002 = C43764Kkm.A00(c2h4A0V4, objA00, this, 14);
                String strA08 = AbstractC480029j.A08(c2h4A0V4, 2132026358);
                C24750yX.A0G(anonymousClass473, 0);
                String strA082 = AbstractC480029j.A08(c2h4A0V4, 2132026357);
                String strA083 = AbstractC480029j.A08(c2h4A0V4, 2132026356);
                AbstractC480029j.A08(c2h4A0V4, 2132026355);
                EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A1i;
                C24750yX.A0G(c43743KkRA002, 1);
                INN inn = new INN();
                inn.A05 = c43743KkRA002;
                inn.A04 = c43764KkmA00;
                inn.A06 = c43764KkmA002;
                inn.A02 = strA08;
                inn.A03 = strA082;
                inn.A01 = strA083;
                inn.A00 = enumC40032Iyw;
                C120895ms.A02(AbstractC22358AkJ.A0S(inn, c41681s66, c2h4A0V4, c29xA0I), c120895ms2, "upsell_component");
            }
            if (inspirationViewModel.A0G) {
                C120895ms.A02(new C25088BqH(EnumC40033Iyx.A2Q, EnumC40033Iyx.A0G, EnumC40028Iys.A13, function1A01, function1A012, function1A013, function1A014), c120895ms2, "flow_header");
            }
            C03G c03gA0x = AbstractC22352AkD.A0x();
            c03gA0x.element = new String();
            C39479Ipi c39479Ipi = (C39479Ipi) abstractC40107J0w;
            C120895ms.A03(c120895ms2, AbstractC12100Xa.A11(c39479Ipi.A01), C43918KnS.A00, C43919KnT.A00, null, new C44009Kp4(drawable2, drawable, c4ck, c479229a, c29xA002, this, function0A00, c03gA0x, fA003, fA00, c39479Ipi.A00, jA0C, jA0C2, jA0C3, jDoubleToRawLongBits, jDoubleToRawLongBits2));
            c2h4A0V.A00(new C120995n2(c4fk2, null, null, c36749Hce, null, c29xA005, kam, AnonymousClass657.A02(c41681s65, c77983jn3, AbstractC165617oR.A02(c2h4A0V, jA042), z5), c120895ms2.A01, c120855mo, null, null, null, null, null, null, false, false, null, numA0s2, null, null, null, null, c43743KkRA00, null, null, true, true, true, true, true, false, false));
        } else {
            if (!(abstractC40107J0w instanceof C39480Ipj)) {
                throw C18N.A16();
            }
            c2h4A0V.A00(new IOX(c29y, C43743KkR.A00(this, 32)));
        }
        if (z2) {
            c2h4A0V.A00(new IQU(AbstractC22362AkN.A0f(AbstractC165637oT.A0P(null, num2, 0), num2, AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A1i, null)), c36894Hf4A00, EnumC40024Iyo.A06, "", c41759Jn4.A01, null, null, null, C43990Kol.A01(this, 11), AbstractC165617oR.A04(), true, false));
        }
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA0d);
    }
}
