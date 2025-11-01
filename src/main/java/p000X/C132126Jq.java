package p000X;

import java.util.ArrayDeque;
import java.util.Queue;

/* renamed from: X.6Jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132126Jq {
    public final Queue A00 = new ArrayDeque();

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 X.6Jq) */
    public static final synchronized void A00(C132126Jq c132126Jq, long j) {
        synchronized (c132126Jq) {
            while (true) {
                Queue queue = c132126Jq.A00;
                if (queue.isEmpty() || AnonymousClass001.A07(queue.peek()) > j - 3600000) {
                    break;
                } else {
                    queue.poll();
                }
            }
        }
    }
}
