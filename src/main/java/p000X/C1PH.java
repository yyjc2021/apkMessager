package p000X;

import android.os.MessageQueue;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1PH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1PH {
    public boolean A00;
    public final C273418w A02 = C273518x.A00(16424);
    public final C1PI A01 = new MessageQueue.IdleHandler() { // from class: X.1PI
        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            final C1PH c1ph = this.A00;
            Runnable runnable = new Runnable() { // from class: X.3W8
                public static final String __redex_internal_original_name = "AccountSwitchLoggerIdleScheduler$AccountSwitchIdleHandler$queueIdle$runnable$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C1PH c1ph2 = c1ph;
                    c1ph2.A03.set(null);
                    Function0 function0 = (Function0) c1ph2.A04.get();
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            };
            c1ph.A03.set(runnable);
            C273418w.A07(c1ph.A02).A08(runnable, 10000L);
            c1ph.A00 = false;
            return false;
        }
    };
    public final AtomicReference A03 = new AtomicReference(null);
    public final AtomicReference A04 = new AtomicReference(null);

    @NeverInline
    public final void A00() {
        Runnable runnable = (Runnable) this.A03.getAndSet(null);
        if (runnable != null) {
            C273418w.A07(this.A02).A05(runnable);
        }
        this.A04.set(null);
    }
}
