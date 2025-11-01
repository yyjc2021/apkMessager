package p000X;

import java.util.regex.Pattern;

/* renamed from: X.1DA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1DA {
    public static final C1DA A00 = new C1DA();
    public static final C0K4 A01 = AnonymousClass016.A01(C1DB.A00);

    public static final String A00(C1DA c1da, String str, boolean z) {
        boolean z2;
        StringBuilder sb = new StringBuilder(str.length());
        char[] charArray = str.toCharArray();
        C24750yX.A0C(charArray);
        int length = charArray.length;
        int i = 0;
        int i2 = 0;
        boolean z3 = false;
        while (i < length) {
            char c = charArray[i];
            if (z && c == '-' && (i2 = i2 + 1) >= 4) {
                String strReplaceAll = ((Pattern) A01.getValue()).matcher(str).replaceAll("#");
                C24750yX.A0C(strReplaceAll);
                return A00(c1da, strReplaceAll, false);
            }
            if (C24750yX.A00(c, 57) > 0 || C24750yX.A00(c, 48) < 0) {
                z2 = false;
                sb.append(c);
            } else {
                z2 = true;
                if (!z3) {
                    sb.append('#');
                }
            }
            i++;
            z3 = z2;
        }
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }
}
