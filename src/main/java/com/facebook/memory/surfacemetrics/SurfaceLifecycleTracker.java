package com.facebook.memory.surfacemetrics;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC12040Wu;
import p000X.AnonymousClass001;
import p000X.C0X0;
import p000X.C3Ce;
import p000X.C5f0;

/* loaded from: classes4.dex */
public final class SurfaceLifecycleTracker extends AbstractC12040Wu implements Application.ActivityLifecycleCallbacks {
    public static final AtomicInteger A06 = new AtomicInteger(1);
    public final Set A05 = AnonymousClass001.A0x();
    public final Map A02 = new WeakHashMap();
    public final Map A03 = new WeakHashMap();
    public final Map A04 = new WeakHashMap();
    public final Object A01 = new Object();
    public C3Ce A00 = null;

    private void A00(Set set) {
        int i;
        Integer numValueOf;
        synchronized (set) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                C3Ce c3Ce = (C3Ce) it.next();
                if (c3Ce != null) {
                    Set<C5f0> set2 = this.A05;
                    synchronized (set2) {
                        for (C5f0 c5f0 : set2) {
                            HashSet hashSet = c5f0.A03;
                            synchronized (hashSet) {
                                try {
                                    i = c3Ce.A00;
                                    numValueOf = Integer.valueOf(i);
                                    hashSet.remove(numValueOf);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            QuickPerformanceLogger quickPerformanceLogger = c5f0.A01;
                            quickPerformanceLogger.markerPoint(21379434, i, "destroy_surface");
                            quickPerformanceLogger.markerEnd(21379434, i, (short) 2);
                            HashMap map = c5f0.A02;
                            synchronized (map) {
                                try {
                                    map.remove(numValueOf);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }
                }
                it.remove();
            }
        }
    }

    @Override // p000X.AbstractC12040Wu
    public void A0C(Fragment fragment, C0X0 c0x0) {
        Map map = this.A04;
        synchronized (map) {
            Set set = (Set) map.remove(fragment);
            if (set == null) {
                map.remove(fragment);
            } else {
                A00(set);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Map map = this.A02;
        synchronized (map) {
            if (!map.containsKey(activity)) {
                map.put(activity, Collections.newSetFromMap(new WeakHashMap()));
                if (activity instanceof FragmentActivity) {
                    ((FragmentActivity) activity).BH4().A1I(this, true);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Map map = this.A03;
        synchronized (map) {
            Set set = (Set) map.remove(activity);
            if (set == null) {
                map.remove(activity);
            } else {
                A00(set);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreSaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStopped(Activity activity) {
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
