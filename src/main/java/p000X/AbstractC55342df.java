package p000X;

import android.app.Activity;

/* renamed from: X.2df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC55342df {
    public static void A00(final Activity activity, final int i) {
        A01(activity, new Runnable() { // from class: X.2y3
            public static final String __redex_internal_original_name = "FixedOrientationCompat$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                Activity activity2 = activity;
                int i2 = i;
                if (activity2 != null) {
                    activity2.setRequestedOrientation(i2);
                }
            }
        });
    }

    public static void A01(Activity activity, Runnable runnable) {
        if (activity != null) {
            try {
                runnable.run();
            } catch (IllegalStateException e) {
                if (!"Only fullscreen activities can request orientation".equals(e.getMessage())) {
                    throw e;
                }
                C18960nH.A0M("FixedOrientationCompat", "%s hit fixed orientation exception", e, C03T.A00(activity.getClass()));
            }
        }
    }
}
