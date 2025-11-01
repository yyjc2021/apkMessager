package p000X;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.Constants;

/* renamed from: X.5eZ */
/* loaded from: classes4.dex */
public final class C116975eZ {
    public final MediaCodecInfo.CodecCapabilities A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;

    public C116975eZ(MediaCodecInfo.CodecCapabilities codecCapabilities, String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (str == null) {
            AbstractC116205dI.A01(str);
            throw C0RU.createAndThrow();
        }
        this.A03 = str;
        this.A02 = str2;
        this.A01 = str3;
        this.A00 = codecCapabilities;
        this.A05 = z;
        this.A07 = z2;
        this.A04 = z3;
        this.A08 = z4;
        this.A06 = z5;
        this.A09 = AbstractC116985ea.A09(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0010 A[PHI: r7
      0x0010: PHI (r7v5 boolean) = (r7v0 boolean), (r7v6 boolean) binds: [B:25:0x000e, B:23:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x001a A[PHI: r7
      0x001a: PHI (r7v4 boolean) = (r7v0 boolean), (r7v5 boolean) binds: [B:25:0x000e, B:27:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x001d A[PHI: r7 r8
      0x001d: PHI (r7v1 boolean) = (r7v4 boolean), (r7v5 boolean) binds: [B:29:0x001b, B:27:0x0018] A[DONT_GENERATE, DONT_INLINE]
      0x001d: PHI (r8v0 boolean) = (r8v3 boolean), (r8v4 boolean) binds: [B:29:0x001b, B:27:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0032 A[PHI: r7 r8
      0x0032: PHI (r7v3 boolean) = (r7v1 boolean), (r7v4 boolean) binds: [B:31:0x0024, B:29:0x001b] A[DONT_GENERATE, DONT_INLINE]
      0x0032: PHI (r8v2 boolean) = (r8v0 boolean), (r8v3 boolean) binds: [B:31:0x0024, B:29:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C116975eZ A00(MediaCodecInfo.CodecCapabilities codecCapabilities, String str, String str2, String str3, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        if (codecCapabilities != null) {
            z3 = true;
            if (!codecCapabilities.isFeatureSupported("adaptive-playback")) {
                z3 = false;
                if (codecCapabilities != null) {
                    z4 = true;
                    if (!codecCapabilities.isFeatureSupported("tunneled-playback")) {
                        z4 = false;
                        if (codecCapabilities != null) {
                            z5 = codecCapabilities.isFeatureSupported("secure-playback");
                        }
                    }
                }
            }
        }
        return new C116975eZ(codecCapabilities, str, str2, str3, z, z2, z3, z4, z5);
    }

    public static void A01(C116975eZ c116975eZ, String str) {
        AbstractC116545dq.A01(AbstractC10760Rg.A18("NoSupport [", str, "] [", c116975eZ.A03, ", ", c116975eZ.A02, "] [", Util.A02, "]"));
    }

    public static boolean A02(MediaCodecInfo.VideoCapabilities videoCapabilities, double d, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point((((i + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i2 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    public static boolean A03(C132756Mc c132756Mc, C116975eZ c116975eZ, boolean z) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr2;
        Pair pairA00 = C116805eG.A00(c132756Mc);
        if (pairA00 != null) {
            int iIntValue = ((Number) pairA00.first).intValue();
            int iIntValue2 = ((Number) pairA00.second).intValue();
            if ("video/dolby-vision".equals(c132756Mc.A0b)) {
                String str = c116975eZ.A02;
                if (!"video/avc".equals(str)) {
                    iIntValue = "video/hevc".equals(str) ? 2 : 8;
                }
                iIntValue2 = 0;
            }
            if (c116975eZ.A09 || iIntValue == 42) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = c116975eZ.A00;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                if (codecProfileLevelArr.length > 0) {
                    if (codecCapabilities == null || (codecProfileLevelArr2 = codecCapabilities.profileLevels) == null) {
                        codecProfileLevelArr2 = new MediaCodecInfo.CodecProfileLevel[0];
                    }
                    for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr2) {
                        if (codecProfileLevel.profile == iIntValue && (codecProfileLevel.level >= iIntValue2 || !z)) {
                            if ("video/hevc".equals(c116975eZ.A02) && 2 == iIntValue) {
                                String str2 = Util.A01;
                                if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                                }
                            }
                        }
                    }
                    A01(c116975eZ, AbstractC10760Rg.A0x("codec.profileLevel, ", c132756Mc.A0W, ", ", c116975eZ.A01));
                    return false;
                }
            }
        }
        return true;
    }

    public Point A04(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point((((i + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i2 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0053 A[PHI: r7
      0x0053: PHI (r7v13 int) = (r7v5 int), (r7v17 int) binds: [B:109:0x0091, B:87:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53583QPp A05(C132756Mc c132756Mc, C132756Mc c132756Mc2) {
        String str;
        int i;
        int i2 = AbstractC57752iI.A00(c132756Mc.A0b, c132756Mc2.A0b) ? 0 : 8;
        if (this.A09) {
            if (c132756Mc.A0K != c132756Mc2.A0K) {
                i2 |= 1024;
            }
            if (!this.A04 && (c132756Mc.A0Q != c132756Mc2.A0Q || c132756Mc.A0D != c132756Mc2.A0D)) {
                i2 |= 512;
            }
            if (!AbstractC57752iI.A00(c132756Mc.A0S, c132756Mc2.A0S)) {
                i2 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
            }
            str = this.A03;
            if (Util.A04.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str) && !c132756Mc.A01(c132756Mc2)) {
                i2 |= 2;
            } else if (i2 == 0) {
                i = 2;
                if (c132756Mc.A01(c132756Mc2)) {
                    i = 3;
                }
                i2 = 0;
            }
            str = this.A03;
            i = 0;
        } else {
            if (c132756Mc.A06 != c132756Mc2.A06) {
                i2 |= 4096;
            }
            if (c132756Mc.A0L != c132756Mc2.A0L) {
                i2 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
            }
            if (c132756Mc.A0H != c132756Mc2.A0H) {
                i2 |= Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
            } else if (i2 == 0 && "audio/mp4a-latm".equals(this.A02)) {
                Pair pairA00 = C116805eG.A00(c132756Mc);
                Pair pairA002 = C116805eG.A00(c132756Mc2);
                if (pairA00 != null && pairA002 != null) {
                    int iA01 = AnonymousClass001.A01(pairA00.first);
                    int iA012 = AnonymousClass001.A01(pairA002.first);
                    if (iA01 == 42 && iA012 == 42) {
                        str = this.A03;
                        i = 3;
                        i2 = 0;
                    }
                }
            }
            if (!c132756Mc.A01(c132756Mc2)) {
                i2 |= 32;
            }
            if (!"audio/opus".equals(this.A02)) {
                if (i2 == 0) {
                    str = this.A03;
                    i = 1;
                    i2 = 0;
                }
            }
            str = this.A03;
            i = 0;
        }
        return new C53583QPp(c132756Mc, c132756Mc2, str, i, i2);
    }

    public boolean A06() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        if (Util.A00 < 29 || !"video/x-vnd.on2.vp9".equals(this.A02)) {
            return false;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
            if (codecProfileLevel.profile == 16384) {
                return true;
            }
        }
        return false;
    }

    public boolean A07(int i) {
        String strA0V;
        int i2;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null) {
            strA0V = "channelCount.caps";
        } else {
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                strA0V = "channelCount.aCaps";
            } else {
                String str = this.A03;
                String str2 = this.A02;
                int maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !"audio/mpeg".equals(str2) && !AbstractC50862Ofx.A00(26).equals(str2) && !AbstractC50862Ofx.A00(27).equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2)) {
                    if ("audio/ac3".equals(str2)) {
                        i2 = 6;
                    } else {
                        i2 = 30;
                        if ("audio/eac3".equals(str2)) {
                            i2 = 16;
                        }
                    }
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("AssumedMaxChannelAdjustment: ");
                    sbA0k.append(str);
                    sbA0k.append(", [");
                    sbA0k.append(maxInputChannelCount);
                    sbA0k.append(" to ");
                    sbA0k.append(i2);
                    AbstractC116545dq.A04("MediaCodecInfo", AnonymousClass001.A0e("]", sbA0k));
                    maxInputChannelCount = i2;
                }
                if (maxInputChannelCount >= i) {
                    return true;
                }
                strA0V = AbstractC10760Rg.A0V("channelCount.support, ", i);
            }
        }
        A01(this, strA0V);
        return false;
    }

    public boolean A08(int i) {
        String strA0V;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null) {
            strA0V = "sampleRate.caps";
        } else {
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                strA0V = "sampleRate.aCaps";
            } else {
                if (audioCapabilities.isSampleRateSupported(i)) {
                    return true;
                }
                strA0V = AbstractC10760Rg.A0V("sampleRate.support, ", i);
            }
        }
        A01(this, strA0V);
        return false;
    }

    public boolean A09(int i, int i2, double d) {
        String string;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.A00;
        if (codecCapabilities == null) {
            string = "sizeAndRate.caps";
        } else {
            MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
            if (videoCapabilities != null) {
                if (Util.A00 >= 29) {
                    int iA00 = AbstractC133436Ou.A00(videoCapabilities, d, i, i2);
                    if (iA00 != 2) {
                        if (iA00 == 1) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            C18P.A1M("sizeAndRate.cover, ", "x", sbA0k, i, i2);
                            sbA0k.append("@");
                            sbA0k.append(d);
                            string = sbA0k.toString();
                        }
                    }
                    return true;
                }
                if (!A02(videoCapabilities, d, i, i2)) {
                    if (i < i2) {
                        String str = this.A03;
                        if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Util.A01)) && A02(videoCapabilities, d, i2, i)) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            C18P.A1M("sizeAndRate.rotated, ", "x", sbA0k2, i, i2);
                            sbA0k2.append("@");
                            sbA0k2.append(d);
                            AbstractC116545dq.A01(AbstractC10760Rg.A18("AssumedSupport [", sbA0k2.toString(), "] [", str, ", ", this.A02, "] [", Util.A02, "]"));
                        }
                    }
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    C18P.A1M("sizeAndRate.support, ", "x", sbA0k3, i, i2);
                    sbA0k3.append("@");
                    sbA0k3.append(d);
                    string = sbA0k3.toString();
                }
                return true;
            }
            string = "sizeAndRate.vCaps";
        }
        A01(this, string);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0A(C132756Mc c132756Mc) {
        boolean z;
        int i;
        int i2;
        String str = this.A02;
        if (!str.equals(c132756Mc.A0b)) {
            z = str.equals(C116805eG.A02(c132756Mc));
        }
        if (z && A03(c132756Mc, this, true)) {
            if (this.A09) {
                int i3 = c132756Mc.A0Q;
                if (i3 > 0 && (i2 = c132756Mc.A0D) > 0) {
                    return A09(i3, i2, c132756Mc.A01);
                }
            } else {
                int i4 = c132756Mc.A0L;
                if ((i4 == -1 || A08(i4)) && ((i = c132756Mc.A06) == -1 || A07(i))) {
                }
            }
            return true;
        }
        return false;
    }

    public boolean A0B(C132756Mc c132756Mc) {
        if (this.A09) {
            return this.A04;
        }
        Pair pairA00 = C116805eG.A00(c132756Mc);
        return pairA00 != null && ((Number) pairA00.first).intValue() == 42;
    }

    public String toString() {
        return this.A03;
    }
}
