package org.webrtc;

/* loaded from: classes7.dex */
public abstract class MediaSource {

    public enum State {
        INITIALIZING,
        LIVE,
        ENDED,
        MUTED
    }

    public static native State nativeGetState(long j);
}
