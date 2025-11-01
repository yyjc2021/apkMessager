package p000X;

import android.view.View;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Io7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnAttachStateChangeListenerC39386Io7 extends AbstractC36510HWl implements View.OnAttachStateChangeListener {
    public final View A00;

    @NeverInline
    public ViewOnAttachStateChangeListenerC39386Io7(View view) {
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
        this.A00.removeOnAttachStateChangeListener(this);
    }
}
