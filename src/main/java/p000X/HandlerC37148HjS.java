package p000X;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: X.HjS */
/* loaded from: classes8.dex */
public final class HandlerC37148HjS extends Handler {
    public WeakReference A00;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        C39158Ihb c39158Ihb = (C39158Ihb) this.A00.get();
        if (c39158Ihb == null || message.what != 1) {
            return;
        }
        C273418w.A07(c39158Ihb.A03).A06(new KTG(c39158Ihb));
    }
}
