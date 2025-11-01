package p000X;

import android.os.HandlerThread;

/* loaded from: classes10.dex */
public final class RQ9 implements Runnable {
    public static final String __redex_internal_original_name = "ProcessingRecorderImpl$7";
    public final /* synthetic */ InterfaceC22086AfT A00;
    public final /* synthetic */ C53876Qhn A01;

    public RQ9(InterfaceC22086AfT interfaceC22086AfT, C53876Qhn c53876Qhn) {
        this.A01 = c53876Qhn;
        this.A00 = interfaceC22086AfT;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C53876Qhn c53876Qhn = this.A01;
            InterfaceC22086AfT interfaceC22086AfT = this.A00;
            c53876Qhn.A0G = C0RG.A0j;
            c53876Qhn.A0F.DDA(new R5X(c53876Qhn, interfaceC22086AfT, 5), c53876Qhn.A01);
            try {
                try {
                    HandlerThread handlerThread = c53876Qhn.A04;
                    if (handlerThread != null) {
                        handlerThread.quitSafely();
                        handlerThread.join();
                    }
                } catch (InterruptedException unused) {
                    AnonymousClass001.A16();
                }
                c53876Qhn.A04 = null;
                c53876Qhn.A02 = null;
                HandlerThread handlerThread2 = c53876Qhn.A03;
                if (handlerThread2 != null) {
                    try {
                        try {
                            handlerThread2.quitSafely();
                            handlerThread2.join();
                        } finally {
                            c53876Qhn.A03 = null;
                            c53876Qhn.A00 = null;
                        }
                    } catch (InterruptedException unused2) {
                        AnonymousClass001.A16();
                    }
                }
            } catch (Throwable th) {
                c53876Qhn.A04 = null;
                c53876Qhn.A02 = null;
                throw th;
            }
        } catch (Exception e) {
            this.A00.onError(e);
        }
    }
}
