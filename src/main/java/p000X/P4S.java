package p000X;

import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.rsys.videorender.gen.VideoRenderFrameCallback;

/* loaded from: classes10.dex */
public final class P4S extends VideoRenderFrameCallback {
    public final /* synthetic */ InterfaceC55703Rn4 A00;

    public P4S(InterfaceC55703Rn4 interfaceC55703Rn4) {
        this.A00 = interfaceC55703Rn4;
    }

    @Override // com.facebook.rsys.videorender.gen.VideoRenderFrameCallback
    public void onFrame(RSVideoFrame rSVideoFrame, int i) {
        C24750yX.A0G(rSVideoFrame, 0);
        this.A00.C6r(rSVideoFrame);
    }
}
