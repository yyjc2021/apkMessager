package p000X;

import java.util.List;

/* renamed from: X.2wL, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2wL {
    public static final List A00 = AbstractC16250gj.A1H("https://www.", "http://www.", "https://", "http://");

    public static final String A00(String str, String str2) {
        boolean zA0Q = C24750yX.A0Q(0, str, str2);
        for (String str3 : A00) {
            C24750yX.A0G(str3, zA0Q ? 1 : 0);
            if (str.startsWith(str3)) {
                String strA0H = AbstractC18130li.A0H(str, str3, str);
                int iA04 = AbstractC18130li.A04(strA0H, '/', 0);
                return iA04 >= 0 ? C24750yX.A05(strA0H, 0, iA04) : str2;
            }
        }
        return str2;
    }
}
