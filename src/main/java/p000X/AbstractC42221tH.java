package p000X;

/* renamed from: X.1tH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC42221tH {
    public static int[] A00 = new int[2];

    static {
        int i = 0;
        String[] strArr = {"overscroll_glow", "overscroll_edge"};
        try {
            Class<?> cls = Class.forName("com.android.internal.R$drawable");
            int i2 = 0;
            do {
                A00[i2] = cls.getDeclaredField(strArr[i]).getInt(null);
                i2++;
                i++;
            } while (i < 2);
        } catch (Exception unused) {
        }
    }
}
