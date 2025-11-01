package p000X;

import android.os.Handler;
import android.os.Message;
import android.view.Surface;

/* renamed from: X.P5t, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51840P5t extends C54526R9n implements Handler.Callback, InterfaceC56177RxH {
    public Handler A00;
    public InterfaceC56030Ruc A01;

    @Override // p000X.InterfaceC56177RxH
    public /* synthetic */ void ByO() {
    }

    @Override // p000X.InterfaceC56177RxH
    public /* synthetic */ void ByP(Surface surface) {
    }

    @Override // p000X.InterfaceC56177RxH
    public void ByQ(Exception exc) {
        Handler handler = this.A00;
        if (handler != null) {
            AbstractC50863Ofy.A1H(handler, 1);
            return;
        }
        this.A01.Cei(new C53860QhX(EnumC51000OiK.A1O, EnumC51121OkR.A0I, "Reused SurfaceView Surface Was Released"));
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        if (message.what == 1) {
            this.A01.Cei(new C53860QhX(EnumC51000OiK.A1O, EnumC51121OkR.A0I, "Reused SurfaceView Surface Was Released"));
        }
        return true;
    }
}
