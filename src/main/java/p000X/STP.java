package p000X;

import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes11.dex */
public final class STP extends AbstractC59549Ts9 {
    public S0C A00;
    public ScheduledExecutorService A01;
    public volatile boolean A02;

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
        if (this.A02) {
            return;
        }
        this.A02 = true;
        this.A00.dispose();
    }
}
