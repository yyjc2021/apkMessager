package p000X;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase14Impl;
import org.webrtc.Logging;
import org.webrtc.RefCountDelegate;

/* renamed from: X.Raw */
/* loaded from: classes10.dex */
public final class C55141Raw implements InterfaceC56222RyQ {
    public EGLSurface A00;
    public final EGLConfig A01;
    public final EGLContext A02;
    public final EGLDisplay A03;
    public final RefCountDelegate A04;

    public C55141Raw(EGLContext eGLContext, int[] iArr) {
        int i;
        EGLContext eGLContextEglCreateContext;
        this.A00 = EGL14.EGL_NO_SURFACE;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw AbstractC50865Og0.A0N("Unable to get EGL14 display: 0x", EGL14.eglGetError(), EGL14.eglGetError());
        }
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArrA1Z, 0, iArrA1Z, 1)) {
            throw AbstractC50865Og0.A0N("Unable to initialize EGL14: 0x", EGL14.eglGetError(), EGL14.eglGetError());
        }
        this.A03 = eGLDisplayEglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (!EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, iArr, 0, eGLConfigArr, 0, 1, iArr2, 0)) {
            throw AbstractC50865Og0.A0N("eglChooseConfig failed: 0x", EGL14.eglGetError(), EGL14.eglGetError());
        }
        if (iArr2[0] <= 0) {
            throw AnonymousClass001.A0T("Unable to find any matching EGL config");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        if (eGLConfig == null) {
            throw AnonymousClass001.A0T("eglChooseConfig returned null");
        }
        this.A01 = eGLConfig;
        QB4 qb4 = QB4.$redex_init_class;
        int i2 = 0;
        while (true) {
            i = 1;
            if (i2 >= iArr.length - 1) {
                break;
            }
            int i3 = iArr[i2];
            i2++;
            if (i3 == 12352) {
                int i4 = iArr[i2];
                if (i4 == 4) {
                    i = 2;
                } else if (i4 == 64) {
                    i = 3;
                }
            }
        }
        Logging.m493d(EglBase14Impl.TAG, AbstractC10760Rg.A0V("Using OpenGL ES version ", i));
        if (eGLContext != null && eGLContext == EGL14.EGL_NO_CONTEXT) {
            throw AnonymousClass001.A0T("Invalid sharedContext");
        }
        int[] iArr3 = {12440, i, 12344};
        eGLContext = eGLContext == null ? EGL14.EGL_NO_CONTEXT : eGLContext;
        synchronized (InterfaceC56097Rvm.A00) {
            eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, eGLContext, iArr3, 0);
        }
        if (eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT) {
            throw AbstractC50865Og0.A0N("Failed to create EGL context: 0x", EGL14.eglGetError(), EGL14.eglGetError());
        }
        this.A02 = eGLContextEglCreateContext;
        this.A04 = new RefCountDelegate(new Runnable() { // from class: X.ROx
            public static final String __redex_internal_original_name = "EglBase14Impl$EglConnection$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                EGLDisplay eGLDisplay;
                C55141Raw c55141Raw = this.A00;
                synchronized (InterfaceC56097Rvm.A00) {
                    eGLDisplay = c55141Raw.A03;
                    AbstractC50863Ofy.A1G(eGLDisplay);
                    EGL14.eglDestroyContext(eGLDisplay, c55141Raw.A02);
                }
                EGL14.eglReleaseThread();
                EGL14.eglTerminate(eGLDisplay);
                c55141Raw.A00 = EGL14.EGL_NO_SURFACE;
            }
        });
    }

    @Override // org.webrtc.RefCounted
    public void release() {
        this.A04.release();
    }

    @Override // org.webrtc.RefCounted
    public void retain() {
        this.A04.retain();
    }

    public C55141Raw() {
        this.A00 = EGL14.EGL_NO_SURFACE;
        this.A02 = EGL14.EGL_NO_CONTEXT;
        this.A03 = EGL14.EGL_NO_DISPLAY;
        this.A01 = null;
        this.A04 = new RefCountDelegate(new Runnable() { // from class: X.RKq
            public static final String __redex_internal_original_name = "EglBase14Impl$EglConnection$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }
}
