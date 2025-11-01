package p000X;

import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.rsys.sdk.RsysSdkImpl;

/* renamed from: X.Apm */
/* loaded from: classes6.dex */
public final class C22686Apm implements Ag6 {

    /* renamed from: $t */
    public final int f999$t;
    public final Object A00;

    public C22686Apm(Object obj, int i) {
        this.f999$t = i;
        this.A00 = obj;
    }

    @Override // p000X.Ag6
    public void Bsb(InterfaceC186928qq interfaceC186928qq) {
        switch (this.f999$t) {
            case 0:
                OrcaRsysSdk orcaRsysSdk = (OrcaRsysSdk) this.A00;
                AbstractC203139kG.A00(orcaRsysSdk.A01, new C90W(44, interfaceC186928qq, orcaRsysSdk));
                break;
            case 1:
                EnumC78313kS enumC78313kS = EnumC78313kS.A1P;
                String strAwk = interfaceC186928qq.Awk();
                AbstractC78323kT.A00(enumC78313kS, null, strAwk, null, null);
                ((RsysSdkImpl) this.A00).A07.remove(strAwk);
                interfaceC186928qq.Cox(this);
                break;
            default:
                String strAwk2 = interfaceC186928qq.Awk();
                C41889JrA c41889JrA = (C41889JrA) this.A00;
                C41889JrA c41889JrA2 = C41889JrA.A0C;
                if (C24750yX.areEqual(strAwk2, c41889JrA.A04)) {
                    c41889JrA.A01();
                    break;
                }
                break;
        }
    }

    @Override // p000X.Ag6
    public void CFe(InterfaceC186928qq interfaceC186928qq, AbstractC186988qx abstractC186988qx) {
    }
}
