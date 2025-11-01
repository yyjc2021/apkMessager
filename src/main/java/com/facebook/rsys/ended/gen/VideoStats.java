package com.facebook.rsys.ended.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C187028r1;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class VideoStats {
    public static InterfaceC881448s CONVERTER = new C187028r1(46);
    public static long sMcfTypeId;
    public final Long total1080phdDurationMs;
    public final Long total720phdDurationMs;
    public final Long totalDurationMs;

    public VideoStats(Long l, Long l2, Long l3) {
        this.totalDurationMs = l;
        this.total720phdDurationMs = l2;
        this.total1080phdDurationMs = l3;
    }

    public static native VideoStats createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoStats) {
                VideoStats videoStats = (VideoStats) obj;
                Long l = this.totalDurationMs;
                Long l2 = videoStats.totalDurationMs;
                if (l != null ? l.equals(l2) : l2 == null) {
                    Long l3 = this.total720phdDurationMs;
                    Long l4 = videoStats.total720phdDurationMs;
                    if (l3 == null) {
                        if (l4 != null) {
                            return false;
                        }
                    } else if (l3.equals(l4)) {
                    }
                    Long l5 = this.total1080phdDurationMs;
                    Long l6 = videoStats.total1080phdDurationMs;
                    if (l5 == null) {
                        if (l6 != null) {
                            return false;
                        }
                    } else if (l5.equals(l6)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + AnonymousClass001.A00(this.totalDurationMs)) * 31) + AnonymousClass001.A00(this.total720phdDurationMs)) * 31) + AbstractC93734aB.A02(this.total1080phdDurationMs);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoStats{totalDurationMs=");
        sbA0k.append(this.totalDurationMs);
        sbA0k.append(",total720phdDurationMs=");
        sbA0k.append(this.total720phdDurationMs);
        sbA0k.append(",total1080phdDurationMs=");
        return AbstractC165637oT.A0v(this.total1080phdDurationMs, sbA0k);
    }
}
