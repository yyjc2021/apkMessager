package p000X;

import android.os.Handler;

/* loaded from: classes10.dex */
public final class P5v extends AbstractC54527R9o implements Handler.Callback, InterfaceC56174RxE {
    public Handler A00;

    @Override // p000X.InterfaceC55816RqC
    public void Ce9() {
        Handler handler = this.A00;
        if (handler != null) {
            AbstractC50863Ofy.A1H(handler, 1);
        } else {
            super.A00.Ce9();
        }
    }

    @Override // p000X.InterfaceC55816RqC
    public void CeG() {
        Handler handler = this.A00;
        if (handler != null) {
            AbstractC50863Ofy.A1H(handler, 2);
        } else {
            super.A00.CeG();
        }
    }
}
