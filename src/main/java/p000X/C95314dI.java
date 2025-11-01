package p000X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.4dI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95314dI implements DefaultLifecycleObserver {
    public static final C95314dI A00 = new C95314dI();
    public static final AtomicReference A02 = new AtomicReference(null);
    public static final AtomicBoolean A01 = AbstractC93744aC.A10();

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        try {
            final M4AScreenTimeSyncAppJob m4AScreenTimeSyncAppJob = (M4AScreenTimeSyncAppJob) A02.get();
            if (m4AScreenTimeSyncAppJob != null) {
                ((ScheduledExecutorService) m4AScreenTimeSyncAppJob.A00.A00.get()).execute(new Runnable() { // from class: X.4kU
                    public static final String __redex_internal_original_name = "ScreenTimeAppJob$onPause$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        M4AScreenTimeSyncAppJob m4AScreenTimeSyncAppJob2 = m4AScreenTimeSyncAppJob;
                        C95444dW c95444dWA04 = m4AScreenTimeSyncAppJob2.A04();
                        if (c95444dWA04 != null) {
                            M4AScreenTimeSyncAppJob.A02(c95444dWA04, false, true);
                            M4AScreenTimeSyncAppJob.A01(c95444dWA04, m4AScreenTimeSyncAppJob2);
                            m4AScreenTimeSyncAppJob2.A06(c95444dWA04);
                            m4AScreenTimeSyncAppJob2.A07(c95444dWA04, "BACKGROUND");
                        }
                    }
                });
            }
        } catch (Exception e) {
            C18960nH.A0H("ScreenTimeProcessLifecycleObserver", "onPause", e);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        try {
            final M4AScreenTimeSyncAppJob m4AScreenTimeSyncAppJob = (M4AScreenTimeSyncAppJob) A02.get();
            if (m4AScreenTimeSyncAppJob != null) {
                ((ScheduledExecutorService) m4AScreenTimeSyncAppJob.A00.A00.get()).execute(new Runnable() { // from class: X.4dU
                    public static final String __redex_internal_original_name = "ScreenTimeAppJob$onResume$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        M4AScreenTimeSyncAppJob m4AScreenTimeSyncAppJob2 = m4AScreenTimeSyncAppJob;
                        C95444dW c95444dWA04 = m4AScreenTimeSyncAppJob2.A04();
                        if (c95444dWA04 != null) {
                            M4AScreenTimeSyncAppJob.A02(c95444dWA04, true, true);
                            M4AScreenTimeSyncAppJob.A01(c95444dWA04, m4AScreenTimeSyncAppJob2);
                            m4AScreenTimeSyncAppJob2.A06(c95444dWA04);
                            C95624dp c95624dpA00 = c95444dWA04.A00();
                            if (c95624dpA00 == null || !c95624dpA00.A04) {
                                m4AScreenTimeSyncAppJob2.A07(c95444dWA04, "FOREGROUND");
                            }
                        }
                    }
                });
            }
        } catch (Exception e) {
            C18960nH.A0H("ScreenTimeProcessLifecycleObserver", "onResume", e);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }
}
