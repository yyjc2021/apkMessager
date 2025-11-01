package p000X;

/* renamed from: X.0nZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19140nZ {
    public static final void A00(String str, String str2, StringBuilder sb) {
        if (str == null || str2 == null) {
            return;
        }
        int length = str.length();
        int length2 = str2.length();
        int iMax = Math.max(length, length2);
        int i = 0;
        char c = 0;
        char c2 = 0;
        while (i < iMax) {
            char cCharAt = i < length ? str.charAt(i) : (char) 0;
            char cCharAt2 = i < length2 ? str2.charAt(i) : (char) 0;
            if (c == 0) {
                if (cCharAt == '|') {
                    c = 1;
                }
            } else if (c == 1 && !Character.isWhitespace(cCharAt) && cCharAt != '|') {
                c = 2;
            }
            if (c2 == 0) {
                if (cCharAt2 == '|') {
                    c2 = 1;
                }
            } else if (c2 == 1 && !Character.isWhitespace(cCharAt2) && cCharAt2 != '|') {
                c2 = 2;
            }
            if (c != 2) {
                if (c == 1) {
                    sb.append(cCharAt);
                }
                i++;
            } else if (c2 == 2) {
                return;
            }
            if (c2 == 1) {
                sb.append(cCharAt2);
            }
            i++;
        }
    }

    public static final void A01(String str, String str2, StringBuilder sb, int i) {
        String str3;
        sb.append("Thread trace:(");
        sb.append(i);
        sb.append(")");
        if (i < 10) {
            str3 = "    ";
        } else {
            if (i >= 100) {
                if (i < 1000) {
                    str3 = "  ";
                }
                sb.append("                 ");
                A00(str, str2, sb);
                sb.append("\n");
                sb.append(" .                   TOTAL   THREAD  ");
                A00(str, str2, sb);
                sb.append("\n");
            }
            str3 = "   ";
        }
        sb.append(str3);
        sb.append("                 ");
        A00(str, str2, sb);
        sb.append("\n");
        sb.append(" .                   TOTAL   THREAD  ");
        A00(str, str2, sb);
        sb.append("\n");
    }
}
