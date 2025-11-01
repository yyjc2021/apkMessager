package p000X;

/* renamed from: X.GFu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34271GFu {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "video";
            case 1:
                return "image";
            case 2:
                return "text";
            case 3:
                return "audio";
            case 4:
                return "*/*";
            case 5:
                return "application/pdf";
            default:
                return "application";
        }
    }

    public static boolean A01(Integer num, String str) {
        return str.startsWith(A00(num));
    }
}
