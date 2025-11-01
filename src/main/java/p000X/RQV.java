package p000X;

import com.facebook.scaledtextureview.ScaledTextureView;

/* loaded from: classes10.dex */
public final class RQV implements Runnable {
    public static final String __redex_internal_original_name = "OneCameraViewCoordinator$setPreviewView$1";
    public final /* synthetic */ R4G A00;
    public final /* synthetic */ C201209gf A01;

    public RQV(R4G r4g, C201209gf c201209gf) {
        this.A00 = r4g;
        this.A01 = c201209gf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScaledTextureView scaledTextureView;
        InterfaceC56159Rwy interfaceC56159RwyA00 = ((C52886Pv8) this.A00.A07.getValue()).A00(InterfaceC56124RwP.A00);
        C24750yX.A0C(interfaceC56159RwyA00);
        InterfaceC56159Rwy interfaceC56159Rwy = (InterfaceC56124RwP) interfaceC56159RwyA00;
        C201209gf c201209gf = this.A01;
        if (c201209gf == null) {
            scaledTextureView = null;
        } else {
            scaledTextureView = c201209gf.A07;
            if (scaledTextureView == null) {
                return;
            }
        }
        ((InterfaceC56151Rwq) InterfaceC56103Rvt.A01(((P37) interfaceC56159Rwy).A00, InterfaceC56151Rwq.A00)).D3T(scaledTextureView);
    }
}
