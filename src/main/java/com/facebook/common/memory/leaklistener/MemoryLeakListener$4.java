package com.facebook.common.memory.leaklistener;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC12040Wu;
import p000X.C33971d8;

/* loaded from: classes3.dex */
public final class MemoryLeakListener$4 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ AbstractC12040Wu A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C33971d8 A02;

    @NeverInline
    public MemoryLeakListener$4(AbstractC12040Wu abstractC12040Wu, FbUserSession fbUserSession, C33971d8 c33971d8) {
        this.A02 = c33971d8;
        this.A00 = abstractC12040Wu;
        this.A01 = fbUserSession;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity instanceof FragmentActivity) {
            ((FragmentActivity) activity).BH4().A1I(this.A00, true);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        C33971d8.A02(activity, this.A01, this.A02);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        C33971d8.A03(activity, this.A02);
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

    public MemoryLeakListener$4() {
    }
}
