package p000X;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes10.dex */
public final class P5w extends P5x implements Handler.Callback, InterfaceC56175RxF {
    public Handler A00;

    @Override // p000X.InterfaceC55816RqC
    public void Ce9() {
        Handler handler = this.A00;
        if (handler != null) {
            AbstractC50863Ofy.A1H(handler, 1);
        } else {
            ((AbstractC54527R9o) this).A00.Ce9();
        }
    }

    @Override // p000X.InterfaceC55816RqC
    public void CeG() {
        Handler handler = this.A00;
        if (handler != null) {
            AbstractC50863Ofy.A1H(handler, 2);
        } else {
            ((AbstractC54527R9o) this).A00.CeG();
        }
    }

    @Override // p000X.AbstractC54527R9o, android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        int i = message.what;
        if (i == 1) {
            ((AbstractC54527R9o) this).A00.Ce9();
            return true;
        }
        if (i == 2) {
            ((AbstractC54527R9o) this).A00.CeG();
        }
        return true;
    }
}
