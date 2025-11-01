package p000X;

import android.os.Handler;
import android.view.Surface;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes10.dex */
public abstract class P5x extends AbstractC54527R9o implements Handler.Callback, InterfaceC56177RxH {
    public Handler A00;
    public InterfaceC51007OiR A01;

    @Override // p000X.InterfaceC56177RxH
    public void ByO() {
        Handler handler = this.A00;
        if (handler != null) {
            AbstractC50863Ofy.A1H(handler, 1);
            return;
        }
        C50918Oh0 c50918Oh0 = super.A00;
        c50918Oh0.A00("SURFACEVIEW_SURFACE_CREATED", null);
        InterfaceC51007OiR interfaceC51007OiR = this.A01;
        if (interfaceC51007OiR != null) {
            String str = c50918Oh0.A01;
            if (str == null) {
                str = StrictModeDI.empty;
            }
            interfaceC51007OiR.BiR(str, "surface_state_surface_control_create");
        }
        c50918Oh0.A00("SURFACEVIEW_SURFACE_REUSED", null);
        c50918Oh0.A00 = "reused";
    }

    @Override // p000X.InterfaceC56177RxH
    public void ByP(Surface surface) {
        Handler handler = this.A00;
        if (handler != null) {
            AbstractC93734aB.A1I(handler, surface, 2);
            return;
        }
        InterfaceC51007OiR interfaceC51007OiR = this.A01;
        if (interfaceC51007OiR != null) {
            String str = super.A00.A01;
            if (str == null) {
                str = StrictModeDI.empty;
            }
            interfaceC51007OiR.BiR(str, "surface_state_surfaceview_on_destroyed");
        }
        super.A00.A00("SURFACEVIEW_REUSED_ONDESTROYED", StringFormatUtil.formatStrLocaleSafe("SurfaceId: %s", AbstractC18990nK.A00(surface)));
    }

    @Override // p000X.InterfaceC56177RxH
    public /* synthetic */ void ByQ(Exception exc) {
    }
}
