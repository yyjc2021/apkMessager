package p000X;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Ascii;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.RIy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54700RIy implements InterfaceC55843Rqq {
    public static final Pattern A06 = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public Map A04;
    public float A01 = -3.4028235E38f;
    public float A00 = -3.4028235E38f;
    public C6OJ A02 = AbstractC50863Ofy.A0Q();
    public boolean A05 = false;
    public QKP A03 = null;

    public C54700RIy() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static int A00(List list, List list2, long j) {
        int i;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                i = 0;
                break;
            }
            if (ECI.A08(list, size) == j) {
                return size;
            }
            if (ECI.A08(list, size) < j) {
                i = size + 1;
                break;
            }
        }
        list.add(i, Long.valueOf(j));
        list2.add(i, i == 0 ? AnonymousClass001.A0t() : AnonymousClass001.A0v((Collection) list2.get(i - 1)));
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x01cd, code lost:
    
        if (r15 != 3) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017c A[Catch: RuntimeException -> 0x01f6, TryCatch #0 {RuntimeException -> 0x01f6, blocks: (B:43:0x012d, B:45:0x0138, B:49:0x0146, B:53:0x0154, B:56:0x0160, B:57:0x0164, B:63:0x017c, B:68:0x018c, B:73:0x019c, B:78:0x01ac, B:83:0x01bc, B:84:0x01c0, B:90:0x01d5, B:88:0x01cf, B:59:0x016a), top: B:117:0x012d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C6OJ c6oj, C54700RIy c54700RIy, Charset charset) {
        LinkedHashMap linkedHashMapA10;
        String strA0z;
        int iA00;
        Integer numA01;
        Integer numA012;
        float f;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        String strA0z2;
        while (true) {
            String strA0P = c6oj.A0P(charset);
            if (strA0P == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strA0P)) {
                while (true) {
                    String strA0P2 = c6oj.A0P(charset);
                    if (strA0P2 == null || (c6oj.A05() != 0 && c6oj.A0H(charset) == 91)) {
                        break;
                    }
                    String[] strArrSplit = strA0P2.split(":");
                    if (strArrSplit.length == 2) {
                        String lowerCase = Ascii.toLowerCase(AbstractC50865Og0.A0z(strArrSplit, 0));
                        if (lowerCase.equals("playresx")) {
                            c54700RIy.A01 = Float.parseFloat(AbstractC50865Og0.A0z(strArrSplit, 1));
                        } else if (lowerCase.equals("playresy")) {
                            try {
                                c54700RIy.A00 = Float.parseFloat(AbstractC50865Og0.A0z(strArrSplit, 1));
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strA0P)) {
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                linkedHashMapA10 = C18N.A10();
                boolean z5 = false;
                while (true) {
                    String strA0P3 = c6oj.A0P(charset);
                    if (strA0P3 != null && (c6oj.A05() == 0 || c6oj.A0H(charset) != 91)) {
                        if (strA0P3.startsWith("Format:")) {
                            String[] strArrSplit2 = TextUtils.split(strA0P3.substring(7), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            int i14 = 0;
                            int iA09 = -1;
                            int iA092 = -1;
                            int iA093 = -1;
                            int iA094 = -1;
                            int iA095 = -1;
                            int iA096 = -1;
                            int iA097 = -1;
                            int iA098 = -1;
                            int iA099 = -1;
                            int iA0910 = -1;
                            while (true) {
                                int length = strArrSplit2.length;
                                if (i14 < length) {
                                    String lowerCase2 = Ascii.toLowerCase(AbstractC50865Og0.A0z(strArrSplit2, i14));
                                    switch (lowerCase2.hashCode()) {
                                        case -1178781136:
                                            iA097 = AbstractC50866Og1.A09("italic", lowerCase2, iA097, i14);
                                            break;
                                        case -1026963764:
                                            iA098 = AbstractC50866Og1.A09("underline", lowerCase2, iA098, i14);
                                            break;
                                        case -192095652:
                                            iA099 = AbstractC50866Og1.A09("strikeout", lowerCase2, iA099, i14);
                                            break;
                                        case -70925746:
                                            iA093 = AbstractC50866Og1.A09("primarycolour", lowerCase2, iA093, i14);
                                            break;
                                        case 3029637:
                                            iA096 = AbstractC50866Og1.A09("bold", lowerCase2, iA096, i14);
                                            break;
                                        case 3373707:
                                            iA09 = AbstractC50866Og1.A09("name", lowerCase2, iA09, i14);
                                            break;
                                        case 366554320:
                                            iA095 = AbstractC50866Og1.A09("fontsize", lowerCase2, iA095, i14);
                                            break;
                                        case 767321349:
                                            iA0910 = AbstractC50866Og1.A09("borderstyle", lowerCase2, iA0910, i14);
                                            break;
                                        case 1767875043:
                                            iA092 = AbstractC50866Og1.A09("alignment", lowerCase2, iA092, i14);
                                            break;
                                        case 1988365454:
                                            iA094 = AbstractC50866Og1.A09("outlinecolour", lowerCase2, iA094, i14);
                                            break;
                                    }
                                    i14++;
                                } else {
                                    z5 = false;
                                    if (iA09 != -1) {
                                        z5 = true;
                                        i9 = iA09;
                                        i3 = iA092;
                                        i11 = iA093;
                                        i10 = iA094;
                                        i6 = iA095;
                                        i4 = iA096;
                                        i7 = iA097;
                                        i13 = iA098;
                                        i12 = iA099;
                                        i5 = iA0910;
                                        i8 = length;
                                    }
                                }
                            }
                        } else if (strA0P3.startsWith("Style:")) {
                            if (z5) {
                                String[] strArrSplit3 = TextUtils.split(strA0P3.substring(6), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                int length2 = strArrSplit3.length;
                                if (length2 != i8) {
                                    AbstractC116545dq.A04("SsaStyle", String.format(Locale.US, "Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i8), Integer.valueOf(length2), strA0P3));
                                } else {
                                    try {
                                        strA0z = AbstractC50865Og0.A0z(strArrSplit3, i9);
                                        int i15 = i3;
                                        iA00 = i15 != -1 ? C53871Qhi.A00(AbstractC50865Og0.A0z(strArrSplit3, i15)) : -1;
                                        int i16 = i11;
                                        numA01 = i16 != -1 ? C53871Qhi.A01(AbstractC50865Og0.A0z(strArrSplit3, i16)) : null;
                                        int i17 = i10;
                                        numA012 = i17 != -1 ? C53871Qhi.A01(AbstractC50865Og0.A0z(strArrSplit3, i17)) : null;
                                        int i18 = i6;
                                        if (i18 != -1) {
                                            String strA0z3 = AbstractC50865Og0.A0z(strArrSplit3, i18);
                                            try {
                                                f = Float.parseFloat(strA0z3);
                                            } catch (NumberFormatException e) {
                                                AbstractC116545dq.A06("SsaStyle", AbstractC10760Rg.A0k("Failed to parse font size: '", strA0z3, "'"), e);
                                            }
                                            i = i4;
                                            if (i == -1) {
                                                z = C53871Qhi.A02(AbstractC50865Og0.A0z(strArrSplit3, i));
                                                int i19 = i7;
                                                if (i19 != -1) {
                                                    z2 = C53871Qhi.A02(AbstractC50865Og0.A0z(strArrSplit3, i19));
                                                    int i20 = i13;
                                                    if (i20 != -1) {
                                                        z3 = C53871Qhi.A02(AbstractC50865Og0.A0z(strArrSplit3, i20));
                                                        int i21 = i12;
                                                        if (i21 != -1) {
                                                            z4 = C53871Qhi.A02(AbstractC50865Og0.A0z(strArrSplit3, i21));
                                                            int i22 = i5;
                                                            if (i22 != -1) {
                                                                strA0z2 = AbstractC50865Og0.A0z(strArrSplit3, i22);
                                                                try {
                                                                    i2 = Integer.parseInt(strA0z2.trim());
                                                                    if (i2 != 1) {
                                                                    }
                                                                } catch (NumberFormatException unused2) {
                                                                }
                                                                C53871Qhi c53871Qhi = new C53871Qhi();
                                                                c53871Qhi.A01 = iA00;
                                                                c53871Qhi.A04 = numA01;
                                                                c53871Qhi.A03 = numA012;
                                                                c53871Qhi.A00 = f;
                                                                c53871Qhi.A05 = z;
                                                                c53871Qhi.A06 = z2;
                                                                c53871Qhi.A08 = z3;
                                                                c53871Qhi.A07 = z4;
                                                                c53871Qhi.A02 = i2;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                linkedHashMapA10.put(strA0z, c53871Qhi);
                                                            } else {
                                                                i2 = -1;
                                                                C53871Qhi c53871Qhi2 = new C53871Qhi();
                                                                c53871Qhi2.A01 = iA00;
                                                                c53871Qhi2.A04 = numA01;
                                                                c53871Qhi2.A03 = numA012;
                                                                c53871Qhi2.A00 = f;
                                                                c53871Qhi2.A05 = z;
                                                                c53871Qhi2.A06 = z2;
                                                                c53871Qhi2.A08 = z3;
                                                                c53871Qhi2.A07 = z4;
                                                                c53871Qhi2.A02 = i2;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                linkedHashMapA10.put(strA0z, c53871Qhi2);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        f = -3.4028235E38f;
                                        i = i4;
                                        if (i == -1) {
                                        }
                                    } catch (RuntimeException e2) {
                                        AbstractC116545dq.A06("SsaStyle", AbstractC10760Rg.A0k("Skipping malformed 'Style:' line: '", strA0P3, "'"), e2);
                                    }
                                }
                            } else {
                                AbstractC116545dq.A04("SsaParser", AbstractC10760Rg.A0Z("Skipping 'Style:' line before 'Format:' line: ", strA0P3));
                            }
                        }
                    }
                }
                c54700RIy.A04 = linkedHashMapA10;
            } else if ("[V4 Styles]".equalsIgnoreCase(strA0P)) {
                AbstractC116545dq.A02("[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strA0P)) {
                return;
            }
        }
        AbstractC50865Og0.A1V("Ignoring unknown BorderStyle: ", strA0z2, "SsaStyle");
        i2 = -1;
        C53871Qhi c53871Qhi22 = new C53871Qhi();
        c53871Qhi22.A01 = iA00;
        c53871Qhi22.A04 = numA01;
        c53871Qhi22.A03 = numA012;
        c53871Qhi22.A00 = f;
        c53871Qhi22.A05 = z;
        c53871Qhi22.A06 = z2;
        c53871Qhi22.A08 = z3;
        c53871Qhi22.A07 = z4;
        c53871Qhi22.A02 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        linkedHashMapA10.put(strA0z, c53871Qhi22);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:42|(2:159|43)|(2:(1:46)|47)(6:(1:49)|161|51|185|(1:188)(3:184|55|189)|186)|50|161|51|185|(3:183|53|188)(1:187)|186|40) */
    /* JADX WARN: Removed duplicated region for block: B:171:0x016c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01fe  */
    @Override // p000X.InterfaceC55843Rqq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CgV(InterfaceC56100Rvq interfaceC56100Rvq, QIQ qiq, byte[] bArr, int i, int i2) throws NumberFormatException {
        QKP qkpA00;
        StringBuilder sbA0k;
        String str;
        int i3;
        long jA0H;
        float fA03;
        float fA032;
        StyleSpan styleSpan;
        Integer num;
        Matcher matcher;
        int iA00;
        Matcher matcher2;
        Matcher matcher3;
        boolean zFind;
        boolean zFind2;
        String strGroup;
        String strGroup2;
        int i4;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        C6OJ c6oj = this.A02;
        Charset charsetA0X = AbstractC50867Og2.A0X(c6oj, bArr, i, i2);
        if (this.A05) {
            qkpA00 = this.A03;
        } else {
            A01(c6oj, this, charsetA0X);
            qkpA00 = null;
        }
        while (true) {
            String strA0P = c6oj.A0P(charsetA0X);
            if (strA0P == null) {
                long j = qiq.A00;
                ArrayList arrayListA0t3 = (j == -9223372036854775807L || !qiq.A01) ? null : AnonymousClass001.A0t();
                for (int i5 = 0; i5 < arrayListA0t.size(); i5++) {
                    List list = (List) arrayListA0t.get(i5);
                    if (!list.isEmpty() || i5 == 0) {
                        if (i5 == ECF.A06(arrayListA0t)) {
                            throw AbstractC50863Ofy.A0g();
                        }
                        long jA07 = AnonymousClass001.A07(arrayListA0t2.get(i5));
                        long jA072 = AnonymousClass001.A07(arrayListA0t2.get(i5 + 1));
                        C53488QJr c53488QJr = new C53488QJr(list, jA07, jA072 - jA07);
                        if (j == -9223372036854775807L || jA072 >= j) {
                            interfaceC56100Rvq.accept(c53488QJr);
                        } else if (arrayListA0t3 != null) {
                            arrayListA0t3.add(c53488QJr);
                        }
                    }
                }
                if (arrayListA0t3 != null) {
                    Iterator it = arrayListA0t3.iterator();
                    while (it.hasNext()) {
                        interfaceC56100Rvq.accept(it.next());
                    }
                    return;
                }
                return;
            }
            if (strA0P.startsWith("Format:")) {
                qkpA00 = QKP.A00(strA0P);
            } else if (strA0P.startsWith("Dialogue:")) {
                if (qkpA00 == null) {
                    AbstractC116545dq.A04("SsaParser", AbstractC10760Rg.A0Z("Skipping dialogue line before complete format: ", strA0P));
                } else {
                    String strSubstring = strA0P.substring(9);
                    int i6 = qkpA00.A02;
                    String[] strArrSplit = strSubstring.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, i6);
                    if (strArrSplit.length != i6) {
                        sbA0k = AnonymousClass001.A0k();
                        str = "Skipping dialogue line with fewer columns than format: ";
                    } else {
                        int i7 = qkpA00.A01;
                        if (i7 != -1) {
                            try {
                                i3 = Integer.parseInt(AbstractC50865Og0.A0z(strArrSplit, i7));
                            } catch (RuntimeException unused) {
                                AbstractC50865Og0.A1V("Fail to parse layer: ", strArrSplit[i7], "SsaParser");
                            }
                            String str2 = strArrSplit[qkpA00.A03];
                            Pattern pattern = A06;
                            Matcher matcher4 = pattern.matcher(str2.trim());
                            jA0H = matcher4.matches() ? -9223372036854775807L : AbstractC50867Og2.A0H(matcher4);
                            str = "Skipping invalid timing: ";
                            if (jA0H == -9223372036854775807L) {
                                Matcher matcher5 = pattern.matcher(strArrSplit[qkpA00.A00].trim());
                                if (matcher5.matches()) {
                                    long jA0H2 = AbstractC50867Og2.A0H(matcher5);
                                    if (jA0H2 != -9223372036854775807L && jA0H2 > jA0H) {
                                        Map map = this.A04;
                                        C53871Qhi c53871Qhi = (map == null || (i4 = qkpA00.A04) == -1) ? null : (C53871Qhi) map.get(AbstractC50865Og0.A0z(strArrSplit, i4));
                                        String str3 = strArrSplit[qkpA00.A05];
                                        Pattern pattern2 = QDT.A01;
                                        Matcher matcher6 = pattern2.matcher(str3);
                                        PointF pointF = null;
                                        int i8 = -1;
                                        while (matcher6.find()) {
                                            String strA0w = AbstractC50863Ofy.A0w(matcher6, 1);
                                            try {
                                                matcher2 = QDT.A03.matcher(strA0w);
                                                matcher3 = QDT.A02.matcher(strA0w);
                                                zFind = matcher2.find();
                                                zFind2 = matcher3.find();
                                            } catch (RuntimeException unused2) {
                                            }
                                            if (zFind) {
                                                if (zFind2) {
                                                    AbstractC116545dq.A02(AbstractC10760Rg.A0k("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='", strA0w, "'"));
                                                }
                                                strGroup = matcher2.group(1);
                                                strGroup2 = matcher2.group(2);
                                            } else {
                                                if (zFind2) {
                                                    strGroup = matcher3.group(1);
                                                    strGroup2 = matcher3.group(2);
                                                }
                                                matcher = QDT.A00.matcher(strA0w);
                                                if (!matcher.find() && (iA00 = C53871Qhi.A00(AbstractC50863Ofy.A0w(matcher, 1))) != -1) {
                                                    i8 = iA00;
                                                }
                                            }
                                            AbstractC116205dI.A01(strGroup);
                                            float f = Float.parseFloat(strGroup.trim());
                                            AbstractC116205dI.A01(strGroup2);
                                            pointF = new PointF(f, Float.parseFloat(strGroup2.trim()));
                                            matcher = QDT.A00.matcher(strA0w);
                                            if (!matcher.find()) {
                                            }
                                        }
                                        String strReplace = pattern2.matcher(str3).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", "\u00a0");
                                        float f2 = this.A01;
                                        float f3 = this.A00;
                                        SpannableString spannableString = new SpannableString(strReplace);
                                        int i9 = Integer.MIN_VALUE;
                                        float f4 = -3.4028235E38f;
                                        if (c53871Qhi != null) {
                                            Integer num2 = c53871Qhi.A04;
                                            if (num2 != null) {
                                                AbstractC50865Og0.A1N(spannableString, new ForegroundColorSpan(num2.intValue()));
                                            }
                                            int i10 = 3;
                                            if (c53871Qhi.A02 == 3 && (num = c53871Qhi.A03) != null) {
                                                AbstractC50865Og0.A1N(spannableString, new BackgroundColorSpan(num.intValue()));
                                            }
                                            float f5 = c53871Qhi.A00;
                                            if (f5 != -3.4028235E38f && f3 != -3.4028235E38f) {
                                                f4 = f5 / f3;
                                                i9 = 1;
                                            }
                                            boolean z = c53871Qhi.A05;
                                            if (z && c53871Qhi.A06) {
                                                styleSpan = new StyleSpan(i10);
                                                AbstractC50865Og0.A1N(spannableString, styleSpan);
                                                if (c53871Qhi.A08) {
                                                }
                                                if (c53871Qhi.A07) {
                                                }
                                            } else if (z) {
                                                styleSpan = new StyleSpan(1);
                                                AbstractC50865Og0.A1N(spannableString, styleSpan);
                                                if (c53871Qhi.A08) {
                                                    AbstractC50865Og0.A1N(spannableString, new UnderlineSpan());
                                                }
                                                if (c53871Qhi.A07) {
                                                    AbstractC50865Og0.A1N(spannableString, new StrikethroughSpan());
                                                }
                                            } else {
                                                if (c53871Qhi.A06) {
                                                    i10 = 2;
                                                    styleSpan = new StyleSpan(i10);
                                                    AbstractC50865Og0.A1N(spannableString, styleSpan);
                                                }
                                                if (c53871Qhi.A08) {
                                                }
                                                if (c53871Qhi.A07) {
                                                }
                                            }
                                        }
                                        int i11 = -1;
                                        int i12 = i8;
                                        if (i12 != -1) {
                                            i11 = i12;
                                        } else if (c53871Qhi != null) {
                                            i11 = c53871Qhi.A01;
                                        }
                                        Layout.Alignment alignment = null;
                                        switch (i11) {
                                            case -1:
                                                break;
                                            case 0:
                                                AbstractC50865Og0.A1U("Unknown alignment: ", 0, "SsaParser");
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                alignment = Layout.Alignment.ALIGN_NORMAL;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                alignment = Layout.Alignment.ALIGN_CENTER;
                                                break;
                                            case 3:
                                            case 6:
                                            default:
                                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                break;
                                        }
                                        int i13 = Integer.MIN_VALUE;
                                        switch (i11) {
                                            case -1:
                                                break;
                                            case 0:
                                                AbstractC50865Og0.A1U("Unknown alignment: ", 0, "SsaParser");
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                i13 = 0;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                i13 = 1;
                                                break;
                                            case 3:
                                            case 6:
                                            default:
                                                i13 = 2;
                                                break;
                                        }
                                        int i14 = Integer.MIN_VALUE;
                                        switch (i11) {
                                            case -1:
                                                break;
                                            case 0:
                                                AbstractC50865Og0.A1U("Unknown alignment: ", 0, "SsaParser");
                                                break;
                                            case 1:
                                            case 2:
                                            case 3:
                                                i14 = 2;
                                                break;
                                            case 4:
                                            case 5:
                                            case 6:
                                                i14 = 1;
                                                break;
                                            default:
                                                i14 = 0;
                                                break;
                                        }
                                        if (pointF == null || f3 == -3.4028235E38f || f2 == -3.4028235E38f) {
                                            fA03 = AbstractC50867Og2.A03(i13);
                                            fA032 = AbstractC50867Og2.A03(i14);
                                        } else {
                                            PointF pointF2 = pointF;
                                            fA03 = pointF2.x / f2;
                                            fA032 = pointF2.y / f3;
                                        }
                                        C53730QZt c53730QZt = new C53730QZt(null, alignment, null, spannableString, fA032, fA03, f4, -3.4028235E38f, -3.4028235E38f, 0.0f, 0, i14, i13, i9, -16777216, Integer.MIN_VALUE, i3, false);
                                        int iA002 = A00(arrayListA0t2, arrayListA0t, jA0H2);
                                        for (int iA003 = A00(arrayListA0t2, arrayListA0t, jA0H); iA003 < iA002; iA003++) {
                                            ((List) arrayListA0t.get(iA003)).add(c53730QZt);
                                        }
                                    }
                                }
                            }
                            sbA0k = AnonymousClass001.A0k();
                        } else {
                            i3 = 0;
                            String str22 = strArrSplit[qkpA00.A03];
                            Pattern pattern3 = A06;
                            Matcher matcher42 = pattern3.matcher(str22.trim());
                            if (matcher42.matches()) {
                            }
                            str = "Skipping invalid timing: ";
                            if (jA0H == -9223372036854775807L) {
                            }
                            sbA0k = AnonymousClass001.A0k();
                        }
                    }
                    AbstractC116545dq.A04("SsaParser", C18P.A0n(str, strA0P, sbA0k));
                }
            }
        }
    }

    @Override // p000X.InterfaceC55843Rqq
    public /* synthetic */ void reset() {
    }
}
