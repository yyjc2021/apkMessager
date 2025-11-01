package p000X;

import android.net.Uri;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9O5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9O5 extends C1H4 {
    public static final CallerContext A03 = CallerContext.A0B("PrivateReplyCommentDetailPostViewComponent");
    public static final long A04 = Double.doubleToRawLongBits(60.0d);
    public static final long A05 = AbstractC165627oS.A0D();
    public FbUserSession A00;
    public C194679Gh A01;
    public MigColorScheme A02;

    public static final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q, C9G5 c9g5) {
        String strA0n;
        if (c9g5 == null || (strA0n = c9g5.A0n()) == null) {
            return null;
        }
        float fA05 = AbstractC165607oQ.A05(c9g5) / AbstractC165607oQ.A04(c9g5);
        float fA01 = AbstractC480329m.A01(interfaceC881248q).A01(interfaceC881248q.BAl().A06(R.integer._name_removed__res_0x7f0c0021));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61672qw.A00(null, C0RG.A01, 1.0f, 1), C0RG.A0C, 0, Double.doubleToRawLongBits(200.0d));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C53E c53eA06 = C53C.A06(c2h4A0V.A00);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(strA0n);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2P(uriA04);
        c53eA06.A0V(fA05);
        c53eA06.A2T(A03);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        AbstractC165607oQ.A1J(c53gA0E, fA01);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A0D();
        return AbstractC165617oR.A0J(c53eA06.A00, c41681s6AgU, c2h4A0V, c29xA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0252 A[PHI: r6
      0x0252: PHI (r6v13 int) = (r6v12 int), (r6v20 int) binds: [B:54:0x024e, B:38:0x01bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C1GB c1gbA0J;
        String strA0n;
        HT4 ht4;
        HT4 ht4A0J;
        ImmutableList immutableListA0x;
        int size;
        int intValue;
        int intValue2;
        int i;
        C26T c26tA0F;
        HT4 ht42;
        HT4 ht4A0J2;
        C9G5 c9g5;
        HT4 ht43;
        HT4 ht4A0J3;
        TreeJNI treeJNI;
        HT4 ht44;
        HT4 ht4A0J4;
        HT4 ht45;
        C24750yX.A0G(c479229a, 0);
        C194679Gh c194679Gh = this.A01;
        HT4 ht46 = null;
        if (c194679Gh == null || (ht45 = (HT4) AbstractC12100Xa.A0a(c194679Gh.A0w(), 0)) == null) {
            z = false;
        } else {
            z = true;
            if (AbstractC12100Xa.A0a(AbstractC165607oQ.A0x(ht45, C9G7.class, 1048094064, -1769658065), 0) == null) {
            }
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        long j = A04;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, j);
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 0.0f, 1);
        Integer num3 = C0RG.A0u;
        C29X c29xA01 = C61692qy.A01(c29xA002, num3, false, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        c2h4A0V.A00(C2H5.A0Q(c41681s62, c29xA01));
        long jA05 = C18O.A05(EnumC45451zD.A07);
        Integer num4 = C0RG.A0A;
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, num4, 0, jA05), C0RG.A05, 0, A05);
        Integer num5 = C0RG.A01;
        C29X c29xA004 = C61672qw.A00(c29xA003, num5, 1.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C2JG c2jgA00 = C2JB.A00(c479229a, AY6.A00);
        C194679Gh c194679Gh2 = this.A01;
        String strA0k = (c194679Gh2 == null || (ht4A0J4 = C18N.A0J(c194679Gh2, C9G9.class, 954925063, -595284192)) == null) ? null : ht4A0J4.A0k();
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA012 = C61692qy.A01(C61672qw.A00(C61692qy.A01(null, num, C28u.STRETCH, 1), num5, 1.0f, 1), num3, true, 2);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        MigColorScheme migColorScheme = this.A02;
        String str = strA0k == null ? "" : strA0k;
        C29T c29t = C29T.A09;
        C29V c29v = C29V.A09;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        C188458uW c188458uW = new C188458uW(c2jgA00, 49);
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(AbstractC10760Rg.A0Z("... ", AbstractC480029j.A08(c2h4A0V4, 2132031408)));
        spannableStringBuilderA0A.setSpan(new StyleSpan(1), 4, spannableStringBuilderA0A.length(), 33);
        AbstractC165607oQ.A1H(spannableStringBuilderA0A, new C1931399g(c188458uW, 3), 0, 33);
        int i2 = AbstractC165627oS.A1Y(c2jgA00) ? 7 : Integer.MAX_VALUE;
        C29W c29w = C29W.A05;
        C29X c29xA013 = C61692qy.A01(null, C0RG.A08, true, 0);
        if (strA0k != null) {
            c29xA013 = AbstractC165637oT.A0U(c29xA013, strA0k, 0);
        }
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        AbstractC165627oS.A1I(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA013, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, spannableStringBuilderA0A, null, 1.0f, Float.MAX_VALUE, i2, true, false, true, false, false, false, false), c41681s63, c2h4A0V4, c2h4A0V3, c29xA012);
        c2h4A0V2.A00(C2H5.A0T(c41681s6, c2h4A0V3));
        if (z) {
            C194679Gh c194679Gh3 = this.A01;
            if (c194679Gh3 == null || (ht44 = (HT4) AbstractC12100Xa.A0a(c194679Gh3.A0w(), 0)) == null) {
                immutableListA0x = null;
                size = 0;
            } else {
                immutableListA0x = AbstractC165607oQ.A0x(ht44, C9G7.class, 1048094064, -1769658065);
                size = immutableListA0x.size();
            }
            int i3 = size;
            if (size > 3) {
                i3 = 2;
            }
            if (c194679Gh3 == null || (treeJNI = (TreeJNI) AbstractC12100Xa.A0a(c194679Gh3.A0w(), 0)) == null) {
                intValue = 0;
                if (c194679Gh3 == null) {
                    intValue2 = 0;
                    i = intValue + intValue2;
                    int i4 = size - i3;
                    if (i > size) {
                        i4 = i - i3;
                    }
                    C29X c29xA0O = AbstractC165637oT.A0O(C61682qx.A00(null, num2, 0, AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190071)), num4, EnumC45451zD.A05.A00(), 0);
                    C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V2, null, new C2H6(AbstractC480029j.A04(c2h4A0V2)), null, new C2H6(AbstractC480029j.A04(c2h4A0V2)));
                    long jA04 = AbstractC165617oR.A04();
                    C4FK c4fk = C120885mr.A0S;
                    C41681s6 c41681s64 = c2h4A0V2.A00;
                    AnonymousClass050 anonymousClass050 = c41681s64.A03.A01;
                    C77983jn c77983jn = anonymousClass050.A02;
                    boolean z2 = anonymousClass050.A0Y;
                    AnonymousClass655 anonymousClass655 = new AnonymousClass655(c41681s64);
                    for (int i5 = 0; i5 < i3; i5++) {
                        AnonymousClass655.A00(A05(anonymousClass655, (immutableListA0x == null || (ht43 = (HT4) AbstractC12100Xa.A0a(immutableListA0x, i5)) == null || (ht4A0J3 = C18N.A0J(ht43, C9G6.class, 103772132, -1081825828)) == null) ? null : (C9G5) ht4A0J3.A0R(C9G5.class, -1559891974)), anonymousClass655, Integer.valueOf(i5), false);
                    }
                    if (size > 3) {
                        if (immutableListA0x == null || (ht42 = (HT4) AbstractC12100Xa.A0a(immutableListA0x, i3)) == null || (ht4A0J2 = C18N.A0J(ht42, C9G6.class, 103772132, -1081825828)) == null || (c9g5 = (C9G5) ht4A0J2.A0R(C9G5.class, -1559891974)) == null) {
                            c26tA0F = null;
                        } else {
                            C29X c29xA0O2 = AbstractC165637oT.A0O(C61692qy.A01(null, num3, true, 2), num2, 200.0d, 0);
                            C41681s6 c41681s6AgU = anonymousClass655.AgU();
                            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s6AgU);
                            c2h4A0V5.A00(A05(c2h4A0V5, c9g5));
                            C29X c29xA005 = C61672qw.A00(AbstractC165637oT.A0O(null, num, (AbstractC165607oQ.A05(c9g5) / AbstractC165607oQ.A04(c9g5)) * 200.0f, 0), num5, 100.0f, 0);
                            C2GD c2gd = C2GD.ABSOLUTE;
                            Integer num6 = C0RG.A0Y;
                            C29X c29xA014 = C61692qy.A01(c29xA005, num6, c2gd, 1);
                            C41681s6 c41681s65 = c2h4A0V5.A00;
                            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s65);
                            C41681s6 c41681s66 = c2h4A0V6.A00;
                            C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s66);
                            c22594AoDA05.A0q(100.0f);
                            c22594AoDA05.A0b(100.0f);
                            MigColorScheme migColorScheme2 = this.A02;
                            c22594AoDA05.A2S(migColorScheme2.BHB());
                            c22594AoDA05.A2P();
                            c22594AoDA05.A2U(AbstractC480329m.A01(c2h4A0V6).A01(AbstractC480329m.A01(c2h4A0V6).A06(R.integer._name_removed__res_0x7f0c0021)));
                            c22594AoDA05.A15(migColorScheme2.Abf());
                            c22594AoDA05.A0U(0.5f);
                            c22594AoDA05.A2Y(C2H5.A0T(c41681s66, AbstractC165627oS.A0V(c41681s66)));
                            c2h4A0V6.A00(c22594AoDA05.A2N());
                            AbstractC165627oS.A1H(new C2H1(alignment, TextUtils.TruncateAt.END, interfaceC90634Ku, null, AbstractC165637oT.A0N(C61672qw.A00(null, num, 100.0f, 0), AbstractC165607oQ.A0t(num, C28u.CENTER, 1), num6, c2gd, 1), C29W.A02, enumC49722Gy, C29V.A0G, null, C29T.A06, migColorScheme2, null, AbstractC10760Rg.A08('+', i4), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s65, c2h4A0V6, c2h4A0V5, c29xA014);
                            c26tA0F = C2H5.A0F(c41681s6AgU, c2h4A0V5, c29xA0O2);
                        }
                        AnonymousClass655.A00(c26tA0F, anonymousClass655, Integer.valueOf(i3), false);
                    }
                    c1gbA0J = new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0O, null, AnonymousClass657.A08(c41681s64, c77983jn, AbstractC165617oR.A02(c2h4A0V2, jA04), z2), anonymousClass655.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
                }
            } else {
                intValue = treeJNI.getIntValue(-533581315);
            }
            TreeJNI treeJNI2 = (TreeJNI) AbstractC12100Xa.A0a(c194679Gh3.A0w(), 0);
            if (treeJNI2 != null) {
                intValue2 = treeJNI2.getIntValue(-1643847340);
            }
            i = intValue + intValue2;
            int i42 = size - i3;
            if (i > size) {
            }
            C29X c29xA0O3 = AbstractC165637oT.A0O(C61682qx.A00(null, num2, 0, AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190071)), num4, EnumC45451zD.A05.A00(), 0);
            C23198Ayq c23198AyqA002 = Ca6.A00(c2h4A0V2, null, new C2H6(AbstractC480029j.A04(c2h4A0V2)), null, new C2H6(AbstractC480029j.A04(c2h4A0V2)));
            long jA042 = AbstractC165617oR.A04();
            C4FK c4fk2 = C120885mr.A0S;
            C41681s6 c41681s642 = c2h4A0V2.A00;
            AnonymousClass050 anonymousClass0502 = c41681s642.A03.A01;
            C77983jn c77983jn2 = anonymousClass0502.A02;
            boolean z22 = anonymousClass0502.A0Y;
            AnonymousClass655 anonymousClass6552 = new AnonymousClass655(c41681s642);
            while (i5 < i3) {
            }
            if (size > 3) {
            }
            c1gbA0J = new C120995n2(c4fk2, c23198AyqA002, null, null, null, c29xA0O3, null, AnonymousClass657.A08(c41681s642, c77983jn2, AbstractC165617oR.A02(c2h4A0V2, jA042), z22), anonymousClass6552.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
        } else {
            if (c194679Gh != null && (ht4 = (HT4) AbstractC12100Xa.A0a(c194679Gh.A0w(), 0)) != null && (ht4A0J = C18N.A0J(ht4, C9G4.class, 103772132, -72495287)) != null) {
                ht46 = (HT4) ht4A0J.A0R(C9G3.class, 1122729372);
            }
            c1gbA0J = null;
            if (ht46 != null && (strA0n = ht46.A0n()) != null) {
                float fA05 = AbstractC165607oQ.A05(ht46) / AbstractC165607oQ.A04(ht46);
                float fA01 = AbstractC480329m.A01(c2h4A0V2).A01(AbstractC480329m.A01(c2h4A0V2).A06(R.integer._name_removed__res_0x7f0c0021));
                C29X c29xA006 = C61682qx.A00(C61682qx.A00(C61682qx.A00(C61672qw.A00(null, num5, 1.0f, 1), C0RG.A15, 0, Double.doubleToRawLongBits(300.0d)), num4, 0, C18O.A05(EnumC45451zD.A05)), C0RG.A0F, 0, C18O.A05(EnumC45451zD.A08));
                C41681s6 c41681s67 = c2h4A0V2.A00;
                C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s67);
                C53E c53eA06 = C53C.A06(c2h4A0V7.A00);
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(strA0n);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                c53eA06.A2P(uriA04);
                c53eA06.A0V(fA05);
                c53eA06.A2T(A03);
                C53G c53gA0E = AbstractC165607oQ.A0E();
                AbstractC165607oQ.A1J(c53gA0E, fA01);
                AbstractC165617oR.A18(c53eA06, c53gA0E);
                c53eA06.A0D();
                c1gbA0J = AbstractC165617oR.A0J(c53eA06.A00, c41681s67, c2h4A0V7, c29xA006);
            }
        }
        AbstractC165627oS.A1I(c1gbA0J, c41681s62, c2h4A0V2, c2h4A0V, c29xA004);
        return C2H5.A0T(c41681s6, c2h4A0V);
    }
}
