package p000X;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class STS extends AbstractC59549Ts9 implements InterfaceC60122U8z {
    public volatile boolean A03;
    public final PriorityBlockingQueue A00 = new PriorityBlockingQueue();
    public final AtomicInteger A02 = new AtomicInteger();
    public final AtomicInteger A01 = new AtomicInteger();

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
        this.A03 = true;
    }
}
