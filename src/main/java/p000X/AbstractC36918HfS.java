package p000X;

/* renamed from: X.HfS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36918HfS {
    public static boolean A00(Integer num) {
        switch (num.intValue()) {
            case 1:
            case 2:
                return true;
            default:
                return false;
        }
    }

    public static boolean A01(Integer num) {
        return 1 - num.intValue() != 0;
    }
}
