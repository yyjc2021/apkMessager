package p000X;

import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.protocol.AuthIdentifyUserResult;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NpD implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AuthIdentifyUserMethod";
    public final C0M4 A01 = AbstractC44811L6q.A0F();
    public final C0M4 A00 = C271818c.A00(65570);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MUB mub = (MUB) obj;
        PasswordCredentials passwordCredentials = mub.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("case", mub.A01));
        arrayListA0t.add(new BasicNameValuePair("contact_point", passwordCredentials.A02));
        arrayListA0t.add(new BasicNameValuePair("password", passwordCredentials.A03));
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A01)));
        arrayListA0t.add(new BasicNameValuePair("openid_tokens", AbstractC44814L6t.A0q(mub.A03)));
        arrayListA0t.add(new BasicNameValuePair("emails", AbstractC44814L6t.A0q(mub.A02)));
        arrayListA0t.add(new BasicNameValuePair("uids", AbstractC44814L6t.A0q(mub.A04)));
        arrayListA0t.add(new BasicNameValuePair("openid_flow", NHP.A01(C0RG.A0j)));
        arrayListA0t.add(new BasicNameValuePair("openid_provider", "google"));
        String strA04 = ((C30841Pv) this.A00.get()).A04(C1QL.A0T);
        if (strA04 != null) {
            arrayListA0t.add(new BasicNameValuePair("family_device_id", strA04));
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "auth_identify_user");
        return AbstractC44813L6s.A0E(c864640tA0G, "auth_identify_user", arrayListA0t);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003c  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        boolean z;
        boolean z2;
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0h.A0G("sl_credentials_check_result");
        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0h.A0G("oauth_check_result");
        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA0h.A0G("case");
        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA0h.A0G("name");
        AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kxA0h.A0G("email");
        AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kxA0h.A0G("uid");
        if (abstractC38141kxA0G != null) {
            z = abstractC38141kxA0G.A0R();
        }
        if (abstractC38141kxA0G2 != null) {
            z2 = abstractC38141kxA0G2.A0R();
        }
        String strA0L = abstractC38141kxA0G3 != null ? abstractC38141kxA0G3.A0L() : null;
        String strA0L2 = abstractC38141kxA0G4 != null ? abstractC38141kxA0G4.A0L() : null;
        String strA0L3 = abstractC38141kxA0G5 != null ? abstractC38141kxA0G5.A0L() : null;
        String strA0L4 = abstractC38141kxA0G6 != null ? abstractC38141kxA0G6.A0L() : null;
        AuthIdentifyUserResult authIdentifyUserResult = new AuthIdentifyUserResult();
        authIdentifyUserResult.A05 = z;
        authIdentifyUserResult.A04 = z2;
        authIdentifyUserResult.A00 = strA0L;
        authIdentifyUserResult.A02 = strA0L2;
        authIdentifyUserResult.A01 = strA0L3;
        authIdentifyUserResult.A03 = strA0L4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return authIdentifyUserResult;
    }
}
