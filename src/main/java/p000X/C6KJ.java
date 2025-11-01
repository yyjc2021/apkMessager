package p000X;

import android.media.MediaCodec;

/* renamed from: X.6KJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6KJ {
    public byte[] A00;
    public byte[] A01;
    public int[] A02;
    public int[] A03;
    public final MediaCodec.CryptoInfo A04;
    public final C6KK A05;

    public C6KJ() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.A04 = cryptoInfo;
        this.A05 = new C6KK(cryptoInfo);
    }

    public void A00(int i) {
        if (i != 0) {
            int[] iArr = this.A02;
            if (iArr == null) {
                iArr = new int[1];
                this.A02 = iArr;
                this.A04.numBytesOfClearData = iArr;
            }
            iArr[0] = iArr[0] + i;
        }
    }
}
