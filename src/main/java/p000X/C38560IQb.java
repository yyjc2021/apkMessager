package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.InputFilter;
import android.text.TextWatcher;
import com.facebook.orca.R$drawable.C01892;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IQb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38560IQb extends C1H4 {
    public final C57162hE A00;
    public final String A01;
    public final Function0 A02;
    public final boolean A03;
    public final boolean A04;
    public final int A05;
    public final int A06;
    public final InputFilter A07;
    public final TextWatcher A08;
    public final NG9 A09;
    public final String A0A;
    public final String A0B;
    public final Function1 A0C;
    public final Function1 A0D;
    public final boolean A0E;

    public C38560IQb(InputFilter inputFilter, TextWatcher textWatcher, NG9 ng9, C57162hE c57162hE, String str, String str2, String str3, Function0 function0, Function1 function1, Function1 function12, int i, int i2, boolean z, boolean z2, boolean z3) {
        C18P.A1J(ng9, str2);
        AbstractC165617oR.A1U(function1, 6, c57162hE);
        this.A09 = ng9;
        this.A0B = str;
        this.A01 = str2;
        this.A06 = i;
        this.A0A = str3;
        this.A0D = function1;
        this.A0E = z;
        this.A00 = c57162hE;
        this.A04 = z2;
        this.A03 = z3;
        this.A02 = function0;
        this.A05 = i2;
        this.A07 = inputFilter;
        this.A0C = function12;
        this.A08 = textWatcher;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2IK c2ikA0i;
        C2IK c2ikA0i2;
        C24750yX.A0G(c479229a, 0);
        C2JI.A00(c479229a, new HTR(4, c479229a, this), AbstractC22352AkD.A1a());
        String str = this.A01;
        if (str.length() == 0) {
            c2ikA0i = null;
        } else {
            String str2 = this.A0B;
            long jA04 = AbstractC22363AkO.A04(12.0f);
            int iA00 = JV7.A00(this.A09.A0G, this.A0E ? EnumC41571rt.A0z : EnumC41571rt.A2L);
            Typeface typeface = Typeface.DEFAULT;
            long jA042 = AbstractC165617oR.A04();
            C2IM c2imA0h = AbstractC165607oQ.A0h(c479229a.A06, str2, 0);
            c2imA0h.A2z(null);
            c2imA0h.A2o(iA00);
            AbstractC165637oT.A1D(c479229a, c2imA0h, 0, jA04);
            AbstractC165647oU.A0r(typeface, c479229a, c2imA0h, jA042);
            c2imA0h.A30(null);
            AbstractC165647oU.A16(c2imA0h, 1, false);
            AbstractC165647oU.A17(c2imA0h, AbstractC165627oS.A07(c479229a, c2imA0h, jA042), true, false);
            c2ikA0i = AbstractC165607oQ.A0i(null, c2imA0h);
        }
        String str3 = this.A0B;
        long jA043 = AbstractC22363AkO.A04(14.0f);
        NG9 ng9 = this.A09;
        JV7 jv7 = ng9.A0G;
        Context context = jv7.A00;
        C41611rx c41611rx = C41601rw.A02;
        int iA02 = c41611rx.A02(context);
        Function1 function1 = this.A0D;
        InputFilter lengthFilter = this.A07;
        if (lengthFilter == null) {
            lengthFilter = new InputFilter.LengthFilter(this.A06);
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        C57162hE c57162hE = this.A00;
        int i = this.A05;
        boolean z = this.A03;
        Function1 function12 = this.A0C;
        TextWatcher textWatcher = this.A08;
        C43985Koc c43985Koc = new C43985Koc(this, 48);
        Typeface typeface2 = Typeface.DEFAULT;
        C24750yX.A0D(typeface2);
        C41681s6 c41681s6 = c479229a.A06;
        C169057vI c169057vIA05 = C169037vG.A05(c41681s6, 0);
        c169057vIA05.A2Y(str);
        c169057vIA05.A2X(str3);
        c169057vIA05.A2T(ColorStateList.valueOf(iA02));
        c169057vIA05.A2S(ColorStateList.valueOf(-3355444));
        int iA022 = AbstractC165617oR.A02(c479229a, jA043);
        C169037vG c169037vG = c169057vIA05.A01;
        c169037vG.A09 = iA022;
        c169037vG.A0C = typeface2;
        c169037vG.A08 = 1;
        c169037vG.A01 = 8388627;
        c169037vG.A0h = z;
        c169037vG.A0i = false;
        c169037vG.A06 = 1;
        c169057vIA05.A2R(1);
        c169037vG.A04 = i;
        c169037vG.A07 = 0;
        c169037vG.A02 = 6;
        c169057vIA05.A2U(lengthFilter);
        c169057vIA05.A01.A0D = null;
        c169057vIA05.A2V(textWatcher);
        c169057vIA05.A1m(c57162hE);
        AbstractC49322Fi.A00(c169057vIA05, c29xA0d);
        c169057vIA05.A01.A0j = true;
        if (function1 != null) {
            c169057vIA05.A2W(AbstractC165607oQ.A0b(function1));
        }
        if (function12 != null) {
            c169057vIA05.A01.A0K = AbstractC165607oQ.A0b(function12);
        }
        C49302Fg c49302FgA03 = null;
        c169057vIA05.A01.A0I = AbstractC165607oQ.A0b(c43985Koc);
        C169037vG c169037vGA2O = c169057vIA05.A2O();
        C24750yX.A0C(c169037vGA2O);
        boolean z2 = this.A0E;
        if (z2) {
            EnumC41571rt enumC41571rt = EnumC41571rt.A0z;
            int iA03 = c41611rx.A03(jv7.A00, enumC41571rt);
            long jA0E = AbstractC165627oS.A0E();
            c49302FgA03 = AbstractC41926Jrr.A03(ng9, c41681s6, Integer.valueOf(iA03), null, 0.0f, C01892.fb_ic_caution_circle_filled_24, jA0E, jA0E);
            String str4 = this.A0A;
            long jA044 = AbstractC22363AkO.A04(12.0f);
            int iA032 = c41611rx.A03(jv7.A00, enumC41571rt);
            long jA045 = AbstractC165617oR.A04();
            C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, str4, 0, iA032);
            AbstractC165637oT.A1D(c479229a, c2imA0Y, 0, jA044);
            AbstractC165647oU.A0r(typeface2, c479229a, c2imA0Y, jA045);
            AbstractC165637oT.A1G(c2imA0Y, null, false);
            c2imA0Y.A2l(1);
            c2imA0Y.A33(null);
            AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c479229a, c2imA0Y, jA045), true, false);
            c2ikA0i2 = AbstractC165607oQ.A0i(null, c2imA0Y);
        } else {
            c2ikA0i2 = null;
        }
        C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iA002 = c41611rx.A00(jv7.A00);
        float fA05 = AbstractC165637oT.A05(c2h4A0V, 8.0d);
        Integer numValueOf = Integer.valueOf(z2 ? c41611rx.A03(jv7.A00, EnumC41571rt.A0z) : c41611rx.A03(jv7.A00, EnumC41571rt.A0f));
        C62O c62oA0j = AbstractC36438HSt.A0j();
        c62oA0j.setCornerRadius(fA05);
        c62oA0j.setColor(iA002);
        if (numValueOf != null) {
            c62oA0j.setStroke(1, numValueOf.intValue());
        }
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0R(AbstractC22362AkN.A0M(AbstractC22362AkN.A0P(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0t(C0RG.A00, new LayerDrawable((Drawable[]) AbstractC16250gj.A1E(c62oA0j).toArray(new Drawable[0])), 2), num, 1.0f, 1), 12.0d, 0), 70.0d, 0), num, 2, true), new C43772Kku(40, this, c2h4A0V), 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA002 = C61672qw.A00(null, num, 1.0f, 1);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        AbstractC22358AkJ.A1E(c169037vGA2O, c41681s63, AbstractC22360AkL.A0O(c2ikA0i, c41681s63), c2h4A0V2, c29xA002);
        c2h4A0V2.A00(c49302FgA03);
        c2h4A0V.A00(C2H5.A0X(c41681s62, c2h4A0V2, c29xA0W));
        return AbstractC165607oQ.A0Y(c2ikA0i2, c41681s6, c2h4A0V, c29xA00);
    }
}
