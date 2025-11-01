package p000X;

import org.webrtc.legacy.SurfaceTextureHelper;

/* loaded from: classes5.dex */
public final class AWG implements SurfaceTextureHelper.OnTextureFrameAvailableListener {
    public InterfaceC22235AiE A00;
    public final /* synthetic */ C9CD A01;

    public AWG(C9CD c9cd, InterfaceC22235AiE interfaceC22235AiE) {
        this.A01 = c9cd;
        C06D.A05(AnonymousClass001.A1S(interfaceC22235AiE), "TextureFrame cannot be used without MediaCaptureSinkInterface.");
        this.A00 = interfaceC22235AiE;
    }

    @Override // org.webrtc.legacy.SurfaceTextureHelper.OnTextureFrameAvailableListener
    public void onTextureFrameAvailable(int i, float[] fArr, long j) {
        InterfaceC22235AiE interfaceC22235AiE = this.A00;
        C9CD c9cd = this.A01;
        interfaceC22235AiE.onCapturedFrameTex(c9cd.A07, c9cd.A06, fArr, i, j, c9cd.A0P);
    }
}
