package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.p2p.service.model.eligibility.FetchP2PSendEligibilityParams;
import com.facebook.payments.p2p.service.model.eligibility.FetchP2PSendEligibilityResult;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Nol */
/* loaded from: classes9.dex */
public final class C49465Nol implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FetchP2PSendEligibilityMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("q", StringFormatUtil.formatStrLocaleSafe("node(%s) { %s }", ((FetchP2PSendEligibilityParams) obj).A01, "can_viewer_send_money")), arrayListA0t);
        AbstractC44810L6p.A1F(c864640tA0M, "fetchP2PSendEligibility");
        c864640tA0M.A0F = "graphql";
        return AbstractC44812L6r.A0V(c864640tA0M, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC78133k5 abstractC78133k5A00 = c867842a.A00();
        String str = ((FetchP2PSendEligibilityParams) obj).A01;
        do {
            abstractC78133k5A00.A22();
            if (!abstractC78133k5A00.A1U()) {
                throw AnonymousClass001.A0P("Response did not contain desired receiver ID");
            }
        } while (!str.equals(abstractC78133k5A00.A1q()));
        return c867842a.A00().A1G(FetchP2PSendEligibilityResult.class);
    }
}
