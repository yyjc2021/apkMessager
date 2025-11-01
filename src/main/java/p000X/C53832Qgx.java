package p000X;

import android.opengl.EGL14;
import android.opengl.EGLExt;

/* renamed from: X.Qgx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53832Qgx {
    public static int A00;
    public static InterfaceC56097Rvm A01;

    public static final synchronized InterfaceC56097Rvm A00() {
        int i = A00 + 1;
        A00 = i;
        if (i == 1) {
            EGLExt.eglPresentationTimeANDROID(EGL14.EGL_NO_DISPLAY, EGL14.EGL_NO_SURFACE, 0L);
            QB4 qb4 = QB4.$redex_init_class;
            A01 = new C55143Raz(null, InterfaceC56097Rvm.A03);
        }
        return A01;
    }

    public static final synchronized void A01() {
        int i = A00;
        if (i == 0) {
            throw AnonymousClass001.A0P("EglBase released before init");
        }
        int i2 = i - 1;
        A00 = i2;
        if (i2 == 0) {
            InterfaceC56097Rvm interfaceC56097Rvm = A01;
            if (interfaceC56097Rvm != null) {
                interfaceC56097Rvm.release();
            }
            A01 = null;
        }
    }
}
