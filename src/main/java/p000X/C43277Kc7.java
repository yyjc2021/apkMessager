package p000X;

import android.os.Message;
import android.view.ViewGroup;
import java.util.concurrent.ArrayBlockingQueue;

/* renamed from: X.Kc7 */
/* loaded from: classes8.dex */
public final class C43277Kc7 extends Thread {
    public static final C43277Kc7 A02;
    public static final String __redex_internal_original_name = "AsyncLayoutInflater$InflateThread";
    public final AnonymousClass065 A00;
    public final ArrayBlockingQueue A01;

    static {
        C43277Kc7 c43277Kc7 = new C43277Kc7();
        A02 = c43277Kc7;
        c43277Kc7.start();
    }

    public C43277Kc7() {
        super("InflateThread");
        this.A01 = new ArrayBlockingQueue(15);
        this.A00 = new AnonymousClass065(15);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws InterruptedException {
        C40793JSn c40793JSn;
        int i;
        C40892JWv c40892JWv;
        while (true) {
            try {
                Object objTake = this.A01.take();
                C24750yX.A0F(objTake);
                c40793JSn = (C40793JSn) objTake;
            } catch (InterruptedException e) {
                C18960nH.A0R("AsyncLayoutInflater", e, "Unexpected exception while blocking on queue.take(), thread interrupted.");
            }
            try {
                try {
                    C02M.A05("InflateThread.AsyncViewInflation", 370275902);
                    c40892JWv = c40793JSn.A02;
                } catch (RuntimeException e2) {
                    C18960nH.A0I("AsyncLayoutInflater", "Failed to inflate resource in the background! View not added to cache.", e2);
                    i = -61524326;
                }
                if (c40892JWv == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c40793JSn.A01 = c40892JWv.A01.inflate(c40793JSn.A00, (ViewGroup) null, false);
                i = 1137373529;
                C02M.A00(i);
                C40892JWv c40892JWv2 = c40793JSn.A02;
                if (c40892JWv2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Message.obtain(c40892JWv2.A00, 0, c40793JSn).sendToTarget();
            } catch (Throwable th) {
                C02M.A00(1204739347);
                throw th;
            }
        }
    }
}
