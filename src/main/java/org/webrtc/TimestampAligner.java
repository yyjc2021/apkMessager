package org.webrtc;

/* loaded from: classes11.dex */
public class TimestampAligner {
    public TimestampAligner() {
        nativeCreateTimestampAligner();
    }

    public static native long nativeCreateTimestampAligner();

    public static native void nativeReleaseTimestampAligner(long j);

    public static native long nativeRtcTimeNanos();

    public static native long nativeTranslateTimestamp(long j, long j2);
}
