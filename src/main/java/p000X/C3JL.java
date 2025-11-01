package p000X;

import android.os.Handler;
import android.os.HandlerThread;

/* renamed from: X.3JL */
/* loaded from: classes2.dex */
public final class C3JL {
    public Handler A00;
    public HandlerThread A01;

    public synchronized Handler A00() {
        Handler handler;
        handler = this.A00;
        if (handler == null) {
            HandlerThread handlerThreadA02 = ((C1BC) C272118f.A01(16458)).A02("MailboxSendBinderHandler", EnumC275419y.A08.androidThreadPriority);
            this.A01 = handlerThreadA02;
            handlerThreadA02.start();
            handler = new Handler(this.A01.getLooper());
            this.A00 = handler;
        }
        return handler;
    }
}
