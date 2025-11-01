package p000X;

import android.graphics.Point;
import android.opengl.GLES20;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.util.concurrent.CountDownLatch;
import org.webrtc.EglBase$Context;
import org.webrtc.Logging;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* renamed from: X.Os4 */
/* loaded from: classes10.dex */
public final class SurfaceHolderCallbackC51379Os4 extends SurfaceView implements InterfaceC55848Rqw, SurfaceHolder.Callback, VideoSink {
    public int A00;
    public int A01;
    public String A02;
    public QNT A03;
    public SurfaceHolderCallbackC54154QxH A04;

    public void A00() {
        final SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH = this.A04;
        SurfaceHolderCallbackC54154QxH.A01("Releasing.", surfaceHolderCallbackC54154QxH);
        final CountDownLatch countDownLatchA17 = AbstractC50863Ofy.A17();
        synchronized (surfaceHolderCallbackC54154QxH.A0G) {
            QO7 qo7 = surfaceHolderCallbackC54154QxH.A0Q;
            if (qo7 == null) {
                SurfaceHolderCallbackC54154QxH.A01(AbstractC22351AkC.A00(262), surfaceHolderCallbackC54154QxH);
                return;
            }
            qo7.A03.removeCallbacks(surfaceHolderCallbackC54154QxH.A0I);
            QO7 qo72 = surfaceHolderCallbackC54154QxH.A0Q;
            Runnable runnable = surfaceHolderCallbackC54154QxH.A0H;
            HandlerC51349OrS handlerC51349OrS = qo72.A03;
            synchronized (handlerC51349OrS.A00) {
                handlerC51349OrS.A01.remove(runnable);
            }
            surfaceHolderCallbackC54154QxH.A0Q.A03.postAtFrontOfQueue(new Runnable() { // from class: X.RSZ
                public static final String __redex_internal_original_name = "EglRenderer$$ExternalSyntheticLambda4";

                @Override // java.lang.Runnable
                public final void run() {
                    SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH2 = surfaceHolderCallbackC54154QxH;
                    CountDownLatch countDownLatch = countDownLatchA17;
                    synchronized (InterfaceC56097Rvm.A00) {
                        GLES20.glUseProgram(0);
                    }
                    InterfaceC55926RsZ interfaceC55926RsZ = surfaceHolderCallbackC54154QxH2.A0S;
                    if (interfaceC55926RsZ != null) {
                        interfaceC55926RsZ.release();
                        surfaceHolderCallbackC54154QxH2.A0S = null;
                    }
                    surfaceHolderCallbackC54154QxH2.A0V.A02();
                    surfaceHolderCallbackC54154QxH2.A0R.A00();
                    if (surfaceHolderCallbackC54154QxH2.A0N != null) {
                        SurfaceHolderCallbackC54154QxH.A01("eglBase detach and release.", surfaceHolderCallbackC54154QxH2);
                        surfaceHolderCallbackC54154QxH2.A0N.detachCurrent();
                        surfaceHolderCallbackC54154QxH2.A0N.release();
                        surfaceHolderCallbackC54154QxH2.A0N = null;
                    }
                    surfaceHolderCallbackC54154QxH2.A0L.clear();
                    surfaceHolderCallbackC54154QxH2.A0K.clear();
                    countDownLatch.countDown();
                }
            });
            QO7 qo73 = surfaceHolderCallbackC54154QxH.A0Q;
            HandlerC51349OrS handlerC51349OrS2 = qo73.A03;
            InterfaceC56222RyQ interfaceC56222RyQ = qo73.A02;
            interfaceC56222RyQ.getClass();
            handlerC51349OrS2.post(new RP1(interfaceC56222RyQ));
            handlerC51349OrS2.getLooper().quitSafely();
            surfaceHolderCallbackC54154QxH.A0Q = null;
            ThreadUtils.awaitUninterruptibly(countDownLatchA17);
            synchronized (surfaceHolderCallbackC54154QxH.A0D) {
                VideoFrame videoFrame = surfaceHolderCallbackC54154QxH.A0U;
                if (videoFrame != null) {
                    videoFrame.release();
                    surfaceHolderCallbackC54154QxH.A0U = null;
                }
            }
            SurfaceHolderCallbackC54154QxH.A01(AbstractC22351AkC.A00(390), surfaceHolderCallbackC54154QxH);
        }
    }

