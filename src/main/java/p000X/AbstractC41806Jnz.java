package p000X;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* renamed from: X.Jnz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41806Jnz {
    public static OnBackInvokedDispatcher A00(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.K1k, android.window.OnBackInvokedCallback] */
    public static C42279K1k A01(final HZ0 hz0, Object obj) {
        ?? r1 = new OnBackInvokedCallback() { // from class: X.K1k
            @Override // android.window.OnBackInvokedCallback
            public final void onBackInvoked() {
                hz0.A0a();
            }
        };
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, r1);
        return r1;
    }

    public static void A02(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
