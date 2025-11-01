package p000X;

import com.facebook.account.recovery.common.protocol.OpenIDConnectAccountRecoveryMethodParams;
import com.facebook.account.recovery.common.protocol.OpenIDConnectAccountRecoveryMethodResult;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;

/* renamed from: X.Np0 */
/* loaded from: classes9.dex */
public final class C49480Np0 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "OpenIDConnectAccountRecoveryMethod";
    public final C0M4 A00 = AbstractC44811L6q.A0F();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        OpenIDConnectAccountRecoveryMethodParams openIDConnectAccountRecoveryMethodParams = (OpenIDConnectAccountRecoveryMethodParams) obj;
        ArrayList arrayListA03 = AbstractC29301Ir.A03(new BasicNameValuePair("cuid", openIDConnectAccountRecoveryMethodParams.A01), new BasicNameValuePair("flow", NHP.A01(openIDConnectAccountRecoveryMethodParams.A00)), new BasicNameValuePair("provider", "google"), new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A00)));
        ImmutableList immutableListA0Z = AbstractC44815L6u.A0Z(openIDConnectAccountRecoveryMethodParams.A02);
        if (!immutableListA0Z.isEmpty()) {
            JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
            Iterator<E> it = immutableListA0Z.iterator();
            while (it.hasNext()) {
                jSONArrayA12.put(it.next());
            }
            arrayListA03.add(new BasicNameValuePair("emails", jSONArrayA12.toString()));
        }
        ImmutableList immutableListA0Z2 = AbstractC44815L6u.A0Z(openIDConnectAccountRecoveryMethodParams.A03);
        if (!immutableListA0Z2.isEmpty()) {
            JSONArray jSONArrayA122 = AbstractC44810L6p.A12();
            Iterator<E> it2 = immutableListA0Z2.iterator();
            while (it2.hasNext()) {
                jSONArrayA122.put(it2.next());
            }
            arrayListA03.add(new BasicNameValuePair("id_tokens", jSONArrayA122.toString()));
        }
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("client_eligible_skip_pw_reset", Boolean.toString(openIDConnectAccountRecoveryMethodParams.A04)), arrayListA03);
        ECF.A1P(c864640tA0M, C18M.A00(1944));
        c864640tA0M.A0F = "auth/openidconnect_account_recovery";
        c864640tA0M.A02();
        return AbstractC44812L6r.A0V(c864640tA0M, arrayListA03);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44814L6t.A0e(c867842a).A1G(OpenIDConnectAccountRecoveryMethodResult.class);
    }
}
