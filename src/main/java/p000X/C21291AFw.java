package p000X;

import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.p104rp.platform.metaai.rsys.pregeneratesdp.gen.PregenerateSdp;

/* renamed from: X.AFw */
/* loaded from: classes5.dex */
public final class C21291AFw implements Ag6 {
    public final PregenerateSdp A00;
    public final /* synthetic */ OrcaRsysSdk A01;

    public C21291AFw(OrcaRsysSdk orcaRsysSdk, PregenerateSdp pregenerateSdp) {
        this.A01 = orcaRsysSdk;
        this.A00 = pregenerateSdp;
    }

    @Override // p000X.Ag6
    public void Bsb(InterfaceC186928qq interfaceC186928qq) {
        this.A01.A0L.remove(interfaceC186928qq.Awk());
        interfaceC186928qq.Cox(this);
    }

    @Override // p000X.Ag6
    public /* synthetic */ void CFe(InterfaceC186928qq interfaceC186928qq, AbstractC186988qx abstractC186988qx) {
    }
}
