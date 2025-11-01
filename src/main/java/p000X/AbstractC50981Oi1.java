package p000X;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Oi1, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC50981Oi1 implements InterfaceC55969RtS, Handler.Callback {
    public final Handler A00;
    public final C50918Oh0 A01;

    public AbstractC50981Oi1(Looper looper, InterfaceC51007OiR interfaceC51007OiR) {
        this.A00 = AbstractC50864Ofz.A0U(this, looper);
        this.A01 = new C50918Oh0(interfaceC51007OiR);
    }

    private final void A00() {
        C50918Oh0 c50918Oh0 = this.A01;
        c50918Oh0.A00 = "updated";
        c50918Oh0.A00("SURFACE_UPDATED", null);
        InterfaceC51007OiR interfaceC51007OiR = c50918Oh0.A02;
        String str = c50918Oh0.A01;
        if (str == null) {
            str = StrictModeDI.empty;
        }
        interfaceC51007OiR.BiR(str, "surface_state_on_surface_texture_updated");
        System.currentTimeMillis();
    }

    private final void A01(Surface surface) {
        C50918Oh0 c50918Oh0 = this.A01;
        c50918Oh0.A00("SURFACE_TEXTURE_AVAILABLE", null);
        InterfaceC51007OiR interfaceC51007OiR = c50918Oh0.A02;
        String str = c50918Oh0.A01;
        if (str == null) {
            str = StrictModeDI.empty;
        }
        interfaceC51007OiR.BiR(str, "surface_state_surface_texture_available");
        c50918Oh0.A00 = "created";
        c50918Oh0.A00("SURFACE_CREATED", StringFormatUtil.formatStrLocaleSafe("IsTextureView: %s; SurfaceValid: %s, SurfaceId: %s", AnonymousClass001.A0K(), Boolean.valueOf(surface.isValid()), AbstractC165617oR.A0v(surface)));
    }

    private final void A02(Surface surface) {
        C50918Oh0 c50918Oh0 = this.A01;
        InterfaceC51007OiR interfaceC51007OiR = c50918Oh0.A02;
        String str = c50918Oh0.A01;
        if (str == null) {
            str = StrictModeDI.empty;
        }
        interfaceC51007OiR.BiR(str, "surface_state_surface_texture_on_destroyed");
        c50918Oh0.A00("SURFACE_TEXTURE_DESTROYED", StringFormatUtil.formatStrLocaleSafe("SurfaceId: %s", AbstractC18990nK.A00(surface)));
    }

    private final void A03(Surface surface) {
        C50918Oh0 c50918Oh0 = this.A01;
        c50918Oh0.A00 = "created";
        c50918Oh0.A00("SURFACE_CREATED", StringFormatUtil.formatStrLocaleSafe("IsTextureView: %s; SurfaceValid: %s, SurfaceId: %s", AnonymousClass001.A0K(), Boolean.valueOf(surface.isValid()), AbstractC165617oR.A0v(surface)));
    }

    @Override // p000X.InterfaceC55969RtS
    public /* synthetic */ void C9H(SurfaceTexture surfaceTexture, Surface surface) {
    }

    @Override // p000X.InterfaceC55969RtS
    public void CYj(Surface surface) {
        Message messageObtainMessage;
        Handler handler = this.A00;
        if (handler == null || (messageObtainMessage = handler.obtainMessage(4, surface)) == null) {
            this.A01.A00("SURFACE_RELEASED", StringFormatUtil.formatStrLocaleSafe("IsTextureView: true, SurfaceId: %s", AbstractC18990nK.A00(surface)));
        } else {
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // p000X.InterfaceC55969RtS
    public void CYm(SurfaceTexture surfaceTexture, Surface surface, int i, int i2) {
        Message messageObtainMessage;
        Handler handler = this.A00;
        if (handler == null || (messageObtainMessage = handler.obtainMessage(1, surface)) == null) {
            A01(surface);
        } else {
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // p000X.InterfaceC55969RtS
    public void CYn(SurfaceTexture surfaceTexture, Surface surface) {
        Message messageObtainMessage;
        Handler handler = this.A00;
        if (handler == null || (messageObtainMessage = handler.obtainMessage(3, surface)) == null) {
            A02(surface);
        } else {
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // p000X.InterfaceC55969RtS
    public void CYo(SurfaceTexture surfaceTexture) {
        Message messageObtainMessage;
        Handler handler = this.A00;
        if (handler != null && (messageObtainMessage = handler.obtainMessage(6)) != null) {
            messageObtainMessage.sendToTarget();
            return;
        }
        C50918Oh0 c50918Oh0 = this.A01;
        c50918Oh0.A00 = "destroyed";
        InterfaceC51007OiR interfaceC51007OiR = c50918Oh0.A02;
        String str = c50918Oh0.A01;
        if (str == null) {
            str = StrictModeDI.empty;
        }
        interfaceC51007OiR.BiR(str, "surface_state_surface_texture_on_release");
    }

    @Override // p000X.InterfaceC55969RtS
    public void Cee(Surface surface) {
        Message messageObtainMessage;
        Handler handler = this.A00;
        if (handler == null || (messageObtainMessage = handler.obtainMessage(2, surface)) == null) {
            A03(surface);
        } else {
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        switch (message.what) {
            case 1:
                Object obj = message.obj;
                C24750yX.A0K(obj, "null cannot be cast to non-null type android.view.Surface");
                A01((Surface) obj);
                break;
            case 2:
                Object obj2 = message.obj;
                C24750yX.A0K(obj2, "null cannot be cast to non-null type android.view.Surface");
                A03((Surface) obj2);
                break;
            case 3:
                Object obj3 = message.obj;
                C24750yX.A0K(obj3, "null cannot be cast to non-null type android.view.Surface");
                A02((Surface) obj3);
                break;
            case 4:
                Object obj4 = message.obj;
                C24750yX.A0K(obj4, "null cannot be cast to non-null type android.view.Surface");
                this.A01.A00("SURFACE_RELEASED", StringFormatUtil.formatStrLocaleSafe("IsTextureView: true, SurfaceId: %s", AbstractC18990nK.A00(obj4)));
                break;
            case 5:
                A00();
                break;
            case 6:
                C50918Oh0 c50918Oh0 = this.A01;
                c50918Oh0.A00 = "destroyed";
                InterfaceC51007OiR interfaceC51007OiR = c50918Oh0.A02;
                String str = c50918Oh0.A01;
                if (str == null) {
                    str = StrictModeDI.empty;
                }
                interfaceC51007OiR.BiR(str, "surface_state_surface_texture_on_release");
                break;
        }
        return true;
    }

    @Override // p000X.InterfaceC55969RtS
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Message messageObtainMessage;
        Handler handler = this.A00;
        if (handler == null || (messageObtainMessage = handler.obtainMessage(5)) == null) {
            A00();
        } else {
            messageObtainMessage.sendToTarget();
        }
    }
}
