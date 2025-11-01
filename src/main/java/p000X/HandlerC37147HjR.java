package p000X;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: X.HjR */
/* loaded from: classes8.dex */
public final class HandlerC37147HjR extends Handler {
    public WeakReference A00;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C6IC c6ic;
        C38991Ie5 c38991Ie5 = (C38991Ie5) this.A00.get();
        if (c38991Ie5 == null || (c6ic = c38991Ie5.A0C) == null) {
            return;
        }
        int i = message.what;
        if (i == 1 || i == 2) {
            c6ic.A0A(new C6IH(false));
        }
    }
}
