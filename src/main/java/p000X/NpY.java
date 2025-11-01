package p000X;

import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethod$Result;
import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethodParams;
import com.facebook.http.interfaces.RequestPriority;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class NpY implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AccountRecoverySearchAccountMethod";
    public final C30851Pw A00 = AbstractC44812L6r.A0P();
    public final C59362mL A02 = (C59362mL) C272118f.A01(67732);
    public final C97454hG A01 = (C97454hG) C272118f.A01(49161);
    public final NKn A04 = (NKn) C272118f.A01(131804);
    public final C50e A03 = (C50e) C272118f.A01(49240);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        AccountRecoverySearchAccountMethodParams accountRecoverySearchAccountMethodParams = (AccountRecoverySearchAccountMethodParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("q", accountRecoverySearchAccountMethodParams.A0E));
        arrayListA0t.add(new BasicNameValuePair("friend_name", accountRecoverySearchAccountMethodParams.A04));
        arrayListA0t.add(new BasicNameValuePair("qs", accountRecoverySearchAccountMethodParams.A06));
        arrayListA0t.add(new BasicNameValuePair("summary", String.valueOf(true)));
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44810L6p.A0j(this.A00)));
        arrayListA0t.add(new BasicNameValuePair("src", accountRecoverySearchAccountMethodParams.A0C));
        arrayListA0t.add(new BasicNameValuePair("machine_id", this.A02.A02()));
        arrayListA0t.add(new BasicNameValuePair("sfdid", accountRecoverySearchAccountMethodParams.A07));
        arrayListA0t.add(new BasicNameValuePair("fdid", accountRecoverySearchAccountMethodParams.A02));
        arrayListA0t.add(new BasicNameValuePair("sim_serials", AbstractC44814L6t.A0q(AbstractC44815L6u.A0Z(accountRecoverySearchAccountMethodParams.A0I))));
        String str = accountRecoverySearchAccountMethodParams.A0D;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("uid", str));
        }
        ArrayList arrayList = accountRecoverySearchAccountMethodParams.A0F;
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayListA0t.add(new BasicNameValuePair("msgr_sso_uids", AbstractC44814L6t.A0q(arrayList)));
        }
        arrayListA0t.add(new BasicNameValuePair("sms_retriever", String.valueOf(accountRecoverySearchAccountMethodParams.A0M)));
        arrayListA0t.add(new BasicNameValuePair("cds_experiment_group", String.valueOf(accountRecoverySearchAccountMethodParams.A00)));
        arrayListA0t.add(new BasicNameValuePair("shared_phone_test_group", String.valueOf(accountRecoverySearchAccountMethodParams.A09)));
        arrayListA0t.add(new BasicNameValuePair("allowlist_email_exp_name", accountRecoverySearchAccountMethodParams.A01));
        arrayListA0t.add(new BasicNameValuePair("shared_phone_exp_name", accountRecoverySearchAccountMethodParams.A08));
        arrayListA0t.add(new BasicNameValuePair("shared_phone_cp_nonce_code", accountRecoverySearchAccountMethodParams.A0A));
        arrayListA0t.add(new BasicNameValuePair("shared_phone_number", accountRecoverySearchAccountMethodParams.A0B));
        arrayListA0t.add(new BasicNameValuePair("is_auto_search", String.valueOf(accountRecoverySearchAccountMethodParams.A0J)));
        arrayListA0t.add(new BasicNameValuePair("is_feo2_api_level_enabled", String.valueOf(accountRecoverySearchAccountMethodParams.A0K)));
        arrayListA0t.add(new BasicNameValuePair("is_sso_like_oauth_search", String.valueOf(accountRecoverySearchAccountMethodParams.A0L)));
        if (AbstractC44815L6u.A0Z(accountRecoverySearchAccountMethodParams.A0H) != null && !AbstractC44815L6u.A0Z(accountRecoverySearchAccountMethodParams.A0H).isEmpty()) {
            arrayListA0t.add(new BasicNameValuePair("openid_tokens", AbstractC44814L6t.A0q(AbstractC44815L6u.A0Z(accountRecoverySearchAccountMethodParams.A0H))));
        }
        if (AbstractC44815L6u.A0Z(accountRecoverySearchAccountMethodParams.A0G) != null && !AbstractC44815L6u.A0Z(accountRecoverySearchAccountMethodParams.A0G).isEmpty()) {
            arrayListA0t.add(new BasicNameValuePair("openid_emails", AbstractC44814L6t.A0q(AbstractC44815L6u.A0Z(accountRecoverySearchAccountMethodParams.A0G))));
        }
        String str2 = accountRecoverySearchAccountMethodParams.A03;
        if (!AbstractC29281Ij.A09(str2)) {
            arrayListA0t.add(new BasicNameValuePair("first_name", str2));
        }
        String str3 = accountRecoverySearchAccountMethodParams.A05;
        if (!AbstractC29281Ij.A09(str3)) {
            arrayListA0t.add(new BasicNameValuePair("last_name", str3));
        }
        C57261Sjt c57261SjtA08 = this.A03.A08(C1BN.A06(C18Q.A09()), "account_recovery_search");
        if (C97454hG.A00(this.A01)) {
            arrayListA0t.add(new BasicNameValuePair("encrypted_msisdn", c57261SjtA08 != null ? c57261SjtA08.A02 : ""));
        }
        return new C864740u(RequestPriority.INTERACTIVE, C0RG.A0C, "accountRecoverySearch", "GET", C18M.A00(2058), arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44814L6t.A0e(c867842a).A1G(AccountRecoverySearchAccountMethod$Result.class);
    }
}
