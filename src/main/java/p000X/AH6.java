package p000X;

import java.util.concurrent.Future;

/* loaded from: classes5.dex */
public abstract class AH6 implements InterfaceC21895AcF {
    public Future A00;

    public final void A00() {
        Future future = this.A00;
        if (future != null) {
            future.cancel(false);
            this.A00 = null;
        }
    }

    public abstract void A01(int i);
}
