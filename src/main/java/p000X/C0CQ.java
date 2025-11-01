package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.NoSuchElementException;

/* renamed from: X.0CQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0CQ extends C0NC {
    public static final String A02(String str, int i) {
        C24750yX.A0G(str, 0);
        if (i < 0) {
            throw AbstractC10760Rg.A05("Requested character count ", " is less than zero.", i);
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        String strSubstring = str.substring(0, i);
        C24750yX.A0C(strSubstring);
        return strSubstring;
    }

    public static final String A03(String str, int i) {
        C24750yX.A0G(str, 0);
        int length = str.length();
        if (i > length) {
            i = length;
        }
        String strSubstring = str.substring(length - i);
        C24750yX.A0C(strSubstring);
        return strSubstring;
    }

    @NeverInline
    public static final char A00(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static final Character A01(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(charSequence.length() - 1));
    }

    public C0CQ(int i) {
    }

    public C0CQ() {
    }
}
