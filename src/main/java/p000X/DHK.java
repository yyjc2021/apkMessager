package p000X;

import android.content.Context;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DHK implements EAQ {
    public static final Set A03 = C18170lm.A00;
    public Map A00;
    public Map A01;
    public /* synthetic */ C48944Ndo A02;

    @Override // p000X.EAQ
    public Map AVi() {
        return this.A02.AVi();
    }

    @Override // p000X.EAQ
    public Map Aer() {
        return this.A00;
    }

    @Override // p000X.EAQ
    public void BUZ(InterfaceC50500OVr interfaceC50500OVr, HYA hya) {
        C24750yX.A0I(interfaceC50500OVr, hya);
        this.A02.BUZ(interfaceC50500OVr, hya);
    }

    @Override // p000X.EAQ
    public void Cjr(Context context, InterfaceC50500OVr interfaceC50500OVr, HYA hya) throws IOException {
        AbstractC93764aE.A13(context, hya, interfaceC50500OVr);
        this.A02.Cjr(context, interfaceC50500OVr, hya);
    }
}
