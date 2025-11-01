package p000X;

import android.graphics.SurfaceTexture;
import org.webrtc.Logging;

/* renamed from: X.OjB */
/* loaded from: classes10.dex */
public final class C51049OjB implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: $t */
    public final int f3078$t;
    public final Object A00;

    public C51049OjB(Object obj, int i) {
        this.f3078$t = i;
        this.A00 = obj;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        InterfaceC55685Rmm interfaceC55685Rmm;
        switch (this.f3078$t) {
            case 0:
                C190628yJ c190628yJ = (C190628yJ) this.A00;
                if (c190628yJ.A04 != null) {
                    c190628yJ.A0A.incrementAndGet();
                    if (!c190628yJ.A0M || c190628yJ.A06) {
                        C190628yJ.A00(c190628yJ);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                interfaceC55685Rmm = ((R6Z) this.A00).A06;
                break;
            case 2:
                R6Y r6y = (R6Y) this.A00;
                if (surfaceTexture == r6y.A03) {
                    interfaceC55685Rmm = r6y.A05;
                    break;
                } else {
                    return;
                }
            case 3:
                QZk qZk = (QZk) this.A00;
                if (qZk.A03.A03() || !qZk.A04.A03(null)) {
                    return;
                }
                QZk.A00(qZk, qZk.A01);
                QZk.A00(qZk, qZk.A00);
                return;
            case 4:
                C51861P6u c51861P6u = (C51861P6u) this.A00;
                c51861P6u.A07 = true;
                if (!c51861P6u.A0B || c51861P6u.A08) {
                    return;
                }
                c51861P6u.A05.A04.A05(c51861P6u, false);
                return;
            default:
                QZ1 qz1 = (QZ1) this.A00;
                if (qz1.A0C) {
                    Logging.m493d("SurfaceTextureHelper", "A frame is already pending, dropping frame.");
                }
                qz1.A0C = true;
                QZ1.A01(qz1);
                return;
        }
        if (interfaceC55685Rmm != null) {
            interfaceC55685Rmm.onFrameAvailable();
        }
    }
}
