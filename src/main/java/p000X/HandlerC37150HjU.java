package p000X;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: X.HjU */
/* loaded from: classes8.dex */
public final class HandlerC37150HjU extends Handler {
    public WeakReference A00;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        AbstractC39147IhN abstractC39147IhN = (AbstractC39147IhN) this.A00.get();
        if (abstractC39147IhN != null) {
            int i = message.what;
            if (i == 1 || i == 2) {
                AbstractC39147IhN.A02(abstractC39147IhN, 500L);
            }
        }
    }
}
