package com.facebook.perf.background;

import android.app.Activity;
import android.app.Application;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C0KG;
import p000X.C0KI;
import p000X.C17P;
import p000X.C18960nH;
import p000X.C24620yF;
import p000X.C24750yX;
import p000X.InterfaceC19400o0;
import p000X.InterfaceC24590yC;

/* loaded from: classes.dex */
public final class BackgroundStartupDetector {
    public static final int ACTIVITY_CREATE_QUEUE_DRAINED = 49182;
    public static final int ACTIVITY_REDIRECT_LAUNCH_TIMEOUT_MS = 200;
    public static final int COLDSTART_QUEUE_DRAINED = 49181;
    public static volatile int _coldStartMode = 0;
    public static volatile InterfaceC24590yC abandonedActivityStartListener = null;
    public static volatile BackgroundStartupDetector backgroundStartupDetector = null;
    public static volatile int backgroundedCount = 0;
    public static boolean isActivityStackStart = false;
    public static C0KG isBackgroundListener = null;
    public static volatile Boolean isBackgroundState = null;
    public static volatile boolean isBackgroundedNotYetResumed = true;
    public static InterfaceC19400o0 reliabilityListener;
    public static String tag;
    public int activitiesStartedSinceLastColdStartQueueDrain;
    public boolean activityIsRecreating;
    public final BackgroundStartupDetector$activityLifecycleCallbacks$1 activityLifecycleCallbacks;
    public boolean activityQueueAlreadyDrained;
    public int activityResumeCount;
    public int activityStartCount;
    public boolean anyActivityCreated;
    public final int coldStartQueueDrainMessageCount;
    public final C17P handler;
    public boolean isColdStartQueueDrained;
    public int sentMessageCount;
    public boolean wasInconclusiveColdStart;
    public static final C24620yF Companion = new C24620yF();
    public static final CopyOnWriteArraySet listeners = new CopyOnWriteArraySet();
    public static ArrayList getColdStartModeCallbacks = AnonymousClass001.A0t();

    public static final void onActivityCreated(Activity activity) {
        C24750yX.A0G(activity, 0);
        BackgroundStartupDetector backgroundStartupDetector2 = backgroundStartupDetector;
        if (backgroundStartupDetector2 != null) {
            backgroundStartupDetector2.activityLifecycleCallbacks.onActivityCreated(activity, null);
        }
    }

    public static final void onBeforeActivityInstantiated(String str) {
        C24750yX.A0G(str, 0);
        BackgroundStartupDetector backgroundStartupDetector2 = backgroundStartupDetector;
        if (backgroundStartupDetector2 != null) {
            backgroundStartupDetector2.activityCreateInternal(str);
        }
    }

    public static final void removeListener(InterfaceC19400o0 interfaceC19400o0) {
        C24750yX.A0G(interfaceC19400o0, 0);
        listeners.remove(interfaceC19400o0);
    }

    public static final void resetReliabilityListener() {
        reliabilityListener = null;
    }

    public final void activityCreateInternal(String str) {
        boolean z = this.anyActivityCreated;
        this.activityIsRecreating = false;
        if (!z) {
            this.anyActivityCreated = true;
            if (!this.isColdStartQueueDrained) {
                Companion.A03(4);
            }
        }
        if (this.activityStartCount == 0) {
            C24620yF.A01(false);
            this.activityQueueAlreadyDrained = false;
            this.handler.removeMessages(ACTIVITY_CREATE_QUEUE_DRAINED);
            this.handler.sendEmptyMessage(ACTIVITY_CREATE_QUEUE_DRAINED);
        }
    }

    public static final void addListener(InterfaceC19400o0 interfaceC19400o0) {
        Companion.A06(interfaceC19400o0);
    }

    public static final int getBackgroundedCount() {
        return backgroundedCount;
    }

    public static final void getColdStartMode(C0KI c0ki) {
        Companion.A04(c0ki);
    }

    public final void handleActivityCreateQueueDrained() {
        if (!this.activityQueueAlreadyDrained) {
            this.activityQueueAlreadyDrained = true;
            C17P c17p = this.handler;
            c17p.sendMessageDelayed(Message.obtain(c17p, ACTIVITY_CREATE_QUEUE_DRAINED), 200L);
        } else if (this.activityStartCount == 0 && this.activityResumeCount == 0 && !this.activityIsRecreating) {
            C18960nH.A0F(tag, "ActivityCreateQueue drained. Activity likely self-finished or redirected to another process.");
            C24620yF.A01(true);
            backgroundedCount++;
        }
    }

