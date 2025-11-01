package p000X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import com.facebook.orca.R;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.RBl */
/* loaded from: classes10.dex */
public final class C54576RBl implements InterfaceC56014RuK {
    public final /* synthetic */ C54581RBq A00;

    public C54576RBl(C54581RBq c54581RBq) {
        this.A00 = c54581RBq;
    }

    @Override // p000X.InterfaceC56014RuK
    public void A5n(MediaEffect mediaEffect, String str, String str2, int i) {
    }

    @Override // p000X.InterfaceC56014RuK
    public RB6 ANo() {
        C53783Qb5 c53783Qb5 = this.A00.A07;
        if (c53783Qb5 != null) {
            return c53783Qb5.A02(250000L);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56014RuK
    public void AOV(String str) {
    }

    @Override // p000X.InterfaceC56014RuK
    public void AP3(long j) {
    }

    @Override // p000X.InterfaceC56014RuK
    public void AQh(String str) {
    }

    @Override // p000X.InterfaceC56014RuK
    public void AUb() throws Throwable {
        IllegalStateException illegalStateExceptionA00;
        QZR qzr = new QZR();
        C54581RBq c54581RBq = this.A00;
        C53783Qb5 c53783Qb5 = c54581RBq.A07;
        if (c53783Qb5 != null) {
            try {
                c53783Qb5.A05();
            } finally {
                try {
                } catch (Throwable th) {
                }
            }
        }
        QL6 ql6 = c54581RBq.A08;
        if (ql6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C54109QpU c54109QpU = ql6.A0B;
        if (c54109QpU == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        synchronized (c54109QpU) {
        }
        QL6 ql62 = c54581RBq.A08;
        if (ql62 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C52605PqC c52605PqC = ql62.A0A;
        if (c52605PqC == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        EGLDisplay eGLDisplay = c52605PqC.A02;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            AbstractC50863Ofy.A1G(eGLDisplay);
        }
        C52605PqC c52605PqC2 = ql62.A0A;
        if (c52605PqC2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        EGLDisplay eGLDisplay2 = c52605PqC2.A02;
        if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
            AbstractC50863Ofy.A1G(eGLDisplay2);
            EGL14.eglDestroySurface(c52605PqC2.A02, c52605PqC2.A03);
            EGL14.eglDestroyContext(c52605PqC2.A02, c52605PqC2.A01);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(c52605PqC2.A02);
        }
        c52605PqC2.A02 = EGL14.EGL_NO_DISPLAY;
        c52605PqC2.A01 = EGL14.EGL_NO_CONTEXT;
        c52605PqC2.A00 = null;
        ql62.A0A = null;
        AbstractC50864Ofz.A1J(ql62.A00);
        ql62.A00 = -1;
        SurfaceTexture surfaceTexture = ql62.A02;
        if (surfaceTexture == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        surfaceTexture.release();
        ql62.A02 = null;
        Surface surface = ql62.A04;
        if (surface == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        surface.release();
        ql62.A04 = null;
        C52671PrP c52671PrP = ql62.A08;
        if (c52671PrP == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C51047Oj9 c51047Oj9 = c52671PrP.A01;
        if (c51047Oj9 == null) {
            C24750yX.A0O("program");
            throw C0RU.createAndThrow();
        }
        c51047Oj9.A02();
        ql62.A08 = null;
        C52690Pri c52690Pri = ql62.A09;
        if (c52690Pri == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52690Pri.A01.A02();
        ql62.A09 = null;
        List list = ql62.A0C;
        if (list == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((QZg) it.next()).A01();
        }
        List list2 = ql62.A0C;
        if (list2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        list2.clear();
        ql62.A0C = null;
        ql62.A0B = null;
        HandlerThread handlerThread = ql62.A03;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            ql62.A03 = null;
        }
        qzr.A02();
    }

    @Override // p000X.InterfaceC56014RuK
    public String Am4() {
        C53783Qb5 c53783Qb5 = this.A00.A07;
        if (c53783Qb5 == null) {
            throw AnonymousClass001.A0O();
        }
        MediaCodec mediaCodec = c53783Qb5.A05;
        String name = null;
        try {
            name = mediaCodec.getName();
            return name;
        } catch (IllegalStateException unused) {
            return name;
        }
    }

    @Override // p000X.InterfaceC56014RuK
    public MediaFormat B3l() {
        C53783Qb5 c53783Qb5 = this.A00.A07;
        if (c53783Qb5 == null) {
            throw AnonymousClass001.A0O();
        }
        MediaFormat mediaFormat = c53783Qb5.A00;
        if (mediaFormat != null) {
            return mediaFormat;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56014RuK
    public int B3s() {
        C53734QZx c53734QZx = this.A00.A03;
        if (c53734QZx != null) {
            return (c53734QZx.A0B + c53734QZx.A05) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56014RuK
    public void Cim(Context context, C53733QZw c53733QZw, C53734QZx c53734QZx, C52400Pmg c52400Pmg, QSX qsx) throws P6F, P6E, IOException {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(qsx, 4);
        C52872Pus c52872Pus = c53734QZx.A0G;
        Pfp pfp = c52872Pus != null ? c52872Pus.A02 : Pfp.A0B;
        int i = c53734QZx.A0C;
        int i2 = c53734QZx.A0A;
        boolean z = false;
        int i3 = 1;
        int i4 = 256;
        int iA00 = c53734QZx.A00();
        int i5 = c53734QZx.A03;
        int i6 = c53734QZx.A02;
        if (c52872Pus != null) {
            i3 = c52872Pus.A01;
            i4 = c52872Pus.A00;
            z = true;
        }
        int i7 = c53734QZx.A0D;
        MediaFormat mediaFormatA00 = Q8U.A00(pfp, null, i7 != -1 ? i7 : -1, i2, i5, i4, i3, iA00, i6, i, z);
        Map map = c53734QZx.A0K;
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                mediaFormatA00.setInteger(AnonymousClass001.A0j(entryA13), AbstractC50864Ofz.A0F(entryA13));
            }
        }
        C54581RBq c54581RBq = this.A00;
        C53783Qb5 c53783Qb5A07 = QYO.A01.A07(mediaFormatA00, EnumC52166Pdw.A03, qsx, pfp.value, c53734QZx.A0I);
        c54581RBq.A07 = c53783Qb5A07;
        c53783Qb5A07.A04();
        C8D5 c8d5 = new C8D5(context.getResources());
        C53783Qb5 c53783Qb5 = c54581RBq.A07;
        if (c53783Qb5 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC54086QoK.A09(C18O.A1W(c53783Qb5.A08, C0RG.A01), null);
        Surface surface = c53783Qb5.A06;
        if (surface == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        QL6 ql6 = new QL6();
        ql6.A05 = c8d5;
        ql6.A07 = c53734QZx;
        ql6.A06 = c53734QZx.A0F;
        C52605PqC c52605PqC = new C52605PqC();
        c52605PqC.A02 = EGL14.EGL_NO_DISPLAY;
        c52605PqC.A01 = EGL14.EGL_NO_CONTEXT;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        C24750yX.A0D(eGLSurface);
        c52605PqC.A03 = eGLSurface;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        c52605PqC.A02 = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw AnonymousClass001.A0T("unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            throw AnonymousClass001.A0T("unable to initialize EGL14");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(c52605PqC.A02, new int[]{12324, 8, 12323, 8, 12322, 8, 12352, 4, 12610, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw AnonymousClass001.A0T("unable to find RGB888+recordable ES2 EGL config");
        }
        c52605PqC.A01 = EGL14.eglCreateContext(c52605PqC.A02, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        AbstractC56314S0i.A01("eglCreateContext");
        if (c52605PqC.A01 == null) {
            throw AnonymousClass001.A0T("null context");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        c52605PqC.A00 = eGLConfig;
        int[] iArr2 = {12344};
        EGLDisplay eGLDisplay = c52605PqC.A02;
        if (eGLConfig == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, iArr2, 0);
        AbstractC56314S0i.A01("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface == null) {
            throw AnonymousClass001.A0T("surface was null");
        }
        c52605PqC.A03 = eGLSurfaceEglCreateWindowSurface;
        ql6.A0A = c52605PqC;
        ql6.A0C = AnonymousClass001.A0t();
        ql6.A0E = new float[16];
        ql6.A0D = AnonymousClass001.A0t();
        if (!EGL14.eglMakeCurrent(c52605PqC.A02, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, c52605PqC.A01)) {
            throw AnonymousClass001.A0T("eglMakeCurrent failed");
        }
        int[] iArr3 = new int[1];
        GLES20.glGenTextures(1, iArr3, 0);
        AbstractC50863Ofy.A1Q("glGenTextures");
        int i8 = iArr3[0];
        GLES20.glBindTexture(36197, i8);
        AbstractC50863Ofy.A1Q(AbstractC10760Rg.A0V("glBindTexture ", i8));
        AbstractC50865Og0.A1C();
        AbstractC50863Ofy.A1Q("glTexParameter");
        ql6.A00 = i8;
        SurfaceTexture surfaceTexture = new SurfaceTexture(i8);
        ql6.A02 = surfaceTexture;
        C54109QpU c54109QpU = new C54109QpU();
        c54109QpU.A01 = surfaceTexture;
        c54109QpU.A02 = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ql6.A0B = c54109QpU;
        HandlerThread handlerThreadA08 = AbstractC93744aC.A08("videotranscoder-framecallback-boomerang", -19);
        ql6.A03 = handlerThreadA08;
        handlerThreadA08.start();
        SurfaceTexture surfaceTexture2 = ql6.A02;
        C54109QpU c54109QpU2 = ql6.A0B;
        Looper looper = ql6.A03.getLooper();
        if (looper == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        surfaceTexture2.setOnFrameAvailableListener(c54109QpU2, new Handler(looper));
        ql6.A04 = new Surface(ql6.A02);
        C52671PrP c52671PrP = new C52671PrP();
        c52671PrP.A02 = c8d5;
        c52671PrP.A00 = QTA.A00();
        float[] fArr = new float[16];
        c52671PrP.A03 = fArr;
        float[] fArr2 = new float[16];
        c52671PrP.A05 = fArr2;
        float[] fArr3 = new float[16];
        c52671PrP.A04 = fArr3;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        c52671PrP.A01 = c52671PrP.A02.AIw(R.raw.video_transcode_vs, R.raw.video_transcode_fs_rgba);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ql6.A08 = c52671PrP;
        C52690Pri c52690Pri = new C52690Pri();
        c52690Pri.A02 = c8d5;
        c52690Pri.A04 = c53734QZx;
        C8DA c8da = new C8DA(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        c52690Pri.A03 = c8da;
        float[] fArr4 = new float[16];
        c52690Pri.A07 = fArr4;
        float[] fArr5 = new float[16];
        c52690Pri.A05 = fArr5;
        float[] fArr6 = new float[16];
        c52690Pri.A06 = fArr6;
        Matrix.setIdentityM(fArr4, 0);
        Matrix.setIdentityM(fArr5, 0);
        Matrix.setIdentityM(fArr6, 0);
        C8DB c8db = new C8DB(4);
        c8db.A00 = 5;
        c8db.A00(c8da, "aPosition");
        c52690Pri.A00 = AbstractC50865Og0.A0T(c8db, new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
        QTA.A01(c53734QZx, fArr5, fArr6);
        c52690Pri.A01 = c8d5.AIy("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\n\nuniform mat4 uSTMatrix;\nuniform mat4 uConstMatrix;\nuniform mat4 uContentTransform;\n\nvarying vec2 vTextureCoord;\n\nvoid main() {\n  gl_Position = uContentTransform * aPosition;\n  vTextureCoord = (uSTMatrix * uConstMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float; // highp here doesn't seem to matter\n\nuniform sampler2D sTexture;\n\nvarying vec2 vTextureCoord;\n\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord).rgba;\n}", false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ql6.A09 = c52690Pri;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c54581RBq.A08 = ql6;
        c54581RBq.A03 = c53734QZx;
        C53448QHu c53448QHu = c53734QZx.A0F;
        if (c53448QHu == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c54581RBq.A02 = c53448QHu;
        c54581RBq.A01 = -71000L;
    }

    @Override // p000X.InterfaceC56014RuK
    public void Cmx(RB6 rb6) {
        C53783Qb5 c53783Qb5 = this.A00.A07;
        if (c53783Qb5 == null) {
            throw AnonymousClass001.A0O();
        }
        c53783Qb5.A07(rb6, c53783Qb5.A0B);
    }

    @Override // p000X.InterfaceC56014RuK
    public void Cob(MediaEffect mediaEffect, String str, String str2) {
    }

    @Override // p000X.InterfaceC56014RuK
    public void Cpy(long j) {
        C54581RBq c54581RBq = this.A00;
        C53448QHu c53448QHu = c54581RBq.A02;
        if (c53448QHu == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        QL6 ql6 = c54581RBq.A08;
        if (ql6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if ((c54581RBq.A09 || j - c54581RBq.A01 < 71000) && !c53448QHu.A01) {
            return;
        }
        c54581RBq.A01 = j;
        SurfaceTexture surfaceTexture = ql6.A02;
        if (surfaceTexture == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        float[] fArr = ql6.A0E;
        surfaceTexture.getTransformMatrix(fArr);
        C53734QZx c53734QZx = ql6.A07;
        int i = c53734QZx.A08;
        int i2 = c53734QZx.A06;
        QZg qZg = new QZg(i, i2);
        List list = ql6.A0C;
        if (list == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        list.add(qZg);
        AbstractC50863Ofy.A1E(j, ql6.A0D);
        GLES20.glBindFramebuffer(36160, qZg.A00);
        GLES20.glViewport(0, 0, i, i2);
        C52671PrP c52671PrP = ql6.A08;
        if (c52671PrP == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int i3 = ql6.A00;
        GLES20.glClearColor(1.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i3);
        C51047Oj9 c51047Oj9 = c52671PrP.A01;
        if (c51047Oj9 == null) {
            C24750yX.A0O("program");
            throw C0RU.createAndThrow();
        }
        C51046Oj8 c51046Oj8A01 = c51047Oj9.A01();
        c51046Oj8A01.A04("uSTMatrix", fArr);
        c51046Oj8A01.A04("uConstMatrix", c52671PrP.A03);
        c51046Oj8A01.A04("uSceneMatrix", c52671PrP.A05);
        c51046Oj8A01.A04("uContentTransform", c52671PrP.A04);
        c51046Oj8A01.A01(c52671PrP.A00);
        GLES20.glFinish();
        GLES20.glBindFramebuffer(36160, 0);
        C53448QHu c53448QHu2 = ql6.A06;
        if (c53448QHu2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c53448QHu2.A01) {
            return;
        }
        QL6.A00(qZg, ql6, j);
    }

    @Override // p000X.InterfaceC56014RuK
    public void DAq() {
        C54581RBq c54581RBq = this.A00;
        if (!c54581RBq.A09) {
            C54581RBq.A00(c54581RBq);
        }
        C53783Qb5 c53783Qb5 = c54581RBq.A07;
        if (c53783Qb5 == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC54086QoK.A09(C18O.A1W(c53783Qb5.A08, C0RG.A01), null);
        c53783Qb5.A05.signalEndOfInputStream();
    }

    @Override // p000X.InterfaceC56014RuK
    public void flush() {
    }
}
