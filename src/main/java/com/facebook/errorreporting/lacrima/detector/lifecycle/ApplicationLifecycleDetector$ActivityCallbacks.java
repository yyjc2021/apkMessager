package com.facebook.errorreporting.lacrima.detector.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C20650qH;
import p000X.C22800u2;
import p000X.InterfaceC19380ny;

/* loaded from: classes.dex */
public class ApplicationLifecycleDetector$ActivityCallbacks implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ C22800u2 A00;

    public ApplicationLifecycleDetector$ActivityCallbacks(C22800u2 c22800u2) {
        this.A00 = c22800u2;
    }

    public void A00(Activity activity, Integer num) {
        boolean z;
        C20650qH c20650qH;
        C22800u2 c22800u2 = this.A00;
        synchronized (c22800u2.A0N) {
            if (Build.VERSION.SDK_INT < 29 || num.equals(C0RG.A01)) {
                C22800u2.A01(activity, c22800u2);
                c22800u2.A07.A04(C0RG.A0Y, activity);
                z = true;
            } else {
                z = false;
            }
            Intent intent = activity.getIntent();
            c22800u2.A05(activity, num, intent == null ? "Null intent" : intent.toString(), activity.isFinishing());
            if (z && (c20650qH = c22800u2.A0C) != null) {
                c20650qH.A04(C0RG.A0Y, activity);
            }
        }
        C22800u2.A00();
    }

    public void A01(Activity activity, Integer num) {
        boolean z;
        C20650qH c20650qH;
        C22800u2 c22800u2 = this.A00;
        synchronized (c22800u2.A0N) {
            if (Build.VERSION.SDK_INT < 29 || num.equals(C0RG.A01)) {
                C22800u2.A01(null, c22800u2);
                c22800u2.A07.A04(C0RG.A15, activity);
                z = true;
            } else {
                z = false;
            }
            C22800u2.A02(activity, c22800u2, num);
            if (z && (c20650qH = c22800u2.A0C) != null) {
                c20650qH.A04(C0RG.A15, activity);
            }
        }
        InterfaceC19380ny interfaceC19380ny = c22800u2.A08;
        if (interfaceC19380ny == null || interfaceC19380ny.D81(activity)) {
            return;
        }
        C22800u2.A00();
    }

    public void A02(Activity activity, Integer num) {
        boolean z;
        C20650qH c20650qH;
        C22800u2 c22800u2 = this.A00;
        synchronized (c22800u2.A0N) {
            if (Build.VERSION.SDK_INT < 29 || num.equals(C0RG.A01)) {
                C22800u2.A01(null, c22800u2);
                c22800u2.A07.A04(C0RG.A0j, activity);
                z = true;
            } else {
                z = false;
            }
            C22800u2.A02(activity, c22800u2, num);
            if (z && (c20650qH = c22800u2.A0C) != null) {
                c20650qH.A04(C0RG.A0j, activity);
            }
        }
    }

    public void A03(Activity activity, Integer num) {
        boolean z;
        C20650qH c20650qH;
        C22800u2 c22800u2 = this.A00;
        synchronized (c22800u2.A0N) {
            if (Build.VERSION.SDK_INT < 29 || num.equals(C0RG.A01)) {
                C22800u2.A01(null, c22800u2);
                c22800u2.A07.A04(C0RG.A00, activity);
                z = true;
            } else {
                z = false;
            }
            C22800u2.A02(activity, c22800u2, num);
            if (z && (c20650qH = c22800u2.A0C) != null) {
                c20650qH.A04(C0RG.A00, activity);
            }
        }
    }

    public void A04(Activity activity, Integer num) {
        boolean z;
        C20650qH c20650qH;
        C22800u2 c22800u2 = this.A00;
        synchronized (c22800u2.A0N) {
            if (Build.VERSION.SDK_INT < 29 || num.equals(C0RG.A01)) {
                C22800u2.A01(null, c22800u2);
                c22800u2.A07.A04(C0RG.A0C, activity);
                z = true;
            } else {
                z = false;
            }
            C22800u2.A02(activity, c22800u2, num);
            if (z && (c20650qH = c22800u2.A0C) != null) {
                c20650qH.A04(C0RG.A0C, activity);
            }
        }
    }

    public void A05(Activity activity, Integer num) {
        boolean z;
        C20650qH c20650qH;
        C22800u2 c22800u2 = this.A00;
        synchronized (c22800u2.A0N) {
            if (Build.VERSION.SDK_INT < 29 || num.equals(C0RG.A01)) {
                C22800u2.A01(null, c22800u2);
                c22800u2.A07.A04(C0RG.A0u, activity);
                z = true;
            } else {
                z = false;
            }
            C22800u2.A02(activity, c22800u2, num);
            if (z && (c20650qH = c22800u2.A0C) != null) {
                c20650qH.A04(C0RG.A0u, activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (AnonymousClass001.A0Y(activity).equals(null)) {
            return;
        }
        A00(activity, C0RG.A0C);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (AnonymousClass001.A0Y(activity).equals(null)) {
            return;
        }
        A01(activity, C0RG.A0C);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (AnonymousClass001.A0Y(activity).equals(null)) {
            return;
        }
        A02(activity, C0RG.A0C);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (AnonymousClass001.A0Y(activity).equals(null)) {
            return;
        }
        A03(activity, C0RG.A0C);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (AnonymousClass001.A0Y(activity).equals(null)) {
            return;
        }
        A04(activity, C0RG.A0C);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (AnonymousClass001.A0Y(activity).equals(null)) {
            return;
        }
        A05(activity, C0RG.A0C);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
