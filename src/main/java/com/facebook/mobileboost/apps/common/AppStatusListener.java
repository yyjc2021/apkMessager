package com.facebook.mobileboost.apps.common;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.facebook.mobileboost.apps.common.AppStatusListener;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.C1To;
import p000X.C4JA;

/* loaded from: classes2.dex */
public final class AppStatusListener implements Application.ActivityLifecycleCallbacks {
    public static AppStatusListener A06;
    public WeakReference A00;
    public final Handler A01;
    public final AtomicBoolean A04;
    public final C4JA[] A05;
    public final Runnable A03 = new Runnable() { // from class: X.1Tm
        public static final String __redex_internal_original_name = "AppStatusListener$1";

        @Override // java.lang.Runnable
        public void run() {
            for (C4JA c4ja : this.A00.A05) {
                c4ja.A8k();
            }
        }
    };
    public final Runnable A02 = new Runnable() { // from class: X.1Tn
        public static final String __redex_internal_original_name = "AppStatusListener$2";

        @Override // java.lang.Runnable
        public void run() {
            AppStatusListener appStatusListener = this.A00;
            appStatusListener.A04.set(true);
            for (C4JA c4ja : appStatusListener.A05) {
                c4ja.A8j();
            }
        }
    };

    public AppStatusListener(Context context, Handler handler, List list) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Application application;
        this.A00 = new WeakReference(null);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.A04 = atomicBoolean;
        Context applicationContext = context.getApplicationContext();
        this.A05 = (C4JA[]) list.toArray(new C4JA[list.size()]);
        this.A01 = handler;
        if (((applicationContext instanceof Application) || ((applicationContext = applicationContext.getApplicationContext()) != null && (applicationContext instanceof Application))) && (application = (Application) applicationContext) != null) {
            Activity activityA00 = C1To.A00();
            atomicBoolean.set(activityA00 == null);
            this.A00 = new WeakReference(activityA00);
            application.registerActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Object obj = this.A00.get();
        this.A00 = new WeakReference(activity);
        if (obj == null) {
            Handler handler = this.A01;
            handler.removeCallbacks(this.A02);
            if (this.A04.getAndSet(false)) {
                handler.post(this.A03);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Object obj = this.A00.get();
        if (obj == null || obj == activity) {
            this.A01.postDelayed(this.A02, 3000L);
            this.A00 = new WeakReference(null);
        }
    }
}
