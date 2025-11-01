package p000X;

import org.webrtc.legacy.SurfaceTextureHelper;

/* renamed from: X.RbM, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55156RbM implements SurfaceTextureHelper.OnTextureFrameAvailableListener {
    public final /* synthetic */ R4I A00;

    public C55156RbM(R4I r4i) {
        this.A00 = r4i;
    }

    @Override // org.webrtc.legacy.SurfaceTextureHelper.OnTextureFrameAvailableListener
    public void onTextureFrameAvailable(int i, float[] fArr, long j) {
        C24750yX.A0G(fArr, 1);
        R4I r4i = this.A00;
        QRk qRk = r4i.A0C;
        qRk.A03("countOnTextureFrameAvailable");
        InterfaceC22235AiE interfaceC22235AiE = r4i.A0K;
        if (interfaceC22235AiE == null) {
            qRk.A03("countOnTextureFrameAvailableNullCaptureSink");
            return;
        }
        qRk.A03("countOnCapturedFrameTex");
        int i2 = r4i.A01;
        int i3 = r4i.A00;
        r4i.A0G.get();
        AbstractC93764aE.A0i();
        interfaceC22235AiE.onCapturedFrameTex(i2, i3, fArr, i, j, C18N.A1X(C1CO.A08(), 36312522558608648L));
    }
}
