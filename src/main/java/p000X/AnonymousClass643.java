package p000X;

import android.app.Activity;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.643 */
/* loaded from: classes4.dex */
public final class AnonymousClass643 {
    public static final Map A07 = new HashMap();
    public volatile C22488AmS A06;
    public final AtomicInteger A05 = new AtomicInteger(27);
    public final C273418w A03 = C273518x.A00(16494);
    public final C273418w A01 = C273518x.A00(66111);
    public final C273418w A04 = C273518x.A00(16604);
    public final AtomicBoolean A02 = new AtomicBoolean(false);
    public final C273418w A00 = C273518x.A00(65750);

    public static final StartupStateMachine A00(AnonymousClass643 anonymousClass643) {
        return (StartupStateMachine) anonymousClass643.A04.A00.get();
    }

    public static final QuickPerformanceLogger A01(AnonymousClass643 anonymousClass643) {
        return (QuickPerformanceLogger) anonymousClass643.A03.A00.get();
    }

    public static final void A02(AnonymousClass643 anonymousClass643) {
        StartupStateMachine startupStateMachineA00 = A00(anonymousClass643);
        synchronized (startupStateMachineA00) {
            startupStateMachineA00.A01 = 3;
        }
        A00(anonymousClass643).A01();
        A00(anonymousClass643).A02();
    }

    public final synchronized void A03() {
        int i;
        if (!A01(this).isMarkerOn(5510782)) {
            C18960nH.A0E("PeopleMontageTrayRenderTTILogger", "leftSurface called before starting marker");
        } else if (A01(this).isMarkerOn(5510782)) {
            A01(this).markerAnnotate(5510782, "cancel_reason", "left_surface");
            C22488AmS c22488AmS = this.A06;
            if (c22488AmS != null) {
                synchronized (c22488AmS) {
                    i = c22488AmS.A00;
                }
            } else {
                i = 0;
            }
            A01(this).markerAnnotate(5510782, AbstractC22351AkC.A00(767), i);
            A01(this).markerEnd(5510782, (short) 4);
            this.A02.set(false);
        } else {
            C18960nH.A0G("PeopleMontageTrayRenderTTILogger", "markTraceEndingCancel called before starting marker");
        }
    }

    public final synchronized void A04(int i, int i2) {
        if (A01(this).isMarkerOn(5510782)) {
            A01(this).markerAnnotate(5510782, "bucket_count", i);
            A01(this).markerAnnotate(5510782, "unread_bucket_count", i2);
            A01(this).markerPoint(5510782, "stories_loaded", C273418w.A01(this.A00), TimeUnit.MILLISECONDS);
        } else {
            C18960nH.A0E("PeopleMontageTrayRenderTTILogger", "markMontageLoaded called before starting marker");
        }
    }

    public final synchronized void A05(Activity activity, String str, int i) {
        if (A01(this).isMarkerOn(5510782)) {
            A01(this).markerAnnotate(5510782, "failure_reason", "overlapped");
            A01(this).markerEnd(5510782, (short) 4);
        }
        A01(this).markerStart(5510782);
        A01(this).markerAnnotate(5510782, "launch_type", A00(this).A03() ? "COLD_START" : A00(this).A05() ? "WARM_START" : "HOT_START");
        A01(this).markerAnnotate(5510782, "launch_source", activity != null ? "from_app" : "chat_heads");
        A01(this).markerAnnotate(5510782, "display_surface", str);
        A01(this).markerAnnotate(5510782, "tray_image_max_count_to_load", i);
        A01(this).markerAnnotate(5510782, "msys_enabled_stories_tab", true);
        this.A02.set(false);
        AnonymousClass546 anonymousClass546 = (AnonymousClass546) this.A01.A00.get();
        this.A05.addAndGet(1);
        C22488AmS c22488AmS = new C22488AmS(this, anonymousClass546, i);
        anonymousClass546.A00.A02(c22488AmS);
        this.A06 = c22488AmS;
    }

    public final synchronized void A06(String str) {
        if (A01(this).isMarkerOn(5510782)) {
            QuickPerformanceLogger quickPerformanceLoggerA01 = A01(this);
            if (str == null) {
                str = "Unknown";
            }
            quickPerformanceLoggerA01.markerAnnotate(5510782, "failure_reason", str);
            A01(this).markerEnd(5510782, (short) 3);
        } else {
            C18960nH.A0G("PeopleMontageTrayRenderTTILogger", "markTraceEndingFail called before starting marker");
        }
    }

    public final synchronized void A07(boolean z) {
        if (A01(this).isMarkerOn(5510782)) {
            A01(this).markerPoint(5510782, "stories_load_start", C273418w.A01(this.A00), TimeUnit.MILLISECONDS);
            A01(this).markerAnnotate(5510782, "first_load", z);
        } else {
            C18960nH.A0E("PeopleMontageTrayRenderTTILogger", "markMontageLoaded called before starting marker");
        }
    }

    public final synchronized void A08(boolean z) {
        if (A01(this).isMarkerOn(5510782)) {
            AtomicBoolean atomicBoolean = this.A02;
            if (atomicBoolean.get()) {
                C18960nH.A0E("PeopleMontageTrayRenderTTILogger", "markPrefetchAnnotation called though annotation is already set");
            } else {
                A01(this).markerAnnotate(5510782, "data_already_prefetched", z);
                atomicBoolean.set(true);
            }
        } else {
            C18960nH.A0E("PeopleMontageTrayRenderTTILogger", "markPrefetchAnnotation called before starting marker");
        }
    }
}
