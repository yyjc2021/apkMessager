package com.facebook.rsys.cowatch.gen;

import p000X.C0RU;

/* loaded from: classes8.dex */
public abstract class CowatchPlayerProxy {
    public CowatchPlayerProxy() {
        throw C0RU.createAndThrow();
    }

    public abstract CowatchPlayerApi getApi();

    public abstract boolean isE2eeCowatchEnabled();

    public abstract void setApi(CowatchPlayerApi cowatchPlayerApi);

    public abstract boolean shouldSubscribeBeforeConnect();
}
