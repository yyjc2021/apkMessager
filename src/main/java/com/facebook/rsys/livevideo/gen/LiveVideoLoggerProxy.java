package com.facebook.rsys.livevideo.gen;

import p000X.C0RU;

/* loaded from: classes10.dex */
public abstract class LiveVideoLoggerProxy {
    public LiveVideoLoggerProxy() {
        throw C0RU.createAndThrow();
    }

    public abstract void onCallingCancelCreatedNotStartedBroadcastMsysSp();

    public abstract void onCallingCreateBroadcastMsysSp();

    public abstract void onCallingEndBroadcastMsysSp();

    public abstract void onCallingStartBroadcastMsysSp();

    public abstract void onRoomsBroadcastDataResultLoadedFailure(Long l);

    public abstract void onRoomsBroadcastDataResultLoadedSuccess();
}
