package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.screenshare.gen.ScreenShareApi;
import com.facebook.rsys.screenshare.gen.ScreenShareProxy;
import java.util.concurrent.Executor;

/* renamed from: X.8NV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8NV extends ScreenShareProxy {
    public int A00;
    public C200679fZ A01;
    public ScreenShareApi A02;
    public final C1Ae A03;
    public final C273418w A05;
    public final C188478uY A06 = new C188478uY(this, 2);
    public final C273418w A04 = C273518x.A00(16445);

    public C8NV(C1Ae c1Ae) {
        this.A03 = c1Ae;
        this.A05 = C273318u.A03(c1Ae.A00.A00, 65552);
    }

    @Override // com.facebook.rsys.screenshare.gen.ScreenShareProxy
    public void setApi(ScreenShareApi screenShareApi) {
        C24750yX.A0G(screenShareApi, 0);
        this.A02 = screenShareApi;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    @Override // com.facebook.rsys.screenshare.gen.ScreenShareProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setScreenShareAvailability(int i) {
        Integer num;
        if (i == 0 || i == 1) {
            return;
        }
        FbUserSession fbUserSession = C19p.A07;
        InterfaceC22282Aj2 interfaceC22282Aj2 = (InterfaceC22282Aj2) AbstractC29061Hl.A05(this.A03.A00.A00, C1BN.A06((InterfaceC90234Iy) this.A05.A00.get()), 66444);
        if (i == 5) {
            num = C0RG.A0j;
        } else if (i != 11 && i != 12) {
            switch (i) {
                case 14:
                case 15:
                case 16:
                case 17:
                    break;
                default:
                    num = C0RG.A0u;
                    break;
            }
        } else {
            num = C0RG.A0Y;
        }
        C24750yX.A0G(num, 0);
        ((C8Pz) interfaceC22282Aj2).A02 = num;
        ((Executor) this.A04.A00.get()).execute(new C8Q3(this));
    }

    @Override // com.facebook.rsys.screenshare.gen.ScreenShareProxy
    public void setScreenShareFrameCaptureRate(int i) {
        C200679fZ c200679fZ = this.A01;
        if (c200679fZ == null) {
            C78343kV.A03.A08("ScreenShareControllerImpl", "Media Capture is null while it is expected to be non-null", C18N.A1Z());
        } else {
            c200679fZ.A04.DE5(i);
        }
    }

    @Override // com.facebook.rsys.screenshare.gen.ScreenShareProxy
    public void setScreenShareStopSharing() {
        FbUserSession fbUserSession = C19p.A07;
        InterfaceC22282Aj2 interfaceC22282Aj2 = (InterfaceC22282Aj2) AbstractC165617oR.A0m(this.A03, C273418w.A04(this.A05), 66444);
        Integer num = C0RG.A0Y;
        C24750yX.A0G(num, 0);
        ((C8Pz) interfaceC22282Aj2).A02 = num;
        C273418w.A0E(this.A04).execute(new C8Q3(this));
    }
}
