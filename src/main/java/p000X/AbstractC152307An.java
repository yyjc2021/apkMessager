package p000X;

import java.util.NoSuchElementException;

/* renamed from: X.7An, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC152307An {
    public static final Integer A00(int i) {
        int i2;
        for (Integer num : C0RG.A00(3)) {
            switch (num.intValue()) {
                case 1:
                    i2 = 1;
                    break;
                case 2:
                    i2 = 2;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            if (i2 == i) {
                return num;
            }
        }
        throw new NoSuchElementException(AbstractC22351AkC.A00(1));
    }
}
