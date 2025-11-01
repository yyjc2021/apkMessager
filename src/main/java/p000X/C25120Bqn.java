package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.InputFilter;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bqn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25120Bqn extends C1H4 {
    public final AbstractC26204CYl A00;
    public final MigColorScheme A01;
    public final Integer A02;
    public final String A03;
    public final List A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final float A08;
    public final Integer A09;
    public final boolean A0A;
    public final boolean A0B;

    public C25120Bqn(AbstractC26204CYl abstractC26204CYl, MigColorScheme migColorScheme, Integer num, Integer num2, String str, List list, float f, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        AbstractC165637oT.A1P(migColorScheme, str, num2);
        AbstractC165617oR.A1W(list, 9, abstractC26204CYl);
        this.A01 = migColorScheme;
        this.A03 = str;
        this.A09 = num;
        this.A02 = num2;
        this.A06 = z;
        this.A07 = z2;
        this.A0B = z3;
        this.A05 = z4;
        this.A04 = list;
        this.A0A = z5;
        this.A08 = f;
        this.A00 = abstractC26204CYl;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29350DrD.A00, AbstractC22352AkD.A1b(c479229a));
        Object objA00 = C29691Dwk.A00(c479229a, this, new Object[0], 36);
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, C29351DrE.A00, new Object[0]);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, new C29674DwT(this, 20));
        C29X c29xA0M = AbstractC22362AkN.A0M(AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(C0RG.A0A, 0, AbstractC22352AkD.A04(this.A08)), 0, AbstractC165627oS.A0B()), 44.0d, 0);
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(c29xA0M, num, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean z = this.A0B;
        if (z) {
            C29X c29xA0W = AbstractC22360AkL.A0W(null, C29979E3u.A00(c2jgA0T, c57162hE, this, c2h4A0V, 38), 2);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V2);
            boolean z2 = this.A05;
            c2ggA0K.A2P(z2 ? -10723742 : -1);
            c2ggA0K.A0u(8.0f);
            c2ggA0K.A1Q(AbstractC50172Iv.A03(0.0f, 0, this.A01.BCk()));
            c2ggA0K.A2T(c45761zk.A09(EnumC34131dQ.A2a));
            AbstractC22353AkE.A1H(c2ggA0K, c2h4A0V2, 2132033681);
            c2ggA0K.A2M(!z2);
            c2ggA0K.A0Z(0.0f);
            c2ggA0K.A2U(ImageView.ScaleType.FIT_END);
            AbstractC165607oQ.A1M(c2ggA0K);
            AbstractC165617oR.A17(c2ggA0K, c2h4A0V2);
            c2h4A0V.A00(C2H5.A0C(c41681s62, c2h4A0V2, c29xA0W));
        }
        C29X c29xA01 = C61692qy.A01(null, num, objA00, 2);
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA01, num2, 1.0f, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(z ? 4.0d : 16.0d);
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0M2 = AbstractC165637oT.A0M(c29xA00, AbstractC22354AkF.A0o(0, jDoubleToRawLongBits), 0, jA06);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22360AkL.A0T(C61672qw.A00(AbstractC165637oT.A0Q(null, num, 0, 2), num2, 1.0f, 1), 0, jA06), num, new C22549AnT(27, c57162hE, c2h4A0V3, this));
        Integer num3 = this.A09;
        String strA08 = num3 != null ? AbstractC480029j.A08(c2h4A0V3, num3.intValue()) : "";
        String str = this.A03;
        InputFilter.LengthFilter lengthFilter = new InputFilter.LengthFilter(5000);
        boolean z3 = this.A06;
        int i = z3 ? -3355444 : -1;
        C29T c29t = C29T.A09;
        long jA0A = AbstractC165637oT.A0A(AbstractC165607oQ.A03(c29t));
        C2I4 c2i4A04 = AbstractC49822Hj.A04(c29t);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        Context context = c41681s64.A0C;
        C24750yX.A0C(context);
        Typeface typefaceA00 = c2i4A04.A00(context);
        boolean z4 = this.A0A;
        C22660ApM c22660ApMA00 = C22660ApM.A00(c2jgA0T, this, 8);
        C29965E3g c29965E3gA00 = C29965E3g.A00(this, 36);
        C169057vI c169057vIA05 = C169037vG.A05(c41681s64, 0);
        c169057vIA05.A2Y(str);
        c169057vIA05.A2X(strA08);
        c169057vIA05.A2T(ColorStateList.valueOf(i));
        c169057vIA05.A2S(ColorStateList.valueOf(-3355444));
        int iA02 = AbstractC165617oR.A02(c2h4A0V3, jA0A);
        C169037vG c169037vG = c169057vIA05.A01;
        c169037vG.A09 = iA02;
        c169037vG.A0C = typefaceA00;
        c169037vG.A08 = 1;
        c169037vG.A01 = 8388627;
        c169037vG.A0h = z4;
        c169037vG.A0i = false;
        c169037vG.A06 = 1;
        c169057vIA05.A2R(1);
        c169037vG.A04 = 16385;
        c169037vG.A07 = 0;
        c169037vG.A02 = 1073741830;
        c169057vIA05.A2U(lengthFilter);
        c169057vIA05.A01.A0D = null;
        c169057vIA05.A1m(c57162hE);
        AbstractC49322Fi.A00(c169057vIA05, c29xA0Y);
        c169057vIA05.A01.A0j = false;
        c169057vIA05.A2W(AbstractC165607oQ.A0b(c22660ApMA00));
        c169057vIA05.A01.A0K = AbstractC165607oQ.A0b(c29965E3gA00);
        C169037vG c169037vGA2O = c169057vIA05.A2O();
        C24750yX.A0C(c169037vGA2O);
        c2h4A0V3.A00(c169037vGA2O);
        Integer num4 = this.A02;
        if (num4 != num) {
            c2h4A0V3.A00(AbstractC41981JtC.A03(null, new JWS("", new C22549AnT(28, c2jgA0T, c2h4A0V3, this)), K7K.A00, new IRE(num4 == num2 ? SY2.A2Y : SY2.A26, EnumC40079Izt.SIZE_24, EnumC40081Izv.FILLED, z3 ? EnumC41571rt.A1A : EnumC41571rt.A07, (HTO) I1I.A0G(HTO.A00, null, null, AbstractC22352AkD.A0f(AbstractC165617oR.A05()), null, null, AbstractC22352AkD.A0f(jA06), null, null, null)), c2h4A0V3, null));
        }
        return AbstractC165617oR.A0J(C2H5.A0Y(c41681s63, c2h4A0V3, c29xA0M2), c41681s6, c2h4A0V, c29xA0P);
    }
}
