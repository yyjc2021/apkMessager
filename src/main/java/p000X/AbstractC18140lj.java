package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC18140lj extends AbstractC18180ln {
    public static final String A0X(CharSequence charSequence, int i) {
        if (i < 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0R("Count 'n' must be non-negative, but was ", '.', i));
        }
        if (i != 0) {
            int i2 = 1;
            if (i == 1) {
                return charSequence.toString();
            }
            int length = charSequence.length();
            if (length != 0) {
                if (length == 1) {
                    int i3 = 0;
                    char cCharAt = charSequence.charAt(0);
                    char[] cArr = new char[i];
                    do {
                        cArr[i3] = cCharAt;
                        i3++;
                    } while (i3 < i);
                    return new String(cArr);
                }
                StringBuilder sbA0l = AnonymousClass001.A0l(charSequence.length() * i);
                while (true) {
                    sbA0l.append(charSequence);
                    if (i2 == i) {
                        String string = sbA0l.toString();
                        C24750yX.A0F(string);
                        return string;
                    }
                    i2++;
                }
            }
        }
        return "";
    }

    public static final String A0Y(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        C24750yX.A0G(str3, 2);
        int i = 0;
        int iA08 = AbstractC18130li.A08(str, str2, 0, false);
        if (iA08 < 0) {
            return str;
        }
        int length = str2.length();
        int i2 = length;
        if (length < 1) {
            i2 = 1;
        }
        int length2 = str.length();
        int length3 = (length2 - length) + str3.length();
        if (length3 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length3);
        do {
            sb.append((CharSequence) str, i, iA08);
            sb.append(str3);
            i = iA08 + length;
            if (iA08 >= length2) {
                break;
            }
            iA08 = AbstractC18130li.A08(str, str2, iA08 + i2, false);
        } while (iA08 > 0);
        sb.append((CharSequence) str, i, length2);
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }

    @NeverInline
    public static final String A0Z(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        C24750yX.A0H(str2, 1, str3);
        int iA08 = AbstractC18130li.A08(str, str2, 0, false);
        return iA08 < 0 ? str : AbstractC18130li.A0K(str, str3, iA08, str2.length() + iA08).toString();
    }

    public static final boolean A0b(String str, String str2, boolean z) {
        boolean zA0Q = C24750yX.A0Q(0, str, str2);
        if (!z) {
            return str.endsWith(str2);
        }
        int length = str.length();
        int length2 = str2.length();
        return str.regionMatches(zA0Q, length - length2, str2, 0, length2);
    }

    public static final boolean A0d(String str, String str2, boolean z) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        return !z ? str.startsWith(str2) : str.regionMatches(z, 0, str2, 0, str2.length());
    }

    public static final boolean A0a(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence instanceof String) && charSequence2 != null) {
            return ((String) charSequence).contentEquals(charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean A0c(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }
}
