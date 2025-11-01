package p000X;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.1RD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1RD extends C3CS {
    public final AtomicIntegerFieldUpdater A00;
    public final AtomicReferenceFieldUpdater A01;

    public C1RD(AtomicIntegerFieldUpdater seenExceptionsUpdater, AtomicReferenceFieldUpdater remainingCountUpdater) {
        this.A01 = remainingCountUpdater;
        this.A00 = seenExceptionsUpdater;
    }

    @Override // p000X.C3CS
    public int A00(AbstractC89284Ej state) {
        return this.A00.decrementAndGet(state);
    }
}
