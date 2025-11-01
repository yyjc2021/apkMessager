package p000X;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import org.webrtc.Logging;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* renamed from: X.QxS, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class TextureViewSurfaceTextureListenerC54163QxS implements TextureView.SurfaceTextureListener, VideoSink {
    public static final UUID A0Z = new UUID(0, 0);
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
    public RSN A0B;
    public QI3 A0C;
    public Integer A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Runnable A0K;
    public Runnable A0L;
    public String A0M;
    public ArrayList A0N;
    public ArrayList A0O;
    public UUID A0P;
    public InterfaceC56097Rvm A0Q;
    public QO7 A0R;
    public C52782PtI A0S;
    public InterfaceC55926RsZ A0T;
    public InterfaceC55848Rqw A0U;
    public VideoFrame A0V;
    public C53986QkR A0W;
    public boolean A0X;
    public boolean A0Y;

    public static final void A00(TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS, long j) {
        synchronized (textureViewSurfaceTextureListenerC54163QxS.A0I) {
            textureViewSurfaceTextureListenerC54163QxS.A09 = j;
            textureViewSurfaceTextureListenerC54163QxS.A03 = 0;
            textureViewSurfaceTextureListenerC54163QxS.A02 = 0;
            textureViewSurfaceTextureListenerC54163QxS.A04 = 0;
            textureViewSurfaceTextureListenerC54163QxS.A08 = 0L;
            textureViewSurfaceTextureListenerC54163QxS.A07 = 0L;
        }
    }

    public static final void A01(TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS, String str) {
        Logging.m493d(EglRenderer.TAG, AbstractC10760Rg.A0Z(textureViewSurfaceTextureListenerC54163QxS.A0M, str));
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        boolean z;
        HandlerC51349OrS handlerC51349OrS;
        C24750yX.A0G(videoFrame, 0);
        synchronized (this.A0H) {
            if (!this.A0Y) {
                this.A0Y = true;
                InterfaceC55848Rqw interfaceC55848Rqw = this.A0U;
                if (interfaceC55848Rqw != null) {
                    interfaceC55848Rqw.C67();
                }
            }
            int rotatedWidth = this.A0X ? videoFrame.getRotatedWidth() / 2 : videoFrame.getRotatedWidth();
            int width = this.A0X ? videoFrame.buffer.getWidth() / 2 : videoFrame.buffer.getWidth();
            if (this.A06 != rotatedWidth || this.A05 != videoFrame.getRotatedHeight() || this.A01 != videoFrame.rotation) {
                InterfaceC55848Rqw interfaceC55848Rqw2 = this.A0U;
                if (interfaceC55848Rqw2 != null) {
                    interfaceC55848Rqw2.C72(width, videoFrame.buffer.getHeight(), videoFrame.rotation);
                }
                this.A06 = rotatedWidth;
                this.A05 = videoFrame.getRotatedHeight();
                this.A01 = videoFrame.rotation;
            }
        }
        Object obj = this.A0I;
        synchronized (obj) {
            this.A03++;
        }
        synchronized (this.A0J) {
            if (this.A0R == null) {
                A01(this, "Dropping frame - Not initialized or already released.");
                return;
            }
            synchronized (this.A0G) {
                VideoFrame videoFrame2 = this.A0V;
                z = false;
                if (videoFrame2 != null) {
                    z = true;
                    videoFrame2.release();
                }
                this.A0V = videoFrame;
                videoFrame.retain();
                QO7 qo7 = this.A0R;
                if (qo7 != null && (handlerC51349OrS = qo7.A03) != null) {
                    handlerC51349OrS.post(new RunnableC54820ROm(this));
                }
            }
            if (z) {
                synchronized (obj) {
                    this.A02++;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        HandlerC51349OrS handlerC51349OrS;
        C24750yX.A0G(surfaceTexture, 0);
        RSN rsn = this.A0B;
        synchronized (rsn) {
            rsn.A00 = surfaceTexture;
        }
        synchronized (this.A0J) {
            QO7 qo7 = this.A0R;
            if (qo7 != null && (handlerC51349OrS = qo7.A03) != null) {
                handlerC51349OrS.post(rsn);
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) throws InterruptedException {
        HandlerC51349OrS handlerC51349OrS;
        ThreadUtils.checkIsOnMainThread();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        RunnableC54821ROn runnableC54821ROn = new RunnableC54821ROn(countDownLatch);
        RSN rsn = this.A0B;
        synchronized (rsn) {
            rsn.A00 = null;
        }
        synchronized (this.A0J) {
            QO7 qo7 = this.A0R;
            if (qo7 != null) {
                HandlerC51349OrS handlerC51349OrS2 = qo7.A03;
                if (handlerC51349OrS2 != null) {
                    handlerC51349OrS2.removeCallbacks(rsn);
                }
                QO7 qo72 = this.A0R;
                if (qo72 != null && (handlerC51349OrS = qo72.A03) != null) {
                    handlerC51349OrS.postAtFrontOfQueue(new RSP(this, runnableC54821ROn));
                }
            } else {
                runnableC54821ROn.run();
            }
        }
        ThreadUtils.awaitUninterruptibly(countDownLatch);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
