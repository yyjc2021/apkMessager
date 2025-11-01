package com.facebook.rsys.ended.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class VideoQuality {
    public static InterfaceC881448s CONVERTER = new C187028r1(45);
    public static long sMcfTypeId;
    public final VideoStats receiverVideoQuality;
    public final VideoStats senderVideoQuality;

    public VideoQuality(VideoStats videoStats, VideoStats videoStats2) {
        if (videoStats == null) {
            C1RM.A00(videoStats);
        } else {
            if (videoStats2 != null) {
                this.senderVideoQuality = videoStats;
                this.receiverVideoQuality = videoStats2;
                return;
            }
            C1RM.A00(videoStats2);
        }
        throw C0RU.createAndThrow();
    }

    public static native VideoQuality createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoQuality) {
                VideoQuality videoQuality = (VideoQuality) obj;
                if (!this.senderVideoQuality.equals(videoQuality.senderVideoQuality) || !this.receiverVideoQuality.equals(videoQuality.receiverVideoQuality)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.receiverVideoQuality, AnonymousClass002.A03(this.senderVideoQuality, 527));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoQuality{senderVideoQuality=");
        sbA0k.append(this.senderVideoQuality);
        sbA0k.append(",receiverVideoQuality=");
        return AbstractC165637oT.A0v(this.receiverVideoQuality, sbA0k);
    }
}
