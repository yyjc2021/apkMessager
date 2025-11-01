package p000X;

import android.graphics.SurfaceTexture;

/* loaded from: classes5.dex */
public final class A70 implements SurfaceTexture.OnFrameAvailableListener {
    public SurfaceTexture A00;
    public C21132A9o A01;
    public final Object A02 = new Object();
    public final /* synthetic */ A6J A03;

    public A70(A6J a6j) {
        this.A03 = a6j;
    }

    public static void A00(A70 a70) {
        synchronized (a70.A02) {
            SurfaceTexture surfaceTexture = a70.A00;
            if (surfaceTexture != null) {
                surfaceTexture.setOnFrameAvailableListener(null);
                a70.A00.release();
                a70.A00 = null;
            }
        }
        R85 r85 = a70.A03.A0S;
        if (r85 != null) {
            r85.A01 = null;
            R85.A00(r85);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        InterfaceC22161Agp interfaceC22161Agp;
        C21132A9o c21132A9o = this.A01;
        if (c21132A9o == null || (interfaceC22161Agp = c21132A9o.A0M) == null) {
            return;
        }
        interfaceC22161Agp.Blv(c21132A9o);
    }
}
