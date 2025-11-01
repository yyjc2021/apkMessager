package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.ColorAdjustmentGLSurfaceView;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.KUe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43004KUe implements Runnable {
    public static final String __redex_internal_original_name = "ColorAdjustmentGLSurfaceView$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ColorAdjustmentGLSurfaceView A01;

    public RunnableC43004KUe(FbUserSession fbUserSession, ColorAdjustmentGLSurfaceView colorAdjustmentGLSurfaceView) {
        this.A01 = colorAdjustmentGLSurfaceView;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        ColorAdjustmentGLSurfaceView colorAdjustmentGLSurfaceView = this.A01;
        C42117Jvk c42117Jvk = colorAdjustmentGLSurfaceView.A00;
        if (c42117Jvk.A0A != null) {
            GLES20.glBindFramebuffer(36160, c42117Jvk.A05);
            GLES20.glBindTexture(3553, c42117Jvk.A06);
            C42117Jvk.A03("bind fbo and texture");
            GLES20.glTexImage2D(3553, 0, 6408, c42117Jvk.A08, c42117Jvk.A07, 0, 6408, 5121, null);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, c42117Jvk.A06, 0);
            C42117Jvk.A03("initialize and attach texture to frame buffer object");
            c42117Jvk.A0G = true;
            c42117Jvk.onDrawFrame(null);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(c42117Jvk.A08 * c42117Jvk.A07 * 4);
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            GLES20.glReadPixels(0, 0, c42117Jvk.A08, c42117Jvk.A07, 6408, 5121, byteBufferAllocateDirect);
            C42117Jvk.A03("read pixels");
            C4KU c4ku = c42117Jvk.A0D;
            if (c4ku != null) {
                C2D2 c2d2A03 = c4ku.A03(c42117Jvk.A08, c42117Jvk.A07);
                AbstractC22353AkE.A0D(c2d2A03).copyPixelsFromBuffer(byteBufferAllocateDirect);
                Matrix matrixA0T = AbstractC36435HSq.A0T();
                matrixA0T.preScale(1.0f, -1.0f);
                C2D2 c2d2 = c42117Jvk.A0C;
                if (c2d2 != null) {
                    c2d2.close();
                }
                c42117Jvk.A0C = C4KU.A00((Bitmap) c2d2A03.A09(), matrixA0T, c42117Jvk.A0D, 0, 0, c42117Jvk.A08, c42117Jvk.A07, false);
            }
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glBindTexture(3553, c42117Jvk.A09);
            C42117Jvk.A03("restore default frame buffer");
            C42117Jvk.A01(c42117Jvk);
            c42117Jvk.A0G = false;
        }
        C40652JMu c40652JMu = colorAdjustmentGLSurfaceView.A01;
        if (c40652JMu != null) {
            final C2D2 c2d22 = c42117Jvk.A0C;
            final C41975Jt3 c41975Jt3 = c40652JMu.A00;
            if (c2d22 != null) {
                c2d22.A09();
                C42349K4c c42349K4c = c41975Jt3.A00;
                CallerContext callerContext = C42349K4c.A1j;
                ((C1CI) c42349K4c.A0A.get()).A04(new Runnable() { // from class: X.KUi
                    public static final String __redex_internal_original_name = "MontageComposerController$CanvasControllerDelegate$$ExternalSyntheticLambda3";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C43961wV c43961wV;
                        C43961wV c43961wV2;
                        C41975Jt3 c41975Jt32 = c41975Jt3;
                        C2D2 c2d23 = c2d22;
                        C42349K4c c42349K4c2 = c41975Jt32.A00;
                        CallerContext callerContext2 = C42349K4c.A1j;
                        KDA kda = c42349K4c2.A1L;
                        InterfaceC44619Kzd interfaceC44619KzdA00 = KDA.A00(kda);
                        if (interfaceC44619KzdA00 != null) {
                            interfaceC44619KzdA00.DA7(AbstractC22353AkE.A0D(c2d23), C42349K4c.A02(c42349K4c2));
                            C53779Qay c53779Qay = c42349K4c2.A1I;
                            if (c53779Qay != null) {
                                c53779Qay.A04(c2d23.A07());
                                if (kda.A0K.Ba8()) {
                                    J7F j7f = c42349K4c2.A15;
                                    if (j7f != null && (c43961wV2 = j7f.A02) != null) {
                                        c43961wV2.A03();
                                    }
                                    c42349K4c2.A1I.A03();
                                }
                            }
                        }
                        J7F j7f2 = c42349K4c2.A15;
                        if (j7f2 == null || (c43961wV = j7f2.A02) == null) {
                            return;
                        }
                        c43961wV.A03();
                    }
                });
            }
        }
    }
}
