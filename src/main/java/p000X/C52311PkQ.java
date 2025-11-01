package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.PkQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52311PkQ extends Exception {
    public C116975eZ codecInfo;
    public String diagnosticInfo;
    public C52311PkQ fallbackDecoderInitializationException;
    public String mimeType;
    public boolean secureDecoderRequired;

    /* JADX WARN: Illegal instructions before constructor call */
    public C52311PkQ(C132756Mc c132756Mc, Throwable th, int i, boolean z) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Decoder init failed: [");
        sbA0k.append(i);
        String strA0Z = AnonymousClass001.A0Z(c132756Mc, "], ", sbA0k);
        String str = c132756Mc.A0b;
        String strA0h = AbstractC10760Rg.A0h("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer3_", "neg_", Math.abs(i));
        super(strA0Z, th);
        this.mimeType = str;
        this.secureDecoderRequired = z;
        this.codecInfo = null;
        this.diagnosticInfo = strA0h;
        this.fallbackDecoderInitializationException = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
