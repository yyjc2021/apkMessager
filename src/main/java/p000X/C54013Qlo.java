package p000X;

import java.util.regex.Pattern;

/* renamed from: X.Qlo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54013Qlo {
    public final C6OJ A00 = AbstractC50863Ofy.A0Q();
    public final StringBuilder A01 = AnonymousClass001.A0k();
    public static final Pattern A03 = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern A02 = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX WARN: Removed duplicated region for block: B:32:0x003c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0022 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(C6OJ c6oj, StringBuilder sb) {
        char c;
        boolean z = false;
        sb.setLength(0);
        int i = c6oj.A01;
        int i2 = i;
        int i3 = c6oj.A00;
        while (i2 < i3 && !z) {
            char c2 = (char) c6oj.A02[i2];
            if (c2 >= 'A') {
                if (c2 > 'Z') {
                    if (c2 >= 'a') {
                        c = 'z';
                        if (c2 <= c) {
                            z = true;
                        }
                    } else if (c2 != '_') {
                        z = true;
                    }
                }
                i2++;
                sb.append(c2);
            } else if (c2 >= '0') {
                c = '9';
                if (c2 <= c) {
                }
            } else if (c2 == '#' || c2 == '-' || c2 == '.') {
                i2++;
                sb.append(c2);
            } else {
                z = true;
            }
        }
        c6oj.A0Y(i2 - i);
        return sb.toString();
    }

    public static String A01(C6OJ c6oj, StringBuilder sb) {
        A02(c6oj);
        if (c6oj.A05() == 0) {
            return null;
        }
        String strA00 = A00(c6oj, sb);
        return "".equals(strA00) ? AbstractC10760Rg.A0M("", (char) c6oj.A0B()) : strA00;
    }

    public static void A02(C6OJ c6oj) {
        int i;
        while (true) {
            for (boolean z = true; c6oj.A05() > 0 && z; z = false) {
                int i2 = c6oj.A01;
                byte[] bArr = c6oj.A02;
                byte b = bArr[i2];
                char c = (char) b;
                if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
                    i = 1;
                    c6oj.A0Y(i);
                } else {
                    int i3 = c6oj.A00;
                    if (i2 + 2 <= i3) {
                        int i4 = i2 + 1;
                        if (b == 47) {
                            int i5 = i4 + 1;
                            if (bArr[i4] == 42) {
                                while (i5 + 1 < i3) {
                                    int i6 = i5 + 1;
                                    if (((char) bArr[i5]) == '*' && ((char) bArr[i6]) == '/') {
                                        i5 = i6 + 1;
                                        i3 = i5;
                                    } else {
                                        i5 = i6;
                                    }
                                }
                                i = i3 - i2;
                                c6oj.A0Y(i);
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return;
        }
    }
}
