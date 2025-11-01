package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Hcx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36767Hcx {
    public static Handler A00;
    public static final List A01 = AnonymousClass001.A0t();

    public static synchronized Handler A00() {
        if (A00 == null) {
            HandlerThread handlerThreadA08 = AbstractC93744aC.A08("BackgroundLayoutPreparer", 5);
            handlerThreadA08.start();
            A00 = AbstractC36437HSs.A0W(handlerThreadA08);
            handlerThreadA08.getThreadId();
        }
        return A00;
    }

    public static synchronized C36824Hds A01(List list, int i, boolean z) {
        C36824Hds c36824Hds;
        Handler handlerA00 = A00();
        List list2 = A01;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            RunnableC36817Hdl runnableC36817Hdl = (RunnableC36817Hdl) it.next();
            if (runnableC36817Hdl.A00 == i) {
                runnableC36817Hdl.A01.A00.compareAndSet(false, true);
            }
            C36824Hds c36824Hds2 = runnableC36817Hdl.A01;
            if (c36824Hds2.A00.get()) {
                handlerA00.removeCallbacksAndMessages(c36824Hds2);
                it.remove();
            }
        }
        c36824Hds = new C36824Hds();
        final RunnableC36817Hdl runnableC36817Hdl2 = new RunnableC36817Hdl(c36824Hds, list, i, z);
        list2.add(runnableC36817Hdl2);
        handlerA00.postAtTime(new Runnable() { // from class: X.Hdm
            public static final String __redex_internal_original_name = "BackgroundPreparer$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                RunnableC36817Hdl runnableC36817Hdl3 = runnableC36817Hdl2;
                runnableC36817Hdl3.run();
                synchronized (C36767Hcx.class) {
                    C36767Hcx.A01.remove(runnableC36817Hdl3);
                }
            }
        }, c36824Hds, 0L);
        return c36824Hds;
    }
}
