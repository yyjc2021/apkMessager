package p000X;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.NcY, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48877NcY implements DefaultLifecycleObserver, LifecycleObserver {

    /* renamed from: $t */
    public final int f2856$t;
    public final Object A00;
    public final Object A01;

    public C48877NcY(Object obj, Object obj2, int i) {
        this.f2856$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        ViewGroup viewGroup;
        switch (this.f2856$t) {
            case 0:
                break;
            case 1:
                C24750yX.A0G(lifecycleOwner, 0);
                lifecycleOwner.getLifecycle().removeObserver(this);
                ((C47870Mpf) this.A01).A00.remove(this.A00);
                break;
            default:
                View view = (View) this.A00;
                int i = AbstractC26631Cgw.A00;
                ViewParent parent = view.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    viewGroup.removeView(view);
                }
                ((LifecycleOwner) this.A01).getLifecycle().removeObserver(this);
                break;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        if (this.f2856$t == 0) {
            Handler.createAsync(Looper.getMainLooper()).postDelayed(new RKm(), 500L);
            ((Lifecycle) this.A01).removeObserver(this);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }
}
