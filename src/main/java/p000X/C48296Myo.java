package p000X;

import java.io.IOException;
import java.util.Deque;

/* renamed from: X.Myo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48296Myo {
    public Deque A00;

    public static final long A00(C48296Myo c48296Myo) {
        Deque deque = c48296Myo.A00;
        if (deque.isEmpty()) {
            return 0L;
        }
        return AnonymousClass001.A07(deque.peek());
    }

    public final void A01() throws IOException {
        Deque deque = this.A00;
        if (!deque.isEmpty()) {
            throw AnonymousClass001.A0H(String.format("data item not completed, stackSize: %s scope: %s", Integer.valueOf(deque.size()), Long.valueOf(A00(this))));
        }
    }
}
