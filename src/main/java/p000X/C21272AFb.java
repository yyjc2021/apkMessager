package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.AFb, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21272AFb implements InterfaceC22014AeC {
    public A54 A00;
    public C201689hd A01;
    public boolean A02;

    public C21272AFb(InterfaceC22331Ajs interfaceC22331Ajs, Integer num, Integer num2, Integer num3, Integer num4) {
        int iIntValue;
        int i = 16;
        int iAoS = 500;
        C9Y0 c9y0 = A54.A09;
        boolean zBXU = false;
        boolean zBXU2 = false;
        int iAoS2 = 3;
        int iIntValue2 = num != null ? num.intValue() : 44100;
        int iIntValue3 = num2 != null ? num2.intValue() : 2;
        if (num3 != null && (iIntValue = num3.intValue()) != 1) {
            if (iIntValue != 2) {
                throw AnonymousClass001.A0T("Channel count not supported");
            }
            i = 12;
        }
        int iIntValue4 = num4 != null ? num4.intValue() : 4096;
        if (interfaceC22331Ajs != null) {
            if (interfaceC22331Ajs.BXU(137)) {
                c9y0 = C9Y0.REAL_TIME_BASED_AUDIO_RECORD_TIMESTAMP;
                iAoS = (int) interfaceC22331Ajs.AoS(15);
            }
            zBXU = interfaceC22331Ajs.BXU(141);
            zBXU2 = interfaceC22331Ajs.BXU(142);
            iAoS2 = (int) interfaceC22331Ajs.AoS(16);
        }
        A54 a54 = new A54(c9y0, iAoS, i, iIntValue3, iAoS2, iIntValue4, iIntValue2, zBXU, zBXU2);
        this.A00 = a54;
        int iAoS3 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
        int iAoS4 = 200;
        int i2 = a54.A04;
        int i3 = a54.A05;
        int i4 = a54.A02;
        int iBitCount = Integer.bitCount(a54.A01);
        if (interfaceC22331Ajs != null) {
            iAoS3 = (int) interfaceC22331Ajs.AoS(4);
            iAoS4 = (int) interfaceC22331Ajs.AoS(5);
        }
        C201689hd c201689hd = new C201689hd();
        c201689hd.A05 = i3;
        c201689hd.A01 = iBitCount;
        c201689hd.A00 = i2;
        c201689hd.A04 = i4;
        c201689hd.A02 = iAoS3;
        c201689hd.A03 = iAoS4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c201689hd;
    }

    public HashMap A00() {
        C201689hd c201689hd = this.A01;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("AudioEncoderConfig.bitRate", String.valueOf(64000));
        mapA0w.put("AudioEncoderConfig.sampleRate", String.valueOf(c201689hd.A05));
        mapA0w.put("AudioEncoderConfig.channelCount", String.valueOf(c201689hd.A01));
        mapA0w.put("AudioEncoderConfig.bufferSize", String.valueOf(c201689hd.A00));
        mapA0w.put("AudioEncoderConfig.pcmEncoding", String.valueOf(c201689hd.A04));
        mapA0w.put("AudioEncoderConfig.dequeueInputBufferTimeoutMs", String.valueOf(-1));
        mapA0w.put("AudioEncoderConfig.endOfStreamDequeueOutputBufferTimeoutUs", String.valueOf(c201689hd.A02));
        mapA0w.put("AudioEncoderConfig.maxTryAgainLaterRetries", String.valueOf(c201689hd.A03));
        mapA0w.put("AudioEncoderConfig.aacProfile", String.valueOf(1));
        mapA0w.put("AudioEncoderConfig.audioMimeType", String.valueOf("audio/mp4a-latm"));
        HashMap mapA01 = this.A00.A01();
        HashMap map = new HashMap(mapA0w.size() + mapA01.size());
        map.putAll(mapA01);
        map.putAll(mapA0w);
        return map;
    }

    @Override // p000X.InterfaceC22014AeC
    public C8EM BLP() {
        return C8EM.AUDIO;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C21272AFb c21272AFb = (C21272AFb) obj;
                if (!this.A00.equals(c21272AFb.A00) || !this.A01.equals(c21272AFb.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }
}
