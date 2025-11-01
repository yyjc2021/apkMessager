package p000X;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class S2w extends Handler {
    public WeakReference A00;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C56352S2h c56352S2h;
        C24750yX.A0G(message, 0);
        if (message.what == 1 && (c56352S2h = (C56352S2h) this.A00.get()) != null && c56352S2h.A03) {
            c56352S2h.A03 = false;
            c56352S2h.A0E.clear();
            c56352S2h.invalidateSelf();
        }
    }
}
