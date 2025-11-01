package p000X;

import java.util.NoSuchElementException;

/* renamed from: X.2MR, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2MR {
    public static final Integer A00(Integer num) {
        if (num == null) {
            return C0RG.A0C;
        }
        for (Integer num2 : C0RG.A00(3)) {
            if (C2MS.A00(num2) == num.intValue()) {
                return num2;
            }
        }
        throw new NoSuchElementException(AbstractC22351AkC.A00(1));
    }
}
