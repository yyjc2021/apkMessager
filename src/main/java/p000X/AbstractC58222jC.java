package p000X;

/* renamed from: X.2jC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC58222jC {
    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            default:
                return 0;
        }
    }

    public static Integer A01(int i) {
        for (Integer num : C0RG.A00(4)) {
            if (A00(num) == i) {
                return num;
            }
        }
        return C0RG.A0N;
    }
}
