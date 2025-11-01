package com.facebook.rsys.mediastats.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C187028r1;
import p000X.C18P;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class VideoStreamStats {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(56);
    public static long sMcfTypeId;
    public final Long avSyncAbsMS;
    public final Float bitrateKbps;
    public final Long bytesReceived;
    public final Long bytesSent;
    public final String codec;
    public final Long e2eDelayMS;
    public final Long estimatedPlayoutTimestampMS;
    public final Long fecPacketsReceived;
    public final Integer frameHeight;
    public final Integer frameWidth;
    public final Long framesDecoded;
    public final Float framesDecodedPerSecond;
    public final Long framesEncoded;
    public final Float framesEncodedPerSecond;
    public final Long jitterMS;
    public final Long nackCount;
    public final Long packetsLost;
    public final Long packetsReceived;
    public final String qualityLimitationReason;
    public final Long retransmittedPacketsSent;
    public final String ssrc;
    public final Float targetBitrateKbps;
    public final Float totalEncodeTime;

    public VideoStreamStats(String str, Integer num, Integer num2, Float f, Long l, Long l2, Long l3, Long l4, Float f2, Long l5, Float f3, String str2, Long l6, Long l7, Long l8, Long l9, Long l10, Long l11, Float f4, Float f5, Long l12, Long l13, String str3) {
        this.ssrc = str;
        this.frameWidth = num;
        this.frameHeight = num2;
        this.bitrateKbps = f;
        this.bytesSent = l;
        this.bytesReceived = l2;
        this.retransmittedPacketsSent = l3;
        this.framesEncoded = l4;
        this.framesEncodedPerSecond = f2;
        this.framesDecoded = l5;
        this.framesDecodedPerSecond = f3;
        this.codec = str2;
        this.e2eDelayMS = l6;
        this.nackCount = l7;
        this.jitterMS = l8;
        this.packetsReceived = l9;
        this.packetsLost = l10;
        this.fecPacketsReceived = l11;
        this.totalEncodeTime = f4;
        this.targetBitrateKbps = f5;
        this.estimatedPlayoutTimestampMS = l12;
        this.avSyncAbsMS = l13;
        this.qualityLimitationReason = str3;
    }

    public static native VideoStreamStats createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoStreamStats) {
                VideoStreamStats videoStreamStats = (VideoStreamStats) obj;
                String str = this.ssrc;
                String str2 = videoStreamStats.ssrc;
                if (str != null ? str.equals(str2) : str2 == null) {
                    Integer num = this.frameWidth;
                    Integer num2 = videoStreamStats.frameWidth;
                    if (num == null) {
                        if (num2 != null) {
                            return false;
                        }
                    } else if (num.equals(num2)) {
                    }
                    Integer num3 = this.frameHeight;
                    Integer num4 = videoStreamStats.frameHeight;
                    if (num3 == null) {
                        if (num4 != null) {
                            return false;
                        }
                    } else if (num3.equals(num4)) {
                    }
                    Float f = this.bitrateKbps;
                    Float f2 = videoStreamStats.bitrateKbps;
                    if (f == null) {
                        if (f2 != null) {
                            return false;
                        }
                    } else if (f.equals(f2)) {
                    }
                    Long l = this.bytesSent;
                    Long l2 = videoStreamStats.bytesSent;
                    if (l == null) {
                        if (l2 != null) {
                            return false;
                        }
                    } else if (l.equals(l2)) {
                    }
                    Long l3 = this.bytesReceived;
                    Long l4 = videoStreamStats.bytesReceived;
                    if (l3 == null) {
                        if (l4 != null) {
                            return false;
                        }
                    } else if (l3.equals(l4)) {
                    }
                    Long l5 = this.retransmittedPacketsSent;
                    Long l6 = videoStreamStats.retransmittedPacketsSent;
                    if (l5 == null) {
                        if (l6 != null) {
                            return false;
                        }
                    } else if (l5.equals(l6)) {
                    }
                    Long l7 = this.framesEncoded;
                    Long l8 = videoStreamStats.framesEncoded;
                    if (l7 == null) {
                        if (l8 != null) {
                            return false;
                        }
                    } else if (l7.equals(l8)) {
                    }
                    Float f3 = this.framesEncodedPerSecond;
                    Float f4 = videoStreamStats.framesEncodedPerSecond;
                    if (f3 == null) {
                        if (f4 != null) {
                            return false;
                        }
                    } else if (f3.equals(f4)) {
                    }
                    Long l9 = this.framesDecoded;
                    Long l10 = videoStreamStats.framesDecoded;
                    if (l9 == null) {
                        if (l10 != null) {
                            return false;
                        }
                    } else if (l9.equals(l10)) {
                    }
                    Float f5 = this.framesDecodedPerSecond;
                    Float f6 = videoStreamStats.framesDecodedPerSecond;
                    if (f5 == null) {
                        if (f6 != null) {
                            return false;
                        }
                    } else if (f5.equals(f6)) {
                    }
                    String str3 = this.codec;
                    String str4 = videoStreamStats.codec;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    Long l11 = this.e2eDelayMS;
                    Long l12 = videoStreamStats.e2eDelayMS;
                    if (l11 == null) {
                        if (l12 != null) {
                            return false;
                        }
                    } else if (l11.equals(l12)) {
                    }
                    Long l13 = this.nackCount;
                    Long l14 = videoStreamStats.nackCount;
                    if (l13 == null) {
                        if (l14 != null) {
                            return false;
                        }
                    } else if (l13.equals(l14)) {
                    }
                    Long l15 = this.jitterMS;
                    Long l16 = videoStreamStats.jitterMS;
                    if (l15 == null) {
                        if (l16 != null) {
                            return false;
                        }
                    } else if (l15.equals(l16)) {
                    }
                    Long l17 = this.packetsReceived;
                    Long l18 = videoStreamStats.packetsReceived;
                    if (l17 == null) {
                        if (l18 != null) {
                            return false;
                        }
                    } else if (l17.equals(l18)) {
                    }
                    Long l19 = this.packetsLost;
                    Long l20 = videoStreamStats.packetsLost;
                    if (l19 == null) {
                        if (l20 != null) {
                            return false;
                        }
                    } else if (l19.equals(l20)) {
                    }
                    Long l21 = this.fecPacketsReceived;
                    Long l22 = videoStreamStats.fecPacketsReceived;
                    if (l21 == null) {
                        if (l22 != null) {
                            return false;
                        }
                    } else if (l21.equals(l22)) {
                    }
                    Float f7 = this.totalEncodeTime;
                    Float f8 = videoStreamStats.totalEncodeTime;
                    if (f7 == null) {
                        if (f8 != null) {
                            return false;
                        }
                    } else if (f7.equals(f8)) {
                    }
                    Float f9 = this.targetBitrateKbps;
                    Float f10 = videoStreamStats.targetBitrateKbps;
                    if (f9 == null) {
                        if (f10 != null) {
                            return false;
                        }
                    } else if (f9.equals(f10)) {
                    }
                    Long l23 = this.estimatedPlayoutTimestampMS;
                    Long l24 = videoStreamStats.estimatedPlayoutTimestampMS;
                    if (l23 == null) {
                        if (l24 != null) {
                            return false;
                        }
                    } else if (l23.equals(l24)) {
                    }
                    Long l25 = this.avSyncAbsMS;
                    Long l26 = videoStreamStats.avSyncAbsMS;
                    if (l25 == null) {
                        if (l26 != null) {
                            return false;
                        }
                    } else if (l25.equals(l26)) {
                    }
                    String str5 = this.qualityLimitationReason;
                    String str6 = videoStreamStats.qualityLimitationReason;
                    if (str5 == null) {
                        if (str6 != null) {
                            return false;
                        }
                    } else if (str5.equals(str6)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((527 + C18P.A05(this.ssrc)) * 31) + AnonymousClass001.A00(this.frameWidth)) * 31) + AnonymousClass001.A00(this.frameHeight)) * 31) + AnonymousClass001.A00(this.bitrateKbps)) * 31) + AnonymousClass001.A00(this.bytesSent)) * 31) + AnonymousClass001.A00(this.bytesReceived)) * 31) + AnonymousClass001.A00(this.retransmittedPacketsSent)) * 31) + AnonymousClass001.A00(this.framesEncoded)) * 31) + AnonymousClass001.A00(this.framesEncodedPerSecond)) * 31) + AnonymousClass001.A00(this.framesDecoded)) * 31) + AnonymousClass001.A00(this.framesDecodedPerSecond)) * 31) + C18P.A05(this.codec)) * 31) + AnonymousClass001.A00(this.e2eDelayMS)) * 31) + AnonymousClass001.A00(this.nackCount)) * 31) + AnonymousClass001.A00(this.jitterMS)) * 31) + AnonymousClass001.A00(this.packetsReceived)) * 31) + AnonymousClass001.A00(this.packetsLost)) * 31) + AnonymousClass001.A00(this.fecPacketsReceived)) * 31) + AnonymousClass001.A00(this.totalEncodeTime)) * 31) + AnonymousClass001.A00(this.targetBitrateKbps)) * 31) + AnonymousClass001.A00(this.estimatedPlayoutTimestampMS)) * 31) + AnonymousClass001.A00(this.avSyncAbsMS)) * 31) + AbstractC93734aB.A04(this.qualityLimitationReason);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoStreamStats{ssrc=");
        sbA0k.append(this.ssrc);
        sbA0k.append(",frameWidth=");
        sbA0k.append(this.frameWidth);
        sbA0k.append(",frameHeight=");
        sbA0k.append(this.frameHeight);
        sbA0k.append(",bitrateKbps=");
        sbA0k.append(this.bitrateKbps);
        sbA0k.append(",bytesSent=");
        sbA0k.append(this.bytesSent);
        sbA0k.append(",bytesReceived=");
        sbA0k.append(this.bytesReceived);
        sbA0k.append(",retransmittedPacketsSent=");
        sbA0k.append(this.retransmittedPacketsSent);
        sbA0k.append(",framesEncoded=");
        sbA0k.append(this.framesEncoded);
        sbA0k.append(",framesEncodedPerSecond=");
        sbA0k.append(this.framesEncodedPerSecond);
        sbA0k.append(",framesDecoded=");
        sbA0k.append(this.framesDecoded);
        sbA0k.append(",framesDecodedPerSecond=");
        sbA0k.append(this.framesDecodedPerSecond);
        sbA0k.append(",codec=");
        sbA0k.append(this.codec);
        sbA0k.append(",e2eDelayMS=");
        sbA0k.append(this.e2eDelayMS);
        sbA0k.append(",nackCount=");
        sbA0k.append(this.nackCount);
        sbA0k.append(",jitterMS=");
        sbA0k.append(this.jitterMS);
        sbA0k.append(",packetsReceived=");
        sbA0k.append(this.packetsReceived);
        sbA0k.append(",packetsLost=");
        sbA0k.append(this.packetsLost);
        sbA0k.append(",fecPacketsReceived=");
        sbA0k.append(this.fecPacketsReceived);
        sbA0k.append(",totalEncodeTime=");
        sbA0k.append(this.totalEncodeTime);
        sbA0k.append(",targetBitrateKbps=");
        sbA0k.append(this.targetBitrateKbps);
        sbA0k.append(",estimatedPlayoutTimestampMS=");
        sbA0k.append(this.estimatedPlayoutTimestampMS);
        sbA0k.append(",avSyncAbsMS=");
        sbA0k.append(this.avSyncAbsMS);
        sbA0k.append(",qualityLimitationReason=");
        return AbstractC165647oU.A0b(this.qualityLimitationReason, sbA0k);
    }
}
