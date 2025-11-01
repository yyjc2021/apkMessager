package p000X;

/* loaded from: classes7.dex */
public abstract class GPJ {
    public static final Integer[] A00 = C0RG.A00(2);

    public static Integer A00(String str) {
        for (Integer num : A00) {
            if (A01(num).equalsIgnoreCase(str)) {
                return num;
            }
        }
        return null;
    }

    public static String A01(Integer num) {
        return 1 - num.intValue() != 0 ? "PHOTO" : "VIDEO";
    }
}
