package p000X;

import android.net.Uri;

/* loaded from: classes7.dex */
public abstract class GLW {
    public static Uri A00(Integer num) {
        return C0C4.A04(AbstractC10760Rg.A0k(Ft0.A0A, A01(num), A02(num)));
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return "friends";
            case 7:
            case 8:
            case 9:
                return "pages";
            default:
                return "all_contacts";
        }
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case 1:
            case 8:
                return "/id";
            case 2:
            case 3:
            case 7:
            default:
                return "";
            case 4:
                return "/uid";
            case 5:
            case 9:
                return "/search";
            case 6:
                return "/birthdays";
        }
    }
}
