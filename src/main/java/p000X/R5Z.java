package p000X;

import android.os.Handler;

/* loaded from: classes10.dex */
public final class R5Z implements InterfaceC55800Rpu {
    public final Handler A00;
    public final AbstractC52316PkX A01;
    public final InterfaceC55800Rpu A02;
    public final Runnable A03;

    public R5Z(Handler handler, AbstractC52316PkX abstractC52316PkX, InterfaceC55800Rpu interfaceC55800Rpu, int i) {
        RunnableC54768RMm runnableC54768RMm = new RunnableC54768RMm(this);
        this.A03 = runnableC54768RMm;
        this.A02 = interfaceC55800Rpu;
        this.A00 = handler;
        this.A01 = abstractC52316PkX;
        handler.postDelayed(runnableC54768RMm, i);
    }

    public Handler A00() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55800Rpu
    public void C3H(AbstractC52316PkX abstractC52316PkX) {
        Handler handler = this.A00;
        Runnable runnable = this.A03;
        if (handler.hasCallbacks(runnable)) {
            handler.removeCallbacks(runnable);
            AbstractC53611QSv.A00(handler, abstractC52316PkX, this.A02);
        }
    }

    @Override // p000X.InterfaceC55800Rpu
    public void onSuccess() {
        Handler handler = this.A00;
        Runnable runnable = this.A03;
        if (handler.hasCallbacks(runnable)) {
            handler.removeCallbacks(runnable);
            AbstractC53611QSv.A01(this.A02, handler);
        }
    }
}
