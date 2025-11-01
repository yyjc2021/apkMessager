package com.facebook.wearable.common.comms.hera.shared.lifecycle;

/* loaded from: classes10.dex */
public interface ILifecycleObserver {

    /* loaded from: classes9.dex */
    public interface LifecycleListener {
        String getTAG();

        void onAppBackgrounded();

        void onAppForegrounded();
    }

    void addLifecycleListener(LifecycleListener lifecycleListener);

    boolean attach();

    boolean detach();

    boolean isAppBackgrounded();

    void removeLifecycleListener(LifecycleListener lifecycleListener);
}
