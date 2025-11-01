package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Oi2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50982Oi2 extends AbstractC50981Oi1 implements InterfaceC56178RxI, Handler.Callback, InterfaceC56176RxG {
    public final InterfaceC51007OiR A00;

    public C50982Oi2(Looper looper, InterfaceC51007OiR interfaceC51007OiR) {
        super(looper, interfaceC51007OiR);
        this.A00 = interfaceC51007OiR;
    }

    private final void A00() {
        C50918Oh0 c50918Oh0 = this.A01;
        c50918Oh0.A00("SURFACE_TEXTURE_AVAILABLE", null);
        InterfaceC51007OiR interfaceC51007OiR = this.A00;
        if (interfaceC51007OiR != null) {
            String str = c50918Oh0.A01;
            if (str == null) {
                str = StrictModeDI.empty;
            }
            interfaceC51007OiR.BiR(str, "surface_state_surface_texture_available");
        }
        c50918Oh0.A00("SURFACE_TEXTURE_REUSED", null);
        c50918Oh0.A00 = "reused";
    }

    private final void A01(Surface surface) {
        InterfaceC51007OiR interfaceC51007OiR = this.A00;
        if (interfaceC51007OiR != null) {
            String str = this.A01.A01;
            if (str == null) {
                str = StrictModeDI.empty;
            }
            interfaceC51007OiR.BiR(str, "surface_state_surface_texture_on_destroyed");
        }
        this.A01.A00("SURFACE_TEXTURE_REUSED_ONDESTROYED", StringFormatUtil.formatStrLocaleSafe("SurfaceId: %s", AbstractC18990nK.A00(surface)));
    }

    @Override // p000X.InterfaceC56178RxI
    public void CYp() {
        Message messageObtainMessage;
        Handler handler = super.A00;
        if (handler == null || (messageObtainMessage = handler.obtainMessage(7)) == null) {
            A00();
        } else {
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // p000X.InterfaceC56178RxI
    public /* synthetic */ void CYq(IllegalArgumentException illegalArgumentException) {
    }

    @Override // p000X.InterfaceC56178RxI
    public void CYr(Surface surface) {
        Message messageObtainMessage;
        Handler handler = super.A00;
        if (handler == null || (messageObtainMessage = handler.obtainMessage(8, surface)) == null) {
            A01(surface);
        } else {
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // p000X.InterfaceC55816RqC
    public void Ce9() {
        Message messageObtainMessage;
        Handler handler = super.A00;
        if (handler == null || (messageObtainMessage = handler.obtainMessage(9)) == null) {
            this.A01.Ce9();
        } else {
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // p000X.InterfaceC55816RqC
    public void CeG() {
        Message messageObtainMessage;
        Handler handler = super.A00;
        if (handler == null || (messageObtainMessage = handler.obtainMessage(10)) == null) {
            this.A01.CeG();
        } else {
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // p000X.AbstractC50981Oi1, android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        int i = message.what;
        if (i == 9) {
            this.A01.Ce9();
        } else if (i == 10) {
            this.A01.CeG();
        }
        int i2 = message.what;
        if (i2 == 7) {
            A00();
        } else if (i2 == 8) {
            A01((Surface) message.obj);
        }
        return super.handleMessage(message);
    }
}
