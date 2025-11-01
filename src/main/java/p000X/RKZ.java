package p000X;

import java.util.Deque;

/* loaded from: classes10.dex */
public final /* synthetic */ class RKZ implements Runnable {
    public static final String __redex_internal_original_name = "zzi";
    public /* synthetic */ Runnable A00;

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.A00;
        Deque deque = (Deque) PMS.A01.get();
        C1ZW.A02(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = (Runnable) deque.peekFirst();
            } while (runnable != null);
        }
    }
}
