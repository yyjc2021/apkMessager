package com.facebook.primitive.video;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import p000X.AbstractC12040Wu;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.R97;
import p000X.ViewOnAttachStateChangeListenerC54165QxU;

/* loaded from: classes10.dex */
public final class ViewOwnerTracker extends AbstractC12040Wu implements Application.ActivityLifecycleCallbacks {
    public Activity A00;
    public Fragment A01;
    public ViewOnAttachStateChangeListenerC54165QxU A02;

    @Override // p000X.AbstractC12040Wu
    public void A06(Fragment fragment) {
        boolean z;
        if (fragment.equals(this.A01)) {
            ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = this.A02;
            R97 r97 = viewOnAttachStateChangeListenerC54165QxU.A02;
            if (r97 == null || !r97.A02.isPlaying()) {
                z = false;
            } else {
                z = true;
                viewOnAttachStateChangeListenerC54165QxU.A05(null);
            }
            viewOnAttachStateChangeListenerC54165QxU.A08 = z;
        }
    }

    @Override // p000X.AbstractC12040Wu
    public void A08(Fragment fragment) {
        if (fragment.equals(this.A01)) {
            ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = this.A02;
            if (viewOnAttachStateChangeListenerC54165QxU.A08) {
                viewOnAttachStateChangeListenerC54165QxU.A02();
            }
        }
    }

    @Override // p000X.AbstractC12040Wu
    public void A0C(Fragment fragment, C0X0 c0x0) {
        C24750yX.A0G(fragment, 1);
        if (fragment.equals(this.A01)) {
            A0D();
        }
    }

    public final void A0D() {
        Application application;
        Fragment fragment = this.A01;
        if (fragment != null) {
            fragment.getParentFragmentManager().A1H(this);
        }
        Activity activity = this.A00;
        if (activity == null || (application = activity.getApplication()) == null) {
            return;
        }
        application.unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        C24750yX.A0G(activity, 0);
        if (activity.equals(this.A00)) {
            A0D();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0022  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityPaused(Activity activity) {
        boolean z;
        C24750yX.A0G(activity, 0);
        if (activity.equals(this.A00)) {
            ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = this.A02;
            R97 r97 = viewOnAttachStateChangeListenerC54165QxU.A02;
            if (r97 != null) {
                boolean zIsPlaying = r97.A02.isPlaying();
                z = true;
                if (zIsPlaying) {
                    viewOnAttachStateChangeListenerC54165QxU.A05(null);
                } else {
                    z = false;
                }
            }
            viewOnAttachStateChangeListenerC54165QxU.A08 = z;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        C24750yX.A0G(activity, 0);
        if (activity.equals(this.A00)) {
            ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = this.A02;
            if (viewOnAttachStateChangeListenerC54165QxU.A08) {
                viewOnAttachStateChangeListenerC54165QxU.A02();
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
    }
}
