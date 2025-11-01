package p000X;

import java.util.List;
import java.util.concurrent.RunnableFuture;

/* renamed from: X.Hdl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36817Hdl implements Runnable {
    public static final String __redex_internal_original_name = "BackgroundPreparer$LayoutPreparerRunnable";
    public final int A00;
    public final C36824Hds A01;
    public final List A02;
    public final boolean A03;

    public RunnableC36817Hdl(C36824Hds c36824Hds, List list, int i, boolean z) {
        this.A00 = i;
        this.A02 = list;
        this.A01 = c36824Hds;
        this.A03 = z;
    }

    public static void A00(C36819Hdn c36819Hdn) throws Throwable {
        RunnableFuture runnableFuture;
        synchronized (c36819Hdn) {
            runnableFuture = ((C36703Hbq) c36819Hdn).A00;
        }
        if ((runnableFuture == null || !runnableFuture.isCancelled()) && !c36819Hdn.A01() && c36819Hdn.A02.get() == -1) {
            c36819Hdn.A00();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC40851qU.A01("LayoutPreparer:run");
        try {
            if (this.A03) {
                List list = this.A02;
                int size = list.size();
                while (true) {
                    size--;
                    if (size < 0 || this.A01.A00.get()) {
                        break;
                    } else {
                        A00(((C36825Hdu) list.get(size)).A00);
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    List list2 = this.A02;
                    if (i >= list2.size() || this.A01.A00.get()) {
                        break;
                    }
                    A00(((C36825Hdu) list2.get(i)).A00);
                    i++;
                }
            }
        } finally {
            AbstractC40851qU.A00();
        }
    }
}
