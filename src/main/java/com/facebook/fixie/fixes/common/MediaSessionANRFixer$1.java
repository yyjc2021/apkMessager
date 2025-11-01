package com.facebook.fixie.fixes.common;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.facebook.fixie.fixes.common.MediaSessionANRFixer$1;
import p000X.C95604dm;

/* loaded from: classes4.dex */
public final class MediaSessionANRFixer$1 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ C95604dm A00;

    public MediaSessionANRFixer$1(C95604dm c95604dm) {
        this.A00 = c95604dm;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(final Activity activity, Bundle bundle) {
        this.A00.A02.post(new Runnable() { // from class: X.3Xh
            public static final String __redex_internal_original_name = "MediaSessionANRFixer$1$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException {
                MediaSessionANRFixer$1 mediaSessionANRFixer$1 = this;
                Activity activity2 = activity;
                C17170jr c17170jr = mediaSessionANRFixer$1.A00.A03;
                if (c17170jr != null) {
                    C17170jr.A00(activity2, C058002x.A00(), c17170jr, false);
                }
            }
        });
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
}
