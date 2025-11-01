package p000X;

import android.media.MediaCodec;
import android.media.MediaMuxer;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.os.HandlerThread;
import android.view.Surface;

/* renamed from: X.0mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18760mm {
    public int A01;
    public MediaCodec.BufferInfo A03;
    public MediaCodec A04;
    public MediaMuxer A05;
    public C18690mf A06;
    public C18720mi A07;
    public boolean A08;
    public final HandlerThread A09;
    public int A02 = 720;
    public int A00 = 1280;

    public static final void A00(C18760mm c18760mm) {
        MediaCodec mediaCodec = c18760mm.A04;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                MediaCodec mediaCodec2 = c18760mm.A04;
                if (mediaCodec2 != null) {
                    mediaCodec2.release();
                }
            } catch (IllegalStateException e) {
                C18960nH.A05(C18760mm.class, "encoder was not in the correct state", e);
            }
            c18760mm.A04 = null;
        }
        C18720mi c18720mi = c18760mm.A07;
        if (c18720mi != null) {
            GLES20.glDeleteTextures(1, c18720mi.A08, 0);
            int i = c18720mi.A00;
            if (i != 0) {
                GLES20.glDeleteShader(i);
                c18720mi.A00 = 0;
            }
            c18760mm.A07 = null;
        }
        C18690mf c18690mf = c18760mm.A06;
        if (c18690mf != null) {
            EGLDisplay eGLDisplay = c18690mf.A01;
            if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                EGL14.eglDestroySurface(eGLDisplay, c18690mf.A02);
                EGL14.eglDestroyContext(c18690mf.A01, c18690mf.A00);
                EGL14.eglReleaseThread();
                EGL14.eglTerminate(c18690mf.A01);
            }
            Surface surface = c18690mf.A03;
            AnonymousClass066.A00(surface);
            surface.release();
            c18690mf.A01 = EGL14.EGL_NO_DISPLAY;
            c18690mf.A00 = EGL14.EGL_NO_CONTEXT;
            c18690mf.A02 = EGL14.EGL_NO_SURFACE;
            c18690mf.A03 = null;
            c18760mm.A06 = null;
        }
        MediaMuxer mediaMuxer = c18760mm.A05;
        if (mediaMuxer != null) {
            mediaMuxer.stop();
            MediaMuxer mediaMuxer2 = c18760mm.A05;
            if (mediaMuxer2 != null) {
                mediaMuxer2.release();
            }
            c18760mm.A05 = null;
        }
    }

    public C18760mm() {
        HandlerThread handlerThread = new HandlerThread("photo_video_transcode");
        AbstractC11190Tg.A00(handlerThread);
        this.A09 = handlerThread;
    }
}
