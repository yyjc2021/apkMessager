package p000X;

/* renamed from: X.9yZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC209789yZ {
    public static Integer A00(String str) {
        if (str.equals("GALLERY")) {
            return C0RG.A00;
        }
        if (str.equals("TEMP")) {
            return C0RG.A01;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static String A01(Integer num) {
        return 1 - num.intValue() != 0 ? "GALLERY" : "TEMP";
    }
}
