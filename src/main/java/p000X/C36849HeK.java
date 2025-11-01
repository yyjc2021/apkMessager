package p000X;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HeK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36849HeK {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C118825ig A03;
    public final /* synthetic */ HTZ A04;
    public final /* synthetic */ HTZ A05;
    public final /* synthetic */ HTZ A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;

    public C36849HeK(C118825ig c118825ig, HTZ htz, HTZ htz2, HTZ htz3, int i, int i2, int i3, boolean z, boolean z2) {
        this.A07 = z;
        this.A03 = c118825ig;
        this.A06 = htz;
        this.A02 = i;
        this.A08 = z2;
        this.A05 = htz2;
        this.A04 = htz3;
        this.A01 = i2;
        this.A00 = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0226  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Layout layout, Spannable spannable, C118825ig c118825ig, HTZ htz, HTZ htz2, int i, int i2, int i3, int i4, int i5) {
        Object absoluteSizeSpan;
        C0MK c0mk;
        Object obj;
        float fA00;
        if (i == 16891) {
            String strA0G = htz2.A0G();
            if (strA0G == null) {
                strA0G = "1.sp";
            }
            String strA0E = htz2.A0E();
            if (strA0E == null) {
                strA0E = "100.sp";
            }
            int iA01 = AbstractC41007Jae.A01(c118825ig, strA0G, 1);
            int iA012 = AbstractC41007Jae.A01(c118825ig, strA0E, 100);
            if (iA01 > iA012) {
                AbstractC36971HgL.A02("ResizeToFitSpanStyle", "Min text size cannot be larger than max text size.");
                iA012 = iA01;
            }
            TextPaint textPaint = new TextPaint(layout.getPaint());
            int i6 = htz.getInt(40, 0);
            String string = htz2.getString(40);
            if (string == null) {
                string = "uniform";
            }
            SpannableString spannableStringA0d = AbstractC36435HSq.A0d(spannable);
            if (string.equals("scaled")) {
                RectF rectFA0a = AbstractC36435HSq.A0a();
                int mode = View.MeasureSpec.getMode(i4);
                int mode2 = View.MeasureSpec.getMode(i5);
                boolean zA1O = AnonymousClass001.A1O(mode);
                boolean zA1O2 = AnonymousClass001.A1O(mode2);
                rectFA0a.set(0.0f, 0.0f, zA1O ? Integer.MAX_VALUE : View.MeasureSpec.getSize(i4), zA1O2 ? Integer.MAX_VALUE : View.MeasureSpec.getSize(i5));
                C09U c09uA00 = C09T.A00(spannableStringA0d.getSpans(i2, i3, AbsoluteSizeSpan.class));
                int iMax = Integer.MIN_VALUE;
                int iMin = Integer.MAX_VALUE;
                while (c09uA00.hasNext()) {
                    AbsoluteSizeSpan absoluteSizeSpan2 = (AbsoluteSizeSpan) c09uA00.next();
                    int size = absoluteSizeSpan2.getSize();
                    if (absoluteSizeSpan2.getDip()) {
                        size = AbstractC36438HSt.A0A(c118825ig.A00, size, 1);
                    }
                    iMax = Math.max(iMax, size);
                    iMin = Math.min(iMin, size);
                }
                if ((iMax == Integer.MIN_VALUE && iMin == Integer.MAX_VALUE) || iMax == iMin) {
                    Float fValueOf = Float.valueOf(Float.MAX_VALUE);
                    c0mk = new C0MK(fValueOf, fValueOf, Float.valueOf(iMax));
                } else {
                    float f = iA01 / iMin;
                    float f2 = iMax;
                    c0mk = new C0MK(Float.valueOf(f), Float.valueOf(iA012 / f2), Float.valueOf(f2));
                }
                boolean z = i6 <= 0;
                if (zA1O && zA1O2 && z) {
                    obj = c0mk.second;
                } else {
                    float fA002 = C18N.A00(c0mk.first);
                    float fA003 = C18N.A00(c0mk.second);
                    obj = c0mk.first;
                    if (fA002 < fA003) {
                        fA00 = AbstractC41007Jae.A00(rectFA0a, layout, spannableStringA0d, textPaint, C18N.A00(obj), C18N.A00(c0mk.second), C18N.A00(c0mk.third), 0.1f, i6, i2, i3, zA1O, zA1O2, true);
                    }
                    if (fA00 != Float.MAX_VALUE) {
                        if (iA012 != iA01) {
                            RectF rectFA0a2 = AbstractC36435HSq.A0a();
                            int mode3 = View.MeasureSpec.getMode(i4);
                            int mode4 = View.MeasureSpec.getMode(i5);
                            boolean zA1O3 = AnonymousClass001.A1O(mode3);
                            boolean zA1O4 = AnonymousClass001.A1O(mode4);
                            rectFA0a2.set(0.0f, 0.0f, zA1O3 ? Integer.MAX_VALUE : View.MeasureSpec.getSize(i4), zA1O4 ? Integer.MAX_VALUE : View.MeasureSpec.getSize(i5));
                            boolean z2 = i6 <= 0;
                            if (zA1O3 && zA1O4 && z2) {
                                iA01 = iA012;
                            } else {
                                float f3 = iA012;
                                iA01 = (int) AbstractC41007Jae.A00(rectFA0a2, layout, spannableStringA0d, textPaint, iA01, f3, f3, 1.0f, i6, i2, i3, zA1O3, zA1O4, false);
                            }
                        }
                        absoluteSizeSpan = new AbsoluteSizeSpan(iA01);
                    } else if (fA00 == 1.0f) {
                        return;
                    } else {
                        absoluteSizeSpan = new RelativeSizeSpan(fA00);
                    }
                }
                fA00 = C18N.A00(obj);
                if (fA00 != Float.MAX_VALUE) {
                }
            }
            spannable.setSpan(absoluteSizeSpan, i2, i3, 0);
            return;
        }
        if (i != 16917) {
            if (i != 22918) {
                throw AbstractC22362AkN.A0v(i);
            }
            HTZ htzA08 = htz2.A08();
            int iA00 = htzA08 != null ? AbstractC36660Hb9.A00(c118825ig, htzA08, 0) : 0;
            float fA004 = AbstractC36540HXt.A00(htz2, 0.0f, 45);
            float fA005 = AbstractC36540HXt.A00(htz2, 0.0f, 46);
            float fA006 = AbstractC36540HXt.A00(htz2, 0.0f, 44);
            float fA007 = AbstractC36540HXt.A00(htz2, 0.0f, 43);
            C40205J4t c40205J4t = new C40205J4t();
            c40205J4t.A02 = fA004;
            c40205J4t.A03 = fA005;
            c40205J4t.A01 = fA006;
            c40205J4t.A00 = fA007;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Integer numValueOf = Integer.valueOf(iA00);
            C40146J2k c40146J2k = new C40146J2k();
            c40146J2k.A00 = c40205J4t;
            c40146J2k.A01 = numValueOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C42164Jyj c42164Jyj = new C42164Jyj();
            c42164Jyj.A03 = c40146J2k;
            c42164Jyj.A01 = i2;
            c42164Jyj.A00 = i3;
            c42164Jyj.A02 = layout;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            spannable.setSpan(c42164Jyj, i2, i3, 33);
            return;
        }
        float fAp7 = htz2.Ap7(36, 0.0f);
        if (!C24750yX.areEqual(htz2.A0F(), "Line")) {
            return;
        }
        float fMin = Math.min(Math.max(fAp7, 0.0f), 1.0f);
        int lineForOffset = layout.getLineForOffset(i2);
        int lineForOffset2 = layout.getLineForOffset(i3);
        float f4 = 1.0f / ((lineForOffset2 - lineForOffset) + 1);
        if (lineForOffset > lineForOffset2) {
            return;
        }
        int i7 = lineForOffset;
        while (true) {
            int lineStart = layout.getLineStart(i7);
            int lineEnd = layout.getLineEnd(i7);
            if (i7 == lineForOffset) {
                lineStart = Math.max(lineStart, i2);
            }
            if (i7 == lineForOffset2) {
                lineEnd = Math.min(lineEnd, i3);
            }
            float f5 = (i7 + 1) * f4;
            spannable.setSpan(new C37166Hjk(fMin < f5 ? fMin >= f5 - f4 ? (int) (((fMin % f4) * 255.0f) / f4) : 0 : 255), lineStart, lineEnd, 0);
            if (i7 == lineForOffset2) {
                return;
            } else {
                i7++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A01(Spannable spannable, C118825ig c118825ig, HTZ htz, HTZ htz2, HTZ htz3, int i, int i2, int i3) {
        int i4;
        C37167Hjl c37167Hjl;
        Object typefaceSpan;
        C40231J5u c40231J5u;
        C36828Hdx c36828HdxA01;
        int i5 = i2;
        if (i == 16870) {
            C36814Hdi.A05(spannable, c118825ig, htz3.A0I(), i5, i3);
            C36814Hdi.A06(spannable, c118825ig, htz3.A0E(), htz3.getString(42), i5, i3);
            C36814Hdi.A04(spannable, htz3.Ap7(44, Float.MIN_VALUE), i5, i3);
            return;
        }
        if (i == 16871) {
            float fAp7 = htz3.Ap7(40, 0.0f);
            float fAp72 = htz3.Ap7(36, 0.0f);
            float fAp73 = htz3.Ap7(38, 0.0f);
            HTZ htzA08 = htz3.A08();
            i4 = 0;
            if (fAp7 <= 0.0f) {
                return;
            }
            int iA00 = htzA08 != null ? AbstractC36660Hb9.A00(c118825ig, htzA08, 0) : 0;
            C37167Hjl c37167Hjl2 = new C37167Hjl();
            c37167Hjl2.A02 = fAp7;
            c37167Hjl2.A00 = fAp72;
            c37167Hjl2.A01 = fAp73;
            c37167Hjl2.A03 = iA00;
            c37167Hjl = c37167Hjl2;
        } else {
            if (i == 16917) {
                float fAp74 = htz3.Ap7(36, 0.0f);
                String strA0F = htz3.A0F();
                if (strA0F == null) {
                    strA0F = "AllTextShown";
                }
                int iHashCode = strA0F.hashCode();
                if (iHashCode == -726803703) {
                    if (strA0F.equals("Character")) {
                        float fMin = Math.min(Math.max(fAp74, 0.0f), 1.0f);
                        float f = 1.0f / (i3 - i2);
                        while (i5 < i3) {
                            float f2 = (i5 + 1) * f;
                            int i6 = i5 + 1;
                            spannable.setSpan(new C37166Hjk((int) (fMin >= f2 ? 255.0f : fMin >= f2 - f ? ((fMin % f) * 255.0f) / f : 0.0f)), i5, i6, 0);
                            i5 = i6;
                        }
                        return;
                    }
                    return;
                }
                if (iHashCode != 2702122) {
                    if (iHashCode == 209568611 && strA0F.equals("AllTextShown")) {
                        spannable.setSpan(new C37166Hjk((int) (255.0f * Math.min(Math.max(fAp74, 0.0f), 1.0f))), i5, i3, 0);
                        return;
                    }
                    return;
                }
                if (strA0F.equals("Word")) {
                    float fMin2 = Math.min(Math.max(fAp74, 0.0f), 1.0f);
                    List listA04 = AbstractC22352AkD.A0y("\\s+").A04(spannable.subSequence(i5, i3), 0);
                    float size = 1.0f / listA04.size();
                    int size2 = listA04.size();
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < size2) {
                        int length = C18N.A0w(listA04, i7).length();
                        int i9 = i8 + 1;
                        if (i8 == 0) {
                            i9 = i5;
                        }
                        int i10 = length + i9;
                        float f3 = (i7 + 1) * size;
                        spannable.setSpan(new C37166Hjk((int) (fMin2 >= f3 ? 255.0f : fMin2 >= f3 - size ? ((fMin2 % size) * 255.0f) / size : 0.0f)), i9, i10, 0);
                        i7++;
                        i8 = i10;
                    }
                    return;
                }
                return;
            }
            if (i != 16958) {
                if (i == 23752) {
                    C36814Hdi.A05(spannable, c118825ig, htz3.A0H(), i5, i3);
                    C36814Hdi.A04(spannable, htz3.Ap7(40, Float.MIN_VALUE), i5, i3);
                    String strA0E = htz3.A0E();
                    List<HTZ> listAeZ = htz3.AeZ(36);
                    C24750yX.A0C(listAeZ);
                    if (!listAeZ.isEmpty()) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (HTZ htz4 : listAeZ) {
                            C24750yX.A0G(htz4, 0);
                            String strA0E2 = htz4.A0E();
                            float fAp75 = htz4.Ap7(36, Float.MIN_VALUE);
                            if (strA0E2 != null && fAp75 != Float.MIN_VALUE) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append('\'');
                                sbA0k.append(strA0E2);
                                sbA0k.append("' ");
                                sbA0k.append(fAp75);
                                arrayListA0t.add(sbA0k.toString());
                            }
                        }
                        String strA0j = C18O.A0j(", ", arrayListA0t, null);
                        if (strA0j.length() > 0) {
                            i4 = 0;
                            Typeface typeface = Typeface.DEFAULT;
                            try {
                                C24750yX.A0C(c118825ig.A00);
                                if (strA0E != null && (c36828HdxA01 = HY0.A00().A04.A01(strA0E)) != null) {
                                    c36828HdxA01.A02 = true;
                                    c36828HdxA01.A01 = strA0j;
                                    Typeface typefaceA00 = C36828Hdx.A00(c36828HdxA01);
                                    if (typefaceA00 != null) {
                                        typeface = typefaceA00;
                                    }
                                }
                            } catch (Exception e) {
                                AbstractC36971HgL.A00(c118825ig, "TextNodeUtils:TextSpan:variable-font-processing", "Error processing variable font settings", e);
                            }
                            C24750yX.A0F(typeface);
                            C24750yX.A0G(typeface, 0);
                            typefaceSpan = new TypefaceSpan(typeface);
                        }
                    }
                    C36814Hdi.A06(spannable, c118825ig, strA0E, null, i5, i3);
                    return;
                }
                switch (i) {
                    case 16873:
                        int i11 = htz2.A05;
                        String strA0E3 = (i11 == 16880 || i11 == 16887) ? htz2.A0E() : i11 != 16898 ? null : htz2.getString(44);
                        String strA0E4 = htz3.A0E();
                        InterfaceC44543KyP interfaceC44543KyPA0A = htz3.A0A();
                        i4 = 0;
                        if (interfaceC44543KyPA0A != null) {
                            typefaceSpan = new C36949Hfz(c118825ig, htz, htz2, interfaceC44543KyPA0A, strA0E3, strA0E4, false);
                            break;
                        } else {
                            return;
                        }
                        break;
                    case 16874:
                        spannable.setSpan(htz3.getBoolean(35, false) ? new StrikethroughSpan() : new S29(), i5, i3, 0);
                        return;
                    case 16875:
                        HTZ htzA082 = htz3.A08();
                        if (htzA082 != null) {
                            i4 = 0;
                            int iA002 = AbstractC36660Hb9.A00(c118825ig, htzA082, 0);
                            if (Integer.valueOf(iA002) != null) {
                                typefaceSpan = new ForegroundColorSpan(iA002);
                                break;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    case 16876:
                        spannable.setSpan(htz3.getBoolean(35, false) ? new UnderlineSpan() : new C36873Hei(), i5, i3, 0);
                        return;
                    default:
                        throw AbstractC22362AkN.A0v(i);
                }
                spannable.setSpan(typefaceSpan, i5, i3, i4);
            }
            i4 = 0;
            String strA0E5 = htz3.A0E();
            if (strA0E5 == null) {
                strA0E5 = "none";
            }
            HTZ htzB0l = htz3.B0l(36);
            Float fA01 = AbstractC36540HXt.A01(htz3, 41);
            C40231J5u c40231J5u2 = null;
            if (strA0E5.equals("none") || htzB0l == null || fA01 == null) {
                c40231J5u = null;
            } else {
                int iA003 = AbstractC36660Hb9.A00(c118825ig, htzB0l, 0);
                float fFloatValue = fA01.floatValue();
                float fA00 = AbstractC36540HXt.A00(htz3, 0.0f, 40);
                float fA002 = AbstractC36540HXt.A00(htz3, 0.0f, 43);
                String strA0H = htz3.A0H();
                if (strA0H == null) {
                    strA0H = "center";
                }
                String string = htz3.getString(42);
                if (string == null) {
                    string = "center";
                }
                c40231J5u = null;
                c40231J5u2 = new C40231J5u();
                c40231J5u2.A05 = strA0E5;
                c40231J5u2.A03 = iA003;
                c40231J5u2.A01 = fFloatValue;
                c40231J5u2.A00 = fA00;
                c40231J5u2.A02 = fA002;
                c40231J5u2.A04 = strA0H;
                c40231J5u2.A06 = string;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            String string2 = htz3.getString(44);
            if (string2 == null) {
                string2 = "none";
            }
            HTZ htzB0l2 = htz3.B0l(45);
            Float fA012 = AbstractC36540HXt.A01(htz3, 49);
            if (!string2.equals("none") && htzB0l2 != null && fA012 != null) {
                int iA004 = AbstractC36660Hb9.A00(c118825ig, htzB0l2, 0);
                float fFloatValue2 = fA012.floatValue();
                float fA003 = AbstractC36540HXt.A00(htz3, 0.0f, 48);
                float fA004 = AbstractC36540HXt.A00(htz3, 0.0f, 51);
                String string3 = htz3.getString(46);
                if (string3 == null) {
                    string3 = "center";
                }
                String string4 = htz3.getString(50);
                if (string4 == null) {
                    string4 = "center";
                }
                c40231J5u = new C40231J5u();
                c40231J5u.A05 = string2;
                c40231J5u.A03 = iA004;
                c40231J5u.A01 = fFloatValue2;
                c40231J5u.A00 = fA003;
                c40231J5u.A02 = fA004;
                c40231J5u.A04 = string3;
                c40231J5u.A06 = string4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            KGQ kgq = new KGQ();
            kgq.A02 = c40231J5u2;
            kgq.A03 = c40231J5u;
            Paint paintA0U = AbstractC36435HSq.A0U();
            paintA0U.setColor(c40231J5u2 != null ? c40231J5u2.A03 : 0);
            Paint.Style style = Paint.Style.FILL;
            paintA0U.setStyle(style);
            kgq.A00 = paintA0U;
            Paint paintA0U2 = AbstractC36435HSq.A0U();
            paintA0U2.setColor(c40231J5u != null ? c40231J5u.A03 : 0);
            paintA0U2.setStyle(style);
            kgq.A01 = paintA0U2;
            c37167Hjl = kgq;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = i4;
        typefaceSpan = c37167Hjl;
        spannable.setSpan(typefaceSpan, i5, i3, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(Layout layout, Spannable spannable, C36850HeL c36850HeL, int i, int i2) {
        boolean z;
        String str;
        C118825ig c118825ig;
        String str2;
        boolean z2;
        C24750yX.A0G(spannable, 1);
        if (this.A07) {
            C118825ig c118825ig2 = this.A03;
            HTZ htz = this.A06;
            int i3 = c36850HeL.A01;
            int i4 = c36850HeL.A00;
            Float fA01 = AbstractC36540HXt.A01(htz, 42);
            Float fA012 = AbstractC36540HXt.A01(htz, 40);
            HTZ htzB0l = htz.B0l(38);
            String strA0G = htz.A0G();
            HTZ htzB0l2 = htz.B0l(41);
            List<HTZ> listAwH = htz.AwH(43);
            C24750yX.A0C(listAwH);
            for (HTZ htz2 : listAwH) {
                if (htz2.A05 == 16870) {
                    String string = htz2.getString(41);
                    String strA0E = htz2.A0E();
                    if (string != null || strA0E != null) {
                        z2 = true;
                        break;
                    }
                }
            }
            z2 = false;
            C36814Hdi.A07(spannable, c118825ig2, htzB0l, htzB0l2, fA01, fA012, strA0G, i3, i4, z2);
            return;
        }
        int i5 = this.A02;
        if (i5 != 16870 && i5 != 16871 && i5 != 16917 && i5 != 16958 && i5 != 23752) {
            switch (i5) {
                case 16873:
                case 16874:
                case 16875:
                case 16876:
                    break;
                default:
                    z = false;
                    break;
            }
        } else {
            z = true;
        }
        if (!z) {
            if (!this.A08) {
                str = "Span style is not supported";
                c118825ig = this.A03;
                str2 = "TextNodeUtils:Span:unsupported-style";
            }
            AbstractC36971HgL.A00(c118825ig, str2, str, null);
        }
        A01(spannable, this.A03, this.A05, this.A06, this.A04, i5, c36850HeL.A01, c36850HeL.A00);
        if (this.A08) {
            if (layout != null) {
                A00(layout, spannable, this.A03, this.A05, this.A04, i5, this.A01, this.A00, i, i2);
                return;
            }
            str = "Trying to apply layoutAffectingStyle with null layout!";
            c118825ig = this.A03;
            str2 = "TextNodeUtils:Span:null-layout";
            AbstractC36971HgL.A00(c118825ig, str2, str, null);
        }
    }
}
