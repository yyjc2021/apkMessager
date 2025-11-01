package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.ColorAdjustmentGLSurfaceView;

/* loaded from: classes8.dex */
public final class JWC {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C39191IiG A01;

    public JWC(FbUserSession fbUserSession, C39191IiG c39191IiG) {
        this.A01 = c39191IiG;
        this.A00 = fbUserSession;
    }

    public void A00(boolean z) {
        JYV jyv;
        ColorAdjustmentGLSurfaceView colorAdjustmentGLSurfaceView;
        C39191IiG c39191IiG = this.A01;
        if (c39191IiG.A00 == null || !c39191IiG.A0W() || (jyv = c39191IiG.A00.A00.A0T) == null) {
            return;
        }
        C42349K4c c42349K4c = jyv.A00;
        CallerContext callerContext = C42349K4c.A1j;
        J7F j7f = c42349K4c.A15;
        if (j7f == null || (colorAdjustmentGLSurfaceView = j7f.A01) == null) {
            return;
        }
        colorAdjustmentGLSurfaceView.A00.A0H = z;
        colorAdjustmentGLSurfaceView.requestRender();
    }
}
