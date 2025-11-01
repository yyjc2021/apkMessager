package p000X;

import android.os.Handler;
import android.view.View;
import android.widget.LinearLayout;

/* loaded from: classes10.dex */
public final class QZf {
    public static final LinearLayout.LayoutParams A05 = new LinearLayout.LayoutParams(-1, -1);
    public View A01;
    public boolean A02;
    public final InterfaceC56157Rww A03;
    public final Runnable A04 = new RunnableC54737RLh(this);
    public int A00 = 0;

    public QZf(InterfaceC56157Rww interfaceC56157Rww) {
        this.A03 = interfaceC56157Rww;
    }

    public void A00() {
        InterfaceC56157Rww interfaceC56157Rww = this.A03;
        Runnable runnable = this.A04;
        Handler handler = ((P35) interfaceC56157Rww).A00;
        handler.removeCallbacks(runnable);
        RunnableC54738RLi runnableC54738RLi = new RunnableC54738RLi(this);
        if (Thread.currentThread() == AbstractC36437HSs.A15()) {
            runnableC54738RLi.run();
        } else {
            handler.post(runnableC54738RLi);
        }
    }

    public void A01(C53458QIe c53458QIe, long j) {
        InterfaceC56157Rww interfaceC56157Rww = this.A03;
        Runnable runnable = this.A04;
        Handler handler = ((P35) interfaceC56157Rww).A00;
        handler.removeCallbacks(runnable);
        RT8 rt8 = new RT8(this, c53458QIe, j);
        if (Thread.currentThread() == AbstractC36437HSs.A15()) {
            rt8.run();
        } else {
            handler.post(rt8);
        }
    }
}
