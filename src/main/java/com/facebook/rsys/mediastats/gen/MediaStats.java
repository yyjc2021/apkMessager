package com.facebook.rsys.mediastats.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class MediaStats {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(54);
    public static long sMcfTypeId;
    public final Float audioBitrateKbps;
    public final Long audioBytesReceived;
    public final Long audioBytesSent;
    public final String audioCodec;
    public final ArrayList audioCsrcs;
    public final Long audioCtpLatencyMs;
    public final Long audioCtpRoundtripLatencyMs;
    public final Long audioE2eDelayMS;
    public final Long audioEstimatedPlayoutTimestampMS;
    public final Long audioFecPacketsReceived;
    public final Long audioJitterMS;
    public final Long audioLevel;
    public final Long audioNackCount;
    public final Long audioPacketsLost;
    public final Long audioPacketsReceived;
    public final Long audioRetransmittedPacketsSent;
    public final Float audioSamplingRateKhz;
    public final String audioSsrc;
    public final Float audioTargetBitrateKbps;
    public final Long availableOutgoingBitrate;
    public final Long avgRttMs;
    public final int channelType;
    public final Long concealedSamples;
    public final String connectionType;
    public final Long curRttMs;
    public final String currentIpVersion;
    public final Integer localNetworkCost;
    public final String localType;
    public final Long maxBitrateKbps;
    public final int mediaPath;
    public final String mimeType;
    public final Long minBitrateKbps;
    public final Integer noiseSuppressionMode;
    public final Boolean nsCpuFallbackStatus;
    public final Long nsInferenceTime;
    public final Integer remoteNetworkCost;
    public final String remoteType;
    public final ScreenShareStats screenShareStats;
    public final Long startBitrateKbps;
    public final int streamDirection;
    public final String streamId;
    public final int streamType;
    public final Long totalSamplesReceived;
    public final String userId;
    public final ArrayList videoStreams;

    public MediaStats(String str, String str2, int i, int i2, int i3, String str3, ArrayList arrayList, String str4, Long l, Float f, Long l2, String str5, Float f2, Float f3, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, Long l9, Long l10, Long l11, Long l12, ArrayList arrayList2, Long l13, Long l14, Long l15, String str6, String str7, Long l16, Long l17, Integer num, String str8, Integer num2, String str9, int i4, Long l18, Long l19, Long l20, Long l21, Long l22, Boolean bool, Integer num3, ScreenShareStats screenShareStats) {
        C1RM.A00(str);
        AbstractC165627oS.A1Q(str2, i);
        AbstractC165627oS.A1Q(Integer.valueOf(i2), i3);
        AbstractC165627oS.A1Q(arrayList, i4);
        this.streamId = str;
        this.userId = str2;
        this.channelType = i;
        this.streamDirection = i2;
        this.streamType = i3;
        this.mimeType = str3;
        this.videoStreams = arrayList;
        this.audioSsrc = str4;
        this.audioEstimatedPlayoutTimestampMS = l;
        this.audioSamplingRateKhz = f;
        this.audioE2eDelayMS = l2;
        this.audioCodec = str5;
        this.audioBitrateKbps = f2;
        this.audioTargetBitrateKbps = f3;
        this.audioBytesReceived = l3;
        this.audioBytesSent = l4;
        this.audioPacketsReceived = l5;
        this.audioPacketsLost = l6;
        this.audioFecPacketsReceived = l7;
        this.audioNackCount = l8;
        this.audioRetransmittedPacketsSent = l9;
        this.audioJitterMS = l10;
        this.audioCtpLatencyMs = l11;
        this.audioCtpRoundtripLatencyMs = l12;
        this.audioCsrcs = arrayList2;
        this.minBitrateKbps = l13;
        this.startBitrateKbps = l14;
        this.maxBitrateKbps = l15;
        this.connectionType = str6;
        this.currentIpVersion = str7;
        this.avgRttMs = l16;
        this.curRttMs = l17;
        this.localNetworkCost = num;
        this.localType = str8;
        this.remoteNetworkCost = num2;
        this.remoteType = str9;
        this.mediaPath = i4;
        this.concealedSamples = l18;
        this.totalSamplesReceived = l19;
        this.audioLevel = l20;
        this.availableOutgoingBitrate = l21;
        this.nsInferenceTime = l22;
        this.nsCpuFallbackStatus = bool;
        this.noiseSuppressionMode = num3;
        this.screenShareStats = screenShareStats;
    }

    public static native MediaStats createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    /* JADX WARN: Code restructure failed: missing block: B:243:0x026b, code lost:
    
        if (r1.equals(r0) != false) goto L244;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaStats) {
                MediaStats mediaStats = (MediaStats) obj;
                if (this.streamId.equals(mediaStats.streamId) && this.userId.equals(mediaStats.userId) && this.channelType == mediaStats.channelType && this.streamDirection == mediaStats.streamDirection && this.streamType == mediaStats.streamType) {
                    String str = this.mimeType;
                    String str2 = mediaStats.mimeType;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.videoStreams.equals(mediaStats.videoStreams)) {
                            String str3 = this.audioSsrc;
                            String str4 = mediaStats.audioSsrc;
                            if (str3 == null) {
                                if (str4 != null) {
                                    return false;
                                }
                            } else if (str3.equals(str4)) {
                            }
                            Long l = this.audioEstimatedPlayoutTimestampMS;
                            Long l2 = mediaStats.audioEstimatedPlayoutTimestampMS;
                            if (l == null) {
                                if (l2 != null) {
                                    return false;
                                }
                            } else if (l.equals(l2)) {
                            }
                            Float f = this.audioSamplingRateKhz;
                            Float f2 = mediaStats.audioSamplingRateKhz;
                            if (f == null) {
                                if (f2 != null) {
                                    return false;
                                }
                            } else if (f.equals(f2)) {
                            }
                            Long l3 = this.audioE2eDelayMS;
                            Long l4 = mediaStats.audioE2eDelayMS;
                            if (l3 == null) {
                                if (l4 != null) {
                                    return false;
                                }
                            } else if (l3.equals(l4)) {
                            }
                            String str5 = this.audioCodec;
                            String str6 = mediaStats.audioCodec;
                            if (str5 == null) {
                                if (str6 != null) {
                                    return false;
                                }
                            } else if (str5.equals(str6)) {
                            }
                            Float f3 = this.audioBitrateKbps;
                            Float f4 = mediaStats.audioBitrateKbps;
                            if (f3 == null) {
                                if (f4 != null) {
                                    return false;
                                }
                            } else if (f3.equals(f4)) {
                            }
                            Float f5 = this.audioTargetBitrateKbps;
                            Float f6 = mediaStats.audioTargetBitrateKbps;
                            if (f5 == null) {
                                if (f6 != null) {
                                    return false;
                                }
                            } else if (f5.equals(f6)) {
                            }
                            Long l5 = this.audioBytesReceived;
                            Long l6 = mediaStats.audioBytesReceived;
                            if (l5 == null) {
                                if (l6 != null) {
                                    return false;
                                }
                            } else if (l5.equals(l6)) {
                            }
                            Long l7 = this.audioBytesSent;
                            Long l8 = mediaStats.audioBytesSent;
                            if (l7 == null) {
                                if (l8 != null) {
                                    return false;
                                }
                            } else if (l7.equals(l8)) {
                            }
                            Long l9 = this.audioPacketsReceived;
                            Long l10 = mediaStats.audioPacketsReceived;
                            if (l9 == null) {
                                if (l10 != null) {
                                    return false;
                                }
                            } else if (l9.equals(l10)) {
                            }
                            Long l11 = this.audioPacketsLost;
                            Long l12 = mediaStats.audioPacketsLost;
                            if (l11 == null) {
                                if (l12 != null) {
                                    return false;
                                }
                            } else if (l11.equals(l12)) {
                            }
                            Long l13 = this.audioFecPacketsReceived;
                            Long l14 = mediaStats.audioFecPacketsReceived;
                            if (l13 == null) {
                                if (l14 != null) {
                                    return false;
                                }
                            } else if (l13.equals(l14)) {
                            }
                            Long l15 = this.audioNackCount;
                            Long l16 = mediaStats.audioNackCount;
                            if (l15 == null) {
                                if (l16 != null) {
                                    return false;
                                }
                            } else if (l15.equals(l16)) {
                            }
                            Long l17 = this.audioRetransmittedPacketsSent;
                            Long l18 = mediaStats.audioRetransmittedPacketsSent;
                            if (l17 == null) {
                                if (l18 != null) {
                                    return false;
                                }
                            } else if (l17.equals(l18)) {
                            }
                            Long l19 = this.audioJitterMS;
                            Long l20 = mediaStats.audioJitterMS;
                            if (l19 == null) {
                                if (l20 != null) {
                                    return false;
                                }
                            } else if (l19.equals(l20)) {
                            }
                            Long l21 = this.audioCtpLatencyMs;
                            Long l22 = mediaStats.audioCtpLatencyMs;
                            if (l21 == null) {
                                if (l22 != null) {
                                    return false;
                                }
                            } else if (l21.equals(l22)) {
                            }
                            Long l23 = this.audioCtpRoundtripLatencyMs;
                            Long l24 = mediaStats.audioCtpRoundtripLatencyMs;
                            if (l23 == null) {
                                if (l24 != null) {
                                    return false;
                                }
                            } else if (l23.equals(l24)) {
                            }
                            ArrayList arrayList = this.audioCsrcs;
                            ArrayList arrayList2 = mediaStats.audioCsrcs;
                            if (arrayList == null) {
                                if (arrayList2 != null) {
                                    return false;
                                }
                            } else if (arrayList.equals(arrayList2)) {
                            }
                            Long l25 = this.minBitrateKbps;
                            Long l26 = mediaStats.minBitrateKbps;
                            if (l25 == null) {
                                if (l26 != null) {
                                    return false;
                                }
                            } else if (l25.equals(l26)) {
                            }
                            Long l27 = this.startBitrateKbps;
                            Long l28 = mediaStats.startBitrateKbps;
                            if (l27 == null) {
                                if (l28 != null) {
                                    return false;
                                }
                            } else if (l27.equals(l28)) {
                            }
                            Long l29 = this.maxBitrateKbps;
                            Long l30 = mediaStats.maxBitrateKbps;
                            if (l29 == null) {
                                if (l30 != null) {
                                    return false;
                                }
                            } else if (l29.equals(l30)) {
                            }
                            String str7 = this.connectionType;
                            String str8 = mediaStats.connectionType;
                            if (str7 == null) {
                                if (str8 != null) {
                                    return false;
                                }
                            } else if (str7.equals(str8)) {
                            }
                            String str9 = this.currentIpVersion;
                            String str10 = mediaStats.currentIpVersion;
                            if (str9 == null) {
                                if (str10 != null) {
                                    return false;
                                }
                            } else if (str9.equals(str10)) {
                            }
                            Long l31 = this.avgRttMs;
                            Long l32 = mediaStats.avgRttMs;
                            if (l31 == null) {
                                if (l32 != null) {
                                    return false;
                                }
                            } else if (l31.equals(l32)) {
                            }
                            Long l33 = this.curRttMs;
                            Long l34 = mediaStats.curRttMs;
                            if (l33 == null) {
                                if (l34 != null) {
                                    return false;
                                }
                            } else if (!l33.equals(l34)) {
                                return false;
                            }
                            Integer num = this.localNetworkCost;
                            Integer num2 = mediaStats.localNetworkCost;
                            if (num == null) {
                                if (num2 != null) {
                                    return false;
                                }
                            } else if (num.equals(num2)) {
                            }
                            String str11 = this.localType;
                            String str12 = mediaStats.localType;
                            if (str11 == null) {
                                if (str12 != null) {
                                    return false;
                                }
                            } else if (str11.equals(str12)) {
                            }
                            Integer num3 = this.remoteNetworkCost;
                            Integer num4 = mediaStats.remoteNetworkCost;
                            if (num3 == null) {
                                if (num4 != null) {
                                    return false;
                                }
                            } else if (num3.equals(num4)) {
                            }
                            String str13 = this.remoteType;
                            String str14 = mediaStats.remoteType;
                            if (str13 == null) {
                                if (str14 != null) {
                                    return false;
                                }
                            } else if (str13.equals(str14)) {
                            }
                            if (this.mediaPath == mediaStats.mediaPath) {
                                Long l35 = this.concealedSamples;
                                Long l36 = mediaStats.concealedSamples;
                                if (l35 == null) {
                                    if (l36 != null) {
                                        return false;
                                    }
                                } else if (l35.equals(l36)) {
                                }
                                Long l37 = this.totalSamplesReceived;
                                Long l38 = mediaStats.totalSamplesReceived;
                                if (l37 == null) {
                                    if (l38 != null) {
                                        return false;
                                    }
                                } else if (l37.equals(l38)) {
                                }
                                Long l39 = this.audioLevel;
                                Long l40 = mediaStats.audioLevel;
                                if (l39 == null) {
                                    if (l40 != null) {
                                        return false;
                                    }
                                } else if (!l39.equals(l40)) {
                                    return false;
                                }
                                Long l41 = this.availableOutgoingBitrate;
                                Long l42 = mediaStats.availableOutgoingBitrate;
                                if (l41 == null) {
                                    if (l42 != null) {
                                        return false;
                                    }
                                } else if (l41.equals(l42)) {
                                }
                                Long l43 = this.nsInferenceTime;
                                Long l44 = mediaStats.nsInferenceTime;
                                if (l43 == null) {
                                    if (l44 != null) {
                                        return false;
                                    }
                                } else if (l43.equals(l44)) {
                                }
                                Boolean bool = this.nsCpuFallbackStatus;
                                Boolean bool2 = mediaStats.nsCpuFallbackStatus;
                                if (bool == null) {
                                    if (bool2 != null) {
                                        return false;
                                    }
                                } else if (bool.equals(bool2)) {
                                }
                                Integer num5 = this.noiseSuppressionMode;
                                Integer num6 = mediaStats.noiseSuppressionMode;
                                if (num5 == null) {
                                    if (num6 != null) {
                                        return false;
                                    }
                                }
                                ScreenShareStats screenShareStats = this.screenShareStats;
                                ScreenShareStats screenShareStats2 = mediaStats.screenShareStats;
                                if (screenShareStats == null) {
                                    if (screenShareStats2 != null) {
                                        return false;
                                    }
                                } else if (!screenShareStats.equals(screenShareStats2)) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((AnonymousClass002.A03(this.videoStreams, (((((((AnonymousClass001.A04(this.userId, AnonymousClass001.A04(this.streamId, 527)) + this.channelType) * 31) + this.streamDirection) * 31) + this.streamType) * 31) + C18P.A05(this.mimeType)) * 31) + C18P.A05(this.audioSsrc)) * 31) + AnonymousClass001.A00(this.audioEstimatedPlayoutTimestampMS)) * 31) + AnonymousClass001.A00(this.audioSamplingRateKhz)) * 31) + AnonymousClass001.A00(this.audioE2eDelayMS)) * 31) + C18P.A05(this.audioCodec)) * 31) + AnonymousClass001.A00(this.audioBitrateKbps)) * 31) + AnonymousClass001.A00(this.audioTargetBitrateKbps)) * 31) + AnonymousClass001.A00(this.audioBytesReceived)) * 31) + AnonymousClass001.A00(this.audioBytesSent)) * 31) + AnonymousClass001.A00(this.audioPacketsReceived)) * 31) + AnonymousClass001.A00(this.audioPacketsLost)) * 31) + AnonymousClass001.A00(this.audioFecPacketsReceived)) * 31) + AnonymousClass001.A00(this.audioNackCount)) * 31) + AnonymousClass001.A00(this.audioRetransmittedPacketsSent)) * 31) + AnonymousClass001.A00(this.audioJitterMS)) * 31) + AnonymousClass001.A00(this.audioCtpLatencyMs)) * 31) + AnonymousClass001.A00(this.audioCtpRoundtripLatencyMs)) * 31) + AnonymousClass001.A00(this.audioCsrcs)) * 31) + AnonymousClass001.A00(this.minBitrateKbps)) * 31) + AnonymousClass001.A00(this.startBitrateKbps)) * 31) + AnonymousClass001.A00(this.maxBitrateKbps)) * 31) + C18P.A05(this.connectionType)) * 31) + C18P.A05(this.currentIpVersion)) * 31) + AnonymousClass001.A00(this.avgRttMs)) * 31) + AnonymousClass001.A00(this.curRttMs)) * 31) + AnonymousClass001.A00(this.localNetworkCost)) * 31) + C18P.A05(this.localType)) * 31) + AnonymousClass001.A00(this.remoteNetworkCost)) * 31) + C18P.A05(this.remoteType)) * 31) + this.mediaPath) * 31) + AnonymousClass001.A00(this.concealedSamples)) * 31) + AnonymousClass001.A00(this.totalSamplesReceived)) * 31) + AnonymousClass001.A00(this.audioLevel)) * 31) + AnonymousClass001.A00(this.availableOutgoingBitrate)) * 31) + AnonymousClass001.A00(this.nsInferenceTime)) * 31) + AnonymousClass001.A00(this.nsCpuFallbackStatus)) * 31) + AnonymousClass001.A00(this.noiseSuppressionMode)) * 31) + AbstractC93734aB.A02(this.screenShareStats);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediaStats{");
        AbstractC93764aE.A17("streamId=", this.streamId, sbA0k);
        AbstractC93764aE.A17(",userId=", this.userId, sbA0k);
        sbA0k.append(AbstractC10760Rg.A0V(",channelType=", this.channelType));
        sbA0k.append(AbstractC10760Rg.A0V(",streamDirection=", this.streamDirection));
        sbA0k.append(AbstractC10760Rg.A0V(",streamType=", this.streamType));
        AbstractC93764aE.A17(",mimeType=", this.mimeType, sbA0k);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append(",videoStreams=");
        sbA0k2.append(this.videoStreams);
        AnonymousClass001.A1H(sbA0k, sbA0k2);
        AbstractC93764aE.A17(",audioSsrc=", this.audioSsrc, sbA0k);
        StringBuilder sbA0k3 = AnonymousClass001.A0k();
        sbA0k3.append(",audioEstimatedPlayoutTimestampMS=");
        StringBuilder sbA0d = AbstractC165647oU.A0d(this.audioEstimatedPlayoutTimestampMS, sbA0k3, sbA0k);
        sbA0d.append(",audioSamplingRateKhz=");
        StringBuilder sbA0d2 = AbstractC165647oU.A0d(this.audioSamplingRateKhz, sbA0d, sbA0k);
        sbA0d2.append(",audioE2eDelayMS=");
        sbA0d2.append(this.audioE2eDelayMS);
        AnonymousClass001.A1H(sbA0k, sbA0d2);
        AbstractC93764aE.A17(",audioCodec=", this.audioCodec, sbA0k);
        StringBuilder sbA0k4 = AnonymousClass001.A0k();
        sbA0k4.append(",audioBitrateKbps=");
        StringBuilder sbA0d3 = AbstractC165647oU.A0d(this.audioBitrateKbps, sbA0k4, sbA0k);
        sbA0d3.append(",audioTargetBitrateKbps=");
        StringBuilder sbA0d4 = AbstractC165647oU.A0d(this.audioTargetBitrateKbps, sbA0d3, sbA0k);
        sbA0d4.append(",audioBytesReceived=");
        StringBuilder sbA0d5 = AbstractC165647oU.A0d(this.audioBytesReceived, sbA0d4, sbA0k);
        sbA0d5.append(",audioBytesSent=");
        StringBuilder sbA0d6 = AbstractC165647oU.A0d(this.audioBytesSent, sbA0d5, sbA0k);
        sbA0d6.append(",audioPacketsReceived=");
        StringBuilder sbA0d7 = AbstractC165647oU.A0d(this.audioPacketsReceived, sbA0d6, sbA0k);
        sbA0d7.append(",audioPacketsLost=");
        StringBuilder sbA0d8 = AbstractC165647oU.A0d(this.audioPacketsLost, sbA0d7, sbA0k);
        sbA0d8.append(",audioFecPacketsReceived=");
        StringBuilder sbA0d9 = AbstractC165647oU.A0d(this.audioFecPacketsReceived, sbA0d8, sbA0k);
        sbA0d9.append(",audioNackCount=");
        StringBuilder sbA0d10 = AbstractC165647oU.A0d(this.audioNackCount, sbA0d9, sbA0k);
        sbA0d10.append(",audioRetransmittedPacketsSent=");
        StringBuilder sbA0d11 = AbstractC165647oU.A0d(this.audioRetransmittedPacketsSent, sbA0d10, sbA0k);
        sbA0d11.append(",audioJitterMS=");
        StringBuilder sbA0d12 = AbstractC165647oU.A0d(this.audioJitterMS, sbA0d11, sbA0k);
        sbA0d12.append(",audioCtpLatencyMs=");
        StringBuilder sbA0d13 = AbstractC165647oU.A0d(this.audioCtpLatencyMs, sbA0d12, sbA0k);
        sbA0d13.append(",audioCtpRoundtripLatencyMs=");
        StringBuilder sbA0d14 = AbstractC165647oU.A0d(this.audioCtpRoundtripLatencyMs, sbA0d13, sbA0k);
        sbA0d14.append(",audioCsrcs=");
        StringBuilder sbA0d15 = AbstractC165647oU.A0d(this.audioCsrcs, sbA0d14, sbA0k);
        sbA0d15.append(",minBitrateKbps=");
        StringBuilder sbA0d16 = AbstractC165647oU.A0d(this.minBitrateKbps, sbA0d15, sbA0k);
        sbA0d16.append(",startBitrateKbps=");
        StringBuilder sbA0d17 = AbstractC165647oU.A0d(this.startBitrateKbps, sbA0d16, sbA0k);
        sbA0d17.append(",maxBitrateKbps=");
        sbA0d17.append(this.maxBitrateKbps);
        AnonymousClass001.A1H(sbA0k, sbA0d17);
        AbstractC93764aE.A17(",connectionType=", this.connectionType, sbA0k);
        AbstractC93764aE.A17(",currentIpVersion=", this.currentIpVersion, sbA0k);
        StringBuilder sbA0k5 = AnonymousClass001.A0k();
        sbA0k5.append(",avgRttMs=");
        StringBuilder sbA0d18 = AbstractC165647oU.A0d(this.avgRttMs, sbA0k5, sbA0k);
        sbA0d18.append(",curRttMs=");
        StringBuilder sbA0d19 = AbstractC165647oU.A0d(this.curRttMs, sbA0d18, sbA0k);
        sbA0d19.append(",localNetworkCost=");
        sbA0d19.append(this.localNetworkCost);
        AnonymousClass001.A1H(sbA0k, sbA0d19);
        AbstractC93764aE.A17(",localType=", this.localType, sbA0k);
        StringBuilder sbA0k6 = AnonymousClass001.A0k();
        sbA0k6.append(",remoteNetworkCost=");
        sbA0k6.append(this.remoteNetworkCost);
        AnonymousClass001.A1H(sbA0k, sbA0k6);
        AbstractC93764aE.A17(",remoteType=", this.remoteType, sbA0k);
        sbA0k.append(AbstractC10760Rg.A0V(",mediaPath=", this.mediaPath));
        StringBuilder sbA0k7 = AnonymousClass001.A0k();
        sbA0k7.append(",concealedSamples=");
        StringBuilder sbA0d20 = AbstractC165647oU.A0d(this.concealedSamples, sbA0k7, sbA0k);
        sbA0d20.append(",totalSamplesReceived=");
        StringBuilder sbA0d21 = AbstractC165647oU.A0d(this.totalSamplesReceived, sbA0d20, sbA0k);
        sbA0d21.append(",audioLevel=");
        StringBuilder sbA0d22 = AbstractC165647oU.A0d(this.audioLevel, sbA0d21, sbA0k);
        sbA0d22.append(",availableOutgoingBitrate=");
        StringBuilder sbA0d23 = AbstractC165647oU.A0d(this.availableOutgoingBitrate, sbA0d22, sbA0k);
        sbA0d23.append(",nsInferenceTime=");
        StringBuilder sbA0d24 = AbstractC165647oU.A0d(this.nsInferenceTime, sbA0d23, sbA0k);
        sbA0d24.append(",nsCpuFallbackStatus=");
        StringBuilder sbA0d25 = AbstractC165647oU.A0d(this.nsCpuFallbackStatus, sbA0d24, sbA0k);
        sbA0d25.append(",noiseSuppressionMode=");
        StringBuilder sbA0d26 = AbstractC165647oU.A0d(this.noiseSuppressionMode, sbA0d25, sbA0k);
        sbA0d26.append(",screenShareStats=");
        return AbstractC165647oU.A0b(AnonymousClass001.A0b(this.screenShareStats, sbA0d26), sbA0k);
    }
}
