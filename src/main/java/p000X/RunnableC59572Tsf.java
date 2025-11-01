package p000X;

import java.lang.ref.WeakReference;

/* renamed from: X.Tsf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59572Tsf implements Runnable {
    public static final String __redex_internal_original_name = "BiometricFragment$StopIgnoringCancelRunnable";
    public WeakReference A00;

    @Override // java.lang.Runnable
    public void run() {
        WeakReference weakReference = this.A00;
        if (weakReference.get() != null) {
            ((S8P) weakReference.get()).A0M = false;
        }
    }
}
