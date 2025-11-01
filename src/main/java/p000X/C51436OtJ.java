package p000X;

import android.media.MediaCodec;

/* renamed from: X.OtJ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C51436OtJ extends AbstractC52278Pjl {
    public final C116975eZ codecInfo;
    public final String diagnosticInfo;
    public final int errorCode;

    public C51436OtJ(C116975eZ c116975eZ, Throwable th) {
        super(AbstractC10760Rg.A0Z("Decoder failed: ", c116975eZ == null ? null : c116975eZ.A03), th);
        this.codecInfo = c116975eZ;
        boolean z = th instanceof MediaCodec.CodecException;
        this.diagnosticInfo = z ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null;
        this.errorCode = z ? ((MediaCodec.CodecException) th).getErrorCode() : 0;
    }
}
