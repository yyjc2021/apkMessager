package p000X;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.17F, reason: invalid class name */
/* loaded from: classes.dex */
public final class C17F implements LifecycleEventObserver, LifecycleObserver {

    /* renamed from: $t */
    public final int f25$t;
    public final Object A00;

    public C17F(ComponentActivity componentActivity, int i) {
        this.f25$t = i;
        switch (i) {
            case 0:
            case 1:
                this.A00 = componentActivity;
                break;
            default:
                this.A00 = componentActivity;
                break;
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Window window;
        View viewPeekDecorView;
        switch (this.f25$t) {
            case 0:
                Activity activity = (Activity) this.A00;
                C24750yX.A0G(event, 2);
                if (event == Lifecycle.Event.ON_STOP && (window = activity.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                ComponentActivity.A09((ComponentActivity) this.A00, event);
                break;
            default:
                ComponentActivity componentActivity = (ComponentActivity) this.A00;
                componentActivity.A03();
                componentActivity.getLifecycle().removeObserver(this);
                break;
        }
    }
}
