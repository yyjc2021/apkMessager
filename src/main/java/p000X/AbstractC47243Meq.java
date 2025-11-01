package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Meq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47243Meq {
    @NeverInline
    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            default:
                return 8;
        }
    }
}
