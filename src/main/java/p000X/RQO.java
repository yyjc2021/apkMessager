package p000X;

import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class RQO implements Runnable {
    public static final String __redex_internal_original_name = "LightweightAppChoreographer$UILoadingCleanupRunnable";
    public final WeakReference A00;
    public final /* synthetic */ R3Z A01;

    public RQO(R3Z r3z, Object obj) {
        this.A01 = r3z;
        this.A00 = AbstractC93734aB.A1C(obj);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.Cpi(this.A00.get());
    }
}
