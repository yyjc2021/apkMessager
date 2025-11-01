package p000X;

import android.text.TextUtils;

/* renamed from: X.QbM, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53790QbM {
    public static String A00(String str, String str2) {
        int i;
        int i2;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrA02 = A02(str2);
        if (iArrA02[0] != -1) {
            sbA0k.append(str2);
            A01(sbA0k, iArrA02[1], iArrA02[2]);
            return sbA0k.toString();
        }
        int[] iArrA022 = A02(str);
        if (iArrA02[3] == 0) {
            sbA0k.append((CharSequence) str, 0, iArrA022[3]);
            return AnonymousClass001.A0e(str2, sbA0k);
        }
        if (iArrA02[2] == 0) {
            sbA0k.append((CharSequence) str, 0, iArrA022[2]);
            return AnonymousClass001.A0e(str2, sbA0k);
        }
        int i3 = iArrA02[1];
        if (i3 != 0) {
            int i4 = iArrA022[0] + 1;
            sbA0k.append((CharSequence) str, 0, i4);
            sbA0k.append(str2);
            return A01(sbA0k, iArrA02[1] + i4, i4 + iArrA02[2]);
        }
        if (str2.charAt(i3) == '/') {
            sbA0k.append((CharSequence) str, 0, iArrA022[1]);
            sbA0k.append(str2);
            i = iArrA022[1];
            i2 = iArrA02[2] + i;
        } else {
            int i5 = iArrA022[0] + 2;
            int i6 = iArrA022[1];
            if (i5 >= i6 || i6 != iArrA022[2]) {
                int iLastIndexOf = str.lastIndexOf(47, iArrA022[2] - 1);
                int i7 = iLastIndexOf + 1;
                if (iLastIndexOf == -1) {
                    i7 = i6;
                }
                sbA0k.append((CharSequence) str, 0, i7);
                sbA0k.append(str2);
                return A01(sbA0k, iArrA022[1], i7 + iArrA02[2]);
            }
            sbA0k.append((CharSequence) str, 0, i6);
            sbA0k.append('/');
            sbA0k.append(str2);
            i = iArrA022[1];
            i2 = iArrA02[2] + i + 1;
        }
        return A01(sbA0k, i, i2);
    }

    public static String A01(StringBuilder sb, int i, int i2) {
        int i3;
        int i4;
        if (i < i2) {
            if (sb.charAt(i) == '/') {
                i++;
            }
            int i5 = i;
            int iLastIndexOf = i;
            while (i5 <= i2) {
                if (i5 == i2) {
                    i3 = i5;
                } else if (sb.charAt(i5) == '/') {
                    i3 = i5 + 1;
                } else {
                    i5++;
                }
                if (i5 == iLastIndexOf + 1 && sb.charAt(iLastIndexOf) == '.') {
                    sb.delete(iLastIndexOf, i3);
                    i4 = i3 - iLastIndexOf;
                } else if (i5 == iLastIndexOf + 2 && sb.charAt(iLastIndexOf) == '.' && sb.charAt(iLastIndexOf + 1) == '.') {
                    iLastIndexOf = sb.lastIndexOf("/", iLastIndexOf - 2) + 1;
                    int i6 = i;
                    if (iLastIndexOf > i) {
                        i6 = iLastIndexOf;
                    }
                    sb.delete(i6, i3);
                    i4 = i3 - i6;
                } else {
                    iLastIndexOf = i5 + 1;
                    i5 = iLastIndexOf;
                }
                i2 -= i4;
                i5 = iLastIndexOf;
            }
        }
        return sb.toString();
    }

    public static int[] A02(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i = iIndexOf5 + 2;
        if (i < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }
}
