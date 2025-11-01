package p000X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.K2d */
/* loaded from: classes8.dex */
public final class C42298K2d implements LifecycleEventObserver {
    public final /* synthetic */ AbstractC883449r A00;

    public C42298K2d(AbstractC883449r abstractC883449r) {
        this.A00 = abstractC883449r;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        View view;
        C24750yX.A0G(event, 1);
        if (event != Lifecycle.Event.ON_STOP || (view = this.A00.mView) == null) {
            return;
        }
        view.cancelPendingInputEvents();
    }
}
