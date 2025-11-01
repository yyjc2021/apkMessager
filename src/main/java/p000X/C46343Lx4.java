package p000X;

import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Lx4 */
/* loaded from: classes9.dex */
public final class C46343Lx4 extends LxD {
    public static final String __redex_internal_original_name = "GetEmailContactInfoMethod";

    @Override // p000X.AbstractC864840v
    public String A01() {
        return C18M.A00(441);
    }

    @Override // p000X.LxD
    public C864740u A02() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("q", "viewer() {pay_account {emails {id, is_default, normalized_email_address}}}"), arrayListA0t);
        AbstractC44810L6p.A1F(c864640tA0M, C18M.A00(441));
        ECH.A1H(c864640tA0M, "graphql", arrayListA0t);
        return c864640tA0M.A01();
    }
}
