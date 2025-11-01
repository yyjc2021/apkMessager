package p000X;

import com.facebook.scaledtextureview.ScaledTextureView;

/* loaded from: classes10.dex */
public final class RQU implements Runnable {
    public static final String __redex_internal_original_name = "LiteCameraViewCoordinator457$setPreviewView$1";
    public final /* synthetic */ R4I A00;
    public final /* synthetic */ C201209gf A01;

    public RQU(R4I r4i, C201209gf c201209gf) {
        this.A00 = r4i;
        this.A01 = c201209gf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScaledTextureView scaledTextureView;
        InterfaceC56151Rwq interfaceC56151Rwq = (InterfaceC56151Rwq) R7L.A01(R4I.A00(this.A00), InterfaceC56151Rwq.A00);
        C201209gf c201209gf = this.A01;
        if (c201209gf == null) {
            scaledTextureView = null;
        } else {
            scaledTextureView = c201209gf.A07;
            if (scaledTextureView == null) {
                return;
            }
        }
        interfaceC56151Rwq.D3T(scaledTextureView);
    }
}
