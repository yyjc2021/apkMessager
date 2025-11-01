package p000X;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1hV */
/* loaded from: classes2.dex */
public final class C36281hV implements C4K2 {
    public ScheduledFuture A01;
    public final ScheduledExecutorService A02 = (ScheduledExecutorService) C272118f.A01(16426);
    public final AtomicBoolean A03 = new AtomicBoolean(false);
    public int A00 = 0;

    @Override // p000X.C4K2
    public boolean BV1() {
        return this.A03.get();
    }
}
