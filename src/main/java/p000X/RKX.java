package p000X;

import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class RKX implements Runnable {
    public static final String __redex_internal_original_name = "PlayerListener$WeakReferenceLogHeartbeatRunnable";
    public WeakReference A00;

    @Override // java.lang.Runnable
    public void run() {
        C50914Ogu c50914Ogu = (C50914Ogu) this.A00.get();
        if (c50914Ogu != null) {
            C50914Ogu.A06(c50914Ogu);
        }
    }
}
