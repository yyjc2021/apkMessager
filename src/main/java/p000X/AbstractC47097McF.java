package p000X;

/* renamed from: X.McF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47097McF {
    public static final int A00(String str) {
        if (str == null || str.length() == 0) {
            throw AbstractC10760Rg.A04("Invalid Bugreport ID: ", str);
        }
        return (int) (Long.parseLong(str) % 1000000);
    }
}
