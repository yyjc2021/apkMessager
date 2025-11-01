package p000X;

import java.util.Random;

/* renamed from: X.1KN, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1KN {
    public static int A00(Random random, int i) {
        if (i > 0) {
            if (i == 1) {
                return 1;
            }
            if (random.nextInt(i) == 0) {
                return i;
            }
        }
        return Integer.MAX_VALUE;
    }
}
