package p000X;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class GUY implements Handler.Callback {

    /* renamed from: $t */
    public final int f1772$t;
    public final Object A00;

    public GUY(Object obj, int i) {
        this.f1772$t = i;
        this.A00 = obj;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        long jNanoTime;
        switch (this.f1772$t) {
            case 0:
                int i = message.what;
                if (i == 1) {
                    FVZ fvz = (FVZ) message.obj;
                    C30415EMd c30415EMd = (C30415EMd) this.A00;
                    if (fvz == null) {
                        C30415EMd.A04(c30415EMd, null, null);
                        return true;
                    }
                    C30415EMd.A04(c30415EMd, fvz.A00, fvz.A01);
                    return true;
                }
                if (i != 2) {
                    if (i != 3) {
                        return true;
                    }
                    C30415EMd.A02((C30415EMd) this.A00);
                    return true;
                }
                G49 g49 = (G49) message.obj;
                C30415EMd c30415EMd2 = (C30415EMd) this.A00;
                if (g49 != null) {
                    C30415EMd.A03(c30415EMd2, g49.A00, g49.A01, g49.A02, g49.A04);
                } else {
                    C30415EMd.A03(c30415EMd2, null, null, null, null);
                }
                c30415EMd2.A0A.A00.A02(g49);
                return true;
            case 1:
                GD3 gd3 = (GD3) this.A00;
                int i2 = message.what;
                if (i2 == 3358) {
                    synchronized (gd3.A05) {
                        Handler handler = gd3.A02;
                        if (handler == null) {
                            gd3.A04.A00(gd3.A06, "ListCreatorWorkerThread#prepareToQuitHandlerThread handler is already null");
                        } else if (handler.hasMessages(3358)) {
                            gd3.A04.A00(gd3.A06, "ListCreatorWorkerThread#prepareToQuitHandlerThread another prepare quit was queued, not queueing a quit");
                        } else {
                            Handler handler2 = gd3.A02;
                            Message messageObtainMessage = handler2.obtainMessage(57005);
                            long j = gd3.A00;
                            handler2.sendMessageDelayed(messageObtainMessage, j);
                            if (gd3.A08) {
                                gd3.A04.A01(gd3.A06, "ListCreatorWorkerThread#prepareToQuitHandlerThread queuing quit after %dms", Long.valueOf(j));
                            }
                        }
                    }
                } else if (i2 == 57005) {
                    synchronized (gd3.A05) {
                        Handler handler3 = gd3.A02;
                        if (handler3 == null) {
                            gd3.A04.A00(gd3.A06, "ListCreatorWorkerThread#quitHandlerThread handler is already null");
                        } else if (handler3.hasMessages(3358)) {
                            gd3.A04.A00(gd3.A06, "ListCreatorWorkerThread#quitHandlerThread another prepare quit was queued, not quitting");
                        } else {
                            gd3.A04.A00(gd3.A06, "ListCreatorWorkerThread#quitHandlerThread quitting");
                            gd3.A02.getLooper().quit();
                            gd3.A02 = null;
                        }
                    }
                } else {
                    boolean z = gd3.A08;
                    if (z) {
                        gd3.A04.A01(gd3.A06, "ListCreatorWorkerThread#handleWorkMessage handling message what: %d", AnonymousClass001.A1Z(i2));
                        jNanoTime = System.nanoTime();
                    } else {
                        jNanoTime = 0;
                    }
                    Handler.Callback callback = (Handler.Callback) gd3.A07.get();
                    if (callback != null) {
                        callback.handleMessage(message);
                    }
                    if (z) {
                        gd3.A04.A01(gd3.A06, "ListCreatorWorkerThread#handleWorkMessage finished handling message what: %d took: %dms", Integer.valueOf(message.what), Long.valueOf(TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime)));
                    }
                }
                return true;
            case 2:
                Object obj = message.obj;
                boolean zA1P = AnonymousClass001.A1P(message.what, 2);
                C32932FfN c32932FfN = (C32932FfN) this.A00;
                EM9 em9 = (EM9) C1C7.A02(c32932FfN.A00, c32932FfN.A03, 100458);
                if (em9.A02()) {
                    em9.A01(c32932FfN.A05, "LoadingCallbacksAnnouncer.Handler.Callback#handleMessage input: %s finished: %b", obj, Boolean.valueOf(zA1P));
                }
                C4GG it = c32932FfN.A04.iterator();
                while (it.hasNext()) {
                    ((HNW) it.next()).CD6(zA1P);
                }
                return true;
            default:
                G49 g492 = (G49) message.obj;
                if (g492 != null) {
                    EMY emy = (EMY) this.A00;
                    emy.A00(g492.A02, g492.A03);
                    emy.A05.A00.A02(g492);
                }
                return true;
        }
    }
}
