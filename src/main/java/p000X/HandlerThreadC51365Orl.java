package p000X;

import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoSize;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlTextureFrameBuffer;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlUtil;
import com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl;
import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame;
import com.facebook.wearable.common.comms.rtc.hera.video.core.YuvConverter;
import com.facebook.wearable.common.comms.rtc.hera.video.util.RawVideoFrameDistributor;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Orl */
/* loaded from: classes10.dex */
public final class HandlerThreadC51365Orl extends HandlerThread {
    public static final String __redex_internal_original_name = "RenderThread";
    public Handler A00;
    public EglBase A01;
    public C52654Pr2 A02;
    public RawVideoFrameDistributor A03;
    public String A04;
    public List A05;
    public TreeSet A06;
    public LinkedBlockingQueue A07;
    public Function1 A08;
    public volatile int A09;
    public volatile int A0A;
    public volatile int A0B;

    public static final void A00(HandlerThreadC51365Orl handlerThreadC51365Orl, Integer num, List list) {
        Object next;
        if (!AbstractC165637oT.A1W(handlerThreadC51365Orl.getLooper()) && handlerThreadC51365Orl.A00 != null) {
            handlerThreadC51365Orl.A01().post(new RUH(handlerThreadC51365Orl, num, list));
            return;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                IVideoSize iVideoSize = (IVideoSize) next;
                int width = iVideoSize.getWidth() * iVideoSize.getHeight();
                do {
                    Object next2 = it.next();
                    IVideoSize iVideoSize2 = (IVideoSize) next2;
                    int width2 = iVideoSize2.getWidth() * iVideoSize2.getHeight();
                    if (width < width2) {
                        next = next2;
                        width = width2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        IVideoSize iVideoSize3 = (IVideoSize) next;
        if (iVideoSize3 != null) {
            handlerThreadC51365Orl.A0B = iVideoSize3.getWidth();
            handlerThreadC51365Orl.A09 = iVideoSize3.getHeight();
        }
    }

    public final Handler A01() {
        Handler handler = this.A00;
        if (handler != null) {
            return handler;
        }
        C24750yX.A0O("handler");
        throw C0RU.createAndThrow();
    }

    public final Object A02(InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        A01().post(new RUG(this, function1, c42811uK));
        return c42811uK.A0F();
    }

    public final void A03(int i) {
        if (AbstractC165637oT.A1W(getLooper()) || this.A00 == null) {
            this.A0A = i;
        } else {
            A01().post(new RSI(this, i));
        }
    }

    public final void A04(AbstractC54591RCk abstractC54591RCk, Function0 function0) {
        if (!AbstractC165637oT.A1W(getLooper()) && this.A00 != null) {
            A01().post(new RUJ(abstractC54591RCk, this, function0));
            return;
        }
        TreeSet treeSet = this.A06;
        synchronized (treeSet) {
            if (treeSet.contains(abstractC54591RCk)) {
                treeSet.remove(abstractC54591RCk);
                function0.invoke();
                treeSet.add(abstractC54591RCk);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(AbstractC54591RCk abstractC54591RCk, boolean z) {
        GlTextureFrameBuffer glTextureFrameBuffer;
        int i;
        int i2;
        VideoFrame.TextureBuffer.Type type;
        int i3;
        Matrix matrixA0T;
        Handler handlerA01;
        YuvConverter yuvConverter;
        Runnable rsg;
        VideoFrame videoFrame;
        AbstractC51863P6w abstractC51863P6w;
        VideoFrame videoFrame2;
        int i4;
        VideoFrame.TextureBuffer.Type type2;
        Object next;
        QYg qYg;
        VideoFrame.TextureBuffer textureBuffer;
        AbstractC51863P6w abstractC51863P6w2;
        Thread thread = getLooper().getThread();
        Thread threadCurrentThread = Thread.currentThread();
        if (!C24750yX.areEqual(thread, threadCurrentThread)) {
            if (this.A00 != null) {
                A01().post(new RUI(abstractC54591RCk, this, z));
                return;
            }
            return;
        }
        if (z) {
            if (!(abstractC54591RCk instanceof AbstractC51863P6w) || (abstractC51863P6w2 = (AbstractC51863P6w) abstractC54591RCk) == null) {
                return;
            }
            abstractC51863P6w2.A01();
            return;
        }
        if (this.A0A == 0) {
            TreeSet treeSet = this.A06;
            if (treeSet.size() == 0) {
                glTextureFrameBuffer = (GlTextureFrameBuffer) this.A07.poll(15L, TimeUnit.MILLISECONDS);
                if (glTextureFrameBuffer != null) {
                    WarpLog.Companion.m486w(this.A04, "Dropping frame due to running out of frame buffers.", (Throwable) null);
                    Iterator it = this.A06.iterator();
                    while (it.hasNext()) {
                        AbstractC54591RCk abstractC54591RCk2 = (AbstractC54591RCk) it.next();
                        if ((abstractC54591RCk2 instanceof AbstractC51863P6w) && (abstractC51863P6w = (AbstractC51863P6w) abstractC54591RCk2) != null) {
                            abstractC51863P6w.A01();
                        }
                    }
                    return;
                }
                glTextureFrameBuffer.setSize(this.A0B, this.A09);
                GLES20.glBindFramebuffer(36160, glTextureFrameBuffer.frameBufferId);
                GlUtil.checkNoGLES2Error("glBindFramebuffer");
                AbstractC50864Ofz.A1I();
                Iterator itA0z = C18N.A0z(this.A06);
                while (itA0z.hasNext()) {
                    AbstractC54591RCk abstractC54591RCk3 = (AbstractC54591RCk) itA0z.next();
                    int i5 = this.A0B;
                    int i6 = this.A09;
                    int i7 = this.A0A;
                    if (abstractC54591RCk3 instanceof C51860P6t) {
                        C51860P6t c51860P6t = (C51860P6t) abstractC54591RCk3;
                        if (c51860P6t.A03 && (videoFrame = c51860P6t.A00) != null) {
                            videoFrame.retain();
                            QYg qYgA00 = ((AbstractC54591RCk) c51860P6t).A02.A00(i7);
                            QOM qom = c51860P6t.A02;
                            int rotatedWidth = videoFrame.getRotatedWidth();
                            int rotatedHeight = videoFrame.getRotatedHeight();
                            float f = i5;
                            float f2 = f * qYgA00.A01;
                            int iA01 = C09670Ly.A01(f2);
                            float f3 = i6;
                            float f4 = f3 * qYgA00.A00;
                            qom.A00(rotatedWidth, rotatedHeight, iA01, C09670Ly.A01(f4), i7 % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH);
                            C52654Pr2 c52654Pr2 = c51860P6t.A01;
                            c52654Pr2.A02.drawFrame(videoFrame, c52654Pr2.A01, qom.A05, C09670Ly.A01(f * qYgA00.A02), C09670Ly.A01(f3 * qYgA00.A03), C09670Ly.A01(f2), C09670Ly.A01(f4));
                            videoFrame.release();
                        }
                    } else {
                        C51861P6u c51861P6u = (C51861P6u) abstractC54591RCk3;
                        C52654Pr2 c52654Pr22 = c51861P6u.A05;
                        if (!C24750yX.areEqual(threadCurrentThread, c52654Pr22.A04)) {
                            WarpLog.Companion.m486w("HeraSurfaceVideoInputImpl", "current thread is not renderThread.", (Throwable) null);
                            throw AbstractC50864Ofz.A0q(C0Es.A00);
                        }
                        if (c51861P6u.A0B) {
                            if (c51861P6u.A01()) {
                                QOM qom2 = c51861P6u.A06;
                                float[] fArr = c51861P6u.A09;
                                C24750yX.A0G(fArr, 0);
                                if (fArr.length != 16) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("matrix size != TEX_MATRIX_SIZE, got matrix size:");
                                    sbA0k.append(fArr);
                                    throw AbstractC50864Ofz.A0q(Integer.valueOf(Log.w("HeraDrawingMatrix", AnonymousClass001.A0e(".size", sbA0k))));
                                }
                                qom2.A00 = AbstractC165647oU.A0D(fArr);
                                qom2.A01 = true;
                            }
                            QYg qYgA002 = ((AbstractC54591RCk) c51861P6u).A02.A00(i7);
                            float f5 = i5;
                            float f6 = f5 * qYgA002.A01;
                            int iA012 = C09670Ly.A01(f6);
                            float f7 = i6;
                            float f8 = f7 * qYgA002.A00;
                            int iA013 = C09670Ly.A01(f8);
                            QOM qom3 = c51861P6u.A06;
                            qom3.A00(c51861P6u.A02, c51861P6u.A01, iA012, iA013, i7 % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH);
                            c52654Pr22.A01.drawOes(c51861P6u.A00, qom3.A02, c51861P6u.A02, c51861P6u.A01, C09670Ly.A01(f5 * qYgA002.A02), C09670Ly.A01(f7 * qYgA002.A03), C09670Ly.A01(f6), C09670Ly.A01(f8));
                        } else {
                            continue;
                        }
                    }
                }
                GLES20.glFlush();
                GLES20.glBindFramebuffer(36160, 0);
                i = this.A0B;
                i2 = this.A09;
                type = VideoFrame.TextureBuffer.Type.RGB;
                i3 = glTextureFrameBuffer.textureId;
                matrixA0T = AbstractC36435HSq.A0T();
                handlerA01 = A01();
                yuvConverter = this.A02.A03;
                rsg = new RSG(glTextureFrameBuffer, this);
                videoFrame2 = new VideoFrame(new TextureBufferImpl(i, i2, type, i3, matrixA0T, handlerA01, yuvConverter, rsg), 0, System.nanoTime());
            } else {
                if ((treeSet instanceof Collection) && treeSet.isEmpty()) {
                    i4 = 0;
                } else {
                    Iterator it2 = treeSet.iterator();
                    i4 = 0;
                    while (it2.hasNext()) {
                        AbstractC54591RCk abstractC54591RCk4 = (AbstractC54591RCk) it2.next();
                        if ((abstractC54591RCk4 instanceof C51860P6t ? ((C51860P6t) abstractC54591RCk4).A03 : ((C51861P6u) abstractC54591RCk4).A0B) && (i4 = i4 + 1) < 0) {
                            AbstractC16250gj.A1K();
                            throw C0RU.createAndThrow();
                        }
                    }
                }
                if (i4 <= 1) {
                    Iterator it3 = treeSet.iterator();
                    while (true) {
                        type2 = null;
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                        AbstractC54591RCk abstractC54591RCk5 = (AbstractC54591RCk) next;
                        if (abstractC54591RCk5 instanceof C51860P6t ? ((C51860P6t) abstractC54591RCk5).A03 : ((C51861P6u) abstractC54591RCk5).A0B) {
                            break;
                        }
                    }
                    AbstractC54591RCk abstractC54591RCk6 = (AbstractC54591RCk) next;
                    if (abstractC54591RCk6 != null && (qYg = abstractC54591RCk6.A02) != null && qYg.A02 == 0.0f && qYg.A03 == 0.0f && qYg.A01 == 1.0f && qYg.A00 == 1.0f) {
                        if (abstractC54591RCk6 instanceof C51861P6u) {
                            C51861P6u c51861P6u2 = (C51861P6u) abstractC54591RCk6;
                            c51861P6u2.A01();
                            C52654Pr2 c52654Pr23 = c51861P6u2.A05;
                            HandlerThreadC51365Orl handlerThreadC51365Orl = c52654Pr23.A04;
                            if (!C24750yX.areEqual(threadCurrentThread, handlerThreadC51365Orl)) {
                                WarpLog.Companion.m486w("HeraSurfaceVideoInputImpl", "current thread is not renderThread.", (Throwable) null);
                                throw AbstractC50864Ofz.A0q(C0Es.A00);
                            }
                            c51861P6u2.A08 = true;
                            i = c51861P6u2.A02;
                            i2 = c51861P6u2.A01;
                            type = VideoFrame.TextureBuffer.Type.OES;
                            i3 = c51861P6u2.A00;
                            matrixA0T = AbstractC165647oU.A0D(c51861P6u2.A09);
                            handlerA01 = handlerThreadC51365Orl.A01();
                            yuvConverter = c52654Pr23.A03;
                            rsg = new ROV(c51861P6u2);
                            videoFrame2 = new VideoFrame(new TextureBufferImpl(i, i2, type, i3, matrixA0T, handlerA01, yuvConverter, rsg), 0, System.nanoTime());
                        } else {
                            if (abstractC54591RCk6 instanceof C51860P6t) {
                                VideoFrame videoFrame3 = ((C51860P6t) abstractC54591RCk6).A00;
                                VideoFrame.Buffer buffer = videoFrame3 != null ? videoFrame3.buffer : null;
                                if ((buffer instanceof VideoFrame.TextureBuffer) && (textureBuffer = (VideoFrame.TextureBuffer) buffer) != null) {
                                    type2 = textureBuffer.getType();
                                }
                                if (type2 == VideoFrame.TextureBuffer.Type.OES) {
                                    videoFrame2 = new VideoFrame(buffer, videoFrame3.rotation, System.nanoTime());
                                }
                            }
                            glTextureFrameBuffer = (GlTextureFrameBuffer) this.A07.poll(15L, TimeUnit.MILLISECONDS);
                            if (glTextureFrameBuffer != null) {
                            }
                        }
                    }
                }
            }
        }
        this.A03.A03(videoFrame2);
        videoFrame2.release();
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        Handler handlerA0W = AbstractC36437HSs.A0W(this);
        if (!AbstractC165637oT.A1W(getLooper())) {
            WarpLog.Companion.m486w(this.A04, "looper thread is not current thread.", (Throwable) null);
            throw AbstractC50864Ofz.A0q(C0Es.A00);
        }
        RawVideoFrameDistributor rawVideoFrameDistributor = this.A03;
        C51239Oo3 c51239Oo3 = new C51239Oo3(this, 1);
        synchronized (rawVideoFrameDistributor.A04) {
            rawVideoFrameDistributor.A01 = c51239Oo3;
            if (!rawVideoFrameDistributor.A05.isEmpty()) {
                RawVideoFrameDistributor.A02(rawVideoFrameDistributor);
            }
        }
        EglBase eglBase = this.A01;
        eglBase.createDummyPbufferSurface();
        eglBase.makeCurrent();
        GLES20.glPixelStorei(3317, 1);
        this.A00 = handlerA0W;
        this.A08.invoke(this);
    }
}
