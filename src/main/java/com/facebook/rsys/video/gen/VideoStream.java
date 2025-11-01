package com.facebook.rsys.video.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.media.gen.StreamInfo;
import com.facebook.rsys.video.VideoSource;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class VideoStream {
    public static InterfaceC881448s CONVERTER = new C187028r1(84);
    public static long sMcfTypeId;
    public final boolean isFrozen;
    public final boolean isSuppressedByUser;
    public final String streamId;
    public final StreamInfo streamInfo;
    public final int streamState;
    public final VideoSource videoSource;

    public VideoStream(VideoSource videoSource, boolean z, StreamInfo streamInfo, String str, int i, boolean z2) {
        if (videoSource != null) {
            Object objValueOf = Boolean.valueOf(z);
            if (objValueOf == null) {
                C1RM.A00(objValueOf);
            } else if (streamInfo != null) {
                objValueOf = Integer.valueOf(i);
                if (objValueOf != null && (objValueOf = Boolean.valueOf(z2)) != null) {
                    this.videoSource = videoSource;
                    this.isFrozen = z;
                    this.streamInfo = streamInfo;
                    this.streamId = str;
                    this.streamState = i;
                    this.isSuppressedByUser = z2;
                    return;
                }
                C1RM.A00(objValueOf);
            } else {
                C1RM.A00(streamInfo);
            }
        } else {
            C1RM.A00(videoSource);
        }
        throw C0RU.createAndThrow();
    }

    public static native VideoStream createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoStream) {
                VideoStream videoStream = (VideoStream) obj;
                if (this.videoSource.equals(videoStream.videoSource) && this.isFrozen == videoStream.isFrozen && this.streamInfo.equals(videoStream.streamInfo)) {
                    String str = this.streamId;
                    String str2 = videoStream.streamId;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.streamState != videoStream.streamState || this.isSuppressedByUser != videoStream.isSuppressedByUser) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.streamInfo, (AnonymousClass002.A03(this.videoSource, 527) + (this.isFrozen ? 1 : 0)) * 31) + C18P.A05(this.streamId)) * 31) + this.streamState) * 31) + (this.isSuppressedByUser ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoStream{videoSource=");
        sbA0k.append(this.videoSource);
        sbA0k.append(",isFrozen=");
        sbA0k.append(this.isFrozen);
        sbA0k.append(",streamInfo=");
        sbA0k.append(this.streamInfo);
        sbA0k.append(",streamId=");
        sbA0k.append(this.streamId);
        sbA0k.append(",streamState=");
        sbA0k.append(this.streamState);
        sbA0k.append(",isSuppressedByUser=");
        return AbstractC165647oU.A0c(sbA0k, this.isSuppressedByUser);
    }
}
