package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public final class STQ extends AbstractC59549Ts9 {
    public S0C A00;
    public S0D A01;
    public STV A02;
    public AtomicBoolean A03;

    @Override // p000X.InterfaceC60122U8z
    public void dispose() throws Throwable {
        if (this.A03.compareAndSet(false, true)) {
            this.A00.dispose();
            S0D s0d = this.A01;
            STV stv = this.A02;
            stv.A00 = System.nanoTime() + s0d.A00;
            s0d.A02.offer(stv);
        }
    }
}
