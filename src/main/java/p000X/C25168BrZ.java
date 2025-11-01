package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BrZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25168BrZ extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;
    public Function0 A03;
    public Function2 A04;
    public boolean A05;

    private final C25126Bqt A05(C2GD c2gd) {
        MigColorScheme migColorScheme = this.A01;
        EnumC34121dP enumC34121dP = EnumC34121dP.A03;
        C28260DSg c28260DSgA00 = C28260DSg.A00(this, 14);
        int iAWt = migColorScheme.AWt();
        C29Y c29y = C29X.A02;
        return new C25126Bqt(C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, 0)), C0RG.A0Y, c2gd, 1), migColorScheme, EnumC93924aW.A02, enumC34121dP, c28260DSgA00, null, null, null, iAWt, false, false, false, true);
    }

    private final ImmutableList A06(InterfaceC881248q interfaceC881248q, C27035Cnl c27035Cnl, List list, boolean z) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (((InterfaceC30147EAh) obj).AuR() == z) {
                arrayListA0t.add(obj);
            }
        }
        Iterator it = AbstractC12100Xa.A11(arrayListA0t).iterator();
        while (it.hasNext()) {
            C0BU c0bu = (C0BU) it.next();
            int i = c0bu.A00;
            InterfaceC30147EAh interfaceC30147EAh = (InterfaceC30147EAh) c0bu.A01;
            if (i > 0) {
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61682qx.A00(null, C0RG.A09, 0, Double.doubleToRawLongBits(64.0d));
                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                builderA0x.add((Object) AbstractC165617oR.A0J(new C22721AqR(null, this.A01, 0), c41681s6AgU, AbstractC165627oS.A0V(c41681s6AgU), c29xA00));
            }
            C28u c28u = C28u.CENTER;
            C29Y c29y2 = C29X.A02;
            AnonymousClass271 anonymousClass271A0b = null;
            C29X c29xA002 = C61682qx.A00(null, C0RG.A0u, 0, AbstractC22352AkD.A05(c27035Cnl.A00 ? 56 : 40));
            Integer num = C0RG.A08;
            C29X c29xA01 = C61692qy.A01(c29xA002, num, true, 0);
            C29974E3p c29974E3pA00 = C29974E3p.A00(this, interfaceC30147EAh, 37);
            Integer num2 = C0RG.A1G;
            C29X c29xA0T = AbstractC165637oT.A0T(c29xA01, num2, c29974E3pA00);
            C41681s6 c41681s6AgU2 = interfaceC881248q.AgU();
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU2);
            Integer num3 = C0RG.A0C;
            C29X c29xA0Q = AbstractC22362AkN.A0Q(AbstractC22360AkL.A0U(null, num3, 1), 12.0d, 0);
            Integer num4 = C0RG.A00;
            C29X c29xA012 = C61692qy.A01(c29xA0Q, num4, c28u, 1);
            C41681s6 c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            MigColorScheme migColorScheme = this.A01;
            EnumC34131dQ enumC34131dQAs2 = interfaceC30147EAh.As2();
            EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
            EnumC45781zm enumC45781zm = z ? EnumC45781zm.A0I : EnumC45781zm.A02;
            Integer num5 = C0RG.A01;
            AbstractC22359AkK.A1J(new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQAs2, enumC45771zl, null, enumC45781zm, migColorScheme, num5), c41681s6, c2h4A0V2, c2h4A0V, c29xA012);
            C29X c29xA0O = AbstractC22362AkN.A0O(AbstractC165637oT.A0O(AbstractC22361AkM.A0O(null, num5, 1), num2, c27035Cnl.A00 ? 4 : 12, 0), c27035Cnl.A00 ? 16 : 24, 0);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
            Resources resourcesA0E = AbstractC22358AkJ.A0E(c2h4A0V3.A00);
            String strBK1 = interfaceC30147EAh.BK1(resourcesA0E);
            C29T c29t = C29T.A09;
            C29V c29v = C29V.A09;
            C29X c29xA003 = C61682qx.A00(C61692qy.A01(null, num, true, 0), C0RG.A0D, 0, AbstractC22352AkD.A05(c27035Cnl.A00 ? 0 : 4));
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
            EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
            c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA003, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strBK1, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, true, false));
            AbstractC165627oS.A1I(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61692qy.A01(null, num, true, 0), null, enumC49722Gy, C29V.A0B, null, C29T.A04, migColorScheme, null, interfaceC30147EAh.BGp(resourcesA0E), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, true, true, false, false, false, false), c41681s6, c2h4A0V3, c2h4A0V, c29xA0O);
            C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(num3, 0.0f, 1), num4, c28u, 1);
            C28u c28u2 = C28u.FLEX_END;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6);
            if (!z) {
                C29X c29xA0P = AbstractC165637oT.A0P(null, num5, 0);
                long jA0D = AbstractC165627oS.A0D();
                C29X c29xA004 = C61682qx.A00(C61682qx.A00(c29xA0P, num3, 0, jA0D), C0RG.A0Y, 0, jA0D);
                C41681s6 c41681s62 = c2h4A0V4.A00;
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
                C78993ln c78993lnA05 = C78983lm.A05(c2h4A0V5.A00);
                c78993lnA05.A2R(this.A01.AWr());
                c78993lnA05.A2Q(8.0f);
                anonymousClass271A0b = AbstractC22354AkF.A0b(c78993lnA05.A2O(), c41681s62, c2h4A0V5, c29xA004);
            }
            builderA0x.add((Object) AbstractC165607oQ.A0c(AbstractC22354AkF.A0c(anonymousClass271A0b, c41681s6, c2h4A0V4, c29xA0N, c28u2), c41681s6AgU2, c2h4A0V, c29xA0T));
        }
        return C1C4.A01(builderA0x);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean z;
        int i;
        String strA08;
        AbstractC26053CPw cax;
        C113415Tr c113415TrA2N;
        C113415Tr c113415TrA2N2;
        int i2;
        C24750yX.A0G(c479229a, 0);
        List list = this.A02;
        boolean z2 = list instanceof Collection;
        boolean z3 = false;
        if (z2 && list.isEmpty()) {
            z = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((InterfaceC30147EAh) it.next()).AuR()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (!z2 || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((InterfaceC30147EAh) it2.next()).AuR()) {
                    z3 = true;
                    break;
                }
            }
        }
        C29Y c29y = C29X.A02;
        int iBHB = this.A01.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        Integer num2 = C0RG.A01;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC22361AkM.A0O(c29xA0d, num2, 1), num2, 2, true);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (z) {
            i = 2132030048;
        } else {
            c2h4A0V.A00(A05(C2GD.RELATIVE));
            i = 2132030047;
        }
        String strA082 = AbstractC480029j.A08(c2h4A0V, i);
        if (z) {
            strA08 = null;
            cax = new CAX(CO9.A02, 1.4395604f, false);
        } else {
            strA08 = !this.A05 ? AbstractC480029j.A08(c2h4A0V, 2132030044) : null;
            cax = CAZ.A00(COA.A05, null);
        }
        C27035Cnl c27035Cnl = (C27035Cnl) AbstractC272018e.A05(82103);
        List list2 = this.A02;
        ImmutableList immutableListA06 = A06(c2h4A0V, c27035Cnl, list2, false);
        ImmutableList immutableListA062 = A06(c2h4A0V, c27035Cnl, list2, true);
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s62);
        AnonymousClass271 anonymousClass271A0c = null;
        if (z) {
            C113425Ts c113425TsA05 = C113415Tr.A05(c41681s62);
            c113425TsA05.A2S(AbstractC480029j.A08(c2h4A0V, 2132032731));
            AbstractC165617oR.A1C(c113425TsA05, EnumC45451zD.A03);
            c113425TsA05.A2R(this.A01);
            c113415TrA2N = c113425TsA05.A2N();
        } else {
            c113415TrA2N = null;
        }
        c22790ArhA05.A2Q(c113415TrA2N);
        C22790Arh c22790ArhA052 = C22789Arg.A05(c41681s62);
        c22790ArhA052.A0Z(0.0f);
        c22790ArhA052.A2R(immutableListA06);
        float f = 20.0f / 2.0f;
        c22790ArhA052.A2O(f);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        AbstractC165617oR.A1H(c22790ArhA052, enumC45451zD);
        AbstractC165617oR.A1B(c22790ArhA052, enumC45451zD);
        c22790ArhA052.A0D();
        c22790ArhA05.A2Q(c22790ArhA052.A01);
        if (z3) {
            C113425Ts c113425TsA052 = C113415Tr.A05(c41681s62);
            c113425TsA052.A2S(AbstractC480029j.A08(c2h4A0V, 2132032732));
            AbstractC165617oR.A1C(c113425TsA052, EnumC45451zD.A03);
            c113425TsA052.A2R(this.A01);
            c113415TrA2N2 = c113425TsA052.A2N();
        } else {
            c113415TrA2N2 = null;
        }
        c22790ArhA05.A2Q(c113415TrA2N2);
        C22790Arh c22790ArhA053 = C22789Arg.A05(c41681s62);
        c22790ArhA053.A0Z(0.0f);
        c22790ArhA053.A2R(immutableListA062);
        c22790ArhA053.A2O(f);
        AbstractC165617oR.A1H(c22790ArhA053, enumC45451zD);
        AbstractC165617oR.A1B(c22790ArhA053, enumC45451zD);
        c22790ArhA053.A0D();
        C22789Arg c22789ArgA06 = C22790Arh.A06(c22790ArhA053.A01, c22790ArhA05);
        C24750yX.A0C(c22789ArgA06);
        C22828AsM c22828AsM = new C22828AsM(c22789ArgA06, null, null, null, null, null, jA04, jA04, false, false, false, false, true, true);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (z) {
            List list3 = this.A02;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it3 = list3.iterator();
                i2 = 0;
                while (it3.hasNext()) {
                    if (!((InterfaceC30147EAh) it3.next()).AuR() && (i2 = i2 + 1) < 0) {
                        AbstractC16250gj.A1K();
                        throw C0RU.createAndThrow();
                    }
                }
            }
            C41681s6 c41681s63 = c2h4A0V2.A00;
            Context context = c41681s63.A0C;
            String strA0r = AbstractC22360AkL.A0r(context.getResources(), i2, R.plurals._name_removed__res_0x7f1200df);
            C24750yX.A0C(strA0r);
            Resources resourcesA0F = C18N.A0F(context);
            C0DK c0dk = new C0DK(resourcesA0F);
            MigColorScheme migColorScheme = this.A01;
            AbstractC165617oR.A15(c0dk, strA0r, new ForegroundColorSpan(migColorScheme.B0M()), 33);
            SpannableString spannableStringA00 = c0dk.A00();
            C0DK c0dk2 = new C0DK(resourcesA0F);
            AbstractC165617oR.A15(c0dk2, spannableStringA00, new StyleSpan(1), 33);
            SpannableString spannableStringA002 = c0dk2.A00();
            C29X c29xA0L = AbstractC22363AkO.A0L(C61692qy.A01(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), num, C28u.CENTER, 1), EnumC45451zD.A03, 0);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C22765ArH c22765ArHA05 = C22766ArI.A05(c2h4A0V3.A00);
            c22765ArHA05.A2M(false);
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2y;
            C22766ArI c22766ArI = c22765ArHA05.A01;
            c22766ArI.A02 = enumC34131dQ;
            c22766ArI.A03 = C39K.A05;
            c22766ArI.A00 = 24;
            c22765ArHA05.A2T(spannableStringA002);
            c22765ArHA05.A2R(migColorScheme);
            anonymousClass271A0c = AbstractC165607oQ.A0c(c22765ArHA05.A2N(), c41681s63, c2h4A0V3, c29xA0L);
        }
        c2h4A0V2.A00(anonymousClass271A0c);
        c2h4A0V.A00(new C25014Bp5(null, CJ9.A02, null, new BW6(AbstractC165617oR.A0H(c22828AsM, c41681s62, c2h4A0V2), z ? null : new BT7(DFH.A01(this, 67), null, AbstractC480029j.A08(c2h4A0V, 2132019593), null), null, cax, strA082, strA08, null, 0, null, null, true, true), this.A01, false));
        if (z) {
            c2h4A0V.A00(A05(C2GD.ABSOLUTE));
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0R);
    }
}
