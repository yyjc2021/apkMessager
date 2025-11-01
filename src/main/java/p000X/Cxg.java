package p000X;

import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;

/* loaded from: classes6.dex */
public final class Cxg {
    public final /* synthetic */ C23330B3z A00;

    public Cxg(C23330B3z c23330B3z) {
        this.A00 = c23330B3z;
    }

    public void A00() {
        Object value;
        C0WC c0wc = ((C23143Axu) this.A00.A0J.getValue()).A0A.A0V;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value, null, null, null, null, null, null, null, null, null, null, 0, -1, 95, false, false, false, false, false, false, false, false, false, true)));
    }

    public void A01(Object obj, String str) {
        C18P.A1I(obj, str);
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = ((C23143Axu) this.A00.A0J.getValue()).A0A.A04;
        if (metaAiRsysSdkRealTimeSession != null) {
            C27600CyN c27600CyN = metaAiRsysSdkRealTimeSession.A04;
            HK8 hk8 = new HK8(obj, c27600CyN, str, 25);
            InterfaceC186928qq interfaceC186928qq = c27600CyN.A02;
            if (interfaceC186928qq != null) {
                hk8.invoke(interfaceC186928qq);
            } else {
                C27600CyN.A00(C78333kU.A00, c27600CyN, hk8, "addPeerRenderTarget called before call object is available. Caching the action to execute later");
            }
        }
    }
}
