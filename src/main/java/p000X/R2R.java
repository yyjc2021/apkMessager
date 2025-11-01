package p000X;

import android.view.View;
import android.view.WindowManager;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;

/* loaded from: classes10.dex */
public final class R2R implements InterfaceC55626Rlo {
    public final /* synthetic */ C51407Osf A00;

    public R2R(C51407Osf c51407Osf) {
        this.A00 = c51407Osf;
    }

    @Override // p000X.InterfaceC55626Rlo
    public final void onPreviewFrame(C52720PsD c52720PsD) {
        R2L r2l;
        C24750yX.A0G(c52720PsD, 0);
        C51407Osf c51407Osf = this.A00;
        int i = c52720PsD.A02;
        c51407Osf.A00 = i;
        if (!c51407Osf.A08 && (r2l = (R2L) c51407Osf.A05.get()) != null) {
            View view = c51407Osf.A03;
            if (view == null) {
                C24750yX.A0O("cameraView");
                throw C0RU.createAndThrow();
            }
            Object systemService = view.getContext().getSystemService("window");
            C24750yX.A0K(systemService, AbstractC165597oP.A00(25));
            int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation() * 90;
            int i2 = (((AbstractC51679OxY) R7L.A00(c51407Osf.A00())).A00 == 1 ? 360 - ((i + rotation) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) : (i - rotation) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
            boolean zA1T = AbstractC93754aD.A1T(((AbstractC51679OxY) R7L.A00(c51407Osf.A00())).A00, 1);
            r2l.A02 = i;
            r2l.A07 = i2;
            r2l.A0T = zA1T;
            c51407Osf.A08 = true;
        }
        int i3 = c51407Osf.A02;
        int i4 = c52720PsD.A03;
        if (i3 != i4 || c51407Osf.A01 != c52720PsD.A00) {
            c51407Osf.A02 = i4;
            c51407Osf.A01 = c52720PsD.A00;
            c51407Osf.A09 = false;
        }
        if (!c51407Osf.A09) {
            c51407Osf.requireActivity().runOnUiThread(new RRE(c52720PsD, c51407Osf));
        }
        InterfaceC55626Rlo interfaceC55626Rlo = (InterfaceC55626Rlo) c51407Osf.A07.get();
        if (interfaceC55626Rlo != null) {
            interfaceC55626Rlo.onPreviewFrame(c52720PsD);
        }
    }
}
