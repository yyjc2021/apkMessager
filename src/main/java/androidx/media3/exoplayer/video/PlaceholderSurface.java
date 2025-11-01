package androidx.media3.exoplayer.video;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.view.Surface;
import p000X.AbstractC116205dI;
import p000X.AbstractC50863Ofy;
import p000X.AnonymousClass001;
import p000X.HandlerThreadC51367Orn;
import p000X.RWW;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PlaceholderSurface extends Surface {
    public static int A03;
    public static boolean A04;
    public boolean A00;
    public final boolean A01;
    public final HandlerThreadC51367Orn A02;

    public PlaceholderSurface(SurfaceTexture surfaceTexture, HandlerThreadC51367Orn handlerThreadC51367Orn, boolean z) {
        super(surfaceTexture);
        this.A02 = handlerThreadC51367Orn;
        this.A01 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PlaceholderSurface A00(boolean z) throws Throwable {
        boolean z2;
        boolean z3;
        if (z) {
            z2 = A01();
        }
        AbstractC116205dI.A06(z2);
        HandlerThreadC51367Orn handlerThreadC51367Orn = new HandlerThreadC51367Orn();
        int i = z ? A03 : 0;
        Handler handler = new Handler(AbstractC50863Ofy.A0L(handlerThreadC51367Orn), handlerThreadC51367Orn);
        handlerThreadC51367Orn.A00 = handler;
        RWW rww = new RWW();
        rww.A01 = handler;
        rww.A02 = new int[1];
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        handlerThreadC51367Orn.A01 = rww;
        synchronized (handlerThreadC51367Orn) {
            try {
                z3 = false;
                handlerThreadC51367Orn.A00.obtainMessage(1, i, 0).sendToTarget();
                while (handlerThreadC51367Orn.A02 == null && handlerThreadC51367Orn.A04 == null && handlerThreadC51367Orn.A03 == null) {
                    try {
                        handlerThreadC51367Orn.wait();
                    } catch (InterruptedException unused) {
                        z3 = true;
                    }
                }
            } catch (Throwable th) {
                th = th;
            }
        }
        if (z3) {
            AnonymousClass001.A16();
        }
        th = handlerThreadC51367Orn.A04;
        if (th == null && (th = handlerThreadC51367Orn.A03) == null) {
            PlaceholderSurface placeholderSurface = handlerThreadC51367Orn.A02;
            AbstractC116205dI.A01(placeholderSurface);
            return placeholderSurface;
        }
        throw th;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized boolean A01() {
        int i;
        if (!A04) {
            String strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
            if (strEglQueryString != null && strEglQueryString.contains("EGL_EXT_protected_content")) {
                String strEglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                if (strEglQueryString2 != null) {
                    boolean zContains = strEglQueryString2.contains("EGL_KHR_surfaceless_context");
                    i = 1;
                    if (!zContains) {
                        i = 2;
                    }
                }
            }
            i = 0;
            A03 = i;
            A04 = true;
        }
        return A03 != 0;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        HandlerThreadC51367Orn handlerThreadC51367Orn = this.A02;
        synchronized (handlerThreadC51367Orn) {
            if (!this.A00) {
                AbstractC116205dI.A01(handlerThreadC51367Orn.A00);
                handlerThreadC51367Orn.A00.sendEmptyMessage(2);
                this.A00 = true;
            }
        }
    }
}
