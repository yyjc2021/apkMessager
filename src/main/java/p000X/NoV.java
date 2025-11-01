package p000X;

import com.facebook.api.negativefeedback.NegativeFeedbackActionMethod$Params;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class NoV implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "NegativeFeedbackActionMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        NegativeFeedbackActionMethod$Params negativeFeedbackActionMethod$Params = (NegativeFeedbackActionMethod$Params) obj;
        ArrayList arrayListA19 = AbstractC44812L6r.A19(negativeFeedbackActionMethod$Params);
        arrayListA19.add(new BasicNameValuePair("action_node_token", negativeFeedbackActionMethod$Params.A00));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("format", "json"), arrayListA19);
        ECF.A1P(c864640tA0M, "negativeFeedbackActions");
        c864640tA0M.A0F = C18M.A00(102);
        c864640tA0M.A02();
        c864640tA0M.A0J = arrayListA19;
        return AbstractC44811L6q.A0B(c864640tA0M);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC44814L6t.A1D(c867842a);
        return null;
    }
}
