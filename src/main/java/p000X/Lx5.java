package p000X;

import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class Lx5 extends LxD {
    public static final String __redex_internal_original_name = "GetPhoneNumberContactInfoMethod";

    @Override // p000X.AbstractC864840v
    public String A01() {
        return C18M.A00(443);
    }

    @Override // p000X.LxD
    public C864740u A02() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("q", "viewer() {pay_account {phones {id, is_default, intl_number_with_plus, formatted_intl_number_with_plus}}}"), arrayListA0t);
        AbstractC44810L6p.A1F(c864640tA0M, C18M.A00(443));
        ECH.A1H(c864640tA0M, "graphql", arrayListA0t);
        return c864640tA0M.A01();
    }
}
