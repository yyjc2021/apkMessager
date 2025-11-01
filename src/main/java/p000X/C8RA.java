package p000X;

import android.os.RemoteException;
import com.facebook.mqtt.service.ipc.IMqttXplatService;
import com.facebook.push.mqtt.service.xplat.MqttXplatPushServiceClientImpl$3;
import com.facebook.rsys.transport.gen.MetricIdentifiers;
import com.facebook.rsys.transport.gen.SignalingMessage;
import com.facebook.rsys.transport.gen.SignalingTransportCallback;
import com.facebook.rsys.transport.gen.SignalingTransportCallbackExt;
import com.facebook.rsys.transport.gen.StatusUpdate;

/* renamed from: X.8RA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8RA implements InterfaceC22231Ai9 {
    public InterfaceC22240AiK A00;
    public final C0M4 A01 = C273518x.A00(32882);
    public final C273418w A02 = C273518x.A00(67805);
    public final boolean A03;

    public C8RA(boolean z) {
        this.A03 = z;
    }

    private final boolean A00(C4ZH c4zh, byte[] bArr) {
        C0M4 c0m4 = this.A02.A00;
        AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) c0m4.get();
        AbstractC22375Akb.A01(abstractC22375Akb, new C22410AlA("mqtt_send_mws", abstractC22375Akb, 15));
        try {
            byte[] bArrA00 = new C58962lG(new C58952lF()).A00(new C5GC(""));
            C24750yX.A0C(bArrA00);
            return ((C83463u8) this.A01.get()).A00(c4zh, C0RG.A01, "/t_rtc_multi", C14O.A0R(bArrA00, bArr)) != -1;
        } catch (C79233mE e) {
            String string = e.toString();
            AbstractC22375Akb abstractC22375Akb2 = (AbstractC22375Akb) c0m4.get();
            C24750yX.A0G(string, 0);
            AbstractC22375Akb.A01(abstractC22375Akb2, new C22410AlA(string, abstractC22375Akb2, 23));
            return false;
        }
    }

    @Override // p000X.InterfaceC22231Ai9
    public boolean CvK(MetricIdentifiers metricIdentifiers, String str, String str2, byte[] bArr, boolean z) {
        return A00((str == null || str2 == null) ? null : new C21285AFo(this), bArr);
    }

    @Override // p000X.InterfaceC22231Ai9
    public boolean CvL(MetricIdentifiers metricIdentifiers, InterfaceC21897AcH interfaceC21897AcH, byte[] bArr, int i, boolean z) {
        if (this.A03 || i == 1) {
            return A00(new C21285AFo(interfaceC21897AcH), bArr);
        }
        return false;
    }

    @Override // p000X.InterfaceC22231Ai9
    public boolean CvM(MetricIdentifiers metricIdentifiers, InterfaceC21897AcH interfaceC21897AcH, InterfaceC21898AcI interfaceC21898AcI, byte[] bArr, int i, boolean z) {
        if (this.A03 || i == 1) {
            C98Z c98z = new C98Z(interfaceC21898AcI);
            C0M4 c0m4 = this.A02.A00;
            AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) c0m4.get();
            AbstractC22375Akb.A01(abstractC22375Akb, new C22410AlA("mqtt_send_mws_ext", abstractC22375Akb, 15));
            try {
                byte[] bArrA00 = new C58962lG(new C58952lF()).A00(new C5GC(""));
                C24750yX.A0C(bArrA00);
                byte[] bArrA0R = C14O.A0R(bArrA00, bArr);
                C83463u8 c83463u8 = (C83463u8) this.A01.get();
                Integer num = C0RG.A01;
                try {
                    C81243pv c81243pvCfH = c83463u8.A01.CfH();
                    try {
                        IMqttXplatService iMqttXplatService = c81243pvCfH.A00;
                        int iCjo = -1;
                        if (iMqttXplatService != null) {
                            try {
                                iCjo = iMqttXplatService.Cjo(new MqttXplatPushServiceClientImpl$3(c81243pvCfH, c98z), "/t_rtc_multi", bArrA0R, C0C1.A00(num));
                            } catch (RuntimeException e) {
                                C81243pv.A02(e);
                            }
                        }
                        c81243pvCfH.A07();
                        if (iCjo != -1) {
                            return true;
                        }
                    } catch (Throwable th) {
                        c81243pvCfH.A07();
                        throw th;
                    }
                } catch (RemoteException e2) {
                    C1BN.A0B();
                    C18960nH.A0L(C18M.A00(297), C18M.A00(258), e2, AbstractC10760Rg.A1D("publishExt. supportsExtCallbacks ", false));
                    return false;
                }
            } catch (C79233mE e3) {
                String string = e3.toString();
                AbstractC22375Akb abstractC22375Akb2 = (AbstractC22375Akb) c0m4.get();
                C24750yX.A0G(string, 0);
                AbstractC22375Akb.A01(abstractC22375Akb2, new C22410AlA(string, abstractC22375Akb2, 23));
                return false;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC22231Ai9
    public void onStatusUpdate(StatusUpdate statusUpdate) {
    }

    @Override // p000X.InterfaceC22231Ai9
    public /* synthetic */ void sendSignalingMessage(SignalingMessage signalingMessage, SignalingTransportCallback signalingTransportCallback, SignalingTransportCallbackExt signalingTransportCallbackExt, int i) {
    }

    @Override // p000X.InterfaceC22231Ai9
    public void setWebrtcInteractor(InterfaceC22240AiK interfaceC22240AiK) {
        this.A00 = interfaceC22240AiK;
    }

    @Override // p000X.InterfaceC22231Ai9
    public void triggerEarlyConnection(boolean z) {
    }
}
