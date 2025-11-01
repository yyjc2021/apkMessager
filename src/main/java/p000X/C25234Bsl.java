package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bsl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25234Bsl extends C1H4 {
    public final FbUserSession A00;
    public final C45761zk A01;
    public final C31757Es4 A02;
    public final MigColorScheme A03;
    public final Integer A04;
    public static final C29T A06 = C29T.A02;
    public static final EnumC45451zD A05 = EnumC45451zD.A03;

    public C25234Bsl(FbUserSession fbUserSession, C45761zk c45761zk, C31757Es4 c31757Es4, MigColorScheme migColorScheme, Integer num) {
        AbstractC22363AkO.A1U(fbUserSession, c31757Es4, migColorScheme, c45761zk);
        this.A00 = fbUserSession;
        this.A02 = c31757Es4;
        this.A03 = migColorScheme;
        this.A01 = c45761zk;
        this.A04 = num;
    }

    private final C1GB A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4) {
        EnumC32497FMp enumC32497FMp;
        EnumC32497FMp enumC32497FMp2;
        C31757Es4 c31757Es4 = this.A02;
        String str = c31757Es4.A08;
        if (str == null || str.length() == 0) {
            if (c31757Es4.A00 != EnumC32497FMp.FETCHING) {
                return null;
            }
            C41681s6 c41681s6AgU = interfaceC881248q.AgU();
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
            C41681s6 c41681s6 = c2h4A0V.A00;
            c2h4A0V.A00(A07(c41681s6, 0));
            c2h4A0V.A00(A07(c41681s6, 1));
            c2h4A0V.A00(A07(c41681s6, 2));
            return AbstractC165617oR.A0H(A07(c41681s6, 3), c41681s6AgU, c2h4A0V);
        }
        CharSequence charSequenceAppend = str;
        C22580Anz c22580Anz = new C22580Anz(this, c2jg, 18);
        String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132018318);
        Integer num = this.A04;
        int iIntValue = num != null ? num.intValue() : 4;
        Context context = interfaceC881248q.AgU().A0C;
        Resources resources = context.getResources();
        int i = resources.getDisplayMetrics().widthPixels;
        EnumC45451zD enumC45451zD = A05;
        int iA04 = i - (AbstractC81593qX.A04(resources, AbstractC165607oQ.A02(enumC45451zD)) * 2);
        C29T c29t = A06;
        Typeface typefaceA00 = AbstractC49822Hj.A04(c29t).A00(context);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        int iA06 = AbstractC81593qX.A06(resources, AbstractC165607oQ.A03(c29t));
        Integer numValueOf = Integer.valueOf(iIntValue);
        C40288J8j c40288J8j = new C40288J8j();
        c40288J8j.A03 = iA04;
        c40288J8j.A04 = typefaceA00;
        c40288J8j.A00 = 1.0f;
        c40288J8j.A05 = alignment;
        c40288J8j.A02 = iA06;
        c40288J8j.A01 = iIntValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        SpannableString spannableStringA04 = AbstractC42005Jtd.A04(c22580Anz, AbstractC40473JFs.A00(c40288J8j, null, null, numValueOf, true), str, strA08);
        if (spannableStringA04 != null) {
            charSequenceAppend = spannableStringA04;
        }
        boolean z = charSequenceAppend instanceof Spannable;
        if (AbstractC165627oS.A1Y(c2jg) && z) {
            C22580Anz c22580Anz2 = new C22580Anz(this, c2jg, 18);
            SpannableString spannableStringValueOf = SpannableString.valueOf(AbstractC480029j.A08(interfaceC881248q, 2132018317));
            spannableStringValueOf.setSpan(c22580Anz2, 0, spannableStringValueOf.length(), 33);
            charSequenceAppend = AbstractC165607oQ.A0A(str).append((CharSequence) " ").append((CharSequence) spannableStringValueOf);
            C24750yX.A0C(charSequenceAppend);
        }
        if (AbstractC165627oS.A1Y(c2jg2) && !AbstractC165627oS.A1Y(c2jg) && z) {
            c2jg2.A02();
            C27289Cs3 c27289Cs3 = c31757Es4.A02;
            if (c27289Cs3 != null) {
                C35347GqU c35347GqU = c27289Cs3.A02;
                ((C5TV) C1C7.A02(c35347GqU.A02, c35347GqU.A03, 49281)).A0H(c27289Cs3.A01, FLC.A0B, c31757Es4.A03, c31757Es4.A05, c31757Es4.A07, -1);
            }
        }
        if (AbstractC165627oS.A1Y(c2jg4) && ((enumC32497FMp = c31757Es4.A00) == (enumC32497FMp2 = EnumC32497FMp.COMPLETE) || enumC32497FMp == EnumC32497FMp.SNIPPET_ERROR)) {
            c2jg4.A02();
            if (c31757Es4.A02 != null) {
                GK3 gk3 = (GK3) C272118f.A01(99235);
                C273418w.A0C(gk3.A02).markerEnd(814293178, gk3.A00, C18O.A1W(enumC32497FMp, enumC32497FMp2) ? (short) 2 : (short) 3);
                gk3.A01 = false;
            }
        }
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A03;
        C29Y c29y = C29X.A02;
        return new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0Y(AbstractC22361AkM.A0P(AbstractC22360AkL.A0V(null, new C22667ApT(25, charSequenceAppend, this, c2jg3)), new C29728DxL(3, this, c2jg, fbUserSession, z)), AbstractC22353AkE.A0n(0, C18O.A05(enumC45451zD)), 0, AbstractC22359AkK.A06()), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, charSequenceAppend, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
    }

    private final AnonymousClass271 A06(InterfaceC881248q interfaceC881248q) {
        String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132018316);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A03;
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1)), C0RG.A01, 1.0f, 1);
        C2H1 c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA00, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        long jA07 = AbstractC22359AkK.A07();
        C29X c29xA0e = AbstractC22362AkN.A0e(AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A0G, 0, jA07), AbstractC22353AkE.A0m(0, AbstractC480029j.A02(interfaceC881248q)), 0, AbstractC480029j.A00(interfaceC881248q)), interfaceC881248q, C01882._name_removed__res_0x7f190040, 0);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        C50202Iy c50202Iy = C50202Iy.A01;
        C24750yX.A0C(c50202Iy);
        c49312FhA05.A2S(c50202Iy.A05(C41681s6.A00(c41681s6), C2J0.A0B));
        c49312FhA05.A1K(C01882._name_removed__res_0x7f190041);
        c49312FhA05.A1A(C01882._name_removed__res_0x7f190041);
        c49312FhA05.A2Q();
        c49312FhA05.A1o(c28u);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        AbstractC22355AkG.A1K(c41681s6, c2h4A0V, C61682qx.A00(null, num, 0, AbstractC480029j.A00(c2h4A0V)));
        c2h4A0V.A00(c2h1);
        C2GF c2gfA0E = null;
        if (this.A02.A07.length() != 0) {
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A2l, this.A01);
            AbstractC22354AkF.A1D(c2ggA05, migColorScheme);
            AbstractC22356AkH.A1D(c2ggA05);
            c2ggA05.A1o(c28u);
            AbstractC22360AkL.A1D(c2ggA05, AbstractC22361AkM.A0P(null, new C22538AnI(21, c2h4A0V, this)), num, new C190528y9(this, 40));
            c2gfA0E = AbstractC22352AkD.A0E(c2ggA05);
        }
        return AbstractC165617oR.A0J(c2gfA0E, c41681s6AgU, c2h4A0V, c29xA0e);
    }

    private final C38666IUh A07(C41681s6 c41681s6, int i) {
        C38328IHd c38328IHdA05 = C38666IUh.A05(c41681s6);
        Integer num = C0RG.A0C;
        C38666IUh c38666IUh = c38328IHdA05.A01;
        c38666IUh.A03 = num;
        BitSet bitSet = c38328IHdA05.A02;
        bitSet.set(2);
        c38666IUh.A02 = this.A03;
        bitSet.set(1);
        c38666IUh.A01 = i;
        bitSet.set(0);
        c38666IUh.A00 = AbstractC22352AkD.A01(c38328IHdA05, 12.0f);
        c38328IHdA05.A0a(12.0f);
        AbstractC165617oR.A1H(c38328IHdA05, A05);
        c38328IHdA05.A0r(i != 3 ? 8.0f : 12.0f);
        if (i == 3) {
            c38328IHdA05.A0q(35.0f);
        }
        AbstractC88894Cm.A05(c38328IHdA05.A02, c38328IHdA05.A03, 3);
        c38328IHdA05.A0D();
        C38666IUh c38666IUh2 = c38328IHdA05.A01;
        C24750yX.A0C(c38666IUh2);
        return c38666IUh2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C9M8 c9m8;
        boolean zEquals;
        int i;
        String str;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C187098rB(this, 42));
        C2JG c2jgA002 = C2JB.A00(c479229a, C29470Dt9.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29469Dt8.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C29467Dt6.A00);
        C2JG c2jgA005 = C2JB.A00(c479229a, C29468Dt7.A00);
        Boolean bool = (Boolean) c2jgA002.A00();
        C2JI.A00(c479229a, new C22430AlU(15, c2jgA003, bool.booleanValue()), new Object[]{bool});
        C31757Es4 c31757Es4 = this.A02;
        int iOrdinal = c31757Es4.A00.ordinal();
        C26T c26tA0F = null;
        if (iOrdinal == 1) {
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            FbUserSession fbUserSession = this.A00;
            c2h4A0V.A00(A06(c2h4A0V));
            c2h4A0V.A00(A05(fbUserSession, c2h4A0V, c2jgA002, c2jgA003, c2jgA004, c2jgA005));
            if (c31757Es4.A0G) {
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61672qw.A00(AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0n(0, AbstractC22359AkK.A07()), 0, AbstractC480029j.A00(c2h4A0V)), C0RG.A00, 50.0f, 0);
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                String str2 = c31757Es4.A0A;
                if (C24750yX.areEqual(str2, "BING") || C24750yX.areEqual(str2, "GOOGLE")) {
                    MigColorScheme migColorScheme = this.A03;
                    ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(migColorScheme.Az7());
                    String str3 = c31757Es4.A0B;
                    String strA00 = C24750yX.areEqual(str2, "BING") ? AbstractC165597oP.A00(149) : AbstractC165597oP.A00(186);
                    String strA002 = C24750yX.areEqual(str2, "BING") ? AbstractC165597oP.A00(190) : AbstractC165597oP.A00(191);
                    EnumC142696ls enumC142696ls = EnumC142696ls.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                    C90W c90w = new C90W(45, c2h4A0V2, this);
                    C24750yX.A0G(fbUserSession, 1);
                    c9m8 = new C9M8();
                    c9m8.A02 = fbUserSession;
                    c9m8.A03 = migColorScheme;
                    c9m8.A00 = colorDrawableA06;
                    c9m8.A06 = str3;
                    c9m8.A05 = strA00;
                    c9m8.A04 = strA002;
                    c9m8.A01 = enumC142696ls;
                    c9m8.A07 = c90w;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c9m8 = null;
                }
                c2h4A0V2.A00(c9m8);
                C29X c29xA0W = AbstractC22360AkL.A0W(null, new C22538AnI(22, c2h4A0V2, this), 2);
                String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132018319);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                Context context = c41681s63.A0C;
                Typeface typefaceA01 = C43911wQ.A01(context, C0RG.A0C);
                long jA05 = AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190030);
                int color = context.getColor(C01872._name_removed__res_0x7f180095);
                long jA04 = AbstractC165617oR.A04();
                C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, strA08, 0, color);
                AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, jA05);
                AbstractC165647oU.A0r(typefaceA01, c2h4A0V2, c2imA0Y, jA04);
                c2imA0Y.A30(null);
                AbstractC22364AkP.A14(c2imA0Y, true);
                AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA04), true, false);
                AbstractC165637oT.A14(null, c2h4A0V2, c29xA0W, c2imA0Y);
                c26tA0F = C2H5.A0F(c41681s62, c2h4A0V2, c29xA00);
            }
            c2h4A0V.A00(c26tA0F);
            List list = c31757Es4.A0F;
            C120995n2 c120995n2 = null;
            if (!list.isEmpty()) {
                C0CN c0cn = new C0CN();
                C29Y c29y2 = C29X.A02;
                C29X c29xA0e = AbstractC22362AkN.A0e(null, c2h4A0V, C01882._name_removed__res_0x7f19003d, 0);
                EnumC45451zD enumC45451zD = EnumC45451zD.A05;
                C29X c29xA0I = AbstractC22363AkO.A0I(c29xA0e, enumC45451zD, 0);
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
                C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(C18O.A05(enumC45451zD)), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD2)), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD2)));
                long jA042 = AbstractC165617oR.A04();
                C4FK c4fk = C120885mr.A0S;
                C41681s6 c41681s64 = c2h4A0V.A00;
                AnonymousClass050 anonymousClass050 = c41681s64.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z = anonymousClass050.A0Y;
                AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s64);
                AnonymousClass655.A02(anonymousClass655A0Y, list, E1I.A00, new C22449Alp(10, c0cn, this));
                c120995n2 = new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0I, null, AnonymousClass657.A08(c41681s64, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA042), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
            }
            return AbstractC165617oR.A0H(c120995n2, c41681s6, c2h4A0V);
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 4 || (str = c31757Es4.A08) == null || str.length() == 0) {
                return null;
            }
            C41681s6 c41681s65 = c479229a.A06;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s65);
            FbUserSession fbUserSession2 = this.A00;
            c2h4A0V3.A00(A06(c2h4A0V3));
            return AbstractC165617oR.A0H(A05(fbUserSession2, c2h4A0V3, c2jgA002, c2jgA003, c2jgA004, c2jgA005), c41681s65, c2h4A0V3);
        }
        if (C24750yX.areEqual(c2jgA00.A00(), "thinking") && c31757Es4.A03 == null) {
            AnonymousClass001.A09().postDelayed(new RunnableC28635DeK(c2jgA00), 2500L);
            AnonymousClass001.A09().postDelayed(new RunnableC28636DeL(c2jgA00), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            AnonymousClass001.A09().postDelayed(new RunnableC28637DeM(c2jgA00), 7500L);
        } else if ((C24750yX.areEqual(c2jgA00.A00(), "thinking") || (C24750yX.areEqual(c2jgA00.A00(), "searching") && c31757Es4.A03 != null)) && !AbstractC18130li.A0Q(c31757Es4.A08)) {
            c2jgA00.A03("summarizing");
        }
        String strA0q = AbstractC22352AkD.A0q(c2jgA00);
        int iHashCode = strA0q.hashCode();
        if (iHashCode == -1206519362) {
            zEquals = strA0q.equals("summarizing");
            i = 2132018314;
        } else {
            if (iHashCode != 1224578480) {
                if (iHashCode == 1778217274) {
                    zEquals = strA0q.equals("searching");
                    i = 2132018313;
                }
                i = 2132018312;
                String strA082 = AbstractC480029j.A08(c479229a, i);
                C29Y c29y3 = C29X.A02;
                Integer num = C0RG.A01;
                C29X c29xA002 = C61672qw.A00(null, num, 1.0f, 1);
                C2H1 c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0B, null, C29T.A03, this.A03, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
                C39014Iem c39014Iem = new C39014Iem();
                c39014Iem.A04(2500L);
                c39014Iem.A00.A03 = 0.0f;
                c39014Iem.A01(1.0f);
                c39014Iem.A02(0.46f);
                C40832JUj c40832JUjA00 = c39014Iem.A00();
                C24750yX.A0C(c40832JUjA00);
                C25271BtR c25271BtR = new C25271BtR(c2h1, c29xA002, c40832JUjA00, C29990E4f.A00);
                C29X c29xA003 = C61682qx.A00(AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A0G, 0, AbstractC22359AkK.A07()), AbstractC22353AkE.A0m(0, AbstractC480029j.A02(c479229a)), 0, AbstractC480029j.A00(c479229a)), C0RG.A0Y, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190042));
                long jA052 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190040);
                Integer num2 = C0RG.A0C;
                C29X c29xA004 = C61672qw.A00(AbstractC22361AkM.A0M(c29xA003, AbstractC165607oQ.A0s(num2, 0, jA052), num, 1.0f, 1), num2, 0.0f, 1);
                C41681s6 c41681s66 = c479229a.A06;
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s66);
                FbUserSession fbUserSession3 = this.A00;
                C24750yX.A0G(fbUserSession3, 1);
                C24100BaL c24100BaL = new C24100BaL();
                c24100BaL.A00 = fbUserSession3;
                c24100BaL.A01 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V4.A00(c24100BaL);
                long jA00 = AbstractC480029j.A00(c2h4A0V4);
                Integer num3 = C0RG.A00;
                C29X c29xA005 = C61682qx.A00(null, num3, 0, jA00);
                C41681s6 c41681s67 = c2h4A0V4.A00;
                AbstractC22355AkG.A1K(c41681s67, c2h4A0V4, c29xA005);
                AnonymousClass271 anonymousClass271A0J = AbstractC165617oR.A0J(AbstractC165647oU.A0O(c25271BtR, c41681s67, C61672qw.A00(null, num, 1.0f, 1), AbstractC165607oQ.A0t(num3, C28u.CENTER, 1)), c41681s66, c2h4A0V4, c29xA004);
                C29X c29xA0Y = AbstractC165627oS.A0Y(null, num3, new C190528y9(this, 41));
                C2H4 c2h4A0O = AbstractC22360AkL.A0O(anonymousClass271A0J, c41681s66);
                return AbstractC165607oQ.A0Y(A05(fbUserSession3, c2h4A0O, c2jgA002, c2jgA003, c2jgA004, c2jgA005), c41681s66, c2h4A0O, c29xA0Y);
            }
            zEquals = strA0q.equals("thinking");
            i = 2132018315;
        }
        if (!zEquals) {
            i = 2132018312;
        }
        String strA0822 = AbstractC480029j.A08(c479229a, i);
        C29Y c29y32 = C29X.A02;
        Integer num4 = C0RG.A01;
        C29X c29xA0022 = C61672qw.A00(null, num4, 1.0f, 1);
        C2H1 c2h12 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0B, null, C29T.A03, this.A03, null, strA0822, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        C39014Iem c39014Iem2 = new C39014Iem();
        c39014Iem2.A04(2500L);
        c39014Iem2.A00.A03 = 0.0f;
        c39014Iem2.A01(1.0f);
        c39014Iem2.A02(0.46f);
        C40832JUj c40832JUjA002 = c39014Iem2.A00();
        C24750yX.A0C(c40832JUjA002);
        C25271BtR c25271BtR2 = new C25271BtR(c2h12, c29xA0022, c40832JUjA002, C29990E4f.A00);
        C29X c29xA0032 = C61682qx.A00(AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A0G, 0, AbstractC22359AkK.A07()), AbstractC22353AkE.A0m(0, AbstractC480029j.A02(c479229a)), 0, AbstractC480029j.A00(c479229a)), C0RG.A0Y, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190042));
        long jA0522 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190040);
        Integer num22 = C0RG.A0C;
        C29X c29xA0042 = C61672qw.A00(AbstractC22361AkM.A0M(c29xA0032, AbstractC165607oQ.A0s(num22, 0, jA0522), num4, 1.0f, 1), num22, 0.0f, 1);
        C41681s6 c41681s662 = c479229a.A06;
        C2H4 c2h4A0V42 = AbstractC165627oS.A0V(c41681s662);
        FbUserSession fbUserSession32 = this.A00;
        C24750yX.A0G(fbUserSession32, 1);
        C24100BaL c24100BaL2 = new C24100BaL();
        c24100BaL2.A00 = fbUserSession32;
        c24100BaL2.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V42.A00(c24100BaL2);
        long jA002 = AbstractC480029j.A00(c2h4A0V42);
        Integer num32 = C0RG.A00;
        C29X c29xA0052 = C61682qx.A00(null, num32, 0, jA002);
        C41681s6 c41681s672 = c2h4A0V42.A00;
        AbstractC22355AkG.A1K(c41681s672, c2h4A0V42, c29xA0052);
        AnonymousClass271 anonymousClass271A0J2 = AbstractC165617oR.A0J(AbstractC165647oU.A0O(c25271BtR2, c41681s672, C61672qw.A00(null, num4, 1.0f, 1), AbstractC165607oQ.A0t(num32, C28u.CENTER, 1)), c41681s662, c2h4A0V42, c29xA0042);
        C29X c29xA0Y2 = AbstractC165627oS.A0Y(null, num32, new C190528y9(this, 41));
        C2H4 c2h4A0O2 = AbstractC22360AkL.A0O(anonymousClass271A0J2, c41681s662);
        return AbstractC165607oQ.A0Y(A05(fbUserSession32, c2h4A0O2, c2jgA002, c2jgA003, c2jgA004, c2jgA005), c41681s662, c2h4A0O2, c29xA0Y2);
    }
}
