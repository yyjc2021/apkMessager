package p000X;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.Lock;

/* loaded from: classes9.dex */
public final class MBX extends HandlerC33701cV {
    public final /* synthetic */ M8F A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MBX(Looper looper, M8F m8f) {
        super(looper);
        this.A00 = m8f;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                Log.w("GoogleApiClientImpl", AbstractC10760Rg.A0V("Unknown message id: ", i));
                return;
            } else {
                M8F.A01(this.A00);
                return;
            }
        }
        M8F m8f = this.A00;
        Lock lock = m8f.A0K;
        lock.lock();
        try {
            if (m8f.A0E()) {
                M8F.A00(m8f);
            }
        } finally {
            lock.unlock();
        }
    }
}
