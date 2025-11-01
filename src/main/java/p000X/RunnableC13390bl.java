package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.BlockingQueue;

/* renamed from: X.0bl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC13390bl extends AbstractC13350bh implements Runnable, InterfaceC13270bZ {
    public static final String __redex_internal_original_name = "BlockProcessor";
    public Handler A00;
    public HandlerThread A01;
    public BlockingQueue A02;

    @Override // p000X.InterfaceC13270bZ
    public void Cj0(C13320be c13320be) throws InterruptedException {
        try {
            this.A02.put(c13320be);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                C13320be c13320be = (C13320be) this.A02.take();
                if (c13320be != null) {
                    A00(c13320be);
                }
            } catch (InterruptedException unused) {
            }
        }
    }

    @Override // p000X.InterfaceC13270bZ
    public void start() {
        this.A00.post(this);
    }
}
