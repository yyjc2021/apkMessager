package p000X;

import java.util.regex.Pattern;

/* renamed from: X.Qjy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53962Qjy {
    public static final Pattern A00 = Pattern.compile("[-_./;:]");

    public static int A00(String str) {
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt > '9' || cCharAt < '0') {
                break;
            }
            i = (i * 10) + (cCharAt - '0');
        }
        return i;
    }

    public static C39171n1 A01(String str, String str2, String str3) {
        int iA00;
        String str4;
        String strTrim = str.trim();
        if (strTrim.length() <= 0) {
            return C39171n1.A00;
        }
        String[] strArrSplit = A00.split(strTrim);
        int iA002 = 0;
        int iA003 = A00(strArrSplit[0]);
        int length = strArrSplit.length;
        if (length > 1) {
            iA00 = A00(strArrSplit[1]);
            if (length > 2) {
                iA002 = A00(strArrSplit[2]);
                str4 = length > 3 ? strArrSplit[3] : null;
            }
            return new C39171n1(str4, str2, str3, iA003, iA00, iA002);
        }
        iA00 = 0;
        return new C39171n1(str4, str2, str3, iA003, iA00, iA002);
    }
}
