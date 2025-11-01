package p000X;

import android.graphics.SurfaceTexture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.QpU, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54109QpU implements SurfaceTexture.OnFrameAvailableListener {
    public static final long A06 = TimeUnit.MILLISECONDS.toNanos(10000);
    public long A00;
    public SurfaceTexture A01;
    public Object A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public final void A00() {
        if (this.A03) {
            return;
        }
        long jNanoTime = System.nanoTime();
        long j = A06 + jNanoTime;
        Object obj = this.A02;
        synchronized (obj) {
            while (!this.A05) {
                if (jNanoTime >= j) {
                    throw new C55165Rbe("Surface frame wait timed out");
                }
                try {
                    obj.wait(10000L);
                    jNanoTime = System.nanoTime();
                } catch (InterruptedException e) {
                    AnonymousClass001.A16();
                    throw new C55165Rbe(e);
                }
            }
            this.A05 = false;
        }
        AbstractC50863Ofy.A1Q("before updateTexImage");
        this.A01.updateTexImage();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        boolean z = this.A03;
        synchronized (this) {
            if (z) {
                this.A00++;
                return;
            }
            this.A00++;
            Object obj = this.A02;
            synchronized (obj) {
                if (!this.A04 && this.A05) {
                    throw new C55165Rbe("mFrameAvailable already set, frame could be dropped");
                }
                this.A05 = true;
                obj.notifyAll();
            }
        }
    }
}
