package p000X;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.Brt */
/* loaded from: classes6.dex */
public final class C25188Brt extends C1H4 {
    public static final CallerContext A09 = CallerContext.A0B("CustomThemeLargeTileComponent");
    public Drawable A00;
    public Drawable A01;
    public Uri A02;
    public C27772D3i A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public static final C26T A05(Drawable drawable, C41681s6 c41681s6, C45441zC c45441zC, C45441zC c45441zC2, C1075453g c1075453g, C1075453g c1075453g2, InterfaceC881248q interfaceC881248q, C25188Brt c25188Brt) throws Resources.NotFoundException {
        C41681s6 c41681s62;
        C1GB c1gbA2N;
        C1GB c1gbA07;
        InterfaceC162197iL c5m2;
        if (drawable == null) {
            C2CD c2cdA00 = C2CD.A00(c25188Brt.A02);
            if (c2cdA00 != null) {
                c5m2 = C5LL.A01(c2cdA00.A05, null);
            } else {
                Drawable drawable2 = c25188Brt.A01;
                c5m2 = drawable2 != null ? new C5M2(drawable2) : C5LL.A02;
            }
            C53E c53eA06 = C53C.A06(c41681s6);
            c53eA06.A2T(A09);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A0J = false;
            AbstractC22352AkD.A1F(c53gA0E);
            c53gA0E.A06(c25188Brt.A08 ? AbstractC22352AkD.A06(c25188Brt.A03.A0B) : null);
            AbstractC165617oR.A18(c53eA06, c53gA0E);
            c53eA06.A0N();
            c53eA06.A0c(AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19002d));
            c53eA06.A2S(c5m2);
            c1gbA07 = AbstractC165617oR.A0E(c53eA06);
        } else {
            C131156Fa c131156Fa = (C131156Fa) C272118f.A01(66149);
            boolean zA1X = C18N.A1X(C131156Fa.A00(c131156Fa), 36323045229940534L);
            boolean zA1X2 = C18N.A1X(C131156Fa.A00(c131156Fa), 36323045230268217L);
            Object objA05 = AbstractC272018e.A05(16396);
            C28u c28u = C28u.CENTER;
            C29Y c29y = C29X.A02;
            Integer num = C0RG.A00;
            AnonymousClass271 anonymousClass271A0J = null;
            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
            Integer num2 = C0RG.A01;
            C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num3 = C0RG.A0Y;
            C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(C61692qy.A01(AbstractC165637oT.A0S(c29xA00, num3, c2gd), num, AbstractC165607oQ.A0f(c25188Brt.A03.A08), 2), num, new C29728DxL(8, c1075453g, objA05, c1075453g2, zA1X2)), num2, new C29728DxL(9, c1075453g, objA05, c1075453g2, zA1X2));
            C41681s6 c41681s6AgU = interfaceC881248q.AgU();
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
            if (zA1X) {
                Uri uriA0F = AbstractC93734aB.A0F(((C54652c6) C3FZ.A00).A00.A02);
                C29X c29xA0P = AbstractC165647oU.A0P(null, num, 0, AbstractC165627oS.A0E());
                c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                c2h4A0V2.A00(new C5LK(null, uriA0F, null, null, Integer.valueOf(c25188Brt.A03.A09), "custom_theme_large_tile", "entry_tile_icon", 1.0f, -1, true));
                c1gbA2N = C2H5.A07(c41681s62, c2h4A0V2, c29xA0P);
            } else {
                c41681s62 = c2h4A0V.A00;
                C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawable, c41681s62, 0);
                AbstractC22356AkH.A1E(c49312FhA0g);
                c49312FhA0g.A2Q();
                c1gbA2N = c49312FhA0g.A2N();
            }
            c2h4A0V.A00(c1gbA2N);
            if (zA1X2) {
                C29X c29xA0N = AbstractC22361AkM.A0N(AbstractC22362AkN.A0e(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(num3, c2gd, 1), num, c28u, 1), c2h4A0V, C01882._name_removed__res_0x7f19002d, 0), c2h4A0V, num, C01882._name_removed__res_0x7f1900f8, 0);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                Resources resourcesA09 = AbstractC165607oQ.A09(c2h4A0V3.A00);
                int dimensionPixelSize = resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f1900f8);
                int dimensionPixelSize2 = resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19002d);
                int dimensionPixelSize3 = resourcesA09.getDimensionPixelSize(2132344832);
                C24750yX.A0G(c45441zC, 1);
                C24750yX.A0G(c45441zC2, 2);
                C25003Bou c25003Bou = new C25003Bou();
                c25003Bou.A04 = c45441zC;
                c25003Bou.A03 = c45441zC2;
                c25003Bou.A02 = dimensionPixelSize;
                c25003Bou.A01 = dimensionPixelSize2;
                c25003Bou.A00 = dimensionPixelSize3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass271A0J = AbstractC165617oR.A0J(c25003Bou, c41681s62, c2h4A0V3, c29xA0N);
            }
            c2h4A0V.A00(anonymousClass271A0J);
            c1gbA07 = C2H5.A07(c41681s6AgU, c2h4A0V, c29xA0Y);
        }
        C29Y c29y2 = C29X.A02;
        long jA05 = AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f19002d);
        Integer num4 = C0RG.A0C;
        C26T c26tA07 = null;
        C29X c29xA002 = C61682qx.A00(null, num4, 0, jA05);
        long jA052 = AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f1900f8);
        Integer num5 = C0RG.A00;
        C29X c29xA0g = AbstractC22362AkN.A0g(C61682qx.A00(C61682qx.A00(c29xA002, num5, 0, jA052), C0RG.A0D, 0, AbstractC480029j.A03(interfaceC881248q)), num4, true);
        C41681s6 c41681s6AgU2 = interfaceC881248q.AgU();
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gbA07, c41681s6AgU2);
        if (c25188Brt.A08) {
            C29X c29xA0L = AbstractC22361AkM.A0L(AbstractC22363AkO.A0Q(null, num5, 100.0f, 0), 1);
            C41681s6 c41681s63 = c2h4A0O.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
            C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V4, 0);
            c49312FhA0V.A2S(c25188Brt.A03.A0Q);
            c49312FhA0V.A2Q();
            AbstractC165607oQ.A1Q(c2h4A0V4, c49312FhA0V);
            c26tA07 = C2H5.A07(c41681s63, c2h4A0V4, c29xA0L);
        }
        return AbstractC165607oQ.A0Y(c26tA07, c41681s6AgU2, c2h4A0O, c29xA0g);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, Long.valueOf(((C0Js) C272118f.A01(65750)).now()));
        Handler handlerA0H = AbstractC22358AkJ.A0H();
        C1075453g c1075453gA00 = C5EN.A00(c479229a, new HU8(handlerA0H, c45441zCA01, this, 3));
        C45441zC c45441zCA0J = AbstractC22355AkG.A0J(c479229a, 0.0f);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, new HU8(handlerA0H, c45441zCA0J, this, 2));
        C41681s6 c41681s6 = c479229a.A06;
        C1GB c1gb = (C1GB) C2J4.A00(c479229a, new HVK(3, c1075453gA002, c1075453gA00, c45441zCA0J, c45441zCA01, this, c479229a, AbstractC165637oT.A0G(c41681s6.A0C)), new Object[0]);
        boolean z = this.A07;
        int i = C01882._name_removed__res_0x7f190071;
        if (z) {
            i = C01882._name_removed__res_0x7f19003b;
        }
        long jA05 = AbstractC480029j.A05(c479229a, i);
        int i2 = C01882._name_removed__res_0x7f190014;
        if (z) {
            i2 = C01882._name_removed__res_0x7f19001f;
        }
        long jA052 = AbstractC480029j.A05(c479229a, i2);
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A0C, 0, jA05), AbstractC165607oQ.A0s(C0RG.A00, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f1900f8)), 0, jA052);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s62);
        boolean z2 = this.A05;
        C27772D3i c27772D3i = this.A03;
        c22594AoDA05.A2S(z2 ? c27772D3i.A0D : c27772D3i.A07);
        c22594AoDA05.A2P();
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s62);
        c22594AoDA05.A2R(resourcesA09.getDimension(2132344832));
        c22594AoDA05.A1J(resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f1900f8));
        c22594AoDA05.A19(resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19002d));
        c2h4A0V.A00(C22594AoD.A06(c22594AoDA05, c1gb));
        String str = this.A04;
        long jA053 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19002c);
        int i3 = c27772D3i.A0E;
        C29W c29w = C29W.A08;
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, str, 0, i3);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA053);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        AbstractC165627oS.A1L(c2imA0Y, c29w, 0);
        c2imA0Y.A2V();
        c2imA0Y.A37(false);
        c2imA0Y.A2m(0);
        c2imA0Y.A2l(1);
        c2imA0Y.A33(null);
        AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y, false);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        if (z && this.A06) {
            String strA08 = AbstractC480029j.A08(c2h4A0V, 2132034002);
            long jA054 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19002c);
            C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s62, strA08, 0, c27772D3i.A0C);
            AbstractC165637oT.A1D(c2h4A0V, c2imA0Y2, 0, jA054);
            AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y2, jA04);
            c2imA0Y2.A30(c29w);
            AbstractC165647oU.A16(c2imA0Y2, 1, false);
            AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y2, jA04);
            c2imA0Y2.A2Z(0.0f);
            AbstractC165637oT.A1I(c2imA0Y2, false);
            AbstractC165627oS.A1K(c2h4A0V, c2imA0Y2);
        }
        return C2H5.A06(c41681s6, c2h4A0V, c29xA0Y);
    }
}
