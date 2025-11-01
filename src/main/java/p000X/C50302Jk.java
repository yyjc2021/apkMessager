package p000X;

import android.text.TextUtils;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.lang.Character;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.StringTokenizer;

/* renamed from: X.2Jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50302Jk {
    public final int A00;
    public final HashSet A01;
    public final HashSet A02;
    public final HashSet A03;
    public final HashSet A04;
    public final Locale A05;
    public final String A06;
    public static final String A09 = Locale.JAPANESE.getLanguage().toLowerCase();
    public static final String A0A = Locale.KOREAN.getLanguage().toLowerCase();
    public static final String A08 = Locale.CHINESE.getLanguage().toLowerCase();
    public static final String[] A07 = {"\uac15\uc804", "\ub0a8\uad81", "\ub3c5\uace0", "\ub3d9\ubc29", "\ub9dd\uc808", "\uc0ac\uacf5", "\uc11c\ubb38", "\uc120\uc6b0", "\uc18c\ubd09", "\uc5b4\uae08", "\uc7a5\uace1", "\uc81c\uac08", "\ud669\ubcf4"};

    public C50302Jk(String str, String str2, String str3, String str4, Locale locale) {
        locale = locale == null ? Locale.getDefault() : locale;
        this.A05 = locale;
        this.A03 = A01(str, locale);
        this.A02 = A01(str2, locale);
        HashSet hashSetA01 = A01(str3, locale);
        this.A04 = hashSetA01;
        this.A01 = A01(str4, locale);
        this.A06 = locale.getLanguage().toLowerCase();
        Iterator it = hashSetA01.iterator();
        int i = 0;
        while (it.hasNext()) {
            int length = ((String) it.next()).length();
            if (length > i) {
                i = length;
            }
        }
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(C50302Jk c50302Jk, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2) {
        String strA0M;
        String strTrim = str == null ? null : str.trim();
        String strTrim2 = str2 == null ? null : str2.trim();
        String strTrim3 = str3 == null ? null : str3.trim();
        String strTrim4 = str4 == null ? null : str4.trim();
        String strTrim5 = str6 == null ? null : str6.trim();
        boolean zIsEmpty = TextUtils.isEmpty(strTrim);
        boolean zIsEmpty2 = TextUtils.isEmpty(strTrim2);
        boolean zIsEmpty3 = TextUtils.isEmpty(strTrim3);
        boolean zIsEmpty4 = TextUtils.isEmpty(strTrim4);
        boolean zIsEmpty5 = TextUtils.isEmpty(str5);
        boolean zIsEmpty6 = TextUtils.isEmpty(strTrim5);
        String strA0M2 = zIsEmpty ? null : strTrim;
        boolean z3 = true;
        if (!zIsEmpty2) {
            if (strA0M2 != null) {
                z3 = false;
            } else {
                strA0M2 = strTrim2;
            }
        }
        if (!zIsEmpty3) {
            if (strA0M2 != null) {
                z3 = false;
            } else {
                strA0M2 = strTrim3;
            }
        }
        if (!zIsEmpty4) {
            if (strA0M2 != null) {
                z3 = false;
            } else {
                strA0M2 = strTrim4;
            }
        }
        if (!zIsEmpty5) {
            if (strA0M2 != null) {
                z3 = false;
            } else {
                strA0M2 = str5;
            }
        }
        if (zIsEmpty6) {
            if (z3) {
                return strA0M2;
            }
        } else if (strA0M2 == null) {
            Preconditions.checkNotNull(strTrim5);
            int length = strTrim5.length();
            if (length == 0 || strTrim5.charAt(length - 1) == '.') {
                strA0M2 = strTrim5;
                if (z3) {
                }
            } else {
                strA0M2 = AbstractC10760Rg.A0M(strTrim5, '.');
                if (!c50302Jk.A04.contains(strA0M2.toUpperCase(c50302Jk.A05))) {
                }
                if (z3) {
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        if (!zIsEmpty) {
            sb.append(strTrim);
        }
        if (!zIsEmpty2) {
            if (!zIsEmpty) {
                sb.append(' ');
            }
            sb.append(strTrim2);
        }
        if (!zIsEmpty3) {
            if ((!zIsEmpty || !zIsEmpty2) && z) {
                sb.append(' ');
            }
            sb.append(strTrim3);
        }
        if (!zIsEmpty4) {
            if ((!zIsEmpty || !zIsEmpty2 || !zIsEmpty3) && z) {
                sb.append(' ');
            }
            sb.append(strTrim4);
        }
        if (zIsEmpty2 && zIsEmpty3 && zIsEmpty4 && !zIsEmpty5) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(str5);
        }
        if (!zIsEmpty6) {
            if (sb.length() > 0) {
                if (z2) {
                    sb.append(',');
                }
                if (z) {
                    sb.append(' ');
                }
            }
            if (strTrim5 == null) {
                Preconditions.checkNotNull(strTrim5);
                throw C0RU.createAndThrow();
            }
            int length2 = strTrim5.length();
            if (length2 == 0 || strTrim5.charAt(length2 - 1) == '.') {
                strA0M = strTrim5;
                sb.append(strA0M);
            } else {
                strA0M = AbstractC10760Rg.A0M(strTrim5, '.');
                if (!c50302Jk.A04.contains(strA0M.toUpperCase(c50302Jk.A05))) {
                }
                sb.append(strA0M);
            }
        }
        return sb.toString();
    }

    public static HashSet A01(String str, Locale locale) {
        HashSet hashSet = new HashSet();
        if (str != null) {
            for (String str2 : str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)) {
                hashSet.add(str2.trim().toUpperCase(locale));
            }
        }
        return hashSet;
    }

    public static void A02(String str) {
        if (str != null) {
            int length = str.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iCodePointAt = Character.codePointAt(str, iCharCount);
                if (Character.isLetter(iCodePointAt)) {
                    Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(iCodePointAt);
                    if (A03(unicodeBlockOf) || unicodeBlockOf == Character.UnicodeBlock.HANGUL_SYLLABLES || unicodeBlockOf == Character.UnicodeBlock.HANGUL_JAMO || unicodeBlockOf == Character.UnicodeBlock.HANGUL_COMPATIBILITY_JAMO || unicodeBlockOf == Character.UnicodeBlock.BASIC_LATIN || unicodeBlockOf == Character.UnicodeBlock.LATIN_1_SUPPLEMENT || unicodeBlockOf == Character.UnicodeBlock.LATIN_EXTENDED_A || unicodeBlockOf == Character.UnicodeBlock.LATIN_EXTENDED_B || unicodeBlockOf == Character.UnicodeBlock.LATIN_EXTENDED_ADDITIONAL) {
                        return;
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
    }

    public static boolean A03(Character.UnicodeBlock unicodeBlock) {
        return unicodeBlock == Character.UnicodeBlock.KATAKANA || unicodeBlock == Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS || unicodeBlock == Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS || unicodeBlock == Character.UnicodeBlock.HIRAGANA;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A04(int i) {
        if (i == 0) {
            String str = A09;
            String str2 = this.A06;
            if (!str.equals(str2)) {
                if (!A0A.equals(str2)) {
                    return !A08.equals(str2) ? 1 : 3;
                }
                return 5;
            }
            return 4;
        }
        if (i != 2) {
            return i;
        }
        String str3 = A09;
        String str4 = this.A06;
        if (!str3.equals(str4)) {
            if (A0A.equals(str4)) {
                return 5;
            }
        }
        return 4;
    }

    public int A05(String str) {
        int iCharCount = 0;
        if (str == null) {
            return 0;
        }
        int length = str.length();
        int i = 0;
        while (iCharCount < length) {
            int iCodePointAt = Character.codePointAt(str, iCharCount);
            if (Character.isLetter(iCodePointAt)) {
                Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(iCodePointAt);
                if (unicodeBlockOf != Character.UnicodeBlock.BASIC_LATIN && unicodeBlockOf != Character.UnicodeBlock.LATIN_1_SUPPLEMENT && unicodeBlockOf != Character.UnicodeBlock.LATIN_EXTENDED_A && unicodeBlockOf != Character.UnicodeBlock.LATIN_EXTENDED_B && unicodeBlockOf != Character.UnicodeBlock.LATIN_EXTENDED_ADDITIONAL) {
                    if (unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B || unicodeBlockOf == Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION || unicodeBlockOf == Character.UnicodeBlock.CJK_RADICALS_SUPPLEMENT || unicodeBlockOf == Character.UnicodeBlock.CJK_COMPATIBILITY || unicodeBlockOf == Character.UnicodeBlock.CJK_COMPATIBILITY_FORMS || unicodeBlockOf == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS_SUPPLEMENT) {
                        while (true) {
                            iCharCount += Character.charCount(iCodePointAt);
                            if (iCharCount >= length) {
                                return 2;
                            }
                            iCodePointAt = Character.codePointAt(str, iCharCount);
                            if (Character.isLetter(iCodePointAt)) {
                                Character.UnicodeBlock unicodeBlockOf2 = Character.UnicodeBlock.of(iCodePointAt);
                                if (A03(unicodeBlockOf2)) {
                                    return 4;
                                }
                                if (unicodeBlockOf2 == Character.UnicodeBlock.HANGUL_SYLLABLES || unicodeBlockOf2 == Character.UnicodeBlock.HANGUL_JAMO || unicodeBlockOf2 == Character.UnicodeBlock.HANGUL_COMPATIBILITY_JAMO) {
                                    break;
                                }
                            }
                        }
                        return 5;
                    }
                    if (A03(unicodeBlockOf)) {
                        return 4;
                    }
                    if (unicodeBlockOf == Character.UnicodeBlock.HANGUL_SYLLABLES || unicodeBlockOf == Character.UnicodeBlock.HANGUL_JAMO || unicodeBlockOf == Character.UnicodeBlock.HANGUL_COMPATIBILITY_JAMO) {
                        return 5;
                    }
                }
                i = 1;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A06(C50292Jj c50292Jj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z;
        boolean z2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String strSubstring;
        int i;
        int i2;
        int i3;
        int i4;
        String str12 = c50292Jj.A07;
        if (TextUtils.isEmpty(c50292Jj.A03) && TextUtils.isEmpty(c50292Jj.A01) && TextUtils.isEmpty(c50292Jj.A04) && !TextUtils.isEmpty(c50292Jj.A02)) {
            String str13 = c50292Jj.A02;
            int i5 = c50292Jj.A00;
            if (str13 != null) {
                c50292Jj.A00 = i5;
                if (i5 == 3) {
                    StringTokenizer stringTokenizer = new StringTokenizer(str13);
                    while (stringTokenizer.hasMoreTokens()) {
                        String strNextToken = stringTokenizer.nextToken();
                        String str14 = c50292Jj.A03;
                        if (str14 != null) {
                            if (c50292Jj.A01 == null) {
                                c50292Jj.A01 = str14;
                            } else {
                                String str15 = c50292Jj.A04;
                                if (str15 == null) {
                                    c50292Jj.A04 = str14;
                                } else {
                                    c50292Jj.A04 = AbstractC10760Rg.A0Z(str15, str14);
                                }
                            }
                        }
                        c50292Jj.A03 = strNextToken;
                    }
                    if (c50292Jj.A03 != null && c50292Jj.A01 == null && c50292Jj.A04 == null) {
                        int length = str13.length();
                        if (length == 2) {
                            c50292Jj.A01 = str13.substring(0, 1);
                            strSubstring = str13.substring(1);
                        } else if (length == 3) {
                            c50292Jj.A01 = str13.substring(0, 1);
                            c50292Jj.A04 = str13.substring(1, 2);
                            strSubstring = str13.substring(2);
                        } else if (length == 4) {
                            c50292Jj.A01 = str13.substring(0, 2);
                            c50292Jj.A04 = str13.substring(2, 3);
                            strSubstring = str13.substring(3);
                        }
                        c50292Jj.A03 = strSubstring;
                    }
                } else if (i5 == 4) {
                    StringTokenizer stringTokenizer2 = new StringTokenizer(str13);
                    while (stringTokenizer2.hasMoreTokens()) {
                        String strNextToken2 = stringTokenizer2.nextToken();
                        String str16 = c50292Jj.A03;
                        if (str16 != null) {
                            if (c50292Jj.A01 == null) {
                                c50292Jj.A01 = str16;
                            } else {
                                strNextToken2 = AbstractC10760Rg.A0k(str16, " ", strNextToken2);
                            }
                        }
                        c50292Jj.A03 = strNextToken2;
                    }
                } else if (i5 != 5) {
                    C50782Lq c50782Lq = new C50782Lq(str13);
                    int i6 = c50782Lq.A03;
                    if (i6 != c50782Lq.A02) {
                        String strA0M = c50782Lq.A04[i6];
                        if (this.A03.contains(strA0M.toUpperCase(this.A05))) {
                            int i7 = c50782Lq.A03;
                            if (((1 << i7) & c50782Lq.A01) != 0) {
                                strA0M = AbstractC10760Rg.A0M(strA0M, '.');
                            }
                            c50292Jj.A07 = strA0M;
                            c50782Lq.A03 = i7 + 1;
                        }
                    }
                    int i8 = c50782Lq.A02;
                    if (i8 > 2 && (i3 = c50782Lq.A03) != i8) {
                        String[] strArr = c50782Lq.A04;
                        int i9 = i8 - 1;
                        String string = strArr[i9];
                        if (i8 - i3 > 2) {
                            if (((1 << (i8 - 2)) & c50782Lq.A00) == 0) {
                                int length2 = string.length();
                                int i10 = this.A00;
                                if (length2 <= i10) {
                                    Locale locale = this.A05;
                                    String upperCase = string.toUpperCase(locale);
                                    HashSet hashSet = this.A04;
                                    if (!hashSet.contains(upperCase)) {
                                        i4 = c50782Lq.A02 - 1;
                                        int i11 = c50782Lq.A01;
                                        if (((1 << i4) & i11) != 0) {
                                            string = AbstractC10760Rg.A0M(string, '.');
                                        }
                                        String strA0Z = AbstractC10760Rg.A0Z(upperCase, ".");
                                        while (strA0Z.length() <= i10) {
                                            if (!hashSet.contains(strA0Z)) {
                                                if (i4 == c50782Lq.A03) {
                                                    break;
                                                }
                                                i4--;
                                                boolean z3 = ((1 << i4) & i11) != 0;
                                                StringBuilder sb = new StringBuilder();
                                                String str17 = strArr[i4];
                                                if (z3) {
                                                    sb.append(str17);
                                                    sb.append(".");
                                                } else {
                                                    sb.append(str17);
                                                    sb.append(" ");
                                                }
                                                sb.append(string);
                                                string = sb.toString();
                                                strA0Z = AbstractC10760Rg.A0k(str17.toUpperCase(locale), ".", strA0Z);
                                            } else {
                                                c50292Jj.A08 = string;
                                            }
                                        }
                                    }
                                    c50782Lq.A02 = i4;
                                    break;
                                }
                            } else if (((1 << i9) & c50782Lq.A01) != 0) {
                                string = AbstractC10760Rg.A0M(string, '.');
                            }
                            c50292Jj.A08 = string;
                            i4 = c50782Lq.A02 - 1;
                            c50782Lq.A02 = i4;
                            break;
                        }
                    }
                    if (c50292Jj.A07 == null) {
                        int i12 = c50782Lq.A02;
                        int i13 = c50782Lq.A03;
                        if (i12 - i13 == 1) {
                            strSubstring = c50782Lq.A04[i13];
                        } else {
                            int i14 = c50782Lq.A03;
                            int i15 = c50782Lq.A02;
                            if (i14 != i15) {
                                int i16 = c50782Lq.A00;
                                if (((1 << i14) & i16) != 0) {
                                    c50292Jj.A01 = c50782Lq.A04[i14];
                                    i2 = i14 + 1;
                                } else {
                                    int i17 = i14 + 1;
                                    if (i17 < i15 && ((1 << i17) & i16) != 0) {
                                        String[] strArr2 = c50782Lq.A04;
                                        String upperCase2 = strArr2[i14].toUpperCase(this.A05);
                                        HashSet hashSet2 = this.A02;
                                        if (hashSet2.contains(upperCase2) || hashSet2.contains(AbstractC10760Rg.A0Z(upperCase2, "."))) {
                                            int i18 = c50782Lq.A03;
                                            String strA0M2 = strArr2[i18];
                                            if (((1 << i18) & c50782Lq.A01) != 0) {
                                                strA0M2 = AbstractC10760Rg.A0M(strA0M2, '.');
                                            }
                                            c50292Jj.A01 = AbstractC10760Rg.A0k(strA0M2, " ", strArr2[i18 + 1]);
                                            i2 = i18 + 2;
                                        }
                                    }
                                    String[] strArr3 = c50782Lq.A04;
                                    int i19 = c50782Lq.A02 - 1;
                                    c50292Jj.A01 = strArr3[i19];
                                    c50782Lq.A02 = i19;
                                    if (i19 - c50782Lq.A03 > 0) {
                                        String strA0M3 = strArr3[i19 - 1];
                                        String upperCase3 = strA0M3.toUpperCase(this.A05);
                                        HashSet hashSet3 = this.A02;
                                        if (hashSet3.contains(upperCase3) || hashSet3.contains(AbstractC10760Rg.A0Z(upperCase3, "."))) {
                                            int i20 = c50782Lq.A02 - 1;
                                            if (((1 << i20) & c50782Lq.A01) != 0) {
                                                strA0M3 = AbstractC10760Rg.A0M(strA0M3, '.');
                                            }
                                            c50292Jj.A01 = AbstractC10760Rg.A0k(strA0M3, " ", c50292Jj.A01);
                                            c50782Lq.A02 = i20;
                                        }
                                    }
                                }
                                c50782Lq.A03 = i2;
                            }
                            int i21 = c50782Lq.A03;
                            int i22 = c50782Lq.A02;
                            if (i21 != i22 && (i = i22 - i21) > 1 && (i == 2 || !this.A01.contains(c50782Lq.A04[i22 - 2].toUpperCase(this.A05)))) {
                                String[] strArr4 = c50782Lq.A04;
                                int i23 = c50782Lq.A02;
                                int i24 = i23 - 1;
                                String str18 = strArr4[i24];
                                c50292Jj.A04 = str18;
                                if (((1 << i24) & c50782Lq.A01) != 0) {
                                    c50292Jj.A04 = AbstractC10760Rg.A0M(str18, '.');
                                }
                                c50782Lq.A02 = i23 - 1;
                            }
                            int i25 = c50782Lq.A03;
                            int i26 = c50782Lq.A02;
                            if (i25 != i26) {
                                if (i26 - i25 == 1) {
                                    strSubstring = c50782Lq.A04[i25];
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    for (int i27 = i25; i27 < i26; i27++) {
                                        if (i27 != i25) {
                                            sb2.append(' ');
                                        }
                                        sb2.append(c50782Lq.A04[i27]);
                                        if (((1 << i27) & c50782Lq.A01) != 0) {
                                            sb2.append('.');
                                        }
                                    }
                                    strSubstring = sb2.toString();
                                }
                            }
                        }
                        c50292Jj.A03 = strSubstring;
                    }
                } else {
                    StringTokenizer stringTokenizer3 = new StringTokenizer(str13);
                    int i28 = 1;
                    if (stringTokenizer3.countTokens() <= 1) {
                        String[] strArr5 = A07;
                        int i29 = 0;
                        while (true) {
                            if (str13.startsWith(strArr5[i29])) {
                                i28 = 2;
                                break;
                            }
                            i29++;
                            if (i29 >= 13) {
                                break;
                            }
                        }
                        c50292Jj.A01 = str13.substring(0, i28);
                        if (str13.length() > i28) {
                            strSubstring = str13.substring(i28);
                            c50292Jj.A03 = strSubstring;
                        }
                    } else {
                        while (stringTokenizer3.hasMoreTokens()) {
                            String strNextToken3 = stringTokenizer3.nextToken();
                            String str19 = c50292Jj.A03;
                            if (str19 != null) {
                                if (c50292Jj.A01 == null) {
                                    c50292Jj.A01 = str19;
                                } else {
                                    strNextToken3 = AbstractC10760Rg.A0k(str19, " ", strNextToken3);
                                }
                            }
                            c50292Jj.A03 = strNextToken3;
                        }
                    }
                }
            }
        }
        int i30 = c50292Jj.A00;
        if (i30 == 2 || i30 == 3) {
            str = c50292Jj.A01;
            str2 = c50292Jj.A04;
            str3 = c50292Jj.A03;
            str4 = c50292Jj.A08;
            str5 = c50292Jj.A09;
            z = false;
            str11 = str12;
            str10 = str;
            str9 = str2;
            str8 = str3;
            str7 = str4;
            str6 = str5;
            z2 = z;
        } else if (i30 != 4) {
            if (i30 != 5) {
                str = c50292Jj.A03;
                str2 = c50292Jj.A04;
                str3 = c50292Jj.A01;
                str4 = c50292Jj.A08;
                str5 = c50292Jj.A09;
                z = true;
            }
            str11 = str12;
            str10 = str;
            str9 = str2;
            str8 = str3;
            str7 = str4;
            str6 = str5;
            z2 = z;
        } else {
            z2 = false;
            z = true;
            str11 = str12;
            str10 = c50292Jj.A01;
            str9 = c50292Jj.A04;
            str8 = c50292Jj.A03;
            str7 = c50292Jj.A08;
            str6 = c50292Jj.A09;
        }
        return A00(this, str11, str10, str9, str8, str7, str6, z, z2);
    }

    @NeverInline
    public String A07(C50292Jj c50292Jj) {
        return A00(this, null, c50292Jj.A05, null, c50292Jj.A06, c50292Jj.A09, null, true, false);
    }
}
