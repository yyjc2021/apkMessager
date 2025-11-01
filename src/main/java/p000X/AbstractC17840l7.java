package p000X;

/* renamed from: X.0l7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17840l7 {
    public static String A00(String str) {
        if (str != null && str.length() != 0) {
            char cCharAt = str.charAt(0);
            char c = cCharAt;
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                c = (char) (cCharAt - ' ');
            }
            if (cCharAt != c) {
                char[] charArray = str.toCharArray();
                charArray[0] = c;
                return new String(charArray);
            }
        }
        return str;
    }

    public static String A01(boolean z, int i) {
        char c;
        char[] charArray;
        int i2;
        int length = "Un".length();
        if (length != 0 && !z) {
            int length2 = "Successfully".length();
            if (length2 != 0) {
                char cCharAt = "Un".charAt(0);
                char c2 = cCharAt;
                if (i != 1) {
                    if (cCharAt >= 'a' && cCharAt <= 'z') {
                        i2 = cCharAt - ' ';
                        c2 = (char) i2;
                    }
                } else if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    i2 = cCharAt + ' ';
                    c2 = (char) i2;
                }
                char cCharAt2 = "Successfully".charAt(0);
                char c3 = cCharAt2;
                if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                    c3 = (char) (cCharAt2 + ' ');
                }
                if (cCharAt == c2 && cCharAt2 == c3) {
                    return AbstractC10760Rg.A0Z("Un", "Successfully");
                }
                int i3 = length2 + length;
                char[] cArr = new char[i3];
                cArr[0] = c2;
                int i4 = 1;
                int i5 = 1;
                while (i5 < length) {
                    cArr[i5] = "Un".charAt(i5);
                    i5++;
                }
                int i6 = i5 + 1;
                cArr[i5] = c3;
                while (i6 < i3) {
                    cArr[i6] = "Successfully".charAt(i4);
                    i6++;
                    i4++;
                }
                return new String(cArr);
            }
            if (i != 1) {
                return A00("Un");
            }
            char cCharAt3 = "Un".charAt(0);
            c = cCharAt3;
            if (cCharAt3 >= 'A' && cCharAt3 <= 'Z') {
                c = (char) (cCharAt3 + ' ');
            }
            if (cCharAt3 == c) {
                return "Un";
            }
            charArray = "Un".toCharArray();
        } else {
            if (i != 1) {
                return A00("Successfully");
            }
            if ("Successfully".length() == 0) {
                return "Successfully";
            }
            char cCharAt4 = "Successfully".charAt(0);
            c = cCharAt4;
            if (cCharAt4 >= 'A' && cCharAt4 <= 'Z') {
                c = (char) (cCharAt4 + ' ');
            }
            if (cCharAt4 == c) {
                return "Successfully";
            }
            charArray = "Successfully".toCharArray();
        }
        charArray[0] = c;
        return new String(charArray);
    }
}
