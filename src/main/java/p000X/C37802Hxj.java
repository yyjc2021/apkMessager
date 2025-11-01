package p000X;

import android.os.Handler;
import android.view.View;

/* renamed from: X.Hxj */
/* loaded from: classes8.dex */
public final class C37802Hxj extends NH4 implements InterfaceC50584Ob0, InterfaceC50581Oax {
    public Runnable A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final Handler A04 = AnonymousClass001.A09();

    @Override // p000X.NH4, p000X.OW1
    public void destroy() {
        super.destroy();
        if (this.A01) {
            Handler handler = this.A04;
            Runnable runnable = this.A00;
            if (runnable == null) {
                C24750yX.A0O("showSnackbarRunnable");
                throw C0RU.createAndThrow();
            }
            handler.removeCallbacks(runnable);
            this.A01 = false;
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onBrowserClose() {
        if (this.A01) {
            Handler handler = this.A04;
            Runnable runnable = this.A00;
            if (runnable == null) {
                C24750yX.A0O("showSnackbarRunnable");
                throw C0RU.createAndThrow();
            }
            handler.removeCallbacks(runnable);
            this.A01 = false;
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50581Oax
    public void onFullScreenStateEntered(View view) {
        this.A02 = true;
        this.A03 = false;
        RunnableC42904KQi runnableC42904KQi = new RunnableC42904KQi(this);
        this.A00 = runnableC42904KQi;
        this.A01 = true;
        this.A04.postDelayed(runnableC42904KQi, 1000L);
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onResume() {
        if (this.A03 || !this.A02) {
            return;
        }
        RunnableC42904KQi runnableC42904KQi = new RunnableC42904KQi(this);
        this.A00 = runnableC42904KQi;
        this.A01 = true;
        this.A04.postDelayed(runnableC42904KQi, 1000L);
    }
}