    public final void handleColdStartQueueDrained() {
        if (this.sentMessageCount < this.coldStartQueueDrainMessageCount && !this.anyActivityCreated) {
            this.handler.sendEmptyMessage(COLDSTART_QUEUE_DRAINED);
            this.sentMessageCount++;
            return;
        }
        if (!this.isColdStartQueueDrained) {
            this.isColdStartQueueDrained = true;
            isActivityStackStart = this.activitiesStartedSinceLastColdStartQueueDrain > 1;
            this.activitiesStartedSinceLastColdStartQueueDrain = 0;
        }
        if (!this.anyActivityCreated) {
            Companion.A03(this.wasInconclusiveColdStart ? 2 : 1);
            C24620yF.A01(true);
        } else {
            if (this.activityResumeCount > 0) {
                Companion.A03(this.wasInconclusiveColdStart ? 4 : 3);
                return;
            }
            this.anyActivityCreated = false;
            this.wasInconclusiveColdStart = true;
            C17P c17p = this.handler;
            c17p.sendMessageDelayed(Message.obtain(c17p, COLDSTART_QUEUE_DRAINED), 200L);
        }
    }

    public static final void initializeForTest(BackgroundStartupDetector backgroundStartupDetector2) {
        backgroundStartupDetector = backgroundStartupDetector2;
        _coldStartMode = 0;
        backgroundedCount = 0;
        synchronized (BackgroundStartupDetector.class) {
            getColdStartModeCallbacks = AnonymousClass001.A0t();
        }
        listeners.clear();
    }

    public static final boolean isActivityStackStart() {
        return isActivityStackStart;
    }

    public static final boolean isBackground() {
        return Companion.A07();
    }

    public static final Boolean isBackgroundState() {
        return isBackgroundState;
    }

    public static final boolean isBackgroundedNotYetResumed() {
        return isBackgroundedNotYetResumed;
    }

    public static final boolean isInstalled() {
        return backgroundStartupDetector != null;
    }

    public static final void setActivityIsRecreating() {
        BackgroundStartupDetector backgroundStartupDetector2 = backgroundStartupDetector;
        if (backgroundStartupDetector2 != null) {
            backgroundStartupDetector2.activityIsRecreating = true;
        }
    }

    public static final void setIsBackgroundListener(C0KG c0kg) {
        Companion.A05(c0kg);
    }

    public static final synchronized void setReliabilityListener(InterfaceC19400o0 interfaceC19400o0) {
        synchronized (Companion) {
            C24750yX.A0G(interfaceC19400o0, 0);
            if (reliabilityListener != null) {
                throw AnonymousClass001.A0q("Only one reliability listener is supported at this time.");
            }
            reliabilityListener = interfaceC19400o0;
            interfaceC19400o0.Bw9(_coldStartMode, C24620yF.A02(_coldStartMode));
            interfaceC19400o0.CA9(isBackgroundState);
        }
    }

    public static final boolean wasForegroundColdStart() {
        return C24620yF.A02(_coldStartMode);
    }

    public /* synthetic */ BackgroundStartupDetector(Looper looper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(looper, i);
    }

    public static final BackgroundStartupDetector installFromApplicationOnCreate(Application application, boolean z, boolean z2) {
        return C24620yF.A00(application, z, z2);
    }

    public static final void setAbandonedActivityStartListener(InterfaceC24590yC interfaceC24590yC) {
        abandonedActivityStartListener = interfaceC24590yC;
    }

    public BackgroundStartupDetector(Looper looper, int i) {
        this.coldStartQueueDrainMessageCount = i;
        this.sentMessageCount = 1;
        this.handler = new C17P(looper, this, 1);
        this.activityLifecycleCallbacks = new BackgroundStartupDetector$activityLifecycleCallbacks$1(this);
    }

    public static final int getColdStartMode() {
        return _coldStartMode;
    }

    public static final BackgroundStartupDetector installFromApplicationOnCreate(Application application) {
        C24750yX.A0G(application, 0);
        return C24620yF.A00(application, false, false);
    }

    public static final BackgroundStartupDetector installFromApplicationOnCreate(Application application, boolean z) {
        C24750yX.A0G(application, 0);
        return C24620yF.A00(application, z, false);
    }
}
