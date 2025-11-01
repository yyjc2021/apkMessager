package p000X;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.katana.app.mainactivity.FbMainActivity;
import com.facebook.perf.background.BackgroundStartupDetector;
import java.lang.ref.Reference;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC08470Fm;
import p000X.AbstractC08590Gb;
import p000X.C08420Fg;
import p000X.C24750yX;

/* renamed from: X.07U, reason: invalid class name */
/* loaded from: classes.dex */
public final class C07U implements Runnable {
    public static final C07U A00 = new C07U();
    public static final String __redex_internal_original_name = "FbMainActivityTracker$dismissSplashScreen$runnable$1";

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ArrayList arrayList = C0CI.A00;
        if (arrayList.isEmpty()) {
            return;
        }
        AbstractC07660Bt.A03 = true;
        AbstractC07660Bt.A01 = Long.valueOf(SystemClock.elapsedRealtime());
        arrayList.size();
        Object objClone = arrayList.clone();
        if (objClone == null) {
            C24750yX.A0K(objClone, "null cannot be cast to non-null type java.util.ArrayList<java.lang.ref.WeakReference<com.facebook.katana.app.mainactivity.FbMainActivity>>");
            throw C0RU.createAndThrow();
        }
        arrayList.clear();
        Iterator it = ((AbstractCollection) objClone).iterator();
        while (it.hasNext()) {
            FbMainActivity fbMainActivity = (FbMainActivity) ((Reference) it.next()).get();
            if (fbMainActivity != null && !fbMainActivity.isFinishing() && !fbMainActivity.isDestroyed()) {
                final C08420Fg c08420Fg = fbMainActivity.A00;
                if (c08420Fg != null) {
                    BackgroundStartupDetector backgroundStartupDetector = BackgroundStartupDetector.backgroundStartupDetector;
                    if (backgroundStartupDetector != null) {
                        backgroundStartupDetector.activityIsRecreating = true;
                    }
                    c08420Fg.A06.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.facebook.katana.app.mainactivity.FbMainActivitySplashHelper$ActivityRecreateLifecycleListener
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityCreated(Activity activity, Bundle bundle) {
                            C24750yX.A0G(activity, 0);
                            boolean zIsFinishing = activity.isFinishing();
                            int i = Build.VERSION.SDK_INT;
                            if (!zIsFinishing) {
                                if (i >= 30) {
                                    AbstractC08470Fm.A00(activity);
                                }
                                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                            } else {
                                if (i >= 31) {
                                    C08420Fg.A01(activity, c08420Fg, false);
                                    return;
                                }
                                C08420Fg c08420Fg2 = c08420Fg;
                                AbstractC08590Gb.A00(activity, C08420Fg.A00(c08420Fg2, false), c08420Fg2.A07);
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
                C08420Fg c08420Fg2 = fbMainActivity.A00;
                if (c08420Fg2 != null) {
                    Activity activity = c08420Fg2.A06;
                    View viewFindViewById = activity.findViewById(3);
                    ViewParent parent = viewFindViewById != null ? viewFindViewById.getParent() : null;
                    if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                        viewGroup2.removeView(viewFindViewById);
                    }
                    View viewFindViewById2 = activity.findViewById(4);
                    ViewParent parent2 = viewFindViewById2 != null ? viewFindViewById2.getParent() : null;
                    if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                        viewGroup.removeView(viewFindViewById2);
                    }
                }
                fbMainActivity.A00 = null;
                fbMainActivity.recreate();
            }
        }
        AbstractC07660Bt.A03 = false;
    }
}
