package p000X;

import android.graphics.SurfaceTexture;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.RQt, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54868RQt implements Runnable {
    public static final String __redex_internal_original_name = "RendererSurfacePipeComponent$SurfacePipeCoordinatorImpl$1";
    public final /* synthetic */ R8L A00;
    public final /* synthetic */ CountDownLatch A01;

    public RunnableC54868RQt(R8L r8l, CountDownLatch countDownLatch) {
        this.A00 = r8l;
        this.A01 = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        R8L r8l;
        C51776P2h c51776P2h;
        try {
            r8l = this.A00;
            C53777Qau c53777Qau = r8l.A06;
            r8l.A06 = null;
            if (c53777Qau != null) {
                c53777Qau.A01();
            }
            c51776P2h = r8l.A07;
        } catch (RuntimeException e) {
            C18960nH.A0K("RendererSurfacePipeComponent", "Failed to create SurfaceNode: %s", e, AbstractC50863Ofy.A1a(e));
        }
        if (c51776P2h.A0B.getLooper() != Looper.myLooper()) {
            throw AnonymousClass001.A0P("getInputTextureId() must be called at SurfacePipe thread.");
        }
        C54110QpV c54110QpV = c51776P2h.A0K;
        if (c54110QpV == null) {
            c54110QpV = new C54110QpV(c51776P2h.A0F);
            c51776P2h.A0K = c54110QpV;
            C51776P2h.A00(c51776P2h);
        }
        r8l.A06 = new C53777Qau(new SurfaceTexture(c54110QpV.A03.A00), false);
        this.A01.countDown();
    }
}
