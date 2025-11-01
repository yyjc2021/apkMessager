package com.facebook.rsys.screenshare.gen;

import com.facebook.rsys.audio.frame.gen.AudioFrame;
import p000X.C0RU;

/* loaded from: classes5.dex */
public abstract class ScreenShareAudioProxy {
    public ScreenShareAudioProxy() {
        throw C0RU.createAndThrow();
    }

    public abstract void didReceiveAudioData(AudioFrame audioFrame);
}
