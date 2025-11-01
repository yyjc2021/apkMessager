package p000X;

import android.view.View;

/* renamed from: X.9Xm, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Xm extends AbstractC36510HWl implements View.OnAttachStateChangeListener {
    public final View A00;

    public C9Xm(View view) {
        this.A00 = view;
        view.addOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        A01();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        A02();
    }
}
