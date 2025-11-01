package com.facebook.rsys.heracryptocontextfactory.gen;

import p000X.C0RU;

/* loaded from: classes11.dex */
public abstract class IdentityStoreProxyCallbacks {
    public IdentityStoreProxyCallbacks() {
        throw C0RU.createAndThrow();
    }

    public abstract int getLocalDeviceId();

    public abstract IdentityKey getLocalPrivatePublicIdentityKey();

    public abstract PublicKeyHolder getRemotePublicIdentityKey(long j, int i);

    public abstract int saveRemotePublicIdentityKey(long j, int i, PublicKeyHolder publicKeyHolder);
}
