package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;

/* loaded from: classes7.dex */
public final class HEI implements Runnable {
    public static final String __redex_internal_original_name = "SendButtonStateEnvironmentImpl$notifyMessageSent$1";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ SendState A01;
    public final /* synthetic */ C35496GtL A02;

    public HEI(ThreadKey threadKey, SendState sendState, C35496GtL c35496GtL) {
        this.A02 = c35496GtL;
        this.A00 = threadKey;
        this.A01 = sendState;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0041  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        for (C33934FyO c33934FyO : this.A02.A0N) {
            SendState sendState = this.A01;
            C24750yX.A0G(sendState, 1);
            C35482Gt3 c35482Gt3 = c33934FyO.A00;
            InterfaceC36404HRe interfaceC36404HRe = c35482Gt3.A0E;
            if (interfaceC36404HRe == null) {
                C24750yX.A0O("store");
                throw C0RU.createAndThrow();
            }
            if (!interfaceC36404HRe.B0k().A0G.A0E) {
                if (sendState == SendState.SENT || sendState == SendState.OPEN) {
                    z = true;
                    c35482Gt3.DHv(z);
                } else {
                    z = false;
                    if (sendState == SendState.CALLED) {
                    }
                    c35482Gt3.DHv(z);
                }
            }
        }
    }
}
