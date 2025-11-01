package p000X;

import android.media.MediaCodec;
import redex.C$StoreFenceHelper;

/* renamed from: X.PkV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52315PkV extends Exception {
    public C116975eZ codecInfo;
    public String diagnosticInfo;
    public C52315PkV fallbackDecoderInitializationException;
    public String mimeType;
    public boolean secureDecoderRequired;

    /* JADX WARN: Illegal instructions before constructor call */
    public C52315PkV(C132756Mc c132756Mc, C116975eZ c116975eZ, Throwable th, boolean z) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Decoder init failed: ");
        sbA0k.append(c116975eZ.A03);
        String strA0Z = AnonymousClass001.A0Z(c132756Mc, ", ", sbA0k);
        String str = c132756Mc.A0b;
        String diagnosticInfo = th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null;
        super(strA0Z, th);
        this.mimeType = str;
        this.secureDecoderRequired = z;
        this.codecInfo = c116975eZ;
        this.diagnosticInfo = diagnosticInfo;
        this.fallbackDecoderInitializationException = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C52315PkV A00(C52315PkV c52315PkV, C52315PkV c52315PkV2) {
        String message = c52315PkV.getMessage();
        Throwable cause = c52315PkV.getCause();
        String str = c52315PkV.mimeType;
        boolean z = c52315PkV.secureDecoderRequired;
        C116975eZ c116975eZ = c52315PkV.codecInfo;
        String str2 = c52315PkV.diagnosticInfo;
        C52315PkV c52315PkV3 = new C52315PkV(message, cause);
        c52315PkV3.mimeType = str;
        c52315PkV3.secureDecoderRequired = z;
        c52315PkV3.codecInfo = c116975eZ;
        c52315PkV3.diagnosticInfo = str2;
        c52315PkV3.fallbackDecoderInitializationException = c52315PkV2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52315PkV3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C52315PkV(C132756Mc c132756Mc, Throwable th, int i, boolean z) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Decoder init failed: [");
        sbA0k.append(i);
        String strA0Z = AnonymousClass001.A0Z(c132756Mc, "], ", sbA0k);
        String str = c132756Mc.A0b;
        String strA0h = AbstractC10760Rg.A0h("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer2_", "neg_", Math.abs(i));
        super(strA0Z, th);
        this.mimeType = str;
        this.secureDecoderRequired = z;
        this.codecInfo = null;
        this.diagnosticInfo = strA0h;
        this.fallbackDecoderInitializationException = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
