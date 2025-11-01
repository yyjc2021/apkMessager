package p000X;

import android.os.Handler;
import android.os.Looper;

/* renamed from: X.R1y, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54351R1y implements InterfaceC22295AjI {
    public final Handler A00;
    public final InterfaceC22295AjI A01;
    public final /* synthetic */ C54349R1w A02;

    public C54351R1y(Handler handler, InterfaceC22295AjI interfaceC22295AjI, C54349R1w c54349R1w) {
        this.A02 = c54349R1w;
        this.A01 = interfaceC22295AjI;
        this.A00 = handler;
    }

    public static void A00(C54351R1y c54351R1y, AbstractC52316PkX abstractC52316PkX) {
        C54349R1w c54349R1w = c54351R1y.A02;
        c54349R1w.A01.A01.BfI(C51784P2p.A02(abstractC52316PkX), "camera_error", "FbCameraDeviceWrapper", "low", "FbCameraDeviceWrapper.takePhoto()", null, AbstractC165607oQ.A06(c54349R1w));
        InterfaceC22295AjI interfaceC22295AjI = c54351R1y.A01;
        if (interfaceC22295AjI != null) {
            interfaceC22295AjI.BtW(abstractC52316PkX);
        }
    }

    @Override // p000X.InterfaceC22157Agl
    public void BtW(AbstractC52316PkX abstractC52316PkX) {
        if (this.A01 != null) {
            Looper looperMyLooper = Looper.myLooper();
            Handler handler = this.A00;
            if (looperMyLooper != handler.getLooper()) {
                handler.post(new RQ2(this, abstractC52316PkX));
                return;
            }
        }
        A00(this, abstractC52316PkX);
    }

    @Override // p000X.InterfaceC22157Agl
    public void Bta() {
        InterfaceC22295AjI interfaceC22295AjI = this.A01;
        if (interfaceC22295AjI != null) {
            interfaceC22295AjI.Bta();
        }
    }

    @Override // p000X.InterfaceC22295AjI
    public void Bte(byte[] bArr) {
        InterfaceC22295AjI interfaceC22295AjI = this.A01;
        if (interfaceC22295AjI != null) {
            interfaceC22295AjI.Bte(bArr);
        }
    }

    @Override // p000X.InterfaceC22157Agl
    public void Btj() {
        InterfaceC22295AjI interfaceC22295AjI = this.A01;
        if (interfaceC22295AjI != null) {
            interfaceC22295AjI.Btj();
        }
    }
}
