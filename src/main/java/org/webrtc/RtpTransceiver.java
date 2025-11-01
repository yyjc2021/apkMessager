package org.webrtc;

import java.util.Collections;
import java.util.List;
import org.webrtc.MediaStreamTrack;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public abstract class RtpTransceiver {

    public enum RtpTransceiverDirection {
        SEND_RECV(0),
        SEND_ONLY(1),
        RECV_ONLY(2),
        INACTIVE(3),
        STOPPED(4);

        public final int nativeIndex;

        RtpTransceiverDirection(int i) {
            this.nativeIndex = i;
        }
    }

    public final class RtpTransceiverInit {
        public final RtpTransceiverDirection direction;
        public final List sendEncodings;
        public final List streamIds;

        public RtpTransceiverInit() {
            RtpTransceiverDirection rtpTransceiverDirection = RtpTransceiverDirection.SEND_RECV;
            List listEmptyList = Collections.emptyList();
            List listEmptyList2 = Collections.emptyList();
            this.direction = rtpTransceiverDirection;
            this.streamIds = AnonymousClass001.A0v(listEmptyList);
            this.sendEncodings = AnonymousClass001.A0v(listEmptyList2);
        }
    }

    public static native RtpTransceiverDirection nativeCurrentDirection(long j);

    public static native RtpTransceiverDirection nativeDirection(long j);

    public static native MediaStreamTrack.MediaType nativeGetMediaType(long j);

    public static native String nativeGetMid(long j);

    public static native RtpReceiver nativeGetReceiver(long j);

    public static native RtpSender nativeGetSender(long j);

    public static native RtcError nativeSetCodecPreferences(long j, List list);

    public static native boolean nativeSetDirection(long j, RtpTransceiverDirection rtpTransceiverDirection);

    public static native void nativeStopInternal(long j);

    public static native void nativeStopStandard(long j);

    public static native boolean nativeStopped(long j);
}
