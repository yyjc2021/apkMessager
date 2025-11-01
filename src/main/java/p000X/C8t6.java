package p000X;

import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.8t6, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8t6 {
    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 16;
            case 1:
                return 12;
            case 2:
                return 8;
            case 3:
                return 20;
            case 4:
                return 4;
            default:
                return 2;
        }
    }

    public static int A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return C01882._name_removed__res_0x7f19000e;
            case 1:
                return C01882._name_removed__res_0x7f19001b;
            case 2:
                return 2132344837;
            case 3:
                return C01882._name_removed__res_0x7f190014;
            case 4:
                return 2132344832;
            default:
                return C01882._name_removed__res_0x7f190008;
        }
    }

    public static long A02(Integer num) {
        return Double.doubleToRawLongBits(A00(num));
    }
}
