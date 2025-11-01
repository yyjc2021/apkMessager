package p000X;

import android.os.HandlerThread;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.QhW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53859QhW {
    public static final AtomicInteger A03 = AbstractC50863Ofy.A18(5);
    public int A00;
    public HandlerThread A01;
    public final Deque A02 = AbstractC50863Ofy.A11();

    public static void A00(C53859QhW c53859QhW) {
        Deque deque = c53859QhW.A02;
        if (deque.isEmpty() || c53859QhW.A00 - deque.size() >= A03.get()) {
            return;
        }
        QK7 qk7 = (QK7) deque.removeFirst();
        InterfaceC165097nK.A00(qk7.A01, qk7.A00, 1);
    }
}
