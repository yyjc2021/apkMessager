package p000X;

import android.view.View;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.GbP */
/* loaded from: classes7.dex */
public final class C34552GbP implements DefaultLifecycleObserver {
    public final /* synthetic */ View A00;
    public final /* synthetic */ C146426sY A01;

    public C34552GbP(View view, C146426sY c146426sY) {
        this.A01 = c146426sY;
        this.A00 = view;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        InterfaceC164747mh interfaceC164747mh = this.A01.A00;
        if (interfaceC164747mh != null) {
            interfaceC164747mh.ARn();
        }
        this.A00.getOverlay().clear();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }
}
