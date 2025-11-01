package p000X;

import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.Tui */
/* loaded from: classes11.dex */
public final class RunnableC59652Tui implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionControllerImpl$7";
    public final /* synthetic */ TeX A00;
    public final /* synthetic */ C58565TSt A01;

    public RunnableC59652Tui(TeX teX, C58565TSt c58565TSt) {
        this.A00 = teX;
        this.A01 = c58565TSt;
    }

    @Override // java.lang.Runnable
    public void run() {
        C58565TSt c58565TSt = this.A01;
        ReentrantLock reentrantLock = c58565TSt.A0I;
        reentrantLock.lock();
        try {
            c58565TSt.A0L = true;
            c58565TSt.A07.close();
            c58565TSt.A0K = null;
            c58565TSt.A0A.A0C();
            TsG tsG = c58565TSt.A09;
            if (tsG != null) {
                tsG.close();
                c58565TSt.A09 = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
