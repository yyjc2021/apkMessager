package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.R9o, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54527R9o implements InterfaceC55870RrP, Handler.Callback {
    public final C50918Oh0 A00;
    public final Handler A01;

    public AbstractC54527R9o(Looper looper, InterfaceC51007OiR interfaceC51007OiR) {
        this.A01 = AbstractC50864Ofz.A0U(this, looper);
        this.A00 = new C50918Oh0(interfaceC51007OiR);
    }

    @Override // p000X.InterfaceC55870RrP
    public void CYZ(int i, int i2, int i3) {
        Handler handler = this.A01;
        if (handler != null) {
            AbstractC50863Ofy.A1H(handler, 2);
        } else {
            this.A00.A00 = "updated";
            System.currentTimeMillis();
        }
    }

    @Override // p000X.InterfaceC55870RrP
    public void CYb(Surface surface) {
        Handler handler = this.A01;
        if (handler != null) {
            AbstractC93734aB.A1I(handler, surface, 1);
            return;
        }
        C50918Oh0 c50918Oh0 = this.A00;
        c50918Oh0.A00("SURFACEVIEW_SURFACE_CREATED", StringFormatUtil.formatStrLocaleSafe("SurfaceId: %s", AbstractC18990nK.A00(surface)));
        InterfaceC51007OiR interfaceC51007OiR = c50918Oh0.A02;
        String str = c50918Oh0.A01;
        if (str == null) {
            str = StrictModeDI.empty;
        }
        interfaceC51007OiR.BiR(str, "surface_state_on_surface_view_created");
        c50918Oh0.A00 = "created";
    }

    @Override // p000X.InterfaceC55870RrP
    public void CYf(Surface surface) {
        Handler handler = this.A01;
        if (handler != null) {
            AbstractC93734aB.A1I(handler, surface, 3);
            return;
        }
        C50918Oh0 c50918Oh0 = this.A00;
        c50918Oh0.A00("SURFACEVIEW_SURFACE_DESTROYED", StringFormatUtil.formatStrLocaleSafe("SurfaceId: %s", AbstractC18990nK.A00(surface)));
        InterfaceC51007OiR interfaceC51007OiR = c50918Oh0.A02;
        String str = c50918Oh0.A01;
        if (str == null) {
            str = StrictModeDI.empty;
        }
        interfaceC51007OiR.BiR(str, "surface_state_on_surface_view_destroyed");
        c50918Oh0.A00 = "destroyed";
    }

    public boolean handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        int i = message.what;
        if (i == 1) {
            this.A00.Ce9();
            return true;
        }
        if (i == 2) {
            this.A00.CeG();
        }
        return true;
    }
}
