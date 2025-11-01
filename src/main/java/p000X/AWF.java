package p000X;

import android.graphics.Point;
import org.webrtc.legacy.SurfaceTextureHelper;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AWF implements SurfaceTextureHelper.OnTextureFrameAvailableListener {
    public final /* synthetic */ C21155AAl A00;

    public AWF(C21155AAl c21155AAl) {
        this.A00 = c21155AAl;
    }

    @Override // org.webrtc.legacy.SurfaceTextureHelper.OnTextureFrameAvailableListener
    public final void onTextureFrameAvailable(int i, float[] fArr, long j) {
        C24750yX.A0G(fArr, 1);
        C21155AAl c21155AAl = this.A00;
        if (c21155AAl.A07()) {
            SurfaceTextureHelper surfaceTextureHelper = c21155AAl.A0U;
            if (surfaceTextureHelper != null) {
                surfaceTextureHelper.returnTextureFrame();
            }
        } else {
            C9HE c9he = new C9HE();
            c9he.A00 = i;
            c9he.A02 = fArr;
            c9he.A01 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c21155AAl.A0C = c9he;
            InterfaceC22235AiE interfaceC22235AiE = c21155AAl.A0Q;
            if (interfaceC22235AiE != null) {
                Point point = c21155AAl.A07;
                if (point == null) {
                    C24750yX.A0O("size");
                    throw C0RU.createAndThrow();
                }
                interfaceC22235AiE.onCapturedFrameTex(point.x, point.y, fArr, i, j, true);
            }
        }
        c21155AAl.A03 = C273418w.A01(c21155AAl.A0E);
    }
}
