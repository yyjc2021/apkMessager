package p000X;

import com.facebook.account.recovery.common.protocol.AccountRecoveryShortUrlHandlerMethodResult;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.NoR */
/* loaded from: classes9.dex */
public final class C49447NoR implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AccountRecoveryShortUrlHandlerMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0u = AnonymousClass001.A0u(2);
        arrayListA0u.add(new BasicNameValuePair("type", "shorturlvalidation"));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("url", (String) obj), arrayListA0u);
        AbstractC44810L6p.A1F(c864640tA0M, "accountRecoveryShortUrlHandler");
        c864640tA0M.A0F = "search";
        c864640tA0M.A02();
        return AbstractC44812L6r.A0V(c864640tA0M, arrayListA0u);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44814L6t.A0e(c867842a).A1G(AccountRecoveryShortUrlHandlerMethodResult.class);
    }
}
