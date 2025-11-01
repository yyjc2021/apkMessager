package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0li */
/* loaded from: classes.dex */
public abstract class AbstractC18130li extends AbstractC18140lj {
    public static final int A04(CharSequence charSequence, char c, int i) {
        C24750yX.A0G(charSequence, 0);
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(c, i);
        }
        char[] cArr = {c};
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i <= length) {
            while (cArr[0] != charSequence.charAt(i)) {
                int i2 = i;
                i++;
                if (i2 == length) {
                }
            }
            return i;
        }
        return -1;
    }

    public static final int A05(CharSequence charSequence, char c, int i) {
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, i);
        }
        char[] cArr = {c};
        int length = charSequence.length() - 1;
        if (i > length) {
            i = length;
        }
        while (-1 < i) {
            if (cArr[0] == charSequence.charAt(i)) {
                return i;
            }
            i--;
        }
        return -1;
    }

    @NeverInline
    public static final int A07(CharSequence charSequence, String str, int i) {
        return !(charSequence instanceof String) ? A06(charSequence, str, i, 0, false, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    public static final int A08(CharSequence charSequence, String str, int i, boolean z) {
        C24750yX.A0G(charSequence, 0);
        C24750yX.A0G(str, 1);
        return (z || !(charSequence instanceof String)) ? A06(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final Boolean A09(String str) {
        boolean z = false;
        C24750yX.A0G(str, 0);
        if (str.equals("true")) {
            z = true;
        } else if (!str.equals("false")) {
            return null;
        }
        return Boolean.valueOf(z);
    }

    public static final CharSequence A0A(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            int i2 = length;
            if (!z) {
                i2 = i;
            }
            boolean zA00 = C05B.A00(charSequence.charAt(i2));
            if (z) {
                if (!zA00) {
                    break;
                }
                length--;
            } else if (zA00) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    @NeverInline
    public static final CharSequence A0B(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i = length - 1;
            if (!C05B.A00(charSequence.charAt(length))) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i < 0) {
                return "";
            }
            length = i;
        }
    }

    public static final String A0D(CharSequence charSequence, String str) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(charSequence, 1);
        if (!A0T(str, charSequence)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length());
        C24750yX.A0C(strSubstring);
        return strSubstring;
    }

    public static final String A0E(CharSequence charSequence, String str) {
        return A0S(str, charSequence) ? C24750yX.A05(str, 0, str.length() - charSequence.length()) : str;
    }

    @NeverInline
    public static final String A0H(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        C24750yX.A0H(str2, 1, str3);
        int iA08 = A08(str, str2, 0, false);
        return iA08 != -1 ? C24750yX.A05(str, iA08 + str2.length(), str.length()) : str3;
    }

    public static final String A0I(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str3, 2);
        int iA08 = A08(str, str2, 0, false);
        if (iA08 == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iA08);
        C24750yX.A0C(strSubstring);
        return strSubstring;
    }

    public static final String A0J(String str, char... cArr) {
        C24750yX.A0G(str, 0);
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            int i2 = length;
            if (!z) {
                i2 = i;
            }
            boolean zA1P = AnonymousClass001.A1P(str.charAt(i2), cArr[0]);
            if (z) {
                if (!zA1P) {
                    break;
                }
                length--;
            } else if (zA1P) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static final StringBuilder A0K(CharSequence charSequence, CharSequence charSequence2, int i, int i2) {
        C24750yX.A0G(charSequence2, 3);
        if (i2 < i) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0q("End index (", ") is less than start index (", ").", i2, i));
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(charSequence, 0, i);
        sbA0k.append(charSequence2);
        sbA0k.append(charSequence, i2, charSequence.length());
        return sbA0k;
    }

    public static final List A0L(CharSequence charSequence, String str, int i) {
        int length = 0;
        int iA08 = A08(charSequence, str, 0, false);
        if (iA08 == -1 || i == 1) {
            List listSingletonList = Collections.singletonList(charSequence.toString());
            C24750yX.A0C(listSingletonList);
            return listSingletonList;
        }
        boolean z = false;
        int i2 = 10;
        if (i > 0) {
            z = true;
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        do {
            arrayList.add(charSequence.subSequence(length, iA08).toString());
            length = str.length() + iA08;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            iA08 = A08(charSequence, str, length, false);
        } while (iA08 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static final List A0M(CharSequence charSequence, char[] cArr, int i) {
        C24750yX.A0G(charSequence, 0);
        if (cArr.length == 1) {
            return A0L(charSequence, String.valueOf(cArr[0]), i);
        }
        C18890n1 c18890n1A0O = A0O(charSequence, cArr, i);
        ArrayList arrayListA0u = AnonymousClass001.A0u(10);
        C18910n3 c18910n3 = new C18910n3(c18890n1A0O);
        while (c18910n3.hasNext()) {
            C09710Mg c09710Mg = (C09710Mg) c18910n3.next();
            C24750yX.A0G(c09710Mg, 1);
            arrayListA0u.add(charSequence.subSequence(c09710Mg.A00, c09710Mg.A01 + 1).toString());
        }
        return arrayListA0u;
    }

    public static final List A0N(CharSequence charSequence, String[] strArr, int i) {
        C24750yX.A0G(charSequence, 0);
        String str = strArr[0];
        if (str.length() != 0) {
            return A0L(charSequence, str, i);
        }
        C18890n1 c18890n1A0P = A0P(charSequence, strArr, i);
        ArrayList arrayListA0u = AnonymousClass001.A0u(10);
        C18910n3 c18910n3 = new C18910n3(c18890n1A0P);
        while (c18910n3.hasNext()) {
            C09710Mg c09710Mg = (C09710Mg) c18910n3.next();
            C24750yX.A0G(c09710Mg, 1);
            arrayListA0u.add(charSequence.subSequence(c09710Mg.A00, c09710Mg.A01 + 1).toString());
        }
        return arrayListA0u;
    }

    public static final C18890n1 A0O(CharSequence charSequence, char[] cArr, int i) {
        C264615g c264615g = new C264615g(cArr, 1);
        C18890n1 c18890n1 = new C18890n1();
        c18890n1.A01 = charSequence;
        c18890n1.A00 = i;
        c18890n1.A02 = c264615g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c18890n1;
    }

    public static final boolean A0Q(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        for (int i = 0; i < charSequence.length(); i++) {
            if (!C05B.A00(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean A0S(CharSequence charSequence, CharSequence charSequence2) {
        C24750yX.A0G(charSequence2, 1);
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            return A0U(charSequence, charSequence2, charSequence.length() - charSequence2.length(), 0, charSequence2.length(), false);
        }
        String str = (String) charSequence;
        String str2 = (String) charSequence2;
        C24750yX.A0Q(0, str, str2);
        return str.endsWith(str2);
    }

    public static final boolean A0T(CharSequence charSequence, CharSequence charSequence2) {
        C24750yX.A0G(charSequence, 0);
        C24750yX.A0G(charSequence2, 1);
        return ((charSequence instanceof String) && (charSequence2 instanceof String)) ? AbstractC18140lj.A0d((String) charSequence, (String) charSequence2, false) : A0U(charSequence, charSequence2, 0, 0, charSequence2.length(), false);
    }

    public static final boolean A0U(CharSequence charSequence, CharSequence charSequence2, int i, int i2, int i3, boolean z) {
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!C0R4.A01(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean A0V(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        C24750yX.A0G(charSequence, 0);
        C24750yX.A0G(charSequence2, 1);
        return (charSequence2 instanceof String ? A08(charSequence, (String) charSequence2, 0, z) : A06(charSequence, charSequence2, 0, charSequence.length(), z, false)) >= 0;
    }

    public static final boolean A0W(String str) {
        C24750yX.A0G(str, 0);
        if (str.equals("true")) {
            return true;
        }
        if (str.equals("false")) {
            return false;
        }
        throw AbstractC10760Rg.A04("The string doesn't represent a boolean value: ", str);
    }

    public static final int A06(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        int i3;
        C09710Mg c09710Mg;
        int i4;
        int i5;
        if (z2) {
            int length = charSequence.length() - 1;
            if (i > length) {
                i = length;
            }
            i3 = 0;
            if (i2 < 0) {
                i2 = 0;
            }
            c09710Mg = new C09710Mg(i, i2, -1);
        } else {
            i3 = 0;
            if (i < 0) {
                i = 0;
            }
            int length2 = charSequence.length();
            if (i2 > length2) {
                i2 = length2;
            }
            c09710Mg = new C066307b(i, i2);
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int i6 = c09710Mg.A00;
            int i7 = c09710Mg.A01;
            int i8 = c09710Mg.A02;
            if (i8 <= 0 ? !(i8 >= 0 || i7 > i6) : i6 <= i7) {
                do {
                    String str = (String) charSequence2;
                    String str2 = (String) charSequence;
                    int length3 = str.length();
                    C24750yX.A0G(str2, 2);
                    if (!z ? str.regionMatches(i3, str2, i6, length3) : str.regionMatches(z, i3, str2, i6, length3)) {
                        return i6;
                    }
                    i5 = i6;
                    i6 += i8;
                } while (i5 != i7);
            }
        } else {
            int i9 = c09710Mg.A00;
            int i10 = c09710Mg.A01;
            int i11 = c09710Mg.A02;
            if (i11 <= 0 ? !(i11 >= 0 || i10 > i9) : i9 <= i10) {
                do {
                    i4 = i9;
                    if (A0U(charSequence2, charSequence, i3, i4, charSequence2.length(), z)) {
                        return i9;
                    }
                    i9 += i11;
                } while (i4 != i10);
            }
        }
        return -1;
    }

    public static final String A0F(String str, int i) {
        CharSequence charSequenceSubSequence;
        C24750yX.A0G(str, 0);
        if (i < 0) {
            throw AbstractC10760Rg.A05("Desired length ", " is less than zero.", i);
        }
        int length = str.length();
        if (i <= length) {
            charSequenceSubSequence = str.subSequence(0, length);
        } else {
            StringBuilder sbA0l = AnonymousClass001.A0l(i);
            int i2 = i - length;
            int i3 = 1;
            if (1 <= i2) {
                while (true) {
                    sbA0l.append('0');
                    if (i3 == i2) {
                        break;
                    }
                    i3++;
                }
            }
            sbA0l.append((CharSequence) str);
            charSequenceSubSequence = sbA0l;
        }
        return charSequenceSubSequence.toString();
    }

    public static final String A0G(String str, String str2) {
        C24750yX.A0G(str, 0);
        int length = str.length();
        int iA05 = A05(str, '.', length - 1);
        if (iA05 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iA05 + 1, length);
        C24750yX.A0C(strSubstring);
        return strSubstring;
    }

    public static final boolean A0R(CharSequence charSequence, int i) {
        return i >= 0 && i <= charSequence.length() + (-2) && Character.isHighSurrogate(charSequence.charAt(i)) && Character.isLowSurrogate(charSequence.charAt(i + 1));
    }

    public static final String A0C(CharSequence charSequence, CharSequence charSequence2, String str) {
        int length = str.length();
        return (length >= charSequence.length() + charSequence2.length() && A0T(str, charSequence) && A0S(str, charSequence2)) ? C24750yX.A05(str, charSequence.length(), length - charSequence2.length()) : str;
    }

    @NeverInline
    public static final C18890n1 A0P(CharSequence charSequence, String[] strArr, int i) {
        List listAsList = Arrays.asList(strArr);
        C24750yX.A0C(listAsList);
        C264615g c264615g = new C264615g(listAsList, 2);
        C18890n1 c18890n1 = new C18890n1();
        c18890n1.A01 = charSequence;
        c18890n1.A00 = i;
        c18890n1.A02 = c264615g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c18890n1;
    }
}
