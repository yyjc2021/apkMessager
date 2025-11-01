package p000X;

import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.protocol.AuthCredentialCheckResult;
import com.facebook.openidconnect.model.OpenIDCredential;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.NpE */
/* loaded from: classes9.dex */
public final class C49491NpE implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AuthenticateCredentialCheckMethod";
    public final C0M4 A01 = AbstractC44811L6q.A0F();
    public final C0M4 A00 = C271818c.A00(65570);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C46792MPy c46792MPy = (C46792MPy) obj;
        PasswordCredentials passwordCredentials = c46792MPy.A00;
        OpenIDCredential openIDCredential = c46792MPy.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("contact_point", passwordCredentials.A02));
        arrayListA0t.add(new BasicNameValuePair("password", passwordCredentials.A03));
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A01)));
        if (openIDCredential != null) {
            arrayListA0t.add(new BasicNameValuePair("openid_flow", NHP.A01(C0RG.A0j)));
            arrayListA0t.add(new BasicNameValuePair("openid_provider", "google"));
            arrayListA0t.add(new BasicNameValuePair("openid_token", openIDCredential.A02));
        }
        String strA04 = ((C30841Pv) this.A00.get()).A04(C1QL.A0N);
        if (strA04 != null) {
            arrayListA0t.add(new BasicNameValuePair("family_device_id", strA04));
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "auth_credential_check");
        return AbstractC44813L6s.A0E(c864640tA0G, "auth_credential_check", arrayListA0t);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0045  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0h.A0G("one_click_smartlock_enabled");
        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0h.A0G("password_check_result");
        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA0h.A0G("openid_check_result");
        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA0h.A0G("id");
        AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kxA0h.A0G("name");
        AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kxA0h.A0G("firstName");
        if (abstractC38141kxA0G != null) {
            z = abstractC38141kxA0G.A0R();
        }
        if (abstractC38141kxA0G2 != null) {
            z2 = abstractC38141kxA0G2.A0R();
        }
        if (abstractC38141kxA0G3 != null) {
            z3 = abstractC38141kxA0G3.A0R();
        }
        String strA0L = abstractC38141kxA0G4 != null ? abstractC38141kxA0G4.A0L() : null;
        String strA0L2 = abstractC38141kxA0G5 != null ? abstractC38141kxA0G5.A0L() : null;
        String strA0L3 = abstractC38141kxA0G6 != null ? abstractC38141kxA0G6.A0L() : null;
        AuthCredentialCheckResult authCredentialCheckResult = new AuthCredentialCheckResult();
        authCredentialCheckResult.A03 = z;
        authCredentialCheckResult.A05 = z2;
        authCredentialCheckResult.A04 = z3;
        authCredentialCheckResult.A01 = strA0L;
        authCredentialCheckResult.A02 = strA0L2;
        authCredentialCheckResult.A00 = strA0L3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return authCredentialCheckResult;
    }
}
