package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes9.dex */
public final class LD8 extends Handler {
    public final Handler.Callback A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LD8(Looper looper, Handler.Callback callback) {
        super(looper, new LDO(callback));
        C24750yX.A0G(looper, 1);
        this.A00 = callback;
    }

    public final void A00(Message message) {
        C24750yX.A0G(message, 0);
        if (C24750yX.areEqual(Looper.myLooper(), getLooper())) {
            this.A00.handleMessage(message);
        } else {
            sendMessageAtFrontOfQueue(message);
        }
    }
}
