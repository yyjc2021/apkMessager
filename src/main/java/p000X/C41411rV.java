package p000X;

import android.os.Looper;
import android.os.MessageQueue;

/* renamed from: X.1rV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41411rV implements C0M4 {
    public static final C41411rV A00 = new C41411rV();

    @Override // p000X.C0M4, p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        return new Runnable() { // from class: X.2y9
            public static final String __redex_internal_original_name = "TTSTListener$endOfFrameCallback$1$1";

            @Override // java.lang.Runnable
            public final void run() {
                C110185Ej c110185Ej = (C110185Ej) C272118f.A01(66253);
                c110185Ej.A00 = C273418w.A01(c110185Ej.A04);
                C1BN.A09();
                C110185Ej.A00(c110185Ej);
                MessageQueue messageQueueMyQueue = Looper.myQueue();
                MessageQueue.IdleHandler idleHandler = c110185Ej.A02;
                messageQueueMyQueue.removeIdleHandler(idleHandler);
                Looper.myQueue().addIdleHandler(idleHandler);
            }
        };
    }
}
