package p000X;

import android.media.MediaCodec;
import redex.C$StoreFenceHelper;

/* renamed from: X.PkU, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52314PkU extends Exception {
    public C116975eZ codecInfo;
    public String diagnosticInfo;
    public C52314PkU fallbackDecoderInitializationException;
    public String mimeType;
    public boolean secureDecoderRequired;

    /* JADX WARN: Illegal instructions before constructor call */
    public C52314PkU(C132756Mc c132756Mc, C116975eZ c116975eZ, Throwable th, boolean z) {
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

    public static C52314PkU A00(C52314PkU c52314PkU, C52314PkU c52314PkU2) {
        String message = c52314PkU.getMessage();
        Throwable cause = c52314PkU.getCause();
        String str = c52314PkU.mimeType;
        boolean z = c52314PkU.secureDecoderRequired;
        C116975eZ c116975eZ = c52314PkU.codecInfo;
        String str2 = c52314PkU.diagnosticInfo;
        C52314PkU c52314PkU3 = new C52314PkU(message, cause);
        c52314PkU3.mimeType = str;
        c52314PkU3.secureDecoderRequired = z;
        c52314PkU3.codecInfo = c116975eZ;
        c52314PkU3.diagnosticInfo = str2;
        c52314PkU3.fallbackDecoderInitializationException = c52314PkU2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52314PkU3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C52314PkU(C132756Mc c132756Mc, Throwable th, int i, boolean z) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Decoder init failed: [");
        sbA0k.append(i);
        String strA0Z = AnonymousClass001.A0Z(c132756Mc, "], ", sbA0k);
        String str = c132756Mc.A0b;
        String strA0h = AbstractC10760Rg.A0h("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", "neg_", Math.abs(i));
        super(strA0Z, th);
        this.mimeType = str;
        this.secureDecoderRequired = z;
        this.codecInfo = null;
        this.diagnosticInfo = strA0h;
        this.fallbackDecoderInitializationException = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
