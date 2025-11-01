package p000X;

/* renamed from: X.06v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC065806v {
    public static String A00(double... dArr) {
        int length = dArr.length;
        if (length == 0) {
            return "";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = 0;
        do {
            sbA0k.append(dArr[i]);
            sbA0k.append(",,,");
            i++;
        } while (i < length);
        sbA0k.setLength(sbA0k.length() - 3);
        return sbA0k.toString();
    }

    public static String A01(int... iArr) {
        int length = iArr.length;
        if (length == 0) {
            return "";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = 0;
        do {
            sbA0k.append(iArr[i]);
            sbA0k.append(",,,");
            i++;
        } while (i < length);
        sbA0k.setLength(sbA0k.length() - 3);
        return sbA0k.toString();
    }

    public static String A02(long... jArr) {
        int length = jArr.length;
        if (length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        do {
            sb.append(jArr[i]);
            sb.append(",,,");
            i++;
        } while (i < length);
        sb.setLength(sb.length() - 3);
        return sb.toString();
    }

    public static String A03(String... strArr) {
        int length = strArr.length;
        if (length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        do {
            sb.append(strArr[i]);
            sb.append(",,,");
            i++;
        } while (i < length);
        sb.setLength(sb.length() - 3);
        return sb.toString();
    }

    public static String A04(boolean... zArr) {
        int length = zArr.length;
        if (length == 0) {
            return "";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = 0;
        do {
            sbA0k.append(zArr[i]);
            sbA0k.append(",,,");
            i++;
        } while (i < length);
        sbA0k.setLength(sbA0k.length() - 3);
        return sbA0k.toString();
    }
}
