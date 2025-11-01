package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;

/* renamed from: X.Ol8 */
/* loaded from: classes10.dex */
public final class ChoreographerFrameCallbackC51156Ol8 implements Handler.Callback, Choreographer.FrameCallback {
    public static final ChoreographerFrameCallbackC51156Ol8 A05 = new ChoreographerFrameCallbackC51156Ol8();
    public int A00;
    public Choreographer A01;
    public final Handler A02;
    public final HandlerThread A03;
    public volatile long A04 = -9223372036854775807L;

    public ChoreographerFrameCallbackC51156Ol8() {
        HandlerThread handlerThreadA0V = AbstractC50864Ofz.A0V("ChoreographerOwner:Handler");
        this.A03 = handlerThreadA0V;
        Handler handler = new Handler(AbstractC50863Ofy.A0L(handlerThreadA0V), this);
        this.A02 = handler;
        handler.sendEmptyMessage(0);
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        this.A04 = j;
        this.A01.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            this.A01 = Choreographer.getInstance();
            return true;
        }
        if (i == 1) {
            int i2 = this.A00 + 1;
            this.A00 = i2;
            if (i2 != 1) {
                return true;
            }
            this.A01.postFrameCallback(this);
            return true;
        }
        if (i != 2) {
            return false;
        }
        int i3 = this.A00 - 1;
        this.A00 = i3;
        if (i3 != 0) {
            return true;
        }
        this.A01.removeFrameCallback(this);
        this.A04 = -9223372036854775807L;
        return true;
    }
}
