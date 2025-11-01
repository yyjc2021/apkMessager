package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qk1 */
/* loaded from: classes10.dex */
public abstract class AbstractC53965Qk1 {
    public static final C111865Md A00 = C111865Md.A03("\"\\");
    public static final C111865Md A01 = C111865Md.A03("\t ,=");

    public static int A00(String str, int i) throws NumberFormatException {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:339:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0228 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(InterfaceC56048Ruw interfaceC56048Ruw, Qm5 qm5, C54056QnG c54056QnG) throws NumberFormatException {
        int i;
        String str;
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j2;
        String str2;
        int iLastIndexOf;
        int i2;
        if (interfaceC56048Ruw != InterfaceC56048Ruw.A00) {
            String strA00 = AnonymousClass000.A00(105);
            int length = qm5.A00.length / 2;
            ArrayList arrayListA0u = null;
            for (int i3 = 0; i3 < length; i3++) {
                String[] strArr = qm5.A00;
                if (strA00.equalsIgnoreCase(strArr[i3 * 2])) {
                    if (arrayListA0u == null) {
                        arrayListA0u = AnonymousClass001.A0u(2);
                    }
                    arrayListA0u.add(strArr[(i3 * 2) + 1]);
                }
            }
            List listUnmodifiableList = arrayListA0u != null ? Collections.unmodifiableList(arrayListA0u) : Collections.emptyList();
            int size = listUnmodifiableList.size();
            ArrayList arrayListA0t = null;
            for (int i4 = 0; i4 < size; i4++) {
                String strA0w = C18N.A0w(listUnmodifiableList, i4);
                long jCurrentTimeMillis = System.currentTimeMillis();
                int length2 = strA0w.length();
                int i5 = 0;
                byte[] bArr = AbstractC54088QoN.A07;
                while (true) {
                    if (i5 >= length2) {
                        i5 = length2;
                        break;
                    } else if (strA0w.charAt(i5) == ';') {
                        break;
                    } else {
                        i5++;
                    }
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= i5) {
                        i6 = i5;
                        break;
                    } else if (strA0w.charAt(i6) == '=') {
                        break;
                    } else {
                        i6++;
                    }
                }
                String str3 = null;
                if (i6 != i5) {
                    String strA04 = AbstractC54088QoN.A04(strA0w, 0, i6);
                    if (strA04.isEmpty()) {
                        continue;
                    } else {
                        int length3 = strA04.length();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= length3) {
                                i7 = -1;
                                break;
                            }
                            char cCharAt = strA04.charAt(i7);
                            if (cCharAt <= 31 || cCharAt >= '\u007f') {
                                break;
                            } else {
                                i7++;
                            }
                        }
                        if (i7 == -1) {
                            String strA042 = AbstractC54088QoN.A04(strA0w, i6 + 1, i5);
                            int length4 = strA042.length();
                            for (int i8 = 0; i8 < length4; i8++) {
                                char cCharAt2 = strA042.charAt(i8);
                                if (cCharAt2 <= 31 || cCharAt2 >= '\u007f') {
                                    if (i8 != -1) {
                                        continue;
                                    } else {
                                        str = null;
                                        j = -1;
                                        long timeInMillis = 253402300799999L;
                                        z = false;
                                        z2 = false;
                                        z3 = true;
                                        z4 = false;
                                        for (i = i5 + 1; i < length2; i = i2 + 1) {
                                            i2 = i;
                                            while (true) {
                                                if (i2 >= length2) {
                                                    i2 = length2;
                                                    break;
                                                } else if (strA0w.charAt(i2) == ';') {
                                                    break;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                            int i9 = i;
                                            while (true) {
                                                if (i9 >= i2) {
                                                    i9 = i2;
                                                    break;
                                                } else if (strA0w.charAt(i9) == '=') {
                                                    break;
                                                } else {
                                                    i9++;
                                                }
                                            }
                                            String strA043 = AbstractC54088QoN.A04(strA0w, i, i9);
                                            String strA044 = i9 < i2 ? AbstractC54088QoN.A04(strA0w, i9 + 1, i2) : "";
                                            if (strA043.equalsIgnoreCase("expires")) {
                                                int length5 = strA044.length();
                                                int iA00 = C53755QaO.A00(strA044, 0, length5, false);
                                                Pattern pattern = C53755QaO.A0B;
                                                Matcher matcher = pattern.matcher(strA044);
                                                int iA0H = -1;
                                                int iA0H2 = -1;
                                                int iA0H3 = -1;
                                                int iIndexOf = -1;
                                                int iA0H4 = -1;
                                                int iA0H5 = -1;
                                                while (iA00 < length5) {
                                                    int iA002 = C53755QaO.A00(strA044, iA00 + 1, length5, true);
                                                    matcher.region(iA00, iA002);
                                                    if (iA0H2 == -1 && matcher.usePattern(pattern).matches()) {
                                                        iA0H2 = AbstractC50864Ofz.A0H(matcher, 1);
                                                        iA0H4 = AbstractC50864Ofz.A0H(matcher, 2);
                                                        iA0H5 = AbstractC50864Ofz.A0H(matcher, 3);
                                                    } else if (iA0H3 == -1 && matcher.usePattern(C53755QaO.A09).matches()) {
                                                        iA0H3 = AbstractC50864Ofz.A0H(matcher, 1);
                                                    } else if (iIndexOf == -1) {
                                                        Pattern pattern2 = C53755QaO.A0A;
                                                        if (matcher.usePattern(pattern2).matches()) {
                                                            iIndexOf = pattern2.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                                                        } else if (iA0H == -1 && matcher.usePattern(C53755QaO.A0C).matches()) {
                                                            iA0H = AbstractC50864Ofz.A0H(matcher, 1);
                                                        }
                                                    }
                                                    iA00 = C53755QaO.A00(strA044, iA002 + 1, length5, false);
                                                }
                                                if (iA0H >= 70) {
                                                    if (iA0H <= 99) {
                                                        iA0H += 1900;
                                                        if (iA0H < 0) {
                                                        }
                                                    }
                                                    if (iA0H >= 1601) {
                                                    }
                                                } else {
                                                    if (iA0H < 0) {
                                                        throw AbstractC50863Ofy.A0f();
                                                    }
                                                    if (iA0H <= 69) {
                                                        iA0H += 2000;
                                                    }
                                                    if (iA0H >= 1601) {
                                                        throw AbstractC50863Ofy.A0f();
                                                    }
                                                    if (iIndexOf == -1) {
                                                        throw AbstractC50863Ofy.A0f();
                                                    }
                                                    if (iA0H3 < 1 || iA0H3 > 31) {
                                                        throw AbstractC50863Ofy.A0f();
                                                    }
                                                    if (iA0H2 < 0 || iA0H2 > 23) {
                                                        throw AbstractC50863Ofy.A0f();
                                                    }
                                                    if (iA0H4 < 0 || iA0H4 > 59) {
                                                        throw AbstractC50863Ofy.A0f();
                                                    }
                                                    if (iA0H5 < 0 || iA0H5 > 59) {
                                                        throw AbstractC50863Ofy.A0f();
                                                    }
                                                    GregorianCalendar gregorianCalendar = new GregorianCalendar(AbstractC54088QoN.A02);
                                                    gregorianCalendar.setLenient(false);
                                                    gregorianCalendar.set(1, iA0H);
                                                    gregorianCalendar.set(2, iIndexOf - 1);
                                                    gregorianCalendar.set(5, iA0H3);
                                                    gregorianCalendar.set(11, iA0H2);
                                                    gregorianCalendar.set(12, iA0H4);
                                                    gregorianCalendar.set(13, iA0H5);
                                                    gregorianCalendar.set(14, 0);
                                                    timeInMillis = gregorianCalendar.getTimeInMillis();
                                                }
                                            } else {
                                                if (strA043.equalsIgnoreCase("max-age")) {
                                                    long j3 = Long.MIN_VALUE;
                                                    try {
                                                        long j4 = Long.parseLong(strA044);
                                                        if (j4 > 0) {
                                                            j3 = j4;
                                                        }
                                                    } catch (NumberFormatException e) {
                                                        try {
                                                            if (!strA044.matches("-?\\d+")) {
                                                                throw e;
                                                            }
                                                            if (!strA044.startsWith("-")) {
                                                                j3 = Long.MAX_VALUE;
                                                            }
                                                        } catch (NumberFormatException | IllegalArgumentException unused) {
                                                            continue;
                                                        }
                                                    }
                                                    j = j3;
                                                } else if (strA043.equalsIgnoreCase("domain")) {
                                                    if (strA044.endsWith(".")) {
                                                        throw AbstractC50863Ofy.A0f();
                                                    }
                                                    if (strA044.startsWith(".")) {
                                                        strA044 = strA044.substring(1);
                                                    }
                                                    String strA03 = AbstractC54088QoN.A03(strA044);
                                                    if (strA03 == null) {
                                                        throw AbstractC50863Ofy.A0f();
                                                    }
                                                    str = strA03;
                                                    z3 = false;
                                                } else if (strA043.equalsIgnoreCase("path")) {
                                                    str3 = strA044;
                                                } else if (strA043.equalsIgnoreCase("secure")) {
                                                    z = true;
                                                } else if (strA043.equalsIgnoreCase("httponly")) {
                                                    z2 = true;
                                                }
                                            }
                                            z4 = true;
                                        }
                                        j2 = Long.MIN_VALUE;
                                        if (j != Long.MIN_VALUE) {
                                            if (j != -1) {
                                                j2 = jCurrentTimeMillis + (j <= 9223372036854775L ? j * 1000 : Long.MAX_VALUE);
                                                if (j2 < jCurrentTimeMillis || j2 > 253402300799999L) {
                                                    j2 = 253402300799999L;
                                                }
                                            } else {
                                                j2 = timeInMillis;
                                            }
                                        }
                                        str2 = c54056QnG.A02;
                                        if (str != null) {
                                            str = str2;
                                        } else if (str2.equals(str) || (str2.endsWith(str) && str2.charAt((str2.length() - str.length()) - 1) == '.' && !C18O.A1V(str2, AbstractC54088QoN.A03))) {
                                        }
                                        if (str2.length() != str.length() || PublicSuffixDatabase.instance.getEffectiveTldPlusOne(str) != null) {
                                            String strSubstring = "/";
                                            if (str3 == null && str3.startsWith("/")) {
                                                strSubstring = str3;
                                            } else {
                                                String strA07 = c54056QnG.A07();
                                                iLastIndexOf = strA07.lastIndexOf(47);
                                                if (iLastIndexOf != 0) {
                                                    strSubstring = strA07.substring(0, iLastIndexOf);
                                                }
                                            }
                                            C53755QaO c53755QaO = new C53755QaO();
                                            c53755QaO.A02 = strA04;
                                            c53755QaO.A04 = strA042;
                                            c53755QaO.A00 = j2;
                                            c53755QaO.A01 = str;
                                            c53755QaO.A03 = strSubstring;
                                            c53755QaO.A08 = z;
                                            c53755QaO.A06 = z2;
                                            c53755QaO.A05 = z3;
                                            c53755QaO.A07 = z4;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            if (arrayListA0t == null) {
                                                arrayListA0t = AnonymousClass001.A0t();
                                            }
                                            arrayListA0t.add(c53755QaO);
                                        }
                                    }
                                }
                            }
                            str = null;
                            j = -1;
                            long timeInMillis2 = 253402300799999L;
                            z = false;
                            z2 = false;
                            z3 = true;
                            z4 = false;
                            while (i < length2) {
                            }
                            j2 = Long.MIN_VALUE;
                            if (j != Long.MIN_VALUE) {
                            }
                            str2 = c54056QnG.A02;
                            if (str != null) {
                            }
                            if (str2.length() != str.length()) {
                                String strSubstring2 = "/";
                                if (str3 == null) {
                                    String strA072 = c54056QnG.A07();
                                    iLastIndexOf = strA072.lastIndexOf(47);
                                    if (iLastIndexOf != 0) {
                                    }
                                    C53755QaO c53755QaO2 = new C53755QaO();
                                    c53755QaO2.A02 = strA04;
                                    c53755QaO2.A04 = strA042;
                                    c53755QaO2.A00 = j2;
                                    c53755QaO2.A01 = str;
                                    c53755QaO2.A03 = strSubstring2;
                                    c53755QaO2.A08 = z;
                                    c53755QaO2.A06 = z2;
                                    c53755QaO2.A05 = z3;
                                    c53755QaO2.A07 = z4;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    if (arrayListA0t == null) {
                                    }
                                    arrayListA0t.add(c53755QaO2);
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            (arrayListA0t != null ? Collections.unmodifiableList(arrayListA0t) : Collections.emptyList()).isEmpty();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0035, code lost:
    
        if (r3 == (-1)) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(RJO rjo) throws NumberFormatException {
        if (!rjo.A07.A00.equals("HEAD")) {
            int i = rjo.A00;
            if (i >= 100 && (i < 200 || i == 204 || i == 304)) {
                Qm5 qm5 = rjo.A05;
                String strA04 = qm5.A04("Content-Length");
                long j = -1;
                if (strA04 != null) {
                    try {
                        j = Long.parseLong(strA04);
                    } catch (NumberFormatException unused) {
                    }
                }
                String strA042 = qm5.A04("Transfer-Encoding");
                if ("chunked".equalsIgnoreCase(strA042 != null ? strA042 : null)) {
                    return true;
                }
            }
            return true;
        }
        return false;
    }
}
