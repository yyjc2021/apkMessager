package p000X;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* renamed from: X.54k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1078254k implements InterfaceC88784By {
    public long A00;
    public final ConcurrentLinkedQueue A01;
    public final Executor A02;
    public final long A03;
    public final InterfaceC88784By A04;

    public C1078254k(InterfaceC88784By interfaceC88784By, Executor executor, long j) {
        this.A03 = j;
        if (executor == null) {
            C0CO.A02(executor);
            throw C0RU.createAndThrow();
        }
        this.A02 = executor;
        this.A04 = interfaceC88784By;
        this.A01 = new ConcurrentLinkedQueue();
        this.A00 = 0L;
    }

    public void A00(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        ((C46J) c4Hb).A05.CMg(c4Hb, "ThrottlingProducer", null);
        this.A04.CjS(new C1078854q(interfaceC877346o, this), c4Hb);
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        boolean z;
        ((C46J) c4Hb).A05.CMi(c4Hb, "ThrottlingProducer");
        synchronized (this) {
            long j = this.A00;
            if (j >= this.A03) {
                this.A01.add(Pair.create(interfaceC877346o, c4Hb));
                z = true;
            } else {
                this.A00 = j + 1;
                z = false;
            }
        }
        if (z) {
            return;
        }
        A00(interfaceC877346o, c4Hb);
    }
}
