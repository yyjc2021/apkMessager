package p000X;

/* renamed from: X.MeJ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47210MeJ {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "compression";
            case 1:
                return "upload";
            default:
                return "dedup";
        }
    }
}
