package p000X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import org.webrtc.EglBase$Context;

/* renamed from: X.Rvm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC56097Rvm {
    public static final Object A00 = AnonymousClass001.A0S();
    public static final int[] A01;
    public static final int[] A02;
    public static final int[] A03;
    public static final int[] A04;
    public static final int[] A05;
    public static final int[] A06;

    static {
        QB4 qb4 = QB4.$redex_init_class;
        A03 = new QO6().A00();
        QO6 qo6 = new QO6();
        qo6.A00 = true;
        A06 = qo6.A00();
        QO6 qo62 = new QO6();
        qo62.A03 = true;
        A01 = qo62.A00();
        QO6 qo63 = new QO6();
        qo63.A00 = true;
        qo63.A03 = true;
        A02 = qo63.A00();
        QO6 qo64 = new QO6();
        qo64.A01 = true;
        A04 = qo64.A00();
        QO6 qo65 = new QO6();
        qo65.A02 = true;
        A05 = qo65.A00();
    }

    EglBase$Context AlJ();

    void createDummyPbufferSurface();

    void createSurface(SurfaceTexture surfaceTexture);

    void createSurface(Surface surface);

    void detachCurrent();

    boolean hasSurface();

    void makeCurrent();

    void release();

    void releaseSurface();

    int surfaceHeight();

    int surfaceWidth();

    void swapBuffers();
}
