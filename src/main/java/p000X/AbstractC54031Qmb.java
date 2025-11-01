package p000X;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.facebook.media.attachment.Kaleidoscope;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qmb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54031Qmb {
    public static final Map A00;
    public static final Map A01;
    public static final Pattern A02 = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*)?$");
    public static final Pattern A03 = Pattern.compile("(\\S+?):(\\S+)");

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        boolean zA1A = AbstractC50867Og2.A1A(mapA0w);
        A01 = Collections.unmodifiableMap(mapA0w);
        HashMap mapA0w2 = AnonymousClass001.A0w();
        AbstractC50867Og2.A18(mapA0w2, zA1A ? 1 : 0);
        A00 = Collections.unmodifiableMap(mapA0w2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static SpannedString A00(String str, String str2, List list) {
        char c;
        int i;
        String str3;
        String strTrim;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDequeA11 = AbstractC50863Ofy.A11();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i2 = 0;
        while (true) {
            int length = str2.length();
            if (i2 >= length) {
                while (!arrayDequeA11.isEmpty()) {
                    A03(spannableStringBuilder, (C52626PqX) arrayDequeA11.pop(), str, arrayListA0t, list);
                }
                Set setEmptySet = Collections.emptySet();
                C52626PqX c52626PqX = new C52626PqX();
                c52626PqX.A00 = 0;
                c52626PqX.A01 = "";
                c52626PqX.A02 = "";
                c52626PqX.A03 = setEmptySet;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A03(spannableStringBuilder, c52626PqX, str, Collections.emptyList(), list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            char cCharAt = str2.charAt(i2);
            if (cCharAt == '&') {
                int i3 = i2 + 1;
                int iIndexOf = str2.indexOf(59, i3);
                int iIndexOf2 = str2.indexOf(32, i3);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(i2 + 1, iIndexOf);
                    switch (strSubstring.hashCode()) {
                        case 3309:
                            if (strSubstring.equals("gt")) {
                                c = '>';
                                spannableStringBuilder.append(c);
                                break;
                            }
                            AbstractC116545dq.A04("WebvttCueParser", AbstractC10760Rg.A0k("ignoring unsupported entity: '&", strSubstring, ";'"));
                            break;
                        case 3464:
                            if (strSubstring.equals("lt")) {
                                c = '<';
                                spannableStringBuilder.append(c);
                                break;
                            }
                            AbstractC116545dq.A04("WebvttCueParser", AbstractC10760Rg.A0k("ignoring unsupported entity: '&", strSubstring, ";'"));
                            break;
                        case 96708:
                            if (strSubstring.equals("amp")) {
                                c = '&';
                                spannableStringBuilder.append(c);
                                break;
                            }
                            AbstractC116545dq.A04("WebvttCueParser", AbstractC10760Rg.A0k("ignoring unsupported entity: '&", strSubstring, ";'"));
                            break;
                        case 3374865:
                            if (strSubstring.equals("nbsp")) {
                                c = ' ';
                                spannableStringBuilder.append(c);
                                break;
                            }
                            AbstractC116545dq.A04("WebvttCueParser", AbstractC10760Rg.A0k("ignoring unsupported entity: '&", strSubstring, ";'"));
                            break;
                        default:
                            AbstractC116545dq.A04("WebvttCueParser", AbstractC10760Rg.A0k("ignoring unsupported entity: '&", strSubstring, ";'"));
                            break;
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i = iIndexOf + 1;
                    i2 = i;
                    continue;
                } else {
                    spannableStringBuilder.append(cCharAt);
                    i2++;
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i2++;
            } else if (i2 + 1 < length) {
                int i4 = i2 + 1;
                boolean zA1P = AnonymousClass001.A1P(str2.charAt(i4), 47);
                int iIndexOf3 = str2.indexOf(62, i4);
                i = iIndexOf3 + 1;
                if (iIndexOf3 == -1) {
                    i = length;
                }
                int i5 = i - 2;
                boolean zA1P2 = AnonymousClass001.A1P(str2.charAt(i5), 47);
                int i6 = i2 + (zA1P ? 2 : 1);
                int i7 = i - 1;
                if (zA1P2) {
                    i7 = i5;
                }
                String strSubstring2 = str2.substring(i6, i7);
                if (!strSubstring2.trim().isEmpty()) {
                    String strTrim2 = strSubstring2.trim();
                    AbstractC116205dI.A05(!strTrim2.isEmpty());
                    String str4 = strTrim2.split("[ \\.]", 2)[0];
                    switch (str4.hashCode()) {
                        case 98:
                            str3 = "b";
                            break;
                        case 99:
                            str3 = "c";
                            break;
                        case 105:
                            str3 = "i";
                            break;
                        case 117:
                            str3 = "u";
                            break;
                        case 118:
                            str3 = "v";
                            break;
                        case 3650:
                            str3 = "rt";
                            break;
                        case 3314158:
                            str3 = "lang";
                            break;
                        case 3511770:
                            str3 = "ruby";
                            break;
                    }
                    if (str4.equals(str3)) {
                        if (zA1P) {
                            while (!arrayDequeA11.isEmpty()) {
                                C52626PqX c52626PqX2 = (C52626PqX) arrayDequeA11.pop();
                                A03(spannableStringBuilder, c52626PqX2, str, arrayListA0t, list);
                                if (arrayDequeA11.isEmpty()) {
                                    arrayListA0t.clear();
                                } else {
                                    int length2 = spannableStringBuilder.length();
                                    QIR qir = new QIR();
                                    qir.A01 = c52626PqX2;
                                    qir.A00 = length2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0t.add(qir);
                                }
                                if (c52626PqX2.A01.equals(str4)) {
                                }
                            }
                        } else if (!zA1P2) {
                            int length3 = spannableStringBuilder.length();
                            String strTrim3 = strSubstring2.trim();
                            AbstractC116205dI.A05(!strTrim3.isEmpty());
                            int iIndexOf4 = strTrim3.indexOf(" ");
                            if (iIndexOf4 == -1) {
                                strTrim = "";
                            } else {
                                strTrim = strTrim3.substring(iIndexOf4).trim();
                                strTrim3 = strTrim3.substring(0, iIndexOf4);
                            }
                            String[] strArrSplit = strTrim3.split("\\.", -1);
                            String str5 = strArrSplit[0];
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            for (int i8 = 1; i8 < strArrSplit.length; i8++) {
                                hashSetA0x.add(strArrSplit[i8]);
                            }
                            C52626PqX c52626PqX3 = new C52626PqX();
                            c52626PqX3.A00 = length3;
                            c52626PqX3.A01 = str5;
                            c52626PqX3.A02 = strTrim;
                            c52626PqX3.A03 = hashSetA0x;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayDequeA11.push(c52626PqX3);
                        }
                    }
                }
                i2 = i;
                continue;
            } else {
                i2++;
            }
        }
    }

    public static C52570Ppd A01(C6OJ c6oj, String str, List list, Matcher matcher) {
        C53563QOf c53563QOf = new C53563QOf();
        try {
            c53563QOf.A09 = AbstractC53829Qgt.A01(AbstractC50863Ofy.A0w(matcher, 1));
            c53563QOf.A08 = AbstractC53829Qgt.A01(AbstractC50863Ofy.A0w(matcher, 2));
            A04(c53563QOf, AbstractC50863Ofy.A0w(matcher, 3));
            StringBuilder sbA0k = AnonymousClass001.A0k();
            while (true) {
                String strA0P = c6oj.A0P(StandardCharsets.UTF_8);
                if (TextUtils.isEmpty(strA0P)) {
                    c53563QOf.A0A = A00(str, sbA0k.toString(), list);
                    C53730QZt c53730QZtA01 = c53563QOf.A00().A01();
                    long j = c53563QOf.A09;
                    long j2 = c53563QOf.A08;
                    C52570Ppd c52570Ppd = new C52570Ppd();
                    c52570Ppd.A02 = c53730QZtA01;
                    c52570Ppd.A01 = j;
                    c52570Ppd.A00 = j2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c52570Ppd;
                }
                if (sbA0k.length() > 0) {
                    sbA0k.append("\n");
                }
                sbA0k.append(strA0P.trim());
            }
        } catch (IllegalArgumentException unused) {
            AbstractC116545dq.A04("WebvttCueParser", AbstractC10760Rg.A0Z("Skipping cue with bad header: ", matcher.group()));
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList A02(C52626PqX c52626PqX, String str, List list) {
        int size;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i = 0; i < list.size(); i++) {
            QL8 ql8 = (QL8) list.get(i);
            String str2 = c52626PqX.A01;
            Set set = c52626PqX.A03;
            String str3 = c52626PqX.A02;
            if (ql8.A09.isEmpty() && ql8.A0A.isEmpty() && ql8.A0C.isEmpty() && ql8.A0B.isEmpty()) {
                size = TextUtils.isEmpty(str2);
            } else {
                String str4 = ql8.A09;
                int i2 = 0;
                if (!str4.isEmpty()) {
                    i2 = -1;
                    if (str4.equals(str)) {
                        i2 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                    }
                }
                String str5 = ql8.A0A;
                if (!str5.isEmpty()) {
                    if (i2 != -1) {
                        i2 = str5.equals(str2) ? i2 + 2 : -1;
                    }
                }
                String str6 = ql8.A0B;
                if (str6.isEmpty()) {
                    if (i2 == -1 && set.containsAll(ql8.A0C)) {
                        size = i2 + (ql8.A0C.size() * 4);
                    }
                } else if (i2 != -1 && str6.equals(str3)) {
                    i2 += 4;
                    if (i2 == -1) {
                    }
                }
            }
            if (size > 0) {
                RKB rkb = new RKB();
                rkb.A00 = size;
                rkb.A01 = ql8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(rkb);
            }
        }
        Collections.sort(arrayListA0t);
        return arrayListA0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x019f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(SpannableStringBuilder spannableStringBuilder, C52626PqX c52626PqX, String str, List list, List list2) {
        char c;
        String str2;
        Object foregroundColorSpan;
        Object styleSpan;
        int i;
        int i2;
        ArrayList arrayListA02;
        int i3;
        Object absoluteSizeSpan;
        float f;
        int i4 = c52626PqX.A00;
        int length = spannableStringBuilder.length();
        String str3 = c52626PqX.A01;
        switch (str3.hashCode()) {
            case 0:
                str2 = "";
                if (!str3.equals(str2)) {
                }
                arrayListA02 = A02(c52626PqX, str, list2);
                for (int i5 = 0; i5 < arrayListA02.size(); i5++) {
                    QL8 ql8 = ((RKB) arrayListA02.get(i5)).A01;
                    if (ql8 != null) {
                        int i6 = ql8.A02;
                        if (i6 == -1 && ql8.A05 == -1) {
                            i3 = -1;
                        } else {
                            i3 = (AnonymousClass001.A1P(i6, 1) ? 1 : 0) | (ql8.A05 == 1 ? 2 : 0);
                        }
                        if (i3 != -1) {
                            QSY.A01(spannableStringBuilder, new StyleSpan(i3), i4, length);
                        }
                        if (ql8.A07 == 1) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i4, length, 33);
                        }
                        if (ql8.A0F) {
                            QSY.A01(spannableStringBuilder, new ForegroundColorSpan(ql8.A03), i4, length);
                        }
                        if (ql8.A0E) {
                            QSY.A01(spannableStringBuilder, new BackgroundColorSpan(ql8.A01), i4, length);
                        }
                        String str4 = ql8.A08;
                        if (str4 != null) {
                            QSY.A01(spannableStringBuilder, new TypefaceSpan(str4), i4, length);
                        }
                        int i7 = ql8.A04;
                        if (i7 != 1) {
                            if (i7 != 2) {
                                if (i7 == 3) {
                                    f = ql8.A00 / 100.0f;
                                }
                                if (!ql8.A0D) {
                                    spannableStringBuilder.setSpan(new C52901PvP(), i4, length, 33);
                                }
                            } else {
                                f = ql8.A00;
                            }
                            absoluteSizeSpan = new RelativeSizeSpan(f);
                        } else {
                            absoluteSizeSpan = new AbsoluteSizeSpan((int) ql8.A00, true);
                        }
                        QSY.A01(spannableStringBuilder, absoluteSizeSpan, i4, length);
                        if (!ql8.A0D) {
                        }
                    }
                }
                break;
            case 98:
                if (str3.equals("b")) {
                    c = 1;
                    switch (c) {
                        case 1:
                            styleSpan = new StyleSpan(1);
                            spannableStringBuilder.setSpan(styleSpan, i4, length, 33);
                            break;
                        case 2:
                            for (Object obj : c52626PqX.A03) {
                                Map map = A01;
                                if (map.containsKey(obj)) {
                                    foregroundColorSpan = new ForegroundColorSpan(AbstractC50866Og1.A0A(obj, map));
                                } else {
                                    Map map2 = A00;
                                    if (map2.containsKey(obj)) {
                                        foregroundColorSpan = new BackgroundColorSpan(AbstractC50866Og1.A0A(obj, map2));
                                    }
                                }
                                spannableStringBuilder.setSpan(foregroundColorSpan, i4, length, 33);
                            }
                            break;
                        case 3:
                            styleSpan = new StyleSpan(2);
                            spannableStringBuilder.setSpan(styleSpan, i4, length, 33);
                            break;
                        default:
                            styleSpan = new UnderlineSpan();
                            spannableStringBuilder.setSpan(styleSpan, i4, length, 33);
                            break;
                    }
                    arrayListA02 = A02(c52626PqX, str, list2);
                    while (i5 < arrayListA02.size()) {
                    }
                    break;
                }
                break;
            case 99:
                if (!str3.equals("c")) {
                }
                while (r12.hasNext()) {
                }
                arrayListA02 = A02(c52626PqX, str, list2);
                while (i5 < arrayListA02.size()) {
                }
                break;
            case 105:
                if (str3.equals("i")) {
                    c = 3;
                    switch (c) {
                    }
                    arrayListA02 = A02(c52626PqX, str, list2);
                    while (i5 < arrayListA02.size()) {
                    }
                    break;
                }
                break;
            case 117:
                if (str3.equals("u")) {
                    c = 4;
                    switch (c) {
                    }
                    arrayListA02 = A02(c52626PqX, str, list2);
                    while (i5 < arrayListA02.size()) {
                    }
                    break;
                }
                break;
            case 118:
                if (str3.equals("v")) {
                    String str5 = c52626PqX.A02;
                    C53426QGv c53426QGv = new C53426QGv();
                    c53426QGv.A00 = str5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    spannableStringBuilder.setSpan(c53426QGv, i4, length, 33);
                    arrayListA02 = A02(c52626PqX, str, list2);
                    while (i5 < arrayListA02.size()) {
                    }
                    break;
                }
                break;
            case 3314158:
                str2 = "lang";
                if (!str3.equals(str2)) {
                }
                arrayListA02 = A02(c52626PqX, str, list2);
                while (i5 < arrayListA02.size()) {
                }
                break;
            case 3511770:
                if (str3.equals("ruby")) {
                    ArrayList arrayListA022 = A02(c52626PqX, str, list2);
                    int i8 = 0;
                    while (true) {
                        if (i8 < arrayListA022.size()) {
                            i = ((RKB) arrayListA022.get(i8)).A01.A06;
                            if (i == -1) {
                                i8++;
                            }
                        } else {
                            i = -1;
                        }
                    }
                    ArrayList arrayListA0r = C18O.A0r(list);
                    arrayListA0r.addAll(list);
                    Collections.sort(arrayListA0r, QIR.A02);
                    int i9 = c52626PqX.A00;
                    int length2 = 0;
                    for (int i10 = 0; i10 < arrayListA0r.size(); i10++) {
                        if ("rt".equals(((QIR) arrayListA0r.get(i10)).A01.A01)) {
                            QIR qir = (QIR) arrayListA0r.get(i10);
                            C52626PqX c52626PqX2 = qir.A01;
                            ArrayList arrayListA023 = A02(c52626PqX2, str, list2);
                            int i11 = 0;
                            while (true) {
                                if (i11 < arrayListA023.size()) {
                                    i2 = ((RKB) arrayListA023.get(i11)).A01.A06;
                                    if (i2 == -1) {
                                        i11++;
                                    }
                                } else {
                                    i2 = 1;
                                    if (i != -1) {
                                        i2 = i;
                                    }
                                }
                            }
                            int i12 = c52626PqX2.A00 - length2;
                            int i13 = qir.A00 - length2;
                            CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i12, i13);
                            spannableStringBuilder.delete(i12, i13);
                            String str6 = QWW.A02;
                            spannableStringBuilder.setSpan(new QWW(charSequenceSubSequence.toString(), i2), i9, i12, 33);
                            length2 += charSequenceSubSequence.length();
                            i9 = i12;
                        }
                    }
                    arrayListA02 = A02(c52626PqX, str, list2);
                    while (i5 < arrayListA02.size()) {
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0035 A[Catch: NumberFormatException -> 0x0175, TryCatch #0 {NumberFormatException -> 0x0175, blocks: (B:6:0x0018, B:8:0x0020, B:10:0x002a, B:11:0x0032, B:12:0x0035, B:28:0x0061, B:15:0x0040, B:18:0x0047, B:21:0x0050, B:29:0x0067, B:31:0x006f, B:32:0x0075, B:33:0x0078, B:34:0x0081, B:36:0x0089, B:37:0x008d, B:38:0x0090, B:61:0x00cf, B:39:0x0096, B:42:0x009f, B:45:0x00a8, B:48:0x00b1, B:53:0x00bf, B:62:0x00d3, B:64:0x00db, B:66:0x00e4, B:67:0x00ec, B:68:0x00ef, B:88:0x0121, B:81:0x0112, B:73:0x0100, B:77:0x0109, B:89:0x0128, B:90:0x0130, B:92:0x0138, B:93:0x0140, B:95:0x0149, B:97:0x0151, B:99:0x0159, B:102:0x0164, B:103:0x0168), top: B:106:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ef A[Catch: NumberFormatException -> 0x0175, TryCatch #0 {NumberFormatException -> 0x0175, blocks: (B:6:0x0018, B:8:0x0020, B:10:0x002a, B:11:0x0032, B:12:0x0035, B:28:0x0061, B:15:0x0040, B:18:0x0047, B:21:0x0050, B:29:0x0067, B:31:0x006f, B:32:0x0075, B:33:0x0078, B:34:0x0081, B:36:0x0089, B:37:0x008d, B:38:0x0090, B:61:0x00cf, B:39:0x0096, B:42:0x009f, B:45:0x00a8, B:48:0x00b1, B:53:0x00bf, B:62:0x00d3, B:64:0x00db, B:66:0x00e4, B:67:0x00ec, B:68:0x00ef, B:88:0x0121, B:81:0x0112, B:73:0x0100, B:77:0x0109, B:89:0x0128, B:90:0x0130, B:92:0x0138, B:93:0x0140, B:95:0x0149, B:97:0x0151, B:99:0x0159, B:102:0x0164, B:103:0x0168), top: B:106:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(C53563QOf c53563QOf, String str) {
        int i;
        String str2;
        String str3;
        int i2;
        String str4;
        String str5;
        String str6;
        int i3;
        int i4;
        Matcher matcher = A03.matcher(str);
        while (matcher.find()) {
            String strA0w = AbstractC50863Ofy.A0w(matcher, 1);
            String strA0w2 = AbstractC50863Ofy.A0w(matcher, 2);
            try {
                if (Property.SYMBOL_PLACEMENT_LINE.equals(strA0w)) {
                    int iIndexOf = strA0w2.indexOf(44);
                    int i5 = 0;
                    if (iIndexOf != -1) {
                        String strA0W = AnonymousClass001.A0W(iIndexOf, strA0w2);
                        switch (strA0W.hashCode()) {
                            case -1364013995:
                                str2 = "center";
                                if (!strA0W.equals(str2)) {
                                    i = 1;
                                    break;
                                } else {
                                    AbstractC50865Og0.A1V("Invalid anchor value: ", strA0W, "WebvttCueParser");
                                    i = Integer.MIN_VALUE;
                                    break;
                                }
                            case -1074341483:
                                str2 = "middle";
                                if (!strA0W.equals(str2)) {
                                }
                                break;
                            case 100571:
                                if (strA0W.equals("end")) {
                                    i = 2;
                                    break;
                                }
                                break;
                            case 109757538:
                                if (strA0W.equals("start")) {
                                    i = 0;
                                    break;
                                }
                                break;
                        }
                        c53563QOf.A03 = i;
                        strA0w2 = strA0w2.substring(0, iIndexOf);
                    }
                    if (strA0w2.endsWith("%")) {
                        c53563QOf.A00 = AbstractC53829Qgt.A00(strA0w2);
                    } else {
                        c53563QOf.A00 = Integer.parseInt(strA0w2);
                        i5 = 1;
                    }
                    c53563QOf.A04 = i5;
                } else if ("align".equals(strA0w)) {
                    switch (strA0w2.hashCode()) {
                        case -1364013995:
                            str3 = "center";
                            if (!strA0w2.equals(str3)) {
                                AbstractC50865Og0.A1V("Invalid alignment value: ", strA0w2, "WebvttCueParser");
                            }
                            i2 = 2;
                            break;
                        case -1074341483:
                            str3 = "middle";
                            if (!strA0w2.equals(str3)) {
                            }
                            i2 = 2;
                            break;
                        case 100571:
                            if (strA0w2.equals("end")) {
                                i2 = 3;
                                break;
                            }
                            AbstractC50865Og0.A1V("Invalid alignment value: ", strA0w2, "WebvttCueParser");
                            i2 = 2;
                            break;
                        case 3317767:
                            if (strA0w2.equals("left")) {
                                i2 = 4;
                                break;
                            }
                            AbstractC50865Og0.A1V("Invalid alignment value: ", strA0w2, "WebvttCueParser");
                            i2 = 2;
                            break;
                        case 108511772:
                            if (strA0w2.equals("right")) {
                                i2 = 5;
                                break;
                            }
                            AbstractC50865Og0.A1V("Invalid alignment value: ", strA0w2, "WebvttCueParser");
                            i2 = 2;
                            break;
                        case 109757538:
                            if (strA0w2.equals("start")) {
                                i2 = 1;
                                break;
                            }
                            AbstractC50865Og0.A1V("Invalid alignment value: ", strA0w2, "WebvttCueParser");
                            i2 = 2;
                            break;
                        default:
                            AbstractC50865Og0.A1V("Invalid alignment value: ", strA0w2, "WebvttCueParser");
                            i2 = 2;
                            break;
                    }
                    c53563QOf.A06 = i2;
                } else if ("position".equals(strA0w)) {
                    int iIndexOf2 = strA0w2.indexOf(44);
                    if (iIndexOf2 != -1) {
                        String strA0W2 = AnonymousClass001.A0W(iIndexOf2, strA0w2);
                        switch (strA0W2.hashCode()) {
                            case -1842484672:
                                str4 = "line-left";
                                if (!strA0W2.equals(str4)) {
                                    i3 = 0;
                                    break;
                                } else {
                                    AbstractC50865Og0.A1V("Invalid anchor value: ", strA0W2, "WebvttCueParser");
                                    i3 = Integer.MIN_VALUE;
                                    break;
                                }
                            case -1364013995:
                                str6 = "center";
                                if (!strA0W2.equals(str6)) {
                                    i3 = 1;
                                    break;
                                }
                                break;
                            case -1276788989:
                                str5 = "line-right";
                                if (!strA0W2.equals(str5)) {
                                    i3 = 2;
                                    break;
                                }
                                break;
                            case -1074341483:
                                str6 = "middle";
                                if (!strA0W2.equals(str6)) {
                                }
                                break;
                            case 100571:
                                str5 = "end";
                                if (!strA0W2.equals(str5)) {
                                }
                                break;
                            case 109757538:
                                str4 = "start";
                                if (!strA0W2.equals(str4)) {
                                }
                                break;
                        }
                        c53563QOf.A05 = i3;
                        strA0w2 = strA0w2.substring(0, iIndexOf2);
                    }
                    c53563QOf.A01 = AbstractC53829Qgt.A00(strA0w2);
                } else if ("size".equals(strA0w)) {
                    c53563QOf.A02 = AbstractC53829Qgt.A00(strA0w2);
                } else if ("vertical".equals(strA0w)) {
                    if (strA0w2.equals("lr")) {
                        i4 = 2;
                    } else if (strA0w2.equals("rl")) {
                        i4 = 1;
                    } else {
                        AbstractC50865Og0.A1V("Invalid 'vertical' value: ", strA0w2, "WebvttCueParser");
                        i4 = Integer.MIN_VALUE;
                    }
                    c53563QOf.A07 = i4;
                } else {
                    AbstractC116545dq.A04("WebvttCueParser", AbstractC10760Rg.A0x("Unknown cue setting ", strA0w, ":", strA0w2));
                }
            } catch (NumberFormatException unused) {
                AbstractC50865Og0.A1V("Skipping bad cue setting: ", matcher.group(), "WebvttCueParser");
            }
        }
    }
}
