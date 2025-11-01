package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleDispatcher;
import androidx.lifecycle.ProcessLifecycleOwner;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C0YF;
import p000X.C0Yl;
import p000X.C17700kr;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements C0YF {
    /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
    @Override // p000X.C0YF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object create(Context context) {
        Context applicationContext;
        String str;
        C24750yX.A0G(context, 0);
        C0Yl c0YlA00 = C0Yl.A00(context);
        C24750yX.A0C(c0YlA00);
        if (!c0YlA00.A02.contains(getClass())) {
            throw AnonymousClass001.A0P("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (LifecycleDispatcher.initialized.getAndSet(true)) {
            final ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.newInstance;
            processLifecycleOwner.handler = new Handler();
            processLifecycleOwner.registry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            applicationContext = context.getApplicationContext();
            str = "null cannot be cast to non-null type android.app.Application";
            if (applicationContext != null) {
            }
        } else {
            applicationContext = context.getApplicationContext();
            str = "null cannot be cast to non-null type android.app.Application";
            if (applicationContext != null) {
                ((Application) applicationContext).registerActivityLifecycleCallbacks(new LifecycleDispatcher.DispatcherActivityCallback());
                final ProcessLifecycleOwner processLifecycleOwner2 = ProcessLifecycleOwner.newInstance;
                processLifecycleOwner2.handler = new Handler();
                processLifecycleOwner2.registry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
                applicationContext = context.getApplicationContext();
                str = "null cannot be cast to non-null type android.app.Application";
                if (applicationContext != null) {
                    ((Application) applicationContext).registerActivityLifecycleCallbacks(new EmptyActivityLifecycleCallbacks() { // from class: androidx.lifecycle.ProcessLifecycleOwner$attach$1
                        @Override // androidx.lifecycle.EmptyActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityCreated(Activity activity, Bundle bundle) {
                            C24750yX.A0G(activity, 0);
                            if (Build.VERSION.SDK_INT < 29) {
                                Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
                                if (fragmentFindFragmentByTag == null) {
                                    C24750yX.A0K(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
                                    throw C0RU.createAndThrow();
                                }
                                ProcessLifecycleOwner processLifecycleOwner3 = processLifecycleOwner2;
                                ProcessLifecycleOwner.Companion companion = ProcessLifecycleOwner.Companion;
                                ((ReportFragment) fragmentFindFragmentByTag).processListener = processLifecycleOwner3.initializationListener;
                            }
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityPreCreated(Activity activity, Bundle bundle) {
                            C24750yX.A0G(activity, 0);
                            final ProcessLifecycleOwner processLifecycleOwner3 = processLifecycleOwner2;
                            ProcessLifecycleOwner.Api29Impl.registerActivityLifecycleCallbacks(activity, new EmptyActivityLifecycleCallbacks() { // from class: androidx.lifecycle.ProcessLifecycleOwner$attach$1$onActivityPreCreated$1
                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public void onActivityPostResumed(Activity activity2) {
                                    processLifecycleOwner3.activityResumed$lifecycle_process_release();
                                }

                                @Override // android.app.Application.ActivityLifecycleCallbacks
                                public void onActivityPostStarted(Activity activity2) {
                                    ProcessLifecycleOwner processLifecycleOwner4 = processLifecycleOwner3;
                                    int i = processLifecycleOwner4.startedCounter + 1;
                                    processLifecycleOwner4.startedCounter = i;
                                    if (i == 1 && processLifecycleOwner4.stopSent) {
                                        processLifecycleOwner4.registry.handleLifecycleEvent(Lifecycle.Event.ON_START);
                                        processLifecycleOwner4.stopSent = false;
                                    }
                                }
                            });
                        }

                        @Override // androidx.lifecycle.EmptyActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityPaused(Activity activity) {
                            ProcessLifecycleOwner processLifecycleOwner3 = processLifecycleOwner2;
                            int i = processLifecycleOwner3.resumedCounter - 1;
                            processLifecycleOwner3.resumedCounter = i;
                            if (i == 0) {
                                Handler handler = processLifecycleOwner3.handler;
                                if (handler == null) {
                                    C24750yX.A08();
                                    throw C0RU.createAndThrow();
                                }
                                handler.postDelayed(processLifecycleOwner3.delayedPauseRunnable, 700L);
                            }
                        }

                        @Override // androidx.lifecycle.EmptyActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityStopped(Activity activity) {
                            ProcessLifecycleOwner processLifecycleOwner3 = processLifecycleOwner2;
                            int i = processLifecycleOwner3.startedCounter - 1;
                            processLifecycleOwner3.startedCounter = i;
                            if (i == 0 && processLifecycleOwner3.pauseSent) {
                                processLifecycleOwner3.registry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
                                processLifecycleOwner3.stopSent = true;
                            }
                        }
                    });
                    return processLifecycleOwner2;
                }
            }
        }
        C24750yX.A0K(applicationContext, str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C0YF
    public List dependencies() {
        return C17700kr.A00;
    }
}
