package p000X;

import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.Qxy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54190Qxy implements LifecycleEventObserver {
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ C51327Oqf A01;
    public final /* synthetic */ Runnable A02;

    public C54190Qxy(Handler handler, C51327Oqf c51327Oqf, Runnable runnable) {
        this.A01 = c51327Oqf;
        this.A00 = handler;
        this.A02 = runnable;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.A00.removeCallbacks(this.A02);
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }
}
