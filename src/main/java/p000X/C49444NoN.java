package p000X;

import android.content.Context;
import com.facebook.account.recovery.common.protocol.AccountRecoverySendConfirmationCodeMethod$Params;
import com.facebook.account.recovery.common.protocol.AccountRecoverySendConfirmationCodeMethod$Result;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;

/* renamed from: X.NoN */
/* loaded from: classes9.dex */
public final class C49444NoN implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AccountRecoverySendConfirmationCodeMethod";
    public C30851Pw A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        AccountRecoverySendConfirmationCodeMethod$Params accountRecoverySendConfirmationCodeMethod$Params = (AccountRecoverySendConfirmationCodeMethod$Params) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String str = accountRecoverySendConfirmationCodeMethod$Params.A08;
        ImmutableList immutableListA0Z = AbstractC44815L6u.A0Z(accountRecoverySendConfirmationCodeMethod$Params.A0B);
        if (!immutableListA0Z.isEmpty()) {
            JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
            Iterator<E> it = immutableListA0Z.iterator();
            while (it.hasNext()) {
                jSONArrayA12.put(it.next());
            }
            arrayListA0t.add(new BasicNameValuePair("contactpoints", jSONArrayA12.toString()));
        }
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44810L6p.A0j(this.A00)));
        arrayListA0t.add(new BasicNameValuePair("src", accountRecoverySendConfirmationCodeMethod$Params.A0A));
        String str2 = accountRecoverySendConfirmationCodeMethod$Params.A07;
        if (!AbstractC29281Ij.A0A(str2)) {
            arrayListA0t.add(new BasicNameValuePair("content_version", str2));
        }
        arrayListA0t.add(new BasicNameValuePair("use_google_sms_retriever_content", String.valueOf(accountRecoverySendConfirmationCodeMethod$Params.A01)));
        arrayListA0t.add(new BasicNameValuePair("client_rate_limiting_rejected_nonce", String.valueOf(accountRecoverySendConfirmationCodeMethod$Params.A03)));
        arrayListA0t.add(new BasicNameValuePair("client_has_permission", String.valueOf(((L77) this.A03.get()).A08("android.permission.READ_PHONE_STATE"))));
        AbstractC36437HSs.A1Q(this.A04);
        LFt lFt = (LFt) this.A01.get();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        int i = 0;
        do {
            C51Y c51y = (C51Y) lFt.A03.get();
            MJ5 mj5 = MJ5.ACCOUNT_COMMON_UTIL;
            String strA07 = null;
            String strA00 = AbstractC93724aA.A00(697);
            Context context = c51y.A01;
            if (AnonymousClass000.A00(224).equalsIgnoreCase(context.getPackageName())) {
                C18960nH.A0G(strA00, AbstractC93724aA.A00(915));
            } else {
                boolean zContains = AbstractC44812L6r.A1C(((MobileConfigUnsafeContext) AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552))).BGE(36875584181174849L, "")).contains(mj5.toString());
                StringLocaleUtil.A00("%s: isWhitelisted = %s", mj5, Boolean.valueOf(zContains));
                ((C35261ff) c51y.A03.get()).A00(StringLocaleUtil.A00("%s.%s", zContains ? "tnc_sim_api_enforcement_v3.whitelist_caller" : "tnc_sim_api_enforcement_v3.not_whitelist_caller", mj5));
                strA07 = zContains ? c51y.A07(i) : c51y.A09(i, "UNKNOWN_PURPOSE");
            }
            if (!AbstractC29281Ij.A0A(strA07)) {
                arrayListA0t2.add(strA07);
            }
            i++;
        } while (i < 2);
        if (!arrayListA0t2.isEmpty()) {
            arrayListA0t.add(new BasicNameValuePair("sim_phones", AbstractC44814L6t.A0q(arrayListA0t2)));
        }
        String str3 = accountRecoverySendConfirmationCodeMethod$Params.A09;
        if (!AbstractC29281Ij.A0A(str3)) {
            arrayListA0t.add(new BasicNameValuePair("shared_phone_number", str3));
        }
        if (accountRecoverySendConfirmationCodeMethod$Params.A02.booleanValue()) {
            arrayListA0t.add(new BasicNameValuePair("password_reset_cp_nonce_recovery_flow", "shared_phone_no_signal_account_recovery"));
        }
        arrayListA0t.add(new BasicNameValuePair("should_use_flash_call", String.valueOf(accountRecoverySendConfirmationCodeMethod$Params.A04)));
        String str4 = accountRecoverySendConfirmationCodeMethod$Params.A05;
        if (!AbstractC29281Ij.A0A(str4)) {
            arrayListA0t.add(new BasicNameValuePair("auto_conf_client_start_message", str4));
        }
        arrayListA0t.add(new BasicNameValuePair("auto_conf_flow_type", accountRecoverySendConfirmationCodeMethod$Params.A06));
        C1G8 c1g8A01 = ((C30841Pv) this.A02.get()).A01(C1QL.A0G);
        String str5 = c1g8A01 != null ? c1g8A01.A01 : null;
        if (!AbstractC29281Ij.A0A(str5)) {
            arrayListA0t.add(new BasicNameValuePair("family_device_id", str5));
        }
        int i2 = accountRecoverySendConfirmationCodeMethod$Params.A00;
        if (i2 != -1) {
            arrayListA0t.add(new BasicNameValuePair("user_submitted_phone_index", String.valueOf(i2)));
        }
        return new C864740u(RequestPriority.INTERACTIVE, C0RG.A0C, C18M.A00(901), "POST", AbstractC10760Rg.A0Z(str, "/recovery_codes"), arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44814L6t.A0e(c867842a).A1G(AccountRecoverySendConfirmationCodeMethod$Result.class);
    }
}
