package p000X;

import com.facebook.ohai.ohaiconfigprovider.base.OHAIConfig;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.L9o */
/* loaded from: classes9.dex */
public final class C44874L9o implements OU6 {
    public final /* synthetic */ InterfaceC50509OWa A00;
    public final /* synthetic */ AbstractC44869L9i A01;

    @NeverInline
    public C44874L9o(InterfaceC50509OWa interfaceC50509OWa, AbstractC44869L9i abstractC44869L9i) {
        this.A00 = interfaceC50509OWa;
        this.A01 = abstractC44869L9i;
    }

    @Override // p000X.OU6
    public void CYB(List list) {
        C24750yX.A0G(list, 0);
        if (list.isEmpty()) {
            this.A00.onFailure(ECF.A1I("No OHAI Configs returned from server"));
            return;
        }
        Object obj = list.get(0);
        for (OHAIConfig oHAIConfig : AbstractC12100Xa.A0o(list, 1)) {
            if (oHAIConfig.A04 > ((OHAIConfig) obj).A04) {
                obj = oHAIConfig;
            }
        }
        OHAIConfig oHAIConfig2 = (OHAIConfig) obj;
        long j = oHAIConfig2.A04;
        if (j * 1000 >= System.currentTimeMillis()) {
            String strA01 = C5I4.A03.A01(obj, C66X.A00);
            C06F c06fAQD = this.A01.A00.AQD();
            c06fAQD.A0A("ohai_config", strA01);
            if (!c06fAQD.A0D()) {
                C18960nH.A0E("OHAIConfigFetcherBase", "Failed to write OHAI Config to local storage");
            }
            this.A00.CXu(oHAIConfig2, true);
            return;
        }
        InterfaceC50509OWa interfaceC50509OWa = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Latest OHAI Config is already expired. keyId: ");
        sbA0k.append(oHAIConfig2.A03);
        sbA0k.append(", expirationDate: ");
        sbA0k.append(j);
        interfaceC50509OWa.onFailure(ECF.A1I(sbA0k.toString()));
    }
}
