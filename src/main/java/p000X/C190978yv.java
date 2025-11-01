package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.8yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190978yv {
    public final Context A00;
    public final C273418w A01;
    public final AtomicReference A02;
    public final AtomicReference A03;

    @NeverInline
    public C190978yv(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A03 = new AtomicReference(null);
        this.A02 = new AtomicReference(null);
        this.A01 = C273518x.A00(16422);
    }

    public final void A00() {
        if (this.A03.get() == null) {
            C18960nH.A0F("HDMIConnectionListener", "OptimizedPlayerActivityManager is uninitialized.");
        } else {
            C273418w.A0E(this.A01).execute(new Runnable() { // from class: X.8yw
                public static final String __redex_internal_original_name = "HDMIConnectionListener$registerHDMIPlugReceiver$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C190978yv c190978yv = this.A00;
                    C03Z.A00((BroadcastReceiver) c190978yv.A02.get(), c190978yv.A00, new IntentFilter("android.intent.action.HDMI_PLUGGED"));
                }
            });
        }
    }
}
