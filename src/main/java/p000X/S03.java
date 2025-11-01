package p000X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes11.dex */
public final class S03 extends AtomicLong implements ThreadFactory {
    public static final long serialVersionUID = -7789753024099756196L;
    public final boolean nonBlocking;
    public final String prefix;
    public final int priority;

    public S03(String str, int i, boolean z) {
        this.prefix = str;
        this.priority = i;
        this.nonBlocking = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        StringBuilder sb = new StringBuilder(this.prefix);
        sb.append('-');
        String strA0u = AbstractC50863Ofy.A0u(sb, incrementAndGet());
        Thread c59887TzK = this.nonBlocking ? new C59887TzK(runnable, strA0u) : new Thread(runnable, strA0u);
        c59887TzK.setPriority(this.priority);
        c59887TzK.setDaemon(true);
        return c59887TzK;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return AbstractC10760Rg.A0k("RxThreadFactory[", this.prefix, "]");
    }
}
