package p000X;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public final class A7b implements View.OnAttachStateChangeListener {
    public C175738Ic A00;
    public WeakReference A01;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        C24750yX.A0G(view, 0);
        view.removeOnAttachStateChangeListener(this);
        Activity activity = (Activity) this.A01.get();
        IBinder iBinderA00 = AbstractC1929298i.A00(activity);
        if (activity == null || iBinderA00 == null) {
            return;
        }
        this.A00.A02(activity, iBinderA00);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
