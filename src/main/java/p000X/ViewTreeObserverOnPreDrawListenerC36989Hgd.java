package p000X;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: X.Hgd */
/* loaded from: classes8.dex */
public final class ViewTreeObserverOnPreDrawListenerC36989Hgd implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: $t */
    public final int f2190$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public ViewTreeObserverOnPreDrawListenerC36989Hgd(int i, Object obj, Object obj2, Object obj3) {
        this.f2190$t = i;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = obj3;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        switch (this.f2190$t) {
            case 0:
                AbstractC37057Hhq abstractC37057Hhq = (AbstractC37057Hhq) this.A01;
                int top = ((View) this.A00).getTop();
                C36809Hdd c36809Hdd = ((LDX) this.A02).A0C;
                abstractC37057Hhq.setAvailableHeight(top, c36809Hdd != null ? c36809Hdd.getPaddingTop() : 0);
                return true;
            case 1:
                C37773HxD c37773HxD = (C37773HxD) this.A00;
                boolean z = c37773HxD.A05;
                View view = (View) this.A02;
                if (z) {
                    AbstractC36436HSr.A1C(view, this);
                    return true;
                }
                view.post(new RunnableC42906KQk(this));
                c37773HxD.A05 = true;
                return false;
            default:
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.A02;
                if (!viewTreeObserver.isAlive()) {
                    viewTreeObserver = ((View) this.A01).getViewTreeObserver();
                }
                viewTreeObserver.removeOnPreDrawListener(this);
                if (!((View) this.A01).isAttachedToWindow()) {
                    return true;
                }
                ((Runnable) this.A00).run();
                return false;
        }
    }
}
