package p000X;

/* loaded from: classes10.dex */
public abstract class QB8 {
    public static float A00(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return 1.0f;
        }
        if (iIntValue == 1) {
            return 0.0f;
        }
        if (iIntValue == 2) {
            return 0.5625f;
        }
        throw new IllegalArgumentException();
    }
}
