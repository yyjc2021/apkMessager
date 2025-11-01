package p000X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import android.view.Window;
import p000X.C97164gm;
import p000X.ViewTreeObserverOnPreDrawListenerC97174gn;

/* renamed from: X.KSi */
/* loaded from: classes8.dex */
public final class RunnableC42956KSi implements Runnable {
    public static final String __redex_internal_original_name = "EnableAnrTimer$1";
    public final /* synthetic */ C97164gm A00;

    public RunnableC42956KSi(C97164gm c97164gm) {
        this.A00 = c97164gm;
    }

    @Override // java.lang.Runnable
    public void run() {
        Application applicationA00 = C14280dL.A00();
        final C97164gm c97164gm = this.A00;
        applicationA00.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.facebook.reliability.anr.timer.EnableAnrTimer$2
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                C97164gm c97164gm2 = c97164gm;
                Window window = activity.getWindow();
                if (window != null) {
                    ViewTreeObserver viewTreeObserver = window.getDecorView().getViewTreeObserver();
                    ViewTreeObserverOnPreDrawListenerC97174gn viewTreeObserverOnPreDrawListenerC97174gn = c97164gm2.A00;
                    viewTreeObserver.removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC97174gn);
                    viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC97174gn);
                }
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
    }
}
