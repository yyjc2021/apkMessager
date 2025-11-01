package p000X;

import android.content.Context;

/* renamed from: X.6ME, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6ME {
    public static void A00(final Context context, final C132586Ll c132586Ll, final C6M5 c6m5) {
        C6LR c6lrAKX = c132586Ll.A0h.AKX(null, c132586Ll.A0m.A0G);
        c6lrAKX.A00.post(new Runnable() { // from class: X.6MF
            public static final String __redex_internal_original_name = "ExoPlayerImpl2$Api31$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C6ME.A01(context, c132586Ll, c6m5);
            }
        });
    }

    public static /* synthetic */ void A01(Context context, C132586Ll c132586Ll, C6M5 c6m5) {
        C6MH c6mhA01 = C6MH.A01(context);
        if (c6mhA01 == null) {
            AbstractC116545dq.A04("ExoPlayerImpl", "MediaMetricsService unavailable.");
        } else {
            c132586Ll.A5I(c6mhA01);
            c6m5.A01(c6mhA01.A06());
        }
    }
}
