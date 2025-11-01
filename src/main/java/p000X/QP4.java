package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class QP4 {
    public final HashMap A00 = AnonymousClass001.A0w();

    public QP4() {
        A00("Lite-Controller-Thread", 0);
        A00("Lite-SurfacePipe-Thread", 0);
        A00("Lite-CPU-Frames-Thread", 0);
        A00("Lite-GPU-Monitor-Thread", 0);
    }

    public void A00(String str, int i) {
        HashMap map = this.A00;
        synchronized (map) {
            if (!map.containsKey(str)) {
                HandlerThread handlerThreadA08 = AbstractC93744aC.A08(str, i);
                Looper looperA0L = AbstractC50863Ofy.A0L(handlerThreadA08);
                if (looperA0L == null) {
                    throw AbstractC10760Rg.A04("Looper is null: ", str);
                }
                map.put(str, AbstractC36435HSq.A0e(handlerThreadA08, new Handler(looperA0L)));
            }
        }
    }

    public void finalize() {
        int iA03 = C0DX.A03(93829098);
        HashMap map = this.A00;
        synchronized (map) {
            try {
                Iterator itA11 = AnonymousClass001.A11(map);
                while (itA11.hasNext()) {
                    HandlerThread handlerThread = (HandlerThread) ((Pair) itA11.next()).first;
                    handlerThread.quitSafely();
                    Thread threadCurrentThread = Thread.currentThread();
                    if (!handlerThread.equals(threadCurrentThread)) {
                        try {
                            handlerThread.join(1000L);
                        } catch (InterruptedException unused) {
                            threadCurrentThread.interrupt();
                        }
                    }
                }
                map.clear();
            } catch (Throwable th) {
                C0DX.A09(-1511329794, iA03);
                throw th;
            }
        }
        C0DX.A09(1740443936, iA03);
    }
}
