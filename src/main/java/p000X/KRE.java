package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class KRE implements Runnable {
    public static final String __redex_internal_original_name = "FirstDrawReporter$OnDrawListener$onDraw$1";
    public final /* synthetic */ ViewTreeObserverOnDrawListenerC42260K0r A00;

    public KRE(ViewTreeObserverOnDrawListenerC42260K0r viewTreeObserverOnDrawListenerC42260K0r) {
        this.A00 = viewTreeObserverOnDrawListenerC42260K0r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewTreeObserverOnDrawListenerC42260K0r viewTreeObserverOnDrawListenerC42260K0r = this.A00;
        viewTreeObserverOnDrawListenerC42260K0r.A01.invoke();
        View view = viewTreeObserverOnDrawListenerC42260K0r.A00;
        if (view.getViewTreeObserver().isAlive()) {
            view.getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC42260K0r);
        }
    }
}
