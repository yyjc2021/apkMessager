package p000X;

/* renamed from: X.26C, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C26C {
    public static final Integer A00(int i) {
        int i2;
        for (Integer num : C0RG.A00(8)) {
            switch (num.intValue()) {
                case 1:
                    i2 = 1;
                    break;
                case 2:
                    i2 = 2;
                    break;
                case 3:
                    i2 = 3;
                    break;
                case 4:
                    i2 = 4;
                    break;
                case 5:
                    i2 = 5;
                    break;
                case 6:
                    i2 = 6;
                    break;
                case 7:
                    i2 = 7;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            if (i2 == i) {
                return num;
            }
        }
        return C0RG.A00;
    }
}
