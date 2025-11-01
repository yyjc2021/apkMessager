package p000X;

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.opengl.Matrix;
import android.os.SystemClock;
import android.view.Surface;
import com.facebook.smartcapture.logging.CardDataLogger;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import redex.C$StoreFenceHelper;

/* renamed from: X.QiX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53915QiX {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public MediaExtractor A05;
    public C54108QpR A06;
    public C52599Pq6 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final Uri A0C;
    public final InterfaceC17960lN A0D;
    public final C40459JFc A0E;
    public final InterfaceC55710RnB A0F;
    public final InterfaceC55711RnC A0G;
    public final ExecutorService A0H;
    public final InterfaceC55907Rs9 A0I;
    public final C4KU A0J;
    public final List A0K;
    public final boolean A0L;
    public volatile MediaCodec A0M;

    public C53915QiX(Uri uri, InterfaceC17960lN interfaceC17960lN, InterfaceC55907Rs9 interfaceC55907Rs9, C4KU c4ku, C40459JFc c40459JFc, InterfaceC55710RnB interfaceC55710RnB, InterfaceC55711RnC interfaceC55711RnC, List list, ExecutorService executorService, boolean z) {
        AbstractC93754aD.A1M(executorService, interfaceC17960lN);
        AbstractC22362AkN.A1U(interfaceC55710RnB, c4ku, interfaceC55907Rs9);
        C24750yX.A0G(interfaceC55711RnC, 10);
        this.A0C = uri;
        this.A0E = c40459JFc;
        this.A0K = list;
        this.A0L = z;
        this.A0H = executorService;
        this.A0D = interfaceC17960lN;
        this.A0F = interfaceC55710RnB;
        this.A0J = c4ku;
        this.A0I = interfaceC55907Rs9;
        this.A0G = interfaceC55711RnC;
        this.A02 = -1L;
        this.A04 = -1L;
        this.A03 = -1L;
    }

    private final synchronized void A00() {
        MediaCodec mediaCodec = this.A0M;
        if (mediaCodec != null) {
            try {
                try {
                    mediaCodec.stop();
                    mediaCodec.release();
                } catch (IllegalStateException e) {
                    C18960nH.A0H("LiteGLFrameRetriever", "Oddly, the decoder ran into issues releasing", e);
                }
                this.A0M = null;
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0227  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01(RectF rectF) throws IOException {
        int i;
        if (this.A09) {
            return;
        }
        if (AbstractC165637oT.A1V()) {
            throw C18N.A0k();
        }
        Uri uri = this.A0C;
        String path = uri.getPath();
        if (path != null) {
            File fileA0G = AnonymousClass001.A0G(path);
            if (!fileA0G.canRead()) {
                throw AnonymousClass002.A05(fileA0G, "Unable to read ", AnonymousClass001.A0k());
            }
            MediaExtractor mediaExtractor = new MediaExtractor();
            this.A05 = mediaExtractor;
            try {
                mediaExtractor.setDataSource(fileA0G.toString());
                MediaExtractor mediaExtractor2 = this.A05;
                if (mediaExtractor2 == null) {
                    throw AnonymousClass001.A0O();
                }
                int trackCount = mediaExtractor2.getTrackCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= trackCount) {
                        i2 = -1;
                        break;
                    }
                    MediaFormat trackFormat = mediaExtractor2.getTrackFormat(i2);
                    C24750yX.A0C(trackFormat);
                    String strA0q = AbstractC50863Ofy.A0q(trackFormat);
                    if (strA0q != null && C24750yX.A0W("video/", 1, strA0q)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                this.A01 = i2;
                if (i2 < 0) {
                    throw AnonymousClass001.A0T(AnonymousClass001.A0Z(fileA0G, "No video track found in ", AnonymousClass001.A0k()));
                }
                MediaExtractor mediaExtractor3 = this.A05;
                C24750yX.A0F(mediaExtractor3);
                mediaExtractor3.selectTrack(this.A01);
                MediaExtractor mediaExtractor4 = this.A05;
                C24750yX.A0F(mediaExtractor4);
                MediaFormat trackFormat2 = mediaExtractor4.getTrackFormat(this.A01);
                C24750yX.A0C(trackFormat2);
                trackFormat2.setInteger("max-input-size", 0);
                C54108QpR c54108QpR = this.A06;
                if (c54108QpR != null) {
                    c54108QpR.A01();
                }
                if (this.A06 == null) {
                    C4KU c4ku = this.A0J;
                    InterfaceC55907Rs9 interfaceC55907Rs9 = this.A0I;
                    C52599Pq6 c52599Pq6ASx = this.A07;
                    if (c52599Pq6ASx == null) {
                        c52599Pq6ASx = this.A0G.ASx(uri);
                        this.A07 = c52599Pq6ASx;
                    }
                    C24750yX.A0F(c52599Pq6ASx);
                    boolean z = this.A0L;
                    List list = this.A0K;
                    C54108QpR c54108QpR2 = new C54108QpR();
                    c54108QpR2.A07 = c4ku;
                    c54108QpR2.A06 = interfaceC55907Rs9;
                    EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
                    c54108QpR2.A0F = eGLDisplay;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    c54108QpR2.A0E = eGLContext;
                    c54108QpR2.A0G = EGL10.EGL_NO_SURFACE;
                    c54108QpR2.A0A = AnonymousClass001.A0S();
                    if (list != null) {
                        boolean zIsEmpty = list.isEmpty();
                        List list2 = list;
                        if (zIsEmpty) {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            arrayListA0t.add(new C8D8(false));
                            list2 = arrayListA0t;
                        }
                        c54108QpR2.A0C = list2;
                        EGL egl = EGLContext.getEGL();
                        C24750yX.A0K(egl, "null cannot be cast to non-null type javax.microedition.khronos.egl.EGL10");
                        c54108QpR2.A0D = (EGL10) egl;
                        c54108QpR2.A03 = rectF;
                        c54108QpR2.A00 = 1.0f;
                        c54108QpR2.A08 = c52599Pq6ASx;
                        if (c52599Pq6ASx.A01 % 180 == 0) {
                            c54108QpR2.A02 = (int) (c52599Pq6ASx.A02 * rectF.width() * 1.0f);
                            i = c52599Pq6ASx.A00;
                        } else {
                            c54108QpR2.A02 = (int) (c52599Pq6ASx.A00 * rectF.width() * 1.0f);
                            i = c52599Pq6ASx.A02;
                        }
                        c54108QpR2.A01 = (int) (i * rectF.height() * 1.0f);
                        EGL10 egl10 = c54108QpR2.A0D;
                        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
                        c54108QpR2.A0F = eGLDisplayEglGetDisplay;
                        if (eGLDisplayEglGetDisplay == eGLDisplay) {
                            throw AnonymousClass001.A0T("unable to get EGL14 display");
                        }
                        if (!egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                            throw AnonymousClass001.A0T("unable to initialize EGL14");
                        }
                        EGLConfig[] eGLConfigArr = new EGLConfig[1];
                        if (!egl10.eglChooseConfig(c54108QpR2.A0F, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12339, 1, 12344}, eGLConfigArr, 1, new int[1])) {
                            throw AnonymousClass001.A0T("unable to find RGB888+recordable ES2 EGL config");
                        }
                        c54108QpR2.A0E = egl10.eglCreateContext(c54108QpR2.A0F, eGLConfigArr[0], eGLContext, new int[]{12440, 2, 12344});
                        int iEglGetError = c54108QpR2.A0D.eglGetError();
                        if (iEglGetError != 12288) {
                            throw AbstractC50864Ofz.A12("eglCreateContext", ": EGL error: 0x", Integer.toHexString(iEglGetError));
                        }
                        if (c54108QpR2.A0E == null) {
                            throw AnonymousClass001.A0T("null context");
                        }
                        c54108QpR2.A0G = egl10.eglCreatePbufferSurface(c54108QpR2.A0F, eGLConfigArr[0], new int[]{12375, c54108QpR2.A02, 12374, c54108QpR2.A01, 12344});
                        int iEglGetError2 = c54108QpR2.A0D.eglGetError();
                        if (iEglGetError2 != 12288) {
                            throw AbstractC50864Ofz.A12("eglCreatePbufferSurface", ": EGL error: 0x", Integer.toHexString(iEglGetError2));
                        }
                        if (c54108QpR2.A0G == null) {
                            throw AnonymousClass001.A0T("surface was null");
                        }
                        c54108QpR2.A00();
                        List<InterfaceC22245AiP> list3 = c54108QpR2.A0C;
                        C52599Pq6 c52599Pq6 = c54108QpR2.A08;
                        RectF rectF2 = c54108QpR2.A03;
                        float f = c54108QpR2.A00;
                        int i3 = c52599Pq6.A02;
                        int i4 = c52599Pq6.A00;
                        String str = C53499QKi.A08;
                        C24750yX.A0G(rectF2, 4);
                        C53499QKi c53499QKi = new C53499QKi();
                        c53499QKi.A04 = list3;
                        float[] fArr = new float[16];
                        c53499QKi.A07 = fArr;
                        float[] fArr2 = new float[16];
                        c53499QKi.A05 = fArr2;
                        float[] fArr3 = new float[16];
                        c53499QKi.A06 = fArr3;
                        C8DF c8df = new C8DF();
                        c8df.A01 = null;
                        float[] fArr4 = C8DF.A06;
                        c8df.A04 = fArr4;
                        c8df.A05 = fArr4;
                        c8df.A03 = fArr4;
                        c53499QKi.A03 = c8df;
                        Matrix.setIdentityM(fArr, 0);
                        Matrix.setIdentityM(fArr2, 0);
                        Matrix.setIdentityM(fArr3, 0);
                        c53499QKi.A01 = i3;
                        c53499QKi.A00 = i4;
                        Matrix.translateM(fArr3, 0, 0.5f, 0.5f, 0.0f);
                        Matrix.scaleM(fArr3, 0, 1.0f, -1.0f, 1.0f);
                        Matrix.translateM(fArr3, 0, -0.5f, -0.5f, 0.0f);
                        if (z) {
                            Matrix.translateM(fArr2, 0, 0.5f, 0.5f, 0.0f);
                            Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
                            Matrix.translateM(fArr2, 0, -0.5f, -0.5f, 0.0f);
                        }
                        AbstractC53948Qjf.A00(rectF2, fArr2);
                        Matrix.scaleM(fArr, 0, f, f, 1.0f);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c54108QpR2.A09 = c53499QKi;
                        C53901QiH c53901QiH = new C53901QiH();
                        c53901QiH.A03 = 36197;
                        c53901QiH.A04 = c53499QKi.A01;
                        c53901QiH.A02 = c53499QKi.A00;
                        C53901QiH.A01(c53901QiH);
                        c53499QKi.A02 = new QPw(c53901QiH);
                        C24750yX.A0F(list3);
                        for (InterfaceC22245AiP interfaceC22245AiP : list3) {
                            interfaceC22245AiP.CYc(c54108QpR2.A06);
                            interfaceC22245AiP.CYY(c54108QpR2.A02, c54108QpR2.A01);
                        }
                        C53499QKi c53499QKi2 = c54108QpR2.A09;
                        C24750yX.A0F(c53499QKi2);
                        QPw qPw = c53499QKi2.A02;
                        if (qPw == null) {
                            throw AnonymousClass001.A0O();
                        }
                        SurfaceTexture surfaceTexture = new SurfaceTexture(qPw.A00);
                        c54108QpR2.A04 = surfaceTexture;
                        surfaceTexture.setOnFrameAvailableListener(c54108QpR2);
                        c54108QpR2.A05 = new Surface(c54108QpR2.A04);
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(c54108QpR2.A02 * c54108QpR2.A01 * 4);
                        c54108QpR2.A0B = byteBufferAllocateDirect;
                        C24750yX.A0F(byteBufferAllocateDirect);
                        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A06 = c54108QpR2;
                    }
                }
                String strA0q2 = AbstractC50863Ofy.A0q(trackFormat2);
                if (strA0q2 != null) {
                    try {
                        A00();
                        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(strA0q2);
                        C24750yX.A0C(mediaCodecCreateDecoderByType);
                        this.A0M = mediaCodecCreateDecoderByType;
                        C54108QpR c54108QpR3 = this.A06;
                        C24750yX.A0F(c54108QpR3);
                        mediaCodecCreateDecoderByType.configure(trackFormat2, c54108QpR3.A05, (MediaCrypto) null, 0);
                        mediaCodecCreateDecoderByType.start();
                        this.A09 = true;
                    } catch (IOException e) {
                        throw AnonymousClass002.A05(e, "Unable to determine decoder: ", AnonymousClass001.A0k());
                    }
                }
            } catch (IOException e2) {
                throw AnonymousClass002.A05(e2, "Unable to set the data source: ", AnonymousClass001.A0k());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0221, code lost:
    
        r4 = r35.A06;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0223, code lost:
    
        if (r4 == null) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0225, code lost:
    
        r7 = r4.A0A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0227, code lost:
    
        monitor-enter(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0247, code lost:
    
        if (r4.A0H != false) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0249, code lost:
    
        r7.wait(2500);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0250, code lost:
    
        if (r4.A0H != false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0258, code lost:
    
        throw p000X.AnonymousClass001.A0T("frame wait timed out");
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0259, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x025e, code lost:
    
        throw p000X.AnonymousClass001.A0U(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x025f, code lost:
    
        r4.A0H = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0261, code lost:
    
        monitor-exit(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0262, code lost:
    
        r5 = p000X.C53499QKi.A08;
        r5 = android.opengl.GLES20.glGetError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x026a, code lost:
    
        if (r5 != 0) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x026c, code lost:
    
        r5 = r4.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x026e, code lost:
    
        if (r5 == null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0270, code lost:
    
        r5.updateTexImage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0273, code lost:
    
        r8 = r4.A09;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0275, code lost:
    
        if (r8 == null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0277, code lost:
    
        r7 = r4.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0279, code lost:
    
        if (r7 == null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x027b, code lost:
    
        r6 = r8.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x027d, code lost:
    
        if (r6 == null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0283, code lost:
    
        if (r6.isEmpty() != false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0285, code lost:
    
        android.opengl.GLES20.glClearColor(0.0f, 1.0f, 0.0f, 1.0f);
        android.opengl.GLES20.glClear(com.facebook.common.dextricks.Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
        r11 = r8.A07;
        r7.getTransformMatrix(r11);
        r9 = r8.A03;
        r9.A01(r8.A02, r11, r8.A05, r8.A06, r7.getTimestamp());
        r6 = r6.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02aa, code lost:
    
        if (r6.hasNext() == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02ac, code lost:
    
        ((p000X.InterfaceC22245AiP) r6.next()).C24(r9, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02b6, code lost:
    
        android.opengl.GLES20.glBindTexture(36197, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02c9, code lost:
    
        if (r20 == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02cb, code lost:
    
        r2 = r35.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02cd, code lost:
    
        if (r2 == null) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02cf, code lost:
    
        r2.selectTrack(r35.A01);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02d4, code lost:
    
        r1 = r35.A0M;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02d6, code lost:
    
        if (r1 == null) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02d8, code lost:
    
        r1.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02db, code lost:
    
        r1 = r4.A0B;
        p000X.C24750yX.A0F(r1);
        r1.rewind();
        r5 = r4.A02;
        r2 = r4.A01;
        android.opengl.GLES20.glReadPixels(0, 0, r5, r2, 6408, 5121, r4.A0B);
        r10 = r4.A07.A03(r5, r2);
        r1 = r4.A0B;
        p000X.C24750yX.A0F(r1);
        r1.rewind();
        r2 = p000X.AbstractC22353AkE.A0D(r10);
        r1 = r4.A0B;
        p000X.C24750yX.A0F(r1);
        r2.copyPixelsFromBuffer(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0310, code lost:
    
        p000X.C18960nH.A0N(p000X.C53499QKi.A08, p000X.AnonymousClass000.A00(156), "before updateTexImage", java.lang.Integer.valueOf(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x032e, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0331, code lost:
    
        if (r20 == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:?, code lost:
    
        throw p000X.C18N.A0k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:?, code lost:
    
        throw p000X.AnonymousClass001.A0O();
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:?, code lost:
    
        throw p000X.AnonymousClass001.A0T(p000X.AbstractC10760Rg.A0h("before updateTexImage", ": glError ", r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:?, code lost:
    
        throw r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0229 A[EDGE_INSN: B:119:0x0229->B:205:0x023f BREAK  A[LOOP:2: B:51:0x0120->B:208:0x0120]] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0221 A[EDGE_INSN: B:203:0x0221->B:114:0x0221 BREAK  A[LOOP:1: B:50:0x011f->B:126:0x023f, LOOP_LABEL: LOOP:1: B:50:0x011f->B:126:0x023f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa A[Catch: IllegalStateException -> 0x037d, TryCatch #4 {IllegalStateException -> 0x037d, blocks: (B:13:0x0059, B:15:0x0062, B:16:0x0065, B:18:0x006a, B:20:0x007c, B:22:0x0084, B:28:0x0092, B:30:0x0098, B:32:0x00aa, B:35:0x00b2, B:36:0x00b7, B:38:0x00bd, B:39:0x00c7, B:41:0x00f3, B:42:0x00f9, B:45:0x0106, B:31:0x00a1, B:51:0x0120, B:53:0x0125, B:55:0x0129, B:57:0x012d, B:59:0x0139, B:61:0x0148, B:63:0x014e, B:65:0x0156, B:67:0x015d, B:75:0x01a8, B:76:0x01b4, B:78:0x01ba, B:81:0x01c3, B:83:0x01c7, B:107:0x020b, B:91:0x01da, B:93:0x01e4, B:94:0x01e6, B:100:0x01fc, B:104:0x0203, B:106:0x0208, B:110:0x0217, B:112:0x021d, B:114:0x0221, B:116:0x0225, B:117:0x0227, B:137:0x0261, B:138:0x0262, B:140:0x026c, B:142:0x0270, B:143:0x0273, B:145:0x0277, B:147:0x027b, B:149:0x027f, B:151:0x0285, B:152:0x02a6, B:154:0x02ac, B:155:0x02b6, B:156:0x02bd, B:181:0x0378, B:157:0x02c3, B:159:0x02cb, B:161:0x02cf, B:162:0x02d4, B:164:0x02d8, B:165:0x02db, B:166:0x0310, B:168:0x032f, B:182:0x0379, B:121:0x022d, B:172:0x0334, B:173:0x0348, B:174:0x034b, B:175:0x0352, B:176:0x0355, B:126:0x023f, B:109:0x0215, B:180:0x0371, B:108:0x0212, B:70:0x016b, B:72:0x0173, B:73:0x018c, B:74:0x01a5, B:179:0x0363, B:127:0x0245, B:129:0x0249, B:131:0x0252, B:132:0x0258, B:136:0x025f, B:134:0x025a, B:135:0x025e), top: B:196:0x0059, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a5 A[Catch: IllegalStateException -> 0x037d, TryCatch #4 {IllegalStateException -> 0x037d, blocks: (B:13:0x0059, B:15:0x0062, B:16:0x0065, B:18:0x006a, B:20:0x007c, B:22:0x0084, B:28:0x0092, B:30:0x0098, B:32:0x00aa, B:35:0x00b2, B:36:0x00b7, B:38:0x00bd, B:39:0x00c7, B:41:0x00f3, B:42:0x00f9, B:45:0x0106, B:31:0x00a1, B:51:0x0120, B:53:0x0125, B:55:0x0129, B:57:0x012d, B:59:0x0139, B:61:0x0148, B:63:0x014e, B:65:0x0156, B:67:0x015d, B:75:0x01a8, B:76:0x01b4, B:78:0x01ba, B:81:0x01c3, B:83:0x01c7, B:107:0x020b, B:91:0x01da, B:93:0x01e4, B:94:0x01e6, B:100:0x01fc, B:104:0x0203, B:106:0x0208, B:110:0x0217, B:112:0x021d, B:114:0x0221, B:116:0x0225, B:117:0x0227, B:137:0x0261, B:138:0x0262, B:140:0x026c, B:142:0x0270, B:143:0x0273, B:145:0x0277, B:147:0x027b, B:149:0x027f, B:151:0x0285, B:152:0x02a6, B:154:0x02ac, B:155:0x02b6, B:156:0x02bd, B:181:0x0378, B:157:0x02c3, B:159:0x02cb, B:161:0x02cf, B:162:0x02d4, B:164:0x02d8, B:165:0x02db, B:166:0x0310, B:168:0x032f, B:182:0x0379, B:121:0x022d, B:172:0x0334, B:173:0x0348, B:174:0x034b, B:175:0x0352, B:176:0x0355, B:126:0x023f, B:109:0x0215, B:180:0x0371, B:108:0x0212, B:70:0x016b, B:72:0x0173, B:73:0x018c, B:74:0x01a5, B:179:0x0363, B:127:0x0245, B:129:0x0249, B:131:0x0252, B:132:0x0258, B:136:0x025f, B:134:0x025a, B:135:0x025e), top: B:196:0x0059, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2D2 A02(float f, int i) throws MediaCodec.CryptoException, InterruptedException, IOException {
        float f2;
        int i2;
        boolean zA1X;
        Integer num;
        int iDequeueOutputBuffer;
        Integer num2;
        int iDequeueInputBuffer;
        C52599Pq6 c52599Pq6ASx = this.A07;
        if (c52599Pq6ASx == null) {
            c52599Pq6ASx = this.A0G.ASx(this.A0C);
            this.A07 = c52599Pq6ASx;
        }
        C24750yX.A0F(c52599Pq6ASx);
        boolean zA1N = AnonymousClass001.A1N(c52599Pq6ASx.A01 % 180);
        float f3 = c52599Pq6ASx.A02;
        float f4 = c52599Pq6ASx.A00;
        if (zA1N) {
            f3 = f4;
            f4 = f3;
        }
        float f5 = f3 / f;
        float f6 = f * f4;
        float f7 = 0.0f;
        if (f5 < f4) {
            f2 = ((f4 - f5) / 2.0f) / f4;
        } else {
            f7 = ((f3 - f6) / 2.0f) / f3;
            f2 = 0.0f;
        }
        RectF rectF = new RectF(f7, f2, 1.0f - f7, 1.0f - f2);
        InterfaceC17960lN interfaceC17960lN = this.A0D;
        long jNow = interfaceC17960lN.now();
        this.A08 = false;
        long j = i * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        try {
            A01(rectF);
            C54108QpR c54108QpR = this.A06;
            if (c54108QpR != null) {
                c54108QpR.A00();
            }
            MediaCodec mediaCodec = this.A0M;
            C2D2 c2d2A03 = null;
            if (mediaCodec != null) {
                ByteBuffer[] inputBuffers = mediaCodec.getInputBuffers();
                C24750yX.A0C(inputBuffers);
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                this.A00 = 0;
                if (this.A05 != null) {
                    long j2 = this.A04;
                    if (j2 != -1) {
                        long j3 = this.A03;
                        if (j3 == -1 || j < j2 || j >= j3 || this.A02 >= j) {
                            MediaCodec mediaCodec2 = this.A0M;
                            if (this.A0B && mediaCodec2 != null) {
                                mediaCodec2.flush();
                                this.A0B = false;
                            }
                            this.A02 = -1L;
                            C52599Pq6 c52599Pq6ASx2 = this.A07;
                            if (c52599Pq6ASx2 == null) {
                                c52599Pq6ASx2 = this.A0G.ASx(this.A0C);
                                this.A07 = c52599Pq6ASx2;
                            }
                            C24750yX.A0F(c52599Pq6ASx2);
                            long jMin = (long) Math.min((c52599Pq6ASx2.A03 * 1000) - CardDataLogger.RECORD_ID, j);
                            MediaExtractor mediaExtractor = this.A05;
                            C24750yX.A0F(mediaExtractor);
                            mediaExtractor.seekTo(jMin, 1);
                            MediaExtractor mediaExtractor2 = this.A05;
                            C24750yX.A0F(mediaExtractor2);
                            long sampleTime = mediaExtractor2.getSampleTime();
                            this.A03 = sampleTime;
                            if (sampleTime < j) {
                                this.A03 = j + 1;
                            }
                            do {
                                MediaExtractor mediaExtractor3 = this.A05;
                                C24750yX.A0F(mediaExtractor3);
                                mediaExtractor3.seekTo(jMin, jMin <= 0 ? 2 : 0);
                                MediaExtractor mediaExtractor4 = this.A05;
                                C24750yX.A0F(mediaExtractor4);
                                long sampleTime2 = mediaExtractor4.getSampleTime();
                                this.A04 = sampleTime2;
                                jMin -= CardDataLogger.RECORD_ID;
                                if (sampleTime2 >= 0) {
                                    break;
                                }
                            } while (jMin >= 0);
                        } else {
                            this.A0F.Cqc(null, "profile_video_frame_retriever", "Not seeking!");
                        }
                    }
                }
                this.A0A = false;
                long jUptimeMillis = SystemClock.uptimeMillis();
                boolean zA1W = false;
                loop1: while (true) {
                    i2 = 0;
                    while (true) {
                        if (this.A0A) {
                            break loop1;
                        }
                        if (this.A0E != null && !this.A08 && interfaceC17960lN.now() - jNow > 300) {
                            this.A08 = true;
                            this.A0H.execute(new ROB(this));
                        }
                        if (zA1W) {
                            zA1X = false;
                        } else {
                            MediaCodec mediaCodec3 = this.A0M;
                            MediaExtractor mediaExtractor5 = this.A05;
                            if (mediaCodec3 == null || (iDequeueInputBuffer = mediaCodec3.dequeueInputBuffer(10000L)) < 0) {
                                num2 = C0RG.A0C;
                                zA1W = C18O.A1W(num2, C0RG.A01);
                                zA1X = AbstractC93744aC.A1X(num2, C0RG.A0C);
                            } else {
                                this.A0B = true;
                                ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
                                if (mediaExtractor5 != null) {
                                    int sampleData = mediaExtractor5.readSampleData(byteBuffer, 0);
                                    long sampleTime3 = mediaExtractor5.getSampleTime();
                                    byteBuffer.clear();
                                    if (sampleData < 0) {
                                        mediaCodec3.queueInputBuffer(iDequeueInputBuffer, 0, 0, sampleTime3, 4);
                                        num2 = C0RG.A01;
                                    } else {
                                        if (mediaExtractor5.getSampleTrackIndex() != this.A01) {
                                            C18960nH.A0O("LiteGLFrameRetriever", "WEIRD: got sample from track %d, expected %d", Integer.valueOf(mediaExtractor5.getSampleTrackIndex()), Integer.valueOf(this.A01));
                                        }
                                        mediaCodec3.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, sampleTime3, 0);
                                        this.A00++;
                                        mediaExtractor5.advance();
                                        num2 = C0RG.A00;
                                    }
                                }
                                zA1W = C18O.A1W(num2, C0RG.A01);
                                zA1X = AbstractC93744aC.A1X(num2, C0RG.A0C);
                            }
                        }
                        MediaCodec mediaCodec4 = this.A0M;
                        if (mediaCodec4 == null || (iDequeueOutputBuffer = mediaCodec4.dequeueOutputBuffer(bufferInfo, 10000L)) == -1 || iDequeueOutputBuffer == -3) {
                            num = C0RG.A01;
                            boolean zA1X2 = AbstractC93744aC.A1X(num, C0RG.A01);
                            if (num != C0RG.A0C) {
                                if (!zA1X && !zA1X2) {
                                    long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                                    i2++;
                                    if (i2 > 5 && jUptimeMillis2 > 300) {
                                        C18960nH.A0O("LiteGLFrameRetriever", "Resetting decoder after %d ms", Long.valueOf(jUptimeMillis2));
                                        A03();
                                        try {
                                            Thread.sleep(50L);
                                        } catch (InterruptedException unused) {
                                        }
                                        A01(rectF);
                                        try {
                                            Thread.sleep(200L);
                                        } catch (InterruptedException unused2) {
                                        }
                                        this.A03 = -1L;
                                        this.A04 = -1L;
                                        this.A02 = -1L;
                                        this.A0B = false;
                                        break loop1;
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                break loop1;
                            }
                        } else if (iDequeueOutputBuffer == -2) {
                            C24750yX.A0C(mediaCodec4.getOutputFormat());
                            num = C0RG.A01;
                            boolean zA1X22 = AbstractC93744aC.A1X(num, C0RG.A01);
                            if (num != C0RG.A0C) {
                            }
                        } else {
                            if (iDequeueOutputBuffer < 0) {
                                throw AbstractC50864Ofz.A11("unexpected result from decoder.dequeueOutputBuffer: ", iDequeueOutputBuffer);
                            }
                            this.A0B = true;
                            int i3 = bufferInfo.size;
                            if ((bufferInfo.flags & 4) != 0) {
                                this.A0A = true;
                            }
                            long j4 = bufferInfo.presentationTimeUs;
                            this.A02 = j4;
                            boolean zA1T = C18O.A1T(i3);
                            if (j >= 0) {
                                zA1T = zA1T && (j - j4 <= 10000 || this.A0A);
                            }
                            mediaCodec4.releaseOutputBuffer(iDequeueOutputBuffer, zA1T);
                            num = zA1T ? C0RG.A0C : C0RG.A00;
                            boolean zA1X222 = AbstractC93744aC.A1X(num, C0RG.A01);
                            if (num != C0RG.A0C) {
                            }
                        }
                    }
                    jUptimeMillis = SystemClock.uptimeMillis();
                }
                if (zA1W) {
                    A03();
                } else if (i2 >= 5) {
                    C18960nH.A0E("LiteGLFrameRetriever", "Unable to provide an image due to stuck input/output");
                    throw AnonymousClass001.A0P("Stuck on input/output streams");
                }
            }
            return c2d2A03;
        } catch (IllegalStateException e) {
            this.A0F.Cqc(e, "profile_video_frame_retriever", "Unable to extract image. Something may be wrong with the video or decoder");
            return null;
        }
    }

    public final void A03() {
        A00();
        MediaExtractor mediaExtractor = this.A05;
        if (mediaExtractor != null) {
            mediaExtractor.release();
            this.A05 = null;
        }
        this.A09 = false;
        C54108QpR c54108QpR = this.A06;
        if (c54108QpR != null) {
            c54108QpR.A01();
            this.A06 = null;
        }
        this.A0B = false;
        this.A09 = false;
    }
}
