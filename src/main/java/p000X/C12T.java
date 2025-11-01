package p000X;

import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import redex.C$StoreFenceHelper;

/* renamed from: X.12T, reason: invalid class name */
/* loaded from: classes.dex */
public final class C12T extends FutureTask implements C12N {
    public C12G A00;

    @Override // p000X.C12N
    public void addListener(Runnable runnable, Executor executor) {
        boolean z;
        C12G c12g = this.A00;
        C11M.A01(runnable);
        C11M.A01(executor);
        Queue queue = c12g.A01;
        synchronized (queue) {
            if (c12g.A00) {
                z = true;
            } else {
                C12F c12f = new C12F();
                c12f.A00 = runnable;
                c12f.A01 = executor;
                z = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                queue.add(c12f);
            }
        }
        if (z) {
            C12F c12f2 = new C12F();
            c12f2.A00 = runnable;
            c12f2.A01 = executor;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c12f2.A00();
        }
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        C12G c12g = this.A00;
        Queue queue = c12g.A01;
        synchronized (queue) {
            if (c12g.A00) {
                return;
            }
            c12g.A00 = true;
            while (!queue.isEmpty()) {
                Object objPoll = queue.poll();
                C11M.A01(objPoll);
                ((C12F) objPoll).A00();
            }
        }
    }
}
