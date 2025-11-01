package p000X;

import android.app.Activity;
import android.app.ActivityThread;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.contentcapture.ContentCaptureManager;
import p000X.C95804eB;

/* renamed from: X.4eB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95804eB extends AbstractC23570vN {
    public static final boolean A01 = C18O.A1U(Build.VERSION.SDK_INT, 29);
    public final boolean A00;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95804eB(C0LY c0ly) {
        boolean z;
        super(c0ly);
        C0LY c0lyA0T = AbstractC93734aB.A0T(this);
        if (!A01 || c0lyA0T == null) {
            z = false;
        } else {
            AbstractC93764aE.A0g();
            z = true;
            if (!C18N.A1X(C1CO.A08(), 36316787466448530L)) {
            }
        }
        this.A00 = z;
    }

    public static void A00(Context context) {
        ContentCaptureManager contentCaptureManager = (ContentCaptureManager) context.getSystemService(ContentCaptureManager.class);
        if (contentCaptureManager != null) {
            contentCaptureManager.setContentCaptureEnabled(false);
        }
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "ContentCaptureManagerFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!this.A00 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        ActivityThread.currentActivityThread().getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.facebook.fixie.fixes.common.ContentCaptureManagerFixer$1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                C95804eB.A00(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
            }
        });
        Activity activityA00 = C1To.A00();
        if (activityA00 != null) {
            A00(activityA00);
        }
    }
}
