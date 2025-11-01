package p000X;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: X.HjW */
/* loaded from: classes8.dex */
public final class HandlerC37152HjW extends Handler {
    public WeakReference A00;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C37111Hii c37111Hii;
        InterfaceC76573fZ interfaceC76573fZ;
        C24750yX.A0G(message, 0);
        if (message.what != 1 || (c37111Hii = (C37111Hii) this.A00.get()) == null) {
            return;
        }
        c37111Hii.A09 = false;
        Object obj = c37111Hii.A02;
        if (obj == null || !(obj instanceof InterfaceC76573fZ) || (interfaceC76573fZ = (InterfaceC76573fZ) obj) == null) {
            return;
        }
        interfaceC76573fZ.stop();
    }
}
