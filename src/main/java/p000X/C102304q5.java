package p000X;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.4q5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102304q5 {
    public final Function0 A02;
    public final AtomicInteger A01 = new AtomicInteger(0);
    public final AtomicBoolean A00 = new AtomicBoolean(false);

    public C102304q5(Function0 function0) {
        this.A02 = function0;
    }

    public final void A00() {
        synchronized (this) {
            AtomicInteger atomicInteger = this.A01;
            atomicInteger.decrementAndGet();
            if (atomicInteger.get() < 0) {
                throw AnonymousClass001.A0P("Unbalanced call to unblock() detected.");
            }
        }
    }
}
