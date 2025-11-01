package p000X;

import android.graphics.SurfaceTexture;
import java.util.concurrent.atomic.AtomicBoolean;
import org.webrtc.legacy.SurfaceTextureHelper;

/* loaded from: classes10.dex */
public final class RMI implements Runnable {
    public static final String __redex_internal_original_name = "LiteCameraViewCoordinator457$updateEncodingVideoStatus$1";
    public final /* synthetic */ R4I A00;

    public RMI(R4I r4i) {
        this.A00 = r4i;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x004e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        R4I r4i = this.A00;
        r4i.A0C.A03("countUpdateEncodingVideoStatusRunnable");
        if (r4i.A02 < 2) {
            R4I.A01(r4i);
            return;
        }
        AtomicBoolean atomicBoolean = r4i.A0N;
        QRk qRk = r4i.A0C;
        qRk.A03("countEnableEncoding");
        if (r4i.A0O == null) {
            InterfaceC22235AiE interfaceC22235AiE = r4i.A0K;
            if (interfaceC22235AiE != null) {
                SurfaceTextureHelper surfaceTextureHelper = interfaceC22235AiE.getSurfaceTextureHelper();
                if (surfaceTextureHelper == null) {
                    surfaceTextureHelper = interfaceC22235AiE.getSurfaceTextureHelper();
                }
                r4i.A0O = surfaceTextureHelper;
                str = surfaceTextureHelper == null ? "countNullSurfaceTextureHelper" : "countNullCaptureSink";
                if (!atomicBoolean.getAndSet(true)) {
                }
            } else {
                C18960nH.A0E("LiteCameraViewCoordinator457", AbstractC165597oP.A00(135));
            }
            qRk.A03(str);
        } else if (!atomicBoolean.getAndSet(true)) {
            qRk.A03("countStartListening");
            SurfaceTextureHelper surfaceTextureHelper2 = r4i.A0O;
            if (surfaceTextureHelper2 == null) {
                throw AnonymousClass001.A0O();
            }
            surfaceTextureHelper2.startListening(new C55156RbM(r4i));
            SurfaceTexture surfaceTexture = surfaceTextureHelper2.surfaceTexture;
            C24750yX.A0C(surfaceTexture);
            InterfaceC56146Rwl interfaceC56146Rwl = (InterfaceC56146Rwl) R7L.A01(R4I.A00(r4i), InterfaceC56146Rwl.A01);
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
        R4I.A06(r4i);
        R4I.A05(r4i);
    }
}
