package com.facebook.rsys.videoeffect.gen;

import p000X.C0RU;

/* loaded from: classes10.dex */
public abstract class VideoEffectLoggingProxy {
    public VideoEffectLoggingProxy() {
        throw C0RU.createAndThrow();
    }

    public abstract String avatarTypeForEffectId(long j);

    public abstract void logCallConnected();

    public abstract void setLoggingApi(VideoEffectLoggingApi videoEffectLoggingApi);

    public abstract boolean shouldDisableAvatarLoggingForEncryptedCalls();
}
