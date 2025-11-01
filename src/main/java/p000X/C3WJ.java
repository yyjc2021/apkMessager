package p000X;

import androidx.lifecycle.ProcessLifecycleOwner;

/* renamed from: X.3WJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3WJ implements Runnable {
    public static final String __redex_internal_original_name = "MediaBankStorageManagement$unregister$1";
    public final /* synthetic */ C2X6 A00;

    public C3WJ(C2X6 c2x6) {
        this.A00 = c2x6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProcessLifecycleOwner.newInstance.getLifecycle().removeObserver(this.A00);
    }
}
