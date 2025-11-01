package p000X;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;

/* renamed from: X.Ohz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50979Ohz implements InterfaceC55969RtS, InterfaceC56178RxI, Handler.Callback {
    public final Handler A00;
    public final InterfaceC56030Ruc A01;

    public C50979Ohz(Looper looper, InterfaceC56030Ruc interfaceC56030Ruc) {
        this.A01 = interfaceC56030Ruc;
        this.A00 = AbstractC50864Ofz.A0U(this, looper);
    }

    @Override // p000X.InterfaceC55969RtS
    public void C9H(SurfaceTexture surfaceTexture, Surface surface) {
        Message messageObtainMessage;
        Handler handler = this.A00;
        if (handler == null || (messageObtainMessage = handler.obtainMessage(2)) == null) {
            this.A01.C9G();
        } else {
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // p000X.InterfaceC55969RtS
    public /* synthetic */ void CYj(Surface surface) {
    }

    @Override // p000X.InterfaceC55969RtS
    public void CYm(SurfaceTexture surfaceTexture, Surface surface, int i, int i2) {
        InterfaceC56030Ruc interfaceC56030Ruc = this.A01;
        String strA00 = AbstractC18990nK.A00(surface);
        C24750yX.A0C(strA00);
        interfaceC56030Ruc.CYX(strA00);
    }

    @Override // p000X.InterfaceC55969RtS
    public void CYn(SurfaceTexture surfaceTexture, Surface surface) {
        this.A01.CYe();
    }

    @Override // p000X.InterfaceC55969RtS
    public /* synthetic */ void CYo(SurfaceTexture surfaceTexture) {
    }

    @Override // p000X.InterfaceC56178RxI
    public /* synthetic */ void CYp() {
    }

    @Override // p000X.InterfaceC56178RxI
    public void CYq(IllegalArgumentException illegalArgumentException) {
        Message messageObtainMessage;
        Handler handler = this.A00;
        if (handler == null || (messageObtainMessage = handler.obtainMessage(3)) == null) {
            this.A01.Cei(new C53860QhX(EnumC51000OiK.A1T, EnumC51121OkR.A0I, "Reused Surface Texture Was Released"));
        } else {
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // p000X.InterfaceC56178RxI
    public /* synthetic */ void CYr(Surface surface) {
    }

    @Override // p000X.InterfaceC55969RtS
    public void Cee(Surface surface) {
        this.A01.CYX(AbstractC165627oS.A16(surface));
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        if (message.what == 3) {
            this.A01.Cei(new C53860QhX(EnumC51000OiK.A1T, EnumC51121OkR.A0I, "Reused Surface Texture Was Released"));
        }
        int i = message.what;
        if (i == 1) {
            this.A01.CYt();
            return true;
        }
        if (i == 2) {
            this.A01.C9G();
        }
        return true;
    }

    @Override // p000X.InterfaceC55969RtS
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Message messageObtainMessage;
        Handler handler = this.A00;
        if (handler == null || (messageObtainMessage = handler.obtainMessage(1)) == null) {
            this.A01.CYt();
        } else {
            messageObtainMessage.sendToTarget();
        }
    }
}
