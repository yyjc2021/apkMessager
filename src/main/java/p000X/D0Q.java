package p000X;

/* loaded from: classes6.dex */
public abstract class D0Q {
    public static final String A00(String str, int i, int i2) {
        C24750yX.A0G(str, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (A01(cCharAt)) {
                sbA0k.append(cCharAt);
            }
        }
        String string = sbA0k.toString();
        int iA06 = AbstractC22358AkJ.A06(string);
        if (iA06 < i) {
            if (iA06 + i2 < i) {
                return string;
            }
            i -= i2;
        }
        return C24750yX.A05(string, 0, i);
    }

    public static final boolean A01(char c) {
        char c2;
        if ('a' <= c) {
            c2 = '{';
        } else if ('A' <= c) {
            c2 = '[';
        } else {
            if ('0' > c) {
                return false;
            }
            c2 = ':';
        }
        return c < c2;
    }
}
