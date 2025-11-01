package p000X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

/* loaded from: classes7.dex */
public final class ELU implements DefaultLifecycleObserver {
    public static final ELU A00 = new ELU();

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        C273418w.A0C(((GPV) C272118f.A01(101330)).A00).markerPoint(554175916, "onFragmentCreate");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        C24750yX.A0G(lifecycleOwner, 0);
        lifecycleOwner.getLifecycle().removeObserver(this);
        C273418w.A0C(((GPV) C272118f.A01(101330)).A00).markerEnd(554175916, (short) 4);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        C273418w.A0C(((GPV) C272118f.A01(101330)).A00).markerPoint(554175916, "onFragmentResume");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        C273418w.A0C(((GPV) C272118f.A01(101330)).A00).markerPoint(554175916, "onFragmentStart");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }
}
