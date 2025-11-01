package p000X;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: X.HjT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class HandlerC37149HjT extends Handler {
    public WeakReference A00;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        AbstractC39178Ihz abstractC39178Ihz = (AbstractC39178Ihz) this.A00.get();
        if (abstractC39178Ihz == null || message.what != 2) {
            return;
        }
        abstractC39178Ihz.A0o(AbstractC36439HSu.A0H(abstractC39178Ihz), false);
    }
}
