package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class GD3 {
    public long A00;
    public Handler.Callback A01;
    public Handler A02;
    public C0M4 A03;
    public EM9 A04;
    public Object A05;
    public String A06;
    public WeakReference A07;
    public boolean A08;
    public boolean A09;

    private Handler A00() {
        Handler handler;
        Handler handler2;
        synchronized (this.A05) {
            if (this.A02 == null) {
                this.A04.A00(this.A06, "ListCreatorWorkerThread#getHandler created handler");
                synchronized (this.A05) {
                    HandlerThread handlerThreadA02 = ((C1BC) this.A03.get()).A02(AbstractC10760Rg.A0Z("ListCreatorWorkerThread_", this.A06), (this.A09 ? EnumC275419y.A08 : EnumC275419y.A06).androidThreadPriority);
                    handlerThreadA02.start();
                    handler2 = new Handler(handlerThreadA02.getLooper(), this.A01);
                }
                this.A02 = handler2;
            } else {
                this.A04.A00(this.A06, "ListCreatorWorkerThread#getHandler reusing handler");
            }
            handler = this.A02;
        }
        return handler;
    }

    public void A01(int i) {
        synchronized (this.A05) {
            if (this.A08) {
                this.A04.A01(this.A06, "ListCreatorWorkerThread#removeMessages what: %d", Integer.valueOf(i));
            }
            A00().removeMessages(i);
        }
    }

    public void A02(Object obj, int i) {
        synchronized (this.A05) {
            boolean z = this.A08;
            if (z) {
                this.A04.A01(this.A06, "ListCreatorWorkerThread#sendMessage what: %d", Integer.valueOf(i));
            }
            Handler handlerA00 = A00();
            handlerA00.removeMessages(3358);
            handlerA00.removeMessages(57005);
            boolean zSendMessage = handlerA00.sendMessage(handlerA00.obtainMessage(i, obj));
            handlerA00.sendEmptyMessage(3358);
            if (z) {
                this.A04.A01(this.A06, "ListCreatorWorkerThread#sendMessage what: %d isQueued: %b", Integer.valueOf(i), Boolean.valueOf(zSendMessage));
            }
        }
    }
}
