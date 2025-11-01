package p000X;

import com.facebook.account.twofac.protocol.LoginApprovalResendCodeParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class NoU implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "LoginApprovalResendCodeMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        LoginApprovalResendCodeParams loginApprovalResendCodeParams = (LoginApprovalResendCodeParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("first_factor", loginApprovalResendCodeParams.A01), arrayListA0t);
        ECF.A1P(c864640tA0M, C18M.A00(471));
        c864640tA0M.A0F = AbstractC10760Rg.A0K(loginApprovalResendCodeParams.A00, "/twofacsms");
        c864640tA0M.A0J = arrayListA0t;
        c864640tA0M.A02();
        return AbstractC44811L6q.A0B(c864640tA0M);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
