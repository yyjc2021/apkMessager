package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: X.HdH */
/* loaded from: classes8.dex */
public final class HandlerC36787HdH extends Handler {
    public final /* synthetic */ C36773Hd3 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC36787HdH(Looper looper, C36773Hd3 c36773Hd3) {
        super(looper);
        this.A00 = c36773Hd3;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        int i = message.what;
        if (i != 99) {
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0V("Unknown message: ", i));
        }
        C36773Hd3.A01(this.A00);
    }
}
