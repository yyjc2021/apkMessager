package p000X;

import android.view.View;
import android.view.ViewTreeObserver;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC11420Ug implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public View A00;
    public ViewTreeObserver A01;
    public Runnable A02;

    public static ViewTreeObserverOnPreDrawListenerC11420Ug A00(View view, Runnable runnable) {
        if (view == null) {
            throw AnonymousClass001.A0R("view == null");
        }
        if (runnable == null) {
            throw AnonymousClass001.A0R("runnable == null");
        }
        ViewTreeObserverOnPreDrawListenerC11420Ug viewTreeObserverOnPreDrawListenerC11420Ug = new ViewTreeObserverOnPreDrawListenerC11420Ug();
        viewTreeObserverOnPreDrawListenerC11420Ug.A00 = view;
        viewTreeObserverOnPreDrawListenerC11420Ug.A01 = view.getViewTreeObserver();
        viewTreeObserverOnPreDrawListenerC11420Ug.A02 = runnable;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC11420Ug);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC11420Ug);
        return viewTreeObserverOnPreDrawListenerC11420Ug;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        (this.A01.isAlive() ? this.A01 : this.A00.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.A00.removeOnAttachStateChangeListener(this);
        this.A02.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        (this.A01.isAlive() ? this.A01 : this.A00.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.A00.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.A01 = view.getViewTreeObserver();
    }
}