    public void A01(EglBase$Context eglBase$Context) {
        int[] iArr = InterfaceC56097Rvm.A03;
        C55500RjA c55500RjA = new C55500RjA();
        ThreadUtils.checkIsOnMainThread();
        this.A01 = 0;
        this.A00 = 0;
        SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH = this.A04;
        ThreadUtils.checkIsOnMainThread();
        surfaceHolderCallbackC54154QxH.A0T = this;
        synchronized (surfaceHolderCallbackC54154QxH.A0E) {
            surfaceHolderCallbackC54154QxH.A0W = false;
            surfaceHolderCallbackC54154QxH.A06 = 0;
            surfaceHolderCallbackC54154QxH.A05 = 0;
            surfaceHolderCallbackC54154QxH.A01 = 0;
        }
        QO7 qo7A00 = QO7.A00(eglBase$Context, iArr);
        synchronized (surfaceHolderCallbackC54154QxH.A0G) {
            if (surfaceHolderCallbackC54154QxH.A0Q != null) {
                throw C18O.A0W(surfaceHolderCallbackC54154QxH.A0J, "Already initialized");
            }
            SurfaceHolderCallbackC54154QxH.A01("Initializing EglRenderer", surfaceHolderCallbackC54154QxH);
            surfaceHolderCallbackC54154QxH.A0Q = qo7A00;
            surfaceHolderCallbackC54154QxH.A0S = c55500RjA;
            Runnable runnable = surfaceHolderCallbackC54154QxH.A0H;
            HandlerC51349OrS handlerC51349OrS = qo7A00.A03;
            synchronized (handlerC51349OrS.A00) {
                try {
                    handlerC51349OrS.A01.add(runnable);
                } catch (Throwable th) {
                    throw th;
                }
            }
            surfaceHolderCallbackC54154QxH.A0N = qo7A00.A01();
            HandlerC51349OrS handlerC51349OrS2 = qo7A00.A03;
            handlerC51349OrS2.post(surfaceHolderCallbackC54154QxH.A0O);
            SurfaceHolderCallbackC54154QxH.A02(surfaceHolderCallbackC54154QxH, System.nanoTime());
            AbstractC50865Og0.A1M(handlerC51349OrS2, surfaceHolderCallbackC54154QxH.A0I);
        }
    }

    @Override // p000X.InterfaceC55848Rqw
    public void C67() {
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0007  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x000a A[PHI: r0
      0x000a: PHI (r0v4 int) = (r0v0 int), (r0v5 int) binds: [B:23:0x0008, B:21:0x0005] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x000c A[PHI: r0
      0x000c: PHI (r0v3 int) = (r0v0 int), (r0v4 int) binds: [B:23:0x0008, B:24:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC55848Rqw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C72(final int i, int i2, int i3) {
        final int i4;
        if (i3 != 0) {
            i4 = i2;
            if (i3 == 180) {
                i4 = i;
                if (i3 != 0) {
                    if (i3 == 180) {
                        i = i2;
                    }
                }
            }
        }
        Runnable runnable = new Runnable() { // from class: X.RUR
            public static final String __redex_internal_original_name = "SurfaceViewRenderer$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                SurfaceHolderCallbackC51379Os4 surfaceHolderCallbackC51379Os4 = this.A02;
                int i5 = i4;
                int i6 = i;
                surfaceHolderCallbackC51379Os4.A01 = i5;
                surfaceHolderCallbackC51379Os4.A00 = i6;
                ThreadUtils.checkIsOnMainThread();
                surfaceHolderCallbackC51379Os4.getHolder().setSizeFromLayout();
                surfaceHolderCallbackC51379Os4.requestLayout();
            }
        };
        if (Thread.currentThread() == AbstractC36437HSs.A15()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        this.A04.onFrame(videoFrame);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ThreadUtils.checkIsOnMainThread();
        SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH = this.A04;
        float f = (i3 - i) / (i4 - i2);
        synchronized (surfaceHolderCallbackC54154QxH.A0B) {
            surfaceHolderCallbackC54154QxH.A00 = f;
        }
        ThreadUtils.checkIsOnMainThread();
        getHolder().setSizeFromLayout();
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        ThreadUtils.checkIsOnMainThread();
        Point pointA00 = this.A03.A00(i, i2, this.A01, this.A00);
        setMeasuredDimension(pointA00.x, pointA00.y);
        Logging.m493d("SurfaceViewRenderer", AbstractC10760Rg.A0k(this.A02, ": ", AbstractC10760Rg.A0C(pointA00.x, pointA00.y, "onMeasure(). New size: ", "x")));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        ThreadUtils.checkIsOnMainThread();
        ThreadUtils.checkIsOnMainThread();
        getHolder().setSizeFromLayout();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }
}
