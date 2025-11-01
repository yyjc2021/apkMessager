package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.IVj */
/* loaded from: classes8.dex */
public final class C38694IVj extends AbstractC63432tz {
    public static final Comparator A04 = new HZX(6);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    public C38694IVj() {
        super("NTFBTextComponent");
        this.A02 = false;
        this.A03 = false;
    }

    public static II3 A05(C41681s6 c41681s6) {
        C38694IVj c38694IVj = new C38694IVj();
        II3 ii3 = new II3(c38694IVj, c41681s6, 0, 0);
        ii3.A03 = AbstractC36435HSq.A1b("bloksContext");
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        ii3.A02 = bitSetA1D;
        ii3.A01 = c38694IVj;
        ii3.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ii3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0095, code lost:
    
        if ((r11 instanceof p000X.InterfaceC50589Ob5) != false) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static CharSequence A06(C1D3 c1d3, C78543ks c78543ks, GSD gsd, C41876Jqw c41876Jqw, L02 l02, C118825ig c118825ig, boolean z) {
        InterfaceC50589Ob5 interfaceC50589Ob5;
        CharSequence charSequenceBGC;
        Object objBLy = l02.BLy(76);
        if (objBLy instanceof L0P) {
            interfaceC50589Ob5 = (Lf3) ((HT4) ((L0P) objBLy)).A0L(5012788, Lf3.class, 1342072150);
        } else {
            if (objBLy instanceof BaseModelWithTree) {
                objBLy = AbstractC41082Jbr.A00((Tree) objBLy, Lf3.class, 1342072150);
            }
            interfaceC50589Ob5 = (InterfaceC50589Ob5) objBLy;
        }
        if (interfaceC50589Ob5 != null) {
            boolean z2 = l02.getBoolean(53, false);
            AbstractC36939Hfp.A00(c118825ig);
            Context context = c118825ig.A00;
            float fAp7 = l02.Ap7(54, l02.Ap7(58, 14.0f));
            int iAf3 = l02.Af3(c118825ig, 52, 239, l02.Af3(c118825ig, 50, 238, C41601rw.A02.A02(context)));
            Typeface typefaceA00 = l02.BLy(55) != null ? AbstractC41841JqM.A00(l02, 55) : Typeface.DEFAULT_BOLD;
            int iA02 = C0CS.A02(context, fAp7);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (!z) {
                boolean z3 = z2;
                charSequenceBGC = C38688IVd.A05(typefaceA00, gsd, c41876Jqw, interfaceC50589Ob5, null, iAf3, iA02, 17, z3);
            }
        } else {
            charSequenceBGC = l02.BGC(67, "");
        }
        if (charSequenceBGC == null) {
            return null;
        }
        return A07(c1d3, c78543ks, c118825ig, charSequenceBGC, l02.AeZ(68), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static CharSequence A07(C1D3 c1d3, C78543ks c78543ks, C118825ig c118825ig, CharSequence charSequence, List list, boolean z) {
        String strA0U;
        int i;
        DateFormat dateTimeInstance;
        int i2;
        if (list.isEmpty()) {
            return charSequence;
        }
        int iA0A = AbstractC165627oS.A0A(c118825ig, c78543ks, 2);
        C24750yX.A0G(c1d3, 4);
        C37870HzK c37870HzK = new C37870HzK(charSequence);
        c37870HzK.A02 = c118825ig;
        c37870HzK.A01 = c78543ks;
        c37870HzK.A00 = c1d3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            L02 l02 = (L02) it.next();
            int iBGX = l02.BGX();
            if (iBGX == 49847) {
                i2 = 40;
            } else if (iBGX == 50091) {
                i2 = 48;
            } else if (iBGX == 49848) {
                C37870HzK.A03.A00(c37870HzK, l02, c118825ig, charSequence, l02.getInt(38, 0), l02.getInt(36, 0), 40, 61, 41, 62, 43, 44, 53, 45, 46, 49, 56, 57, z);
            } else {
                AbstractC42032JuC.A01(c118825ig);
                if (l02.BGX() != 51010) {
                    AbstractC41934Js0.A00(c118825ig, AbstractC10760Rg.A03("Can't handle Fb:Data style: ", iBGX));
                } else {
                    int iA00 = L02.A00(l02, 0.0f, 42);
                    if (iA00 >= 0) {
                        try {
                            C40924JYd c40924JYdA01 = AbstractC41008Jaf.A01(c37870HzK, l02.getInt(41, 0), l02.getInt(40, 0));
                            int i3 = c40924JYdA01.A01;
                            int i4 = i3 + c40924JYdA01.A00;
                            Context context = c118825ig.A00;
                            C41611rx c41611rx = C41601rw.A02;
                            c37870HzK.setSpan(new C37189Hk7(iA00, L02.A00(l02, 0.0f, 38), L02.A00(l02, 0.0f, 44), l02.Af3(c118825ig, 35, 45, c41611rx.A03(context, EnumC41571rt.A06)), l02.Af3(c118825ig, 36, 46, c41611rx.A02(context))), i3, i4, 0);
                        } catch (J08 e) {
                            AbstractC41934Js0.A00(c118825ig, e);
                        }
                    }
                }
            }
            AbstractC36437HSs.A1X(Integer.valueOf(l02.getInt(i2, 0)), l02, arrayListA0t);
        }
        Collections.sort(arrayListA0t, A04);
        Collections.reverse(arrayListA0t);
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            L02 l022 = (L02) ((Pair) it2.next()).second;
            int iBGX2 = l022.BGX();
            if (iBGX2 == 49847) {
                L02 l02B0l = l022.B0l(38);
                if (l02B0l != null) {
                    String string = l022.getString(46);
                    C118825ig c118825ig2 = c37870HzK.A02;
                    InterfaceC44453Kwv interfaceC44453KwvA06 = C36597Ha8.A06(l02B0l, c118825ig2);
                    int i5 = l022.getInt(40, 0);
                    interfaceC44453KwvA06.Cj1(new KEO(c37870HzK, string, L02.A00(l022, 0.0f, 41), L02.A00(l022, 0.0f, 36), i5));
                    L02 l02B0l2 = l022.B0l(43);
                    if (l02B0l2 != null) {
                        int i6 = i5 + 1;
                        if (!z) {
                            c37870HzK.setSpan(new C37176Hju(C36597Ha8.A04(l02B0l2, c118825ig2), 4), i5, i6, 0);
                        }
                    }
                }
            } else if (iBGX2 == 50091) {
                long j = l022.getLong(52, Long.MIN_VALUE);
                if (j == Long.MIN_VALUE) {
                    strA0U = "";
                } else {
                    long j2 = j * 1000;
                    boolean z2 = l022.getBoolean(50, false);
                    C78543ks c78543ks2 = c37870HzK.A01;
                    Locale localeA05 = c37870HzK.A00.A05();
                    String string2 = l022.getString(65);
                    if (string2 != null) {
                        try {
                            strA0U = new SimpleDateFormat(string2, localeA05).format(Long.valueOf(j2));
                        } catch (Exception e2) {
                            C18960nH.A0Q("NTMountableCharSequence", e2, "nt:fb:timestamp custom-format is invalid");
                        }
                        if (strA0U == null) {
                            if (z2) {
                                strA0U = c78543ks2.A0U(C0RG.A0A, j2);
                                C24750yX.A0C(strA0U);
                            } else {
                                boolean zEquals = "DATETIME".equals(L02.A08(l022, "DATETIME", 54));
                                char cCharAt = 0;
                                try {
                                    cCharAt = L02.A08(l022, "MEDIUM", 43).charAt(0);
                                } catch (Exception unused) {
                                }
                                if (cCharAt == 'F') {
                                    i = 0;
                                } else if (cCharAt != 'S') {
                                    i = cCharAt != 'L' ? 2 : 1;
                                } else {
                                    dateTimeInstance = zEquals ? DateFormat.getDateTimeInstance(iA0A, iA0A, localeA05) : DateFormat.getDateInstance(iA0A, localeA05);
                                    strA0U = dateTimeInstance.format(Long.valueOf(j2));
                                    C24750yX.A0F(strA0U);
                                }
                                dateTimeInstance = zEquals ? DateFormat.getDateTimeInstance(i, iA0A, localeA05) : DateFormat.getDateInstance(i, localeA05);
                                strA0U = dateTimeInstance.format(Long.valueOf(j2));
                                C24750yX.A0F(strA0U);
                            }
                        }
                    }
                }
                SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strA0U);
                C37870HzK.A03.A00(spannableStringBuilderA0A, l022, c37870HzK.A02, spannableStringBuilderA0A, 0, strA0U.length(), 35, 62, 36, 63, 41, 42, 56, 51, 55, 53, 59, 61, z);
                c37870HzK.insert(l022.getInt(48, 0), (CharSequence) spannableStringBuilderA0A);
            } else {
                AbstractC41934Js0.A00(c118825ig, AbstractC10760Rg.A03("Can't handle Fb:Data style: ", iBGX2));
            }
        }
        return c37870HzK;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else if (i == -927130530) {
            Object[] objArr = c89744Gn.A03;
            C36597Ha8.A0A((L02) AbstractC36435HSq.A1I(objArr), (C118825ig) objArr[1]);
            return true;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x015a  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws NumberFormatException {
        Typeface typefaceA01;
        char cCharAt;
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        boolean z = this.A03;
        boolean z2 = this.A02;
        InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) C272118f.A01(66287);
        C78543ks c78543ks = (C78543ks) C272118f.A01(82004);
        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
        C99994lh c99994lh = (C99994lh) C272118f.A01(115072);
        GSD gsd = (GSD) C272118f.A01(101175);
        C41876Jqw c41876Jqw = (C41876Jqw) C272118f.A01(115468);
        TextUtils.TruncateAt truncateAt = l02.BGC(75, "NONE").length() == 3 ? TextUtils.TruncateAt.END : null;
        CharSequence charSequenceA06 = A06(c1d3, c78543ks, gsd, c41876Jqw, l02, c118825ig, z2);
        if (charSequenceA06 == null) {
            return null;
        }
        Context context = c41681s6.A0C;
        int i = l02.getInt(66, Integer.MAX_VALUE);
        L02 l02B0l = l02.B0l(235);
        if (l02B0l != null) {
            String strA06 = L02.A06(l02B0l);
            if (!TextUtils.isEmpty(strA06)) {
                Map mapA04 = C42033JuD.A04(strA06);
                float f = AbstractC165617oR.A0A(context).fontScale;
                Iterator itA12 = AnonymousClass001.A12(mapA04);
                double d = -2.147483648E9d;
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    int iA01 = AnonymousClass001.A01(entryA13.getValue());
                    double d2 = Double.parseDouble(AnonymousClass001.A0j(entryA13));
                    if (f > d2 && d2 > d) {
                        i = iA01;
                        d = d2;
                    }
                }
            }
        }
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        if (!z) {
            if (i != Integer.MAX_VALUE) {
                CharSequence string = l02.getString(83);
                if (string != null) {
                    string = A07(c1d3, c78543ks, c118825ig, string, l02.AeZ(87), z2);
                }
                c2imA05.A2l(i);
                c2imA05.A01.A0c = string;
            } else {
                int i2 = l02.getInt(82, -1);
                if (i2 != -1 && charSequenceA06.length() > i2) {
                    try {
                        int iOffsetByCodePoints = Character.offsetByCodePoints(charSequenceA06, 0, i2);
                        if (iOffsetByCodePoints < charSequenceA06.length()) {
                            String strBGC = l02.BGC(81, "");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceA06, 0, iOffsetByCodePoints);
                            if (!"".equals(strBGC)) {
                                spannableStringBuilder.append((CharSequence) strBGC);
                            }
                            charSequenceA06 = spannableStringBuilder;
                        }
                    } catch (IndexOutOfBoundsException unused) {
                    }
                }
            }
        }
        float fAp7 = l02.Ap7(58, 14.0f);
        if (l02.BGC(57, "").equals("Facebook Narrow App")) {
            EnumC99894lW enumC99894lW = EnumC99894lW.A07;
            typefaceA01 = c99994lh.A01(enumC99894lW) != null ? c99994lh.A01(enumC99894lW) : AbstractC41841JqM.A00(l02, 59);
        }
        if (interfaceC77103i2 != null) {
            charSequenceA06 = interfaceC77103i2.BjF(C0CS.A02(context, fAp7), charSequenceA06);
        }
        c2imA05.A34(charSequenceA06);
        c2imA05.A35(true);
        c2imA05.A36(false);
        c2imA05.A2j(fAp7);
        Context context2 = c118825ig.A00;
        C41611rx c41611rx = C41601rw.A02;
        c2imA05.A2o(l02.Af3(c118825ig, 50, 238, c41611rx.A02(context2)));
        c2imA05.A2w(AbstractC41841JqM.A01(l02.BGC(61, "START")));
        c2imA05.A2y(AbstractC43861wL.A03);
        try {
            cCharAt = l02.BGC(227, "TOP").charAt(0);
        } catch (Exception unused2) {
        }
        EnumC49722Gy enumC49722Gy = cCharAt != 'B' ? cCharAt == 'C' ? EnumC49722Gy.A03 : EnumC49722Gy.A04 : EnumC49722Gy.A02;
        c2imA05.A31(enumC49722Gy);
        c2imA05.A2x(truncateAt);
        float fAp72 = l02.Ap7(63, -1.0f);
        float fFloatValue = 0.0f;
        if (fAp72 >= 0.0f) {
            Pair pairA0e = AbstractC36435HSq.A0e(Float.valueOf(fAp7), typefaceA01);
            Map map = AbstractC41841JqM.A03;
            Number numberA0m = C18N.A0m(pairA0e, map);
            if (numberA0m == null) {
                TextPaint textPaint = new TextPaint();
                textPaint.setTextSize(fAp7 * AbstractC41841JqM.A00);
                textPaint.setTypeface(typefaceA01);
                numberA0m = Float.valueOf(textPaint.getFontMetrics(null));
                map.put(pairA0e, numberA0m);
            }
            fFloatValue = (fAp72 * AbstractC41841JqM.A00) - numberA0m.floatValue();
        }
        c2imA05.A01.A01 = fFloatValue;
        c2imA05.A39(false);
        c2imA05.A2v(typefaceA01);
        c2imA05.A2n(l02.Af3(c118825ig, 71, 240, c41611rx.A02(context2)));
        c2imA05.A2c(L02.A00(l02, 0.0f, 72));
        c2imA05.A2e(L02.A00(l02, 0.0f, 73));
        c2imA05.A2g((l02.BLy(70) == null && l02.BLy(72) == null && l02.BLy(73) == null && l02.BLy(71) == null) ? 0 : Math.max(L02.A00(l02, 0.0f, 70), 1));
        L02 l02B0l2 = l02.B0l(78);
        if (l02B0l2 != null) {
            c2imA05.A1g(c41681s6.A0G(C38694IVj.class, "NTFBTextComponent", new Object[]{l02B0l2, c118825ig}, -927130530));
        }
        return c2imA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, null, Boolean.valueOf(this.A02), Boolean.valueOf(this.A03), this.A00};
    }
}
