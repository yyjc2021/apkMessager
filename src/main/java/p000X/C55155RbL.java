package p000X;

import org.webrtc.legacy.SurfaceTextureHelper;

/* renamed from: X.RbL, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55155RbL implements SurfaceTextureHelper.OnTextureFrameAvailableListener {
    public final /* synthetic */ R4H A00;

    public C55155RbL(R4H r4h) {
        this.A00 = r4h;
    }

    @Override // org.webrtc.legacy.SurfaceTextureHelper.OnTextureFrameAvailableListener
    public void onTextureFrameAvailable(int i, float[] fArr, long j) {
        C24750yX.A0G(fArr, 1);
        R4H r4h = this.A00;
        if (r4h.A0H.get()) {
            QRk qRk = r4h.A05;
            qRk.A03("countOnTextureFrameAvailable");
            InterfaceC22235AiE interfaceC22235AiE = r4h.A0G;
            if (interfaceC22235AiE == null) {
                qRk.A03("countOnTextureFrameAvailableNullCaptureSink");
                return;
            }
            qRk.A03("countOnCapturedFrameTex");
            int i2 = ((QKn) C273418w.A0D(r4h.A0D)).A02;
            int i3 = ((QKn) C273418w.A0D(r4h.A0D)).A01;
            C273418w.A0D(((QKn) C273418w.A0D(r4h.A0D)).A08);
            AbstractC93764aE.A0i();
            interfaceC22235AiE.onCapturedFrameTex(i2, i3, fArr, i, j, C18N.A1X(C1CO.A08(), 36312522558608648L));
        }
    }
}
