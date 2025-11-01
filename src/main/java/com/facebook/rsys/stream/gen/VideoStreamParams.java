package com.facebook.rsys.stream.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.media.gen.StreamInfo;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class VideoStreamParams {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(78);
    public static long sMcfTypeId;
    public final int preferredCodec;
    public final StreamCallbacks streamCallbacks;
    public final int syncGroup;
    public final StreamInfo videoStreamInfo;

    public VideoStreamParams(StreamInfo streamInfo, int i, int i2, StreamCallbacks streamCallbacks) {
        AbstractC165627oS.A1Q(streamInfo, i);
        C1RM.A00(Integer.valueOf(i2));
        this.videoStreamInfo = streamInfo;
        this.syncGroup = i;
        this.preferredCodec = i2;
        this.streamCallbacks = streamCallbacks;
    }

    public static native VideoStreamParams createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoStreamParams) {
                VideoStreamParams videoStreamParams = (VideoStreamParams) obj;
                if (this.videoStreamInfo.equals(videoStreamParams.videoStreamInfo) && this.syncGroup == videoStreamParams.syncGroup && this.preferredCodec == videoStreamParams.preferredCodec) {
                    StreamCallbacks streamCallbacks = this.streamCallbacks;
                    StreamCallbacks streamCallbacks2 = videoStreamParams.streamCallbacks;
                    if (streamCallbacks != null ? !streamCallbacks.equals(streamCallbacks2) : streamCallbacks2 != null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.videoStreamInfo, 527) + this.syncGroup) * 31) + this.preferredCodec) * 31) + AnonymousClass001.A00(this.streamCallbacks);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoStreamParams{videoStreamInfo=");
        sbA0k.append(this.videoStreamInfo);
        sbA0k.append(",syncGroup=");
        sbA0k.append(this.syncGroup);
        sbA0k.append(",preferredCodec=");
        sbA0k.append(this.preferredCodec);
        sbA0k.append(",streamCallbacks=");
        return AbstractC165637oT.A0v(this.streamCallbacks, sbA0k);
    }
}
