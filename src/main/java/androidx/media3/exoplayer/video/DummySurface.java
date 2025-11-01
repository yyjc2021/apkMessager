package androidx.media3.exoplayer.video;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.view.Surface;
import p000X.AbstractC116205dI;
import p000X.AbstractC165627oS;
import p000X.AbstractC50863Ofy;
import p000X.AnonymousClass001;
import p000X.HandlerThreadC51366Orm;
import p000X.RWW;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class DummySurface extends Surface {
    public static int A02;
    public static boolean A03;
    public boolean A00;
    public final HandlerThreadC51366Orm A01;

    public DummySurface(SurfaceTexture surfaceTexture, HandlerThreadC51366Orm handlerThreadC51366Orm) {
        super(surfaceTexture);
        this.A01 = handlerThreadC51366Orm;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DummySurface A00(boolean z) throws Throwable {
        boolean z2;
        boolean z3;
        if (z) {
            z2 = A01();
        }
        AbstractC116205dI.A06(z2);
        HandlerThreadC51366Orm handlerThreadC51366Orm = new HandlerThreadC51366Orm();
        int i = z ? A02 : 0;
        Handler handler = new Handler(AbstractC50863Ofy.A0L(handlerThreadC51366Orm), handlerThreadC51366Orm);
        handlerThreadC51366Orm.A00 = handler;
        RWW rww = new RWW();
        rww.A01 = handler;
        rww.A02 = new int[1];
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        handlerThreadC51366Orm.A01 = rww;
        synchronized (handlerThreadC51366Orm) {
            try {
                z3 = false;
                handlerThreadC51366Orm.A00.obtainMessage(1, i, 0).sendToTarget();
                while (handlerThreadC51366Orm.A02 == null && handlerThreadC51366Orm.A04 == null && handlerThreadC51366Orm.A03 == null) {
                    try {
                        handlerThreadC51366Orm.wait();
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
        th = handlerThreadC51366Orm.A04;
        if (th == null && (th = handlerThreadC51366Orm.A03) == null) {
            DummySurface dummySurface = handlerThreadC51366Orm.A02;
            AbstractC116205dI.A01(dummySurface);
            return dummySurface;
        }
        throw th;
    }

    public static synchronized boolean A01() {
        if (!A03) {
            int iA00 = 0;
            String strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
            if (strEglQueryString != null && strEglQueryString.contains("EGL_EXT_protected_content")) {
                iA00 = AbstractC165627oS.A00(strEglQueryString.contains("EGL_KHR_surfaceless_context") ? 1 : 0);
            }
            A02 = iA00;
            A03 = true;
        }
        return A02 != 0;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        HandlerThreadC51366Orm handlerThreadC51366Orm = this.A01;
        synchronized (handlerThreadC51366Orm) {
            if (!this.A00) {
                AbstractC116205dI.A01(handlerThreadC51366Orm.A00);
                handlerThreadC51366Orm.A00.sendEmptyMessage(2);
                this.A00 = true;
            }
        }
    }
}
