package p000X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DG9 implements DefaultLifecycleObserver {
    public FbUserSession A00;
    public C273418w A01;
    public String A02;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        C147386u9 c147386u9 = (C147386u9) C273418w.A0D(this.A01);
        String str = this.A02;
        C24750yX.A0G(str, 0);
        c147386u9.A00.execute(new RunnableC1720881m(str));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        C147386u9 c147386u9 = (C147386u9) C273418w.A0D(this.A01);
        String str = this.A02;
        C24750yX.A0G(str, 0);
        c147386u9.A00.execute(new C78L(str));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }
}
