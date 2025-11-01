package androidx.lifecycle;

import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C42651u4;
import p000X.InterfaceC09530Lf;

/* loaded from: classes10.dex */
public final class PausingDispatcher extends AbstractC63382tr {
    public final DispatchQueue dispatchQueue = new DispatchQueue();

    @Override // p000X.AbstractC63382tr
    public void dispatch(InterfaceC09530Lf interfaceC09530Lf, final Runnable runnable) {
        C24750yX.A0I(interfaceC09530Lf, runnable);
        final DispatchQueue dispatchQueue = this.dispatchQueue;
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        C42651u4 c42651u4 = ((C42651u4) AbstractC42631u1.A00).A01;
        if (c42651u4.isDispatchNeeded(interfaceC09530Lf) || dispatchQueue.finished || !dispatchQueue.paused) {
            c42651u4.dispatch(interfaceC09530Lf, new Runnable() { // from class: androidx.lifecycle.DispatchQueue$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DispatchQueue dispatchQueue2 = dispatchQueue;
                    if (!dispatchQueue2.queue.offer(runnable)) {
                        throw AnonymousClass001.A0P("cannot enqueue any more runnables");
                    }
                    dispatchQueue2.drainQueue();
                }
            });
        } else {
            if (!dispatchQueue.queue.offer(runnable)) {
                throw AnonymousClass001.A0P("cannot enqueue any more runnables");
            }
            dispatchQueue.drainQueue();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    @Override // p000X.AbstractC63382tr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isDispatchNeeded(InterfaceC09530Lf interfaceC09530Lf) {
        boolean z;
        C24750yX.A0G(interfaceC09530Lf, 0);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        if (((C42651u4) AbstractC42631u1.A00).A01.isDispatchNeeded(interfaceC09530Lf)) {
            return true;
        }
        DispatchQueue dispatchQueue = this.dispatchQueue;
        if (!dispatchQueue.finished) {
            z = dispatchQueue.paused ? false : true;
        }
        return !z;
    }
}
