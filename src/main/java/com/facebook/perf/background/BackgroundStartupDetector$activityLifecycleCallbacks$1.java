package com.facebook.perf.background;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import p000X.AnonymousClass001;
import p000X.C24620yF;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class BackgroundStartupDetector$activityLifecycleCallbacks$1 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ BackgroundStartupDetector A00;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        C24750yX.A0G(activity, 0);
        BackgroundStartupDetector backgroundStartupDetector = this.A00;
        String strA0X = AnonymousClass001.A0X(activity);
        C24750yX.A0C(strA0X);
        backgroundStartupDetector.activityCreateInternal(strA0X);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C24750yX.A0G(activity, 0);
        BackgroundStartupDetector backgroundStartupDetector = this.A00;
        backgroundStartupDetector.activityResumeCount--;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        C24750yX.A0G(activity, 0);
        this.A00.activityResumeCount++;
        BackgroundStartupDetector.isBackgroundedNotYetResumed = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        C24750yX.A0G(activity, 0);
        BackgroundStartupDetector backgroundStartupDetector = this.A00;
        backgroundStartupDetector.activityStartCount++;
        backgroundStartupDetector.activitiesStartedSinceLastColdStartQueueDrain++;
        C24620yF.A01(false);
        backgroundStartupDetector.handler.removeMessages(BackgroundStartupDetector.ACTIVITY_CREATE_QUEUE_DRAINED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        C24750yX.A0G(activity, 0);
        BackgroundStartupDetector backgroundStartupDetector = this.A00;
        int i = backgroundStartupDetector.activityStartCount - 1;
        backgroundStartupDetector.activityStartCount = i;
        if (i == 0 && backgroundStartupDetector.activityResumeCount == 0 && !backgroundStartupDetector.activityIsRecreating) {
            BackgroundStartupDetector.backgroundedCount++;
            BackgroundStartupDetector.isBackgroundedNotYetResumed = true;
            C24620yF.A01(true);
        }
    }

    public BackgroundStartupDetector$activityLifecycleCallbacks$1(BackgroundStartupDetector backgroundStartupDetector) {
        this.A00 = backgroundStartupDetector;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
