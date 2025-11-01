package p000X;

import android.graphics.SurfaceTexture;

/* renamed from: X.RVn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54980RVn implements Runnable {
    public static final String __redex_internal_original_name = "ArEngineControllerImpl$updatePipeline$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ P2N A05;
    public final /* synthetic */ boolean A06;

    public RunnableC54980RVn(P2N p2n, int i, int i2, int i3, int i4, int i5, boolean z) {
        this.A02 = i;
        this.A05 = p2n;
        this.A00 = i2;
        this.A04 = i3;
        this.A03 = i4;
        this.A01 = i5;
        this.A06 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC55984Rtl interfaceC55984Rtl;
        int i = this.A02;
        P2N p2n = this.A05;
        if ((i != p2n.A01 || this.A00 != p2n.A00 || this.A04 != p2n.A03 || this.A03 != p2n.A02) && (interfaceC55984Rtl = p2n.A0C) != null) {
            interfaceC55984Rtl.DIl(this.A01, i, this.A00, this.A04, this.A03, this.A06);
        }
        if (i != p2n.A01 || this.A00 != p2n.A00) {
            p2n.A01 = i;
            int i2 = this.A00;
            p2n.A00 = i2;
            R6Z r6z = p2n.A0A;
            if (r6z != null) {
                SurfaceTexture surfaceTextureA00 = r6z.A04;
                if (surfaceTextureA00 == null) {
                    surfaceTextureA00 = R6Z.A00(r6z);
                }
                surfaceTextureA00.setDefaultBufferSize(i, i2);
            }
            R6C r6c = p2n.A08;
            if (r6c != null) {
                r6c.DIF(i, i2, i, i2, 0, 0, 3, false);
            }
        }
        int i3 = this.A04;
        if (i3 == p2n.A03 && this.A03 == p2n.A02) {
            return;
        }
        p2n.A03 = i3;
        int i4 = this.A03;
        p2n.A02 = i4;
        R6Z r6z2 = p2n.A0B;
        if (r6z2 != null) {
            SurfaceTexture surfaceTextureA002 = r6z2.A04;
            if (surfaceTextureA002 == null) {
                surfaceTextureA002 = R6Z.A00(r6z2);
            }
            surfaceTextureA002.setDefaultBufferSize(i3, i4);
        }
        R6C r6c2 = p2n.A09;
        if (r6c2 != null) {
            r6c2.DIF(i3, i4, i3, i4, 0, 0, 3, false);
        }
    }
}
