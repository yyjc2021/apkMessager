package p000X;

import android.graphics.Matrix;
import android.opengl.GLException;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import org.webrtc.Logging;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* renamed from: X.QxH, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class SurfaceHolderCallbackC54154QxH implements SurfaceHolder.Callback, VideoSink {
    public static final UUID A0X = new UUID(0, 0);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public Matrix A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Runnable A0H;
    public Runnable A0I;
    public String A0J;
    public ArrayList A0K;
    public ArrayList A0L;
    public UUID A0M;
    public InterfaceC56097Rvm A0N;
    public RunnableC54901RSa A0O;
    public QIE A0P;
    public QO7 A0Q;
    public C52782PtI A0R;
    public InterfaceC55926RsZ A0S;
    public InterfaceC55848Rqw A0T;
    public VideoFrame A0U;
    public C53986QkR A0V;
    public boolean A0W;

    public static void A00(Runnable runnable, SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH) {
        synchronized (surfaceHolderCallbackC54154QxH.A0G) {
            QO7 qo7 = surfaceHolderCallbackC54154QxH.A0Q;
            if (qo7 != null) {
                qo7.A03.post(runnable);
            }
        }
    }

    public static void A01(String str, SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH) {
        Logging.m493d(EglRenderer.TAG, AbstractC10760Rg.A0Z(surfaceHolderCallbackC54154QxH.A0J, str));
    }

    public static void A02(SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH, long j) {
        synchronized (surfaceHolderCallbackC54154QxH.A0F) {
            surfaceHolderCallbackC54154QxH.A09 = j;
            surfaceHolderCallbackC54154QxH.A03 = 0;
            surfaceHolderCallbackC54154QxH.A02 = 0;
            surfaceHolderCallbackC54154QxH.A04 = 0;
            surfaceHolderCallbackC54154QxH.A08 = 0L;
            surfaceHolderCallbackC54154QxH.A07 = 0L;
        }
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        boolean z;
        synchronized (this.A0E) {
            if (!this.A0W) {
                this.A0W = true;
                Logging.m493d("SurfaceEglRenderer", AbstractC10760Rg.A0k(this.A0J, ": ", "Reporting first rendered frame."));
                InterfaceC55848Rqw interfaceC55848Rqw = this.A0T;
                if (interfaceC55848Rqw != null) {
                    interfaceC55848Rqw.C67();
                }
            }
            if (this.A06 != videoFrame.getRotatedWidth() || this.A05 != videoFrame.getRotatedHeight() || this.A01 != videoFrame.rotation) {
                Logging.m493d("SurfaceEglRenderer", AbstractC10760Rg.A0k(this.A0J, ": ", AbstractC10760Rg.A0s("Reporting frame resolution changed to ", "x", " with rotation ", videoFrame.buffer.getWidth(), videoFrame.buffer.getHeight(), videoFrame.rotation)));
                InterfaceC55848Rqw interfaceC55848Rqw2 = this.A0T;
                if (interfaceC55848Rqw2 != null) {
                    interfaceC55848Rqw2.C72(videoFrame.buffer.getWidth(), videoFrame.buffer.getHeight(), videoFrame.rotation);
                }
                this.A06 = videoFrame.getRotatedWidth();
                this.A05 = videoFrame.getRotatedHeight();
                this.A01 = videoFrame.rotation;
            }
        }
        Object obj = this.A0F;
        synchronized (obj) {
            this.A03++;
        }
        synchronized (this.A0G) {
            if (this.A0Q == null) {
                A01("Dropping frame - Not initialized or already released.", this);
                return;
            }
            synchronized (this.A0D) {
                VideoFrame videoFrame2 = this.A0U;
                z = false;
                if (videoFrame2 != null) {
                    z = true;
                    videoFrame2.release();
                }
                this.A0U = videoFrame;
                videoFrame.retain();
                this.A0Q.A03.post(new Runnable() { // from class: X.ROy
                    public static final String __redex_internal_original_name = "EglRenderer$$ExternalSyntheticLambda5";

                    @Override // java.lang.Runnable
                    public final void run() {
                        float f;
                        float f2;
                        float f3;
                        C21858AbX c21858AbX;
                        RSVideoFrame rSVideoFrame;
                        SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH = this.A00;
                        UUID uuid = SurfaceHolderCallbackC54154QxH.A0X;
                        synchronized (surfaceHolderCallbackC54154QxH.A0D) {
                            VideoFrame videoFrame3 = surfaceHolderCallbackC54154QxH.A0U;
                            if (videoFrame3 == null) {
                                return;
                            }
                            surfaceHolderCallbackC54154QxH.A0U = null;
                            InterfaceC56097Rvm interfaceC56097Rvm = surfaceHolderCallbackC54154QxH.A0N;
                            if (interfaceC56097Rvm == null || !interfaceC56097Rvm.hasSurface()) {
                                SurfaceHolderCallbackC54154QxH.A01("Dropping frame - No surface", surfaceHolderCallbackC54154QxH);
                            } else {
                                try {
                                    interfaceC56097Rvm.makeCurrent();
                                    synchronized (surfaceHolderCallbackC54154QxH.A0C) {
                                    }
                                    long jNanoTime = System.nanoTime();
                                    float rotatedWidth = videoFrame3.getRotatedWidth() / videoFrame3.getRotatedHeight();
                                    synchronized (surfaceHolderCallbackC54154QxH.A0B) {
                                        f = surfaceHolderCallbackC54154QxH.A00;
                                        if (f == 0.0f) {
                                            f = rotatedWidth;
                                        }
                                    }
                                    if (rotatedWidth > f) {
                                        f3 = f / rotatedWidth;
                                        f2 = 1.0f;
                                    } else {
                                        f2 = rotatedWidth / f;
                                        f3 = 1.0f;
                                    }
                                    Matrix matrix = surfaceHolderCallbackC54154QxH.A0A;
                                    AbstractC50864Ofz.A1K(matrix);
                                    matrix.preScale(1.0f, 1.0f);
                                    matrix.preScale(f3, f2);
                                    matrix.preTranslate(-0.5f, -0.5f);
                                    try {
                                        try {
                                            AbstractC50864Ofz.A1I();
                                            surfaceHolderCallbackC54154QxH.A0V.A03(matrix, surfaceHolderCallbackC54154QxH.A0S, videoFrame3, surfaceHolderCallbackC54154QxH.A0N.surfaceWidth(), surfaceHolderCallbackC54154QxH.A0N.surfaceHeight());
                                            long jNanoTime2 = System.nanoTime();
                                            synchronized (surfaceHolderCallbackC54154QxH.A0G) {
                                                try {
                                                    if (surfaceHolderCallbackC54154QxH.A0Q != null) {
                                                        surfaceHolderCallbackC54154QxH.A0N.swapBuffers();
                                                        Iterator it = surfaceHolderCallbackC54154QxH.A0L.iterator();
                                                        if (it.hasNext()) {
                                                            it.next();
                                                            System.nanoTime();
                                                            throw AnonymousClass001.A0R("onRender");
                                                        }
                                                        Iterator it2 = surfaceHolderCallbackC54154QxH.A0P.A00.iterator();
                                                        while (it2.hasNext()) {
                                                            it2.next();
                                                            if ((videoFrame3 instanceof C21858AbX) && (c21858AbX = (C21858AbX) videoFrame3) != null && (rSVideoFrame = c21858AbX.A00) != null) {
                                                                rSVideoFrame.onFrameRendered();
                                                            }
                                                        }
                                                        synchronized (surfaceHolderCallbackC54154QxH.A0F) {
                                                            try {
                                                                surfaceHolderCallbackC54154QxH.A07 += AbstractC50863Ofy.A0J(jNanoTime2);
                                                            } catch (Throwable th) {
                                                                throw th;
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                            synchronized (surfaceHolderCallbackC54154QxH.A0F) {
                                                try {
                                                    surfaceHolderCallbackC54154QxH.A04++;
                                                    surfaceHolderCallbackC54154QxH.A08 += jNanoTime2 - jNanoTime;
                                                } catch (Throwable th3) {
                                                    throw th3;
                                                }
                                            }
                                            ArrayList arrayList = surfaceHolderCallbackC54154QxH.A0K;
                                            if (!arrayList.isEmpty()) {
                                                Matrix matrix2 = surfaceHolderCallbackC54154QxH.A0A;
                                                AbstractC50864Ofz.A1K(matrix2);
                                                matrix2.preScale(1.0f, 1.0f);
                                                matrix2.preScale(1.0f, -1.0f);
                                                matrix2.preTranslate(-0.5f, -0.5f);
                                                Iterator it3 = arrayList.iterator();
                                                if (it3.hasNext()) {
                                                    it3.next();
                                                    it3.remove();
                                                    throw AnonymousClass001.A0R("scale");
                                                }
                                            }
                                        } finally {
                                            videoFrame3.release();
                                        }
                                    } catch (C79543mn e) {
                                        Logging.m495e(EglRenderer.TAG, AbstractC10760Rg.A0Z(surfaceHolderCallbackC54154QxH.A0J, "Error while drawing frame"), e);
                                        surfaceHolderCallbackC54154QxH.A0S.release();
                                        surfaceHolderCallbackC54154QxH.A0V.A02();
                                        surfaceHolderCallbackC54154QxH.A0R.A00();
                                    }
                                } catch (GLException e2) {
                                    Logging.m495e(EglRenderer.TAG, AbstractC10760Rg.A0Z(surfaceHolderCallbackC54154QxH.A0J, "Error while eglMakeCurrent"), e2);
                                }
                            }
                        }
                    }
                });
            }
            if (z) {
                synchronized (obj) {
                    this.A02++;
                }
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        ThreadUtils.checkIsOnMainThread();
        Logging.m493d("SurfaceEglRenderer", AbstractC10760Rg.A0k(this.A0J, ": ", AbstractC10760Rg.A0s("surfaceChanged: format: ", " size: ", "x", i, i2, i3)));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        ThreadUtils.checkIsOnMainThread();
        Surface surface = surfaceHolder.getSurface();
        RunnableC54901RSa runnableC54901RSa = this.A0O;
        synchronized (runnableC54901RSa) {
            runnableC54901RSa.A00 = surface;
        }
        A00(runnableC54901RSa, this);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) throws InterruptedException {
        ThreadUtils.checkIsOnMainThread();
        CountDownLatch countDownLatchA17 = AbstractC50863Ofy.A17();
        final RunnableC31511Ub runnableC31511Ub = new RunnableC31511Ub(countDownLatchA17);
        RunnableC54901RSa runnableC54901RSa = this.A0O;
        synchronized (runnableC54901RSa) {
            runnableC54901RSa.A00 = null;
        }
        synchronized (this.A0G) {
            QO7 qo7 = this.A0Q;
            if (qo7 != null) {
                qo7.A03.removeCallbacks(runnableC54901RSa);
                this.A0Q.A03.postAtFrontOfQueue(new Runnable() { // from class: X.RSY
                    public static final String __redex_internal_original_name = "EglRenderer$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH = this;
                        Runnable runnable = runnableC31511Ub;
                        InterfaceC56097Rvm interfaceC56097Rvm = surfaceHolderCallbackC54154QxH.A0N;
                        if (interfaceC56097Rvm != null) {
                            interfaceC56097Rvm.detachCurrent();
                            surfaceHolderCallbackC54154QxH.A0N.releaseSurface();
                        }
                        runnable.run();
                    }
                });
            } else {
                runnableC31511Ub.run();
            }
        }
        ThreadUtils.awaitUninterruptibly(countDownLatchA17);
    }
}
