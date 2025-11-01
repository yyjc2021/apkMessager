package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.91N, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C91N implements Runnable {
    public static final String __redex_internal_original_name = "HDMIConnectionListener$unregisterHDMIPlugReceiver$1";
    public final /* synthetic */ C190978yv A00;

    public C91N(C190978yv c190978yv) {
        this.A00 = c190978yv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C190978yv c190978yv = this.A00;
        Context context = c190978yv.A00;
        AtomicReference atomicReference = c190978yv.A02;
        if (atomicReference.get() != null) {
            try {
                context.unregisterReceiver((BroadcastReceiver) atomicReference.get());
            } catch (IllegalArgumentException | RuntimeException unused) {
            }
        }
    }
}
