package p000X;

import android.graphics.SurfaceTexture;
import java.util.concurrent.atomic.AtomicBoolean;
import org.webrtc.legacy.SurfaceTextureHelper;

/* loaded from: classes10.dex */
public final class RMC implements Runnable {
    public static final String __redex_internal_original_name = "LiteCameraViewCoordinator$updateEncodingVideoStatus$1";
    public final /* synthetic */ R4H A00;

    public RMC(R4H r4h) {
        this.A00 = r4h;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x004b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        R4H r4h = this.A00;
        r4h.A05.A03("countUpdateEncodingVideoStatusRunnable");
        if (r4h.A00 < 2) {
            R4H.A01(r4h);
            return;
        }
        AtomicBoolean atomicBoolean = r4h.A0H;
        QRk qRk = r4h.A05;
        qRk.A03("countEnableEncoding");
        if (r4h.A0J == null) {
            InterfaceC22235AiE interfaceC22235AiE = r4h.A0G;
            if (interfaceC22235AiE != null) {
                SurfaceTextureHelper surfaceTextureHelper = interfaceC22235AiE.getSurfaceTextureHelper();
                if (surfaceTextureHelper == null) {
                    surfaceTextureHelper = interfaceC22235AiE.getSurfaceTextureHelper();
                }
                r4h.A0J = surfaceTextureHelper;
                str = surfaceTextureHelper == null ? "countNullSurfaceTextureHelper" : "countNullCaptureSink";
                if (!atomicBoolean.getAndSet(true)) {
                }
            } else {
                C18960nH.A0E("LiteCameraViewCoordinator", AbstractC165597oP.A00(135));
            }
            qRk.A03(str);
        } else if (!atomicBoolean.getAndSet(true)) {
            qRk.A03("countStartListening");
            SurfaceTextureHelper surfaceTextureHelper2 = r4h.A0J;
            if (surfaceTextureHelper2 == null) {
                throw AnonymousClass001.A0O();
            }
            surfaceTextureHelper2.startListening(new C55155RbL(r4h));
            SurfaceTexture surfaceTexture = surfaceTextureHelper2.surfaceTexture;
            C24750yX.A0C(surfaceTexture);
            InterfaceC56146Rwl interfaceC56146Rwl = (InterfaceC56146Rwl) R7L.A03(r4h.A06, InterfaceC56146Rwl.A01);
            interfaceC56146Rwl.A7F(surfaceTexture);
            C51666OxJ c51666OxJ = (C51666OxJ) interfaceC56146Rwl;
            C53777Qau c53777Qau = (C53777Qau) c51666OxJ.A04.get(surfaceTexture);
            if (c53777Qau != null) {
                c53777Qau.A0E = true;
            }
            C53777Qau c53777Qau2 = (C53777Qau) c51666OxJ.A04.get(surfaceTexture);
            if (c53777Qau2 != null) {
                c53777Qau2.A08 = 4;
            }
        }
        R4H.A04(r4h);
    }
}
