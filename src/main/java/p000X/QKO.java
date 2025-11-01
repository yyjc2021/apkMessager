package p000X;

import android.media.MediaCodec;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QKO {
    public byte[] A00;
    public byte[] A01;
    public int[] A02;
    public int[] A03;
    public final MediaCodec.CryptoInfo A04;
    public final C52494PoL A05;

    public QKO() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.A04 = cryptoInfo;
        C52494PoL c52494PoL = new C52494PoL();
        c52494PoL.A01 = cryptoInfo;
        c52494PoL.A00 = new MediaCodec.CryptoInfo.Pattern(0, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c52494PoL;
    }
}
