package com.facebook.wearable.common.comms.hera.shared.lifecycle.impl;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class HeraLifecycleObserver implements ILifecycleObserver {
    public static final String TAG = "Hera:LifecycleObserver";
    public static boolean isAppBackgrounded;
    public static final HeraLifecycleObserver INSTANCE = new HeraLifecycleObserver();
    public static final DefaultLifecycleObserver observer = new DefaultLifecycleObserver() { // from class: com.facebook.wearable.common.comms.hera.shared.lifecycle.impl.HeraLifecycleObserver$observer$1
        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStart(LifecycleOwner lifecycleOwner) {
            HeraLifecycleObserver.isAppBackgrounded = false;
            Iterator itA10 = AnonymousClass001.A10(HeraLifecycleObserver.listeners);
            while (itA10.hasNext()) {
                ((ILifecycleObserver.LifecycleListener) ((Map.Entry) itA10.next()).getValue()).onAppForegrounded();
            }
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStop(LifecycleOwner lifecycleOwner) {
            HeraLifecycleObserver.isAppBackgrounded = true;
            Iterator itA10 = AnonymousClass001.A10(HeraLifecycleObserver.listeners);
            while (itA10.hasNext()) {
                ((ILifecycleObserver.LifecycleListener) C18P.A0g(itA10)).onAppBackgrounded();
            }
        }
    };
    public static final HashMap listeners = AnonymousClass001.A0w();

    private final boolean runOnMainThread(final Function0 function0) {
        return AnonymousClass001.A09().post(new Runnable() { // from class: com.facebook.wearable.common.comms.hera.shared.lifecycle.impl.HeraLifecycleObserver.runOnMainThread.1
            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver
    public void addLifecycleListener(ILifecycleObserver.LifecycleListener lifecycleListener) {
        C24750yX.A0G(lifecycleListener, 0);
        listeners.put(lifecycleListener.getTAG(), lifecycleListener);
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver
    public boolean attach() {
        return runOnMainThread(C03411.INSTANCE);
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver
    public boolean detach() {
        return runOnMainThread(C03421.INSTANCE);
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver
    public boolean isAppBackgrounded() {
        return isAppBackgrounded;
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver
    public void removeLifecycleListener(ILifecycleObserver.LifecycleListener lifecycleListener) {
        if (lifecycleListener == null) {
            listeners.clear();
        } else {
            listeners.remove(lifecycleListener.getTAG());
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.lifecycle.impl.HeraLifecycleObserver$attach$1 */
    public final class C03411 extends C0RQ implements Function0 {
        public static final C03411 INSTANCE = new C03411();

        public C03411() {
            super(0);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m584invoke() {
            ProcessLifecycleOwner.newInstance.getLifecycle().addObserver(HeraLifecycleObserver.observer);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m584invoke();
            return C0Es.A00;
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.lifecycle.impl.HeraLifecycleObserver$detach$1 */
    public final class C03421 extends C0RQ implements Function0 {
        public static final C03421 INSTANCE = new C03421();

        public C03421() {
            super(0);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m585invoke() {
            ProcessLifecycleOwner.newInstance.getLifecycle().removeObserver(HeraLifecycleObserver.observer);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m585invoke();
            return C0Es.A00;
        }
    }
}
