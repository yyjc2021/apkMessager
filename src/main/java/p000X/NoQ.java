package p000X;

import com.facebook.account.recovery.common.protocol.AccountRecoveryActivationsParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class NoQ implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AccountRecoveryActivationsMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        AccountRecoveryActivationsParams accountRecoveryActivationsParams = (AccountRecoveryActivationsParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("sfdid", accountRecoveryActivationsParams.A01));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("fdid", accountRecoveryActivationsParams.A00), arrayListA0t);
        ECF.A1P(c864640tA0M, "fdrActivations");
        return AbstractC44813L6s.A0E(c864640tA0M, "fdr/activations", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return Boolean.valueOf(C0FA.A0L(ECG.A0h(c867842a).A0F("success"), false));
    }
}
