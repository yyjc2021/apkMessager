package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IPN extends C1H4 {
    public int A00;
    public NG9 A01;
    public Integer A02;
    public Function0 A03;
    public boolean A04;

    public static final LayerDrawable A05(IPN ipn, C479229a c479229a, Integer num) {
        JV7 jv7;
        EnumC41571rt enumC41571rt;
        int iIntValue;
        int iIntValue2;
        int iIntValue3 = ipn.A02.intValue();
        if (iIntValue3 != 0) {
            if (iIntValue3 != 1) {
                throw C18N.A16();
            }
            if (num == null || !((iIntValue2 = num.intValue()) == 2 || iIntValue2 == 0)) {
                jv7 = ipn.A01.A0G;
                enumC41571rt = EnumC41571rt.A1m;
            } else {
                jv7 = ipn.A01.A0G;
                enumC41571rt = EnumC41571rt.A1t;
            }
        } else if (!ipn.A04) {
            jv7 = ipn.A01.A0G;
            enumC41571rt = EnumC41571rt.A0a;
        } else if (num == null || !((iIntValue = num.intValue()) == 2 || iIntValue == 0)) {
            jv7 = ipn.A01.A0G;
            enumC41571rt = EnumC41571rt.A1H;
        } else {
            jv7 = ipn.A01.A0G;
            enumC41571rt = EnumC41571rt.A1N;
        }
        int iA00 = JV7.A00(jv7, enumC41571rt);
        float fA05 = AbstractC165637oT.A05(c479229a, 8.0d);
        C62O c62oA0j = AbstractC36438HSt.A0j();
        c62oA0j.setCornerRadius(fA05);
        c62oA0j.setColor(iA00);
        return new LayerDrawable((Drawable[]) AbstractC16250gj.A1E(c62oA0j).toArray(new Drawable[0]));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA00;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0N = AbstractC22362AkN.A0N(C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A1G, new C43985Koc(this, 36), 2)), C0RG.A04, new C43772Kku(38, this, c479229a), 2), 8.0d, zA1b ? 1 : 0);
        LayerDrawable layerDrawableA05 = A05(this, c479229a, null);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(c29xA0N, num, layerDrawableA05, 2), C0RG.A01, "android.widget.Button", zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        int i = this.A00;
        C29X c29xA0U = AbstractC165637oT.A0U(c29xA01, c41681s6.A0P(i), zA1b ? 1 : 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA012 = C61692qy.A01(null, num, C28u.CENTER, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        String strA0P = c41681s63.A0P(i);
        JV7 jv7 = this.A01.A0G;
        Typeface typefaceA01 = AbstractC41982JtD.A01(jv7.A00, C41966Jsb.A02(c41681s63), EnumC40022Iym.A0B);
        if (typefaceA01 == null) {
            typefaceA01 = Typeface.DEFAULT_BOLD;
            C24750yX.A0D(typefaceA01);
        }
        long jA0A = AbstractC165637oT.A0A(14.0f);
        int iIntValue = this.A02.intValue();
        if (iIntValue == zA1b) {
            iA00 = this.A04 ? JV7.A00(jv7, EnumC41571rt.A1O) : JV7.A00(jv7, EnumC41571rt.A0e);
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            iA00 = JV7.A00(jv7, EnumC41571rt.A1u);
        }
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, strA0P, zA1b ? 1 : 0, iA00);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, zA1b ? 1 : 0, jA0A);
        AbstractC165647oU.A0r(typefaceA01, c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA04), true, zA1b);
        AbstractC165627oS.A1H(AbstractC165607oQ.A0i(null, c2imA0Y), c41681s62, c2h4A0V2, c2h4A0V, c29xA012);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0U);
    }
}
