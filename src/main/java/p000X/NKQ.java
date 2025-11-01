package p000X;

import com.facebook.endtoend.EndToEnd;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public abstract class NKQ {
    public static final AtomicBoolean A00 = new AtomicBoolean();
    public static final AtomicInteger A01 = new AtomicInteger(N66.A00(C0RG.A00));

    public static final Integer A00() {
        int i = A01.get();
        for (Integer num : C0RG.A00(4)) {
            if (N66.A00(num) == i) {
                return num;
            }
        }
        return C0RG.A00;
    }

    public static final boolean A01() {
        return A00.get() || EndToEnd.isRunningEndToEndTest();
    }
}
