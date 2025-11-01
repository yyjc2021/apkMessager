package p000X;

import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.display.VirtualDisplay;
import android.view.Surface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.screenshare.gen.ScreenShareModel;
import org.webrtc.legacy.SurfaceTextureHelper;

/* loaded from: classes5.dex */
public final class ADG implements InterfaceC21969AdS {
    public final /* synthetic */ C21155AAl A00;

    public ADG(C21155AAl c21155AAl) {
        this.A00 = c21155AAl;
    }

    @Override // p000X.InterfaceC21969AdS
    public void onRotationChanged(int i) {
        SurfaceTexture surfaceTexture;
        ScreenShareModel screenShareModel;
        int i2;
        FbUserSession fbUserSessionA03 = C1BN.A03();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36311942740775016L);
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        boolean z = false;
        if (c80113nmA00 != null && (screenShareModel = (ScreenShareModel) AbstractC165607oQ.A0u(c80113nmA00).A00(ScreenShareModel.class)) != null && ((i2 = screenShareModel.screenShareState) == 2 || i2 == 1)) {
            z = true;
        }
        C273418w c273418wA0S = AbstractC165607oQ.A0S(fbUserSessionA03);
        if (zA1X) {
            if (!z) {
                return;
            }
        } else if (!AbstractC165637oT.A1Y(c273418wA0S)) {
            return;
        }
        C21155AAl c21155AAl = this.A00;
        SurfaceTextureHelper surfaceTextureHelper = c21155AAl.A0U;
        if (surfaceTextureHelper == null || (surfaceTexture = surfaceTextureHelper.surfaceTexture) == null || c21155AAl.A08 == null) {
            return;
        }
        int i3 = C18O.A08(c21155AAl.A05).densityDpi;
        Point pointA00 = C21155AAl.A00(c21155AAl);
        c21155AAl.A07 = pointA00;
        surfaceTexture.setDefaultBufferSize(pointA00.x, pointA00.y);
        c21155AAl.A0A = new Surface(surfaceTexture);
        VirtualDisplay virtualDisplay = c21155AAl.A08;
        if (virtualDisplay != null) {
            Point point = c21155AAl.A07;
            if (point == null) {
                C24750yX.A0O("size");
                throw C0RU.createAndThrow();
            }
            virtualDisplay.resize(point.x, point.y, i3);
        }
        VirtualDisplay virtualDisplay2 = c21155AAl.A08;
        if (virtualDisplay2 != null) {
            virtualDisplay2.setSurface(c21155AAl.A0A);
        }
    }
}
