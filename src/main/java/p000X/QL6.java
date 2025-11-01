package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.os.HandlerThread;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class QL6 {
    public int A00;
    public long A01;
    public SurfaceTexture A02;
    public HandlerThread A03;
    public Surface A04;
    public InterfaceC55907Rs9 A05;
    public C53448QHu A06;
    public C53734QZx A07;
    public C52671PrP A08;
    public C52690Pri A09;
    public C52605PqC A0A;
    public C54109QpU A0B;
    public List A0C;
    public List A0D;
    public float[] A0E;
    public int A0F;

    public static final void A00(QZg qZg, QL6 ql6, long j) {
        long nanos;
        int i = qZg.A03.A00;
        C52690Pri c52690Pri = ql6.A09;
        if (c52690Pri == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC56314S0i.A02("onDrawFrame start", new Object[0]);
        C53734QZx c53734QZx = c52690Pri.A04;
        GLES20.glViewport(0, 0, c53734QZx.A0C, c53734QZx.A0A);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        int iA05 = AbstractC50866Og1.A05(i);
        C51046Oj8 c51046Oj8A01 = c52690Pri.A01.A01();
        c51046Oj8A01.A04("uSTMatrix", c52690Pri.A07);
        c51046Oj8A01.A04("uConstMatrix", c52690Pri.A05);
        c51046Oj8A01.A04("uContentTransform", c52690Pri.A06);
        c51046Oj8A01.A01(c52690Pri.A00);
        AbstractC50863Ofy.A1Q("drawFrame here");
        GLES20.glBindTexture(iA05, -1);
        GLES20.glFinish();
        C53448QHu c53448QHu = ql6.A06;
        if (c53448QHu == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c53448QHu.A01) {
            nanos = TimeUnit.MICROSECONDS.toNanos(j);
        } else {
            int i2 = ql6.A0F;
            ql6.A0F = i2 + 1;
            nanos = i2 * 50000 * 1000;
        }
        C52605PqC c52605PqC = ql6.A0A;
        if (c52605PqC == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        EGLExt.eglPresentationTimeANDROID(c52605PqC.A02, c52605PqC.A03, nanos);
        C52605PqC c52605PqC2 = ql6.A0A;
        if (c52605PqC2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        EGL14.eglSwapBuffers(c52605PqC2.A02, c52605PqC2.A03);
    }
}
