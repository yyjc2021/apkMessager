package p000X;

import android.os.MessageQueue;

/* renamed from: X.Qq5 */
/* loaded from: classes10.dex */
public final class C54142Qq5 implements MessageQueue.IdleHandler {
    public final /* synthetic */ HandlerC120415lx A00;
    public final /* synthetic */ Runnable A01;

    public C54142Qq5(HandlerC120415lx handlerC120415lx, Runnable runnable) {
        this.A00 = handlerC120415lx;
        this.A01 = runnable;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        this.A01.run();
        return false;
    }
}
