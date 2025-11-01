package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;

/* loaded from: classes7.dex */
public final class GwK implements E8P {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ GsO A01;
    public final /* synthetic */ GsP A02;
    public final /* synthetic */ InterfaceC36405HRf A03;
    public final /* synthetic */ HR3 A04;
    public final /* synthetic */ String A05;

    public GwK(ThreadKey threadKey, GsO gsO, GsP gsP, InterfaceC36405HRf interfaceC36405HRf, HR3 hr3, String str) {
        this.A04 = hr3;
        this.A03 = interfaceC36405HRf;
        this.A05 = str;
        this.A00 = threadKey;
        this.A01 = gsO;
        this.A02 = gsP;
    }

    @Override // p000X.E8P
    public void BuG(boolean z) {
        HR3 hr3 = this.A04;
        InterfaceC36405HRf interfaceC36405HRf = this.A03;
        SendState sendState = z ? SendState.CHECKED : SendState.UNCHECKED;
        String str = this.A05;
        ThreadKey threadKey = this.A00;
        GsO gsO = this.A01;
        GsP gsP = this.A02;
        C24750yX.A0I(hr3, interfaceC36405HRf);
        InterfaceC36405HRf.A00(gsO, gsP, interfaceC36405HRf, hr3, str);
        if (gsO == null && gsP == null) {
            return;
        }
        hr3.DIZ(threadKey, sendState, str);
    }
}
