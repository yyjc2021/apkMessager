package p000X;

import android.graphics.Matrix;
import android.opengl.GLException;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;

/* renamed from: X.ROm */
/* loaded from: classes10.dex */
public final class RunnableC54820ROm implements Runnable {
    public static final String __redex_internal_original_name = "AlphaMaskEglRenderer$onFrame$2$1$1";
    public final /* synthetic */ TextureViewSurfaceTextureListenerC54163QxS A00;

    public RunnableC54820ROm(TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS) {
        this.A00 = textureViewSurfaceTextureListenerC54163QxS;
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        float f2;
        float f3;
        TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS = this.A00;
        UUID uuid = TextureViewSurfaceTextureListenerC54163QxS.A0Z;
        synchronized (textureViewSurfaceTextureListenerC54163QxS.A0G) {
            VideoFrame videoFrame = textureViewSurfaceTextureListenerC54163QxS.A0V;
            if (videoFrame == null) {
                return;
            }
            textureViewSurfaceTextureListenerC54163QxS.A0V = null;
            InterfaceC56097Rvm interfaceC56097Rvm = textureViewSurfaceTextureListenerC54163QxS.A0Q;
            if (interfaceC56097Rvm == null || !interfaceC56097Rvm.hasSurface()) {
                TextureViewSurfaceTextureListenerC54163QxS.A01(textureViewSurfaceTextureListenerC54163QxS, "Dropping frame - No surface");
            } else {
                try {
                    interfaceC56097Rvm.makeCurrent();
                    synchronized (textureViewSurfaceTextureListenerC54163QxS.A0F) {
                    }
                    long jNanoTime = System.nanoTime();
                    boolean z = textureViewSurfaceTextureListenerC54163QxS.A0X;
                    int rotatedWidth = videoFrame.getRotatedWidth();
                    if (z) {
                        rotatedWidth /= 2;
                    }
                    float rotatedHeight = rotatedWidth / videoFrame.getRotatedHeight();
                    synchronized (textureViewSurfaceTextureListenerC54163QxS.A0E) {
                        f = textureViewSurfaceTextureListenerC54163QxS.A00;
                        if (f == 0.0f) {
                            f = rotatedHeight;
                        }
                    }
                    try {
                        try {
                            if (textureViewSurfaceTextureListenerC54163QxS.A0D == C0RG.A01) {
                                f2 = 1.0f;
                            } else if (rotatedHeight > f) {
                                f3 = f / rotatedHeight;
                                f2 = 1.0f;
                                Matrix matrix = textureViewSurfaceTextureListenerC54163QxS.A0A;
                                AbstractC50864Ofz.A1K(matrix);
                                matrix.preScale(1.0f, 1.0f);
                                matrix.preScale(f3, f2);
                                matrix.preTranslate(-0.5f, -0.5f);
                                AbstractC50864Ofz.A1I();
                                textureViewSurfaceTextureListenerC54163QxS.A0W.A03(matrix, textureViewSurfaceTextureListenerC54163QxS.A0T, videoFrame, interfaceC56097Rvm.surfaceWidth(), interfaceC56097Rvm.surfaceHeight());
                                long jNanoTime2 = System.nanoTime();
                                synchronized (textureViewSurfaceTextureListenerC54163QxS.A0J) {
                                    try {
                                        if (textureViewSurfaceTextureListenerC54163QxS.A0R != null) {
                                            C24750yX.areEqual(textureViewSurfaceTextureListenerC54163QxS.A0P, TextureViewSurfaceTextureListenerC54163QxS.A0Z);
                                            InterfaceC56097Rvm interfaceC56097Rvm2 = textureViewSurfaceTextureListenerC54163QxS.A0Q;
                                            if (interfaceC56097Rvm2 != null) {
                                                interfaceC56097Rvm2.swapBuffers();
                                            }
                                            Iterator itA0z = C18N.A0z(textureViewSurfaceTextureListenerC54163QxS.A0O);
                                            if (itA0z.hasNext()) {
                                                C24750yX.A0C(itA0z.next());
                                                System.nanoTime();
                                                throw AnonymousClass001.A0R("onRender");
                                            }
                                            Iterator itA0z2 = C18N.A0z(textureViewSurfaceTextureListenerC54163QxS.A0C.A00);
                                            if (itA0z2.hasNext()) {
                                                C24750yX.A0C(itA0z2.next());
                                                throw AnonymousClass001.A0R("onFrameDrawn");
                                            }
                                            synchronized (textureViewSurfaceTextureListenerC54163QxS.A0I) {
                                                try {
                                                    textureViewSurfaceTextureListenerC54163QxS.A07 += AbstractC50863Ofy.A0J(jNanoTime2);
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                synchronized (textureViewSurfaceTextureListenerC54163QxS.A0I) {
                                    try {
                                        textureViewSurfaceTextureListenerC54163QxS.A04++;
                                        textureViewSurfaceTextureListenerC54163QxS.A08 += jNanoTime2 - jNanoTime;
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                                ArrayList arrayList = textureViewSurfaceTextureListenerC54163QxS.A0N;
                                if (!arrayList.isEmpty()) {
                                    Matrix matrix2 = textureViewSurfaceTextureListenerC54163QxS.A0A;
                                    AbstractC50864Ofz.A1K(matrix2);
                                    matrix2.preScale(1.0f, 1.0f);
                                    matrix2.preScale(1.0f, -1.0f);
                                    matrix2.preTranslate(-0.5f, -0.5f);
                                    Iterator itA0z3 = C18N.A0z(arrayList);
                                    if (itA0z3.hasNext()) {
                                        C24750yX.A0C(itA0z3.next());
                                        itA0z3.remove();
                                        throw AnonymousClass001.A0R("getScale");
                                    }
                                }
                            } else {
                                f2 = rotatedHeight / f;
                            }
                            AbstractC50864Ofz.A1I();
                            textureViewSurfaceTextureListenerC54163QxS.A0W.A03(matrix, textureViewSurfaceTextureListenerC54163QxS.A0T, videoFrame, interfaceC56097Rvm.surfaceWidth(), interfaceC56097Rvm.surfaceHeight());
                            long jNanoTime22 = System.nanoTime();
                            synchronized (textureViewSurfaceTextureListenerC54163QxS.A0J) {
                            }
                        } finally {
                            videoFrame.release();
                        }
                    } catch (C79543mn e) {
                        Logging.m495e(EglRenderer.TAG, AbstractC10760Rg.A0Z(textureViewSurfaceTextureListenerC54163QxS.A0M, "Error while drawing frame"), e);
                        InterfaceC55926RsZ interfaceC55926RsZ = textureViewSurfaceTextureListenerC54163QxS.A0T;
                        if (interfaceC55926RsZ != null) {
                            interfaceC55926RsZ.release();
                        }
                        textureViewSurfaceTextureListenerC54163QxS.A0W.A02();
                        textureViewSurfaceTextureListenerC54163QxS.A0S.A00();
                    }
                    f3 = 1.0f;
                    Matrix matrix3 = textureViewSurfaceTextureListenerC54163QxS.A0A;
                    AbstractC50864Ofz.A1K(matrix3);
                    matrix3.preScale(1.0f, 1.0f);
                    matrix3.preScale(f3, f2);
                    matrix3.preTranslate(-0.5f, -0.5f);
                } catch (GLException e2) {
                    Logging.m495e(EglRenderer.TAG, AbstractC10760Rg.A0Z(textureViewSurfaceTextureListenerC54163QxS.A0M, "Error while eglMakeCurrent"), e2);
                }
            }
        }
    }
}
