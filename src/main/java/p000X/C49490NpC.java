package p000X;

import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateCodeMethod$Params;
import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateCodeMethod$Result;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.NpC */
/* loaded from: classes9.dex */
public final class C49490NpC implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AccountRecoveryValidateCodeMethod";
    public final C0M4 A01 = C271818c.A00(65570);
    public final C30851Pw A00 = AbstractC44812L6r.A0P();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        AccountRecoveryValidateCodeMethod$Params accountRecoveryValidateCodeMethod$Params = (AccountRecoveryValidateCodeMethod$Params) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String str = accountRecoveryValidateCodeMethod$Params.A0C;
        arrayListA0t.add(new BasicNameValuePair("code", accountRecoveryValidateCodeMethod$Params.A09));
        arrayListA0t.add(new BasicNameValuePair("new_password", accountRecoveryValidateCodeMethod$Params.A0D));
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44810L6p.A0j(this.A00)));
        arrayListA0t.add(new BasicNameValuePair("terminate_other_sessions", accountRecoveryValidateCodeMethod$Params.A0B));
        String str2 = accountRecoveryValidateCodeMethod$Params.A01;
        if (!AbstractC29281Ij.A09(str2)) {
            arrayListA0t.add(new BasicNameValuePair("ar_entry_source", str2));
        }
        String str3 = accountRecoveryValidateCodeMethod$Params.A00;
        if (!AbstractC29281Ij.A09(str3)) {
            arrayListA0t.add(new BasicNameValuePair("ar_credential_type", str3));
        }
        String str4 = accountRecoveryValidateCodeMethod$Params.A08;
        if (!AbstractC29281Ij.A09(str4)) {
            arrayListA0t.add(new BasicNameValuePair("code_submit_type", str4));
        }
        arrayListA0t.add(new BasicNameValuePair("shared_phone_number", accountRecoveryValidateCodeMethod$Params.A0E));
        arrayListA0t.add(new BasicNameValuePair("auto_conf_client_start_message", accountRecoveryValidateCodeMethod$Params.A03));
        arrayListA0t.add(new BasicNameValuePair("auto_conf_auth_response", accountRecoveryValidateCodeMethod$Params.A02));
        arrayListA0t.add(new BasicNameValuePair("auto_conf_flow_type", accountRecoveryValidateCodeMethod$Params.A06));
        arrayListA0t.add(new BasicNameValuePair("auto_conf_contactpoint", accountRecoveryValidateCodeMethod$Params.A05));
        if (accountRecoveryValidateCodeMethod$Params.A0F) {
            arrayListA0t.add(new BasicNameValuePair("password_reset_cp_nonce_recovery_flow", "shared_phone_no_signal_account_recovery"));
        }
        arrayListA0t.add(new BasicNameValuePair("auto_conf_verifier_data", accountRecoveryValidateCodeMethod$Params.A0A));
        arrayListA0t.add(new BasicNameValuePair("auto_conf_consent_state", accountRecoveryValidateCodeMethod$Params.A04));
        arrayListA0t.add(new BasicNameValuePair("auto_conf_metadata", accountRecoveryValidateCodeMethod$Params.A07));
        C1G8 c1g8A01 = ((C30841Pv) this.A01.get()).A01(C1QL.A0H);
        String str5 = c1g8A01 != null ? c1g8A01.A01 : null;
        if (!AbstractC29281Ij.A0A(str5)) {
            arrayListA0t.add(new BasicNameValuePair("family_device_id", str5));
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, C18M.A00(902));
        c864640tA0G.A0F = str;
        c864640tA0G.A0J = arrayListA0t;
        return AbstractC44812L6r.A0U(c864640tA0G, C0RG.A0C);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44814L6t.A0e(c867842a).A1G(AccountRecoveryValidateCodeMethod$Result.class);
    }
}
