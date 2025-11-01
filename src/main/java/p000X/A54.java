package p000X;

import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes5.dex */
public final class A54 {
    public static final C9Y0 A09 = C9Y0.ZERO_BASED_BUFFER_COUNTED;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final C9Y0 A06;
    public final boolean A07;
    public final boolean A08;

    public A54(C9Y0 c9y0, int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) {
        this.A05 = i6;
        this.A01 = i2;
        this.A02 = i3;
        this.A04 = i5;
        this.A06 = c9y0;
        this.A00 = i;
        this.A07 = z;
        this.A08 = z2;
        this.A03 = i4;
    }

    public static Object[] A00(A54 a54, Object obj, Object obj2, Object obj3) {
        return new Object[]{obj, obj2, obj3, Integer.valueOf(a54.A04), 64000, a54.A06, Integer.valueOf(a54.A00), Boolean.valueOf(a54.A07), Boolean.valueOf(a54.A08), Integer.valueOf(a54.A03)};
    }

    public HashMap A01() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("AudioRecorderConfig.channelType", String.valueOf(this.A01));
        mapA0w.put("AudioRecorderConfig.encoding", String.valueOf(this.A02));
        mapA0w.put("AudioRecorderConfig.sampleRateHz", String.valueOf(this.A05));
        mapA0w.put("AudioRecorderConfig.readBufferSizeInBytes", String.valueOf(this.A04));
        String strValueOf = String.valueOf(64000);
        mapA0w.put("AudioRecorderConfig.bitRate", strValueOf);
        mapA0w.put("AudioRecorderConfig.presentationTimeStrategy", String.valueOf(this.A06));
        mapA0w.put("AudioRecorderConfig.audioTimestampFallbackThresholdMs", strValueOf);
        mapA0w.put("AudioRecorderConfig.enableDropInitialBuffers", String.valueOf(this.A07));
        mapA0w.put("AudioRecorderConfig.enableDropUntilValidInterval", String.valueOf(this.A08));
        mapA0w.put("AudioRecorderConfig.numFallbackSkippingBuffers", String.valueOf(this.A03));
        return mapA0w;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                A54 a54 = (A54) obj;
                if (this.A05 != a54.A05 || this.A01 != a54.A01 || this.A02 != a54.A02 || this.A04 != a54.A04 || this.A06 != a54.A06 || this.A00 != a54.A00 || this.A07 != a54.A07 || this.A08 != a54.A08 || this.A03 != a54.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(A00(this, Integer.valueOf(this.A05), Integer.valueOf(this.A01), Integer.valueOf(this.A02)));
    }

    public String toString() {
        Integer numValueOf = Integer.valueOf(this.A05);
        int i = this.A01;
        String strA0V = i != 12 ? i != 16 ? AbstractC10760Rg.A0V("Wrong enum ", i) : "CHANNEL_IN_MONO" : "CHANNEL_IN_STEREO";
        int i2 = this.A02;
        return String.format(null, "AudioRecorderConfig{sampleRateHz=%d, channelType=%s, encoding=%s, readBufferSizeInBytes=%d, bitrate=%d, presentationTimeStrategy=%s, audioTimestampFallbackThresholdMs=%s, enableDropInitialBuffers=%s, enableDropUntilValidInterval=%s, numFallbackSkippingBuffers=%s}", A00(this, numValueOf, strA0V, i2 != 2 ? i2 != 3 ? i2 != 4 ? AbstractC10760Rg.A0V("Wrong enum ", i2) : "ENCODING_PCM_FLOAT" : "ENCODING_PCM_8BIT" : "ENCODING_PCM_16BIT"));
    }
}
