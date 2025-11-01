package p000X;

import java.util.Arrays;

/* renamed from: X.9hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201689hd {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C201689hd c201689hd = (C201689hd) obj;
                if (this.A05 != c201689hd.A05 || this.A01 != c201689hd.A01 || this.A00 != c201689hd.A00 || this.A04 != c201689hd.A04 || this.A02 != c201689hd.A02 || this.A03 != c201689hd.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{64000, Integer.valueOf(this.A05), Integer.valueOf(this.A01), Integer.valueOf(this.A00), Integer.valueOf(this.A04), -1, Integer.valueOf(this.A02), Integer.valueOf(this.A03), 1, "audio/mp4a-latm"});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioEncoderConfig{bitRate=");
        sbA0k.append(64000);
        sbA0k.append(", sampleRate=");
        sbA0k.append(this.A05);
        sbA0k.append(AbstractC93724aA.A00(518));
        sbA0k.append(this.A01);
        sbA0k.append(", bufferSize=");
        sbA0k.append(this.A00);
        sbA0k.append(", pcmEncoding=");
        int i = this.A04;
        sbA0k.append(i != 2 ? i != 3 ? i != 4 ? AbstractC10760Rg.A0V("Wrong enum ", i) : "ENCODING_PCM_FLOAT" : "ENCODING_PCM_8BIT" : "ENCODING_PCM_16BIT");
        sbA0k.append(", dequeueInputBufferTimeoutMs=");
        sbA0k.append(-1);
        sbA0k.append(", endOfStreamDequeueOutputBufferTimeoutUs=");
        sbA0k.append(this.A02);
        sbA0k.append(", maxTryAgainLaterRetries=");
        sbA0k.append(this.A03);
        sbA0k.append(", aacProfile=");
        sbA0k.append(1);
        sbA0k.append(", audioMimeType=");
        sbA0k.append("audio/mp4a-latm");
        return AnonymousClass001.A0f(sbA0k);
    }
}
