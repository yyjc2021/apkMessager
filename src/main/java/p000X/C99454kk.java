package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesSourceModel;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.4kk */
/* loaded from: classes4.dex */
public final class C99454kk {
    public final AnonymousClass473 A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final C28061Ce A0F;
    public final C28061Ce A0G;
    public final C28061Ce A0H;
    public final C28061Ce A0I;
    public final C28061Ce A0J;
    public final C28061Ce A0K;
    public final C28061Ce A0L;
    public final C28061Ce A0M;

    public C99454kk(String str, AnonymousClass473 anonymousClass473) {
        this.A00 = anonymousClass473;
        C28061Ce c28061Ce = AbstractC28041Cc.A0B;
        C28061Ce c28061CeA06 = c28061Ce.A06("autofill_ads_consent_root/");
        this.A0F = c28061CeA06;
        C28061Ce c28061CeA062 = c28061Ce.A06("autofill_not_now_root/");
        this.A0K = c28061CeA062;
        C28061Ce c28061CeA063 = c28061Ce.A06("autofill_fbpay_disclosure_root/");
        this.A0I = c28061CeA063;
        C28061Ce c28061CeA064 = c28061Ce.A06("autofill_script_root/");
        this.A0L = c28061CeA064;
        C28061Ce c28061CeA065 = c28061Ce.A06("autofill_eligible_for_browser_setting_reopt_in_prompt_root/");
        this.A0H = c28061CeA065;
        C28061Ce c28061CeA066 = c28061Ce.A06("autofill_eligible_for_contact_reopt_in_prompt_root/");
        this.A0G = c28061CeA066;
        C28061Ce c28061CeA067 = c28061Ce.A06("autofill_internal_settings_root/");
        this.A0J = c28061CeA067;
        A01(c28061Ce, "autofill_passkey_opt_in/");
        this.A09 = C24750yX.A03(c28061Ce.A06("is_passkey_content_visible/"));
        this.A02 = A00(c28061Ce.A06(C24750yX.A03(c28061CeA06)), "autofill_ads_consent", str);
        this.A05 = A00(c28061CeA062, "autofill_not_now", str);
        this.A0B = A00(c28061CeA062, "payment_autofill_not_now", str);
        this.A01 = A00(c28061CeA062, "ads_billing_payment_autofill_not_now", str);
        this.A0C = A00(c28061CeA062, "payment_autofill_opt_in", str);
        this.A0A = A00(c28061CeA062, "payment_autofill_cvv_save_opt_in", str);
        this.A06 = A00(c28061CeA066, "contact_autofill_eligible_for_contact_reopt_in_prompt", str);
        this.A07 = A00(c28061CeA065, "payment_autofill_eligible_for_browser_setting_reopt_in_prompt", str);
        this.A03 = A00(c28061CeA063, "autofill_fbpay_disclosure", str);
        this.A04 = C24750yX.A03(c28061CeA062.A06(AbstractC10760Rg.A0m("autofill_not_now", str, "_server_synced", '_')));
        A01(c28061CeA064, AbstractC10760Rg.A0b("autofill_script", str, '_'));
        this.A0D = C24750yX.A03(c28061Ce.A06("autofill_store/"));
        C28061Ce c28061CeA068 = c28061Ce.A06("wallet_contact_data_store/");
        this.A0M = c28061CeA068;
        this.A0E = C24750yX.A03(c28061CeA068.A06("wallet_supplemented_autofill"));
        A01(c28061CeA067, "internal_settings_bloks_prefetch_enabled");
        this.A08 = C24750yX.A03(c28061CeA067.A06("js_od_override"));
        A01(c28061CeA067, "no_prompt_save_reasons");
        A01(c28061CeA067, "no_prompt_autofill_reasons");
        A01(c28061CeA067, "no_prompt_contact_autofill_reasons");
    }

    public static String A00(C28061Ce c28061Ce, String str, String str2) {
        String string = c28061Ce.A06(AbstractC10760Rg.A0b(str, str2, '_')).toString();
        C24750yX.A0C(string);
        return string;
    }

    public static void A01(C28061Ce c28061Ce, String str) {
        C24750yX.A0C(c28061Ce.A06(str).toString());
    }

    public final void A02(List list) {
        String string = AbstractC066106z.A00().toString();
        C24750yX.A0C(string);
        JSONArray jSONArray = new JSONArray();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            ContactEntryModel contactEntryModel = (ContactEntryModel) obj;
            ContactValuesModel contactValuesModel = contactEntryModel.A00;
            if (!AbstractC100254m8.A09(contactValuesModel)) {
                String strA0P = AbstractC10760Rg.A0P(string, '-', i);
                String str = contactEntryModel.A04;
                String str2 = contactEntryModel.A08;
                ContactValuesSourceModel contactValuesSourceModel = contactEntryModel.A01;
                EnumC99904lX enumC99904lX = contactEntryModel.A02;
                String str3 = contactEntryModel.A06;
                String str4 = contactEntryModel.A07;
                String str5 = contactEntryModel.A03;
                C24750yX.A0G(contactValuesModel, 0);
                C24750yX.A0G(enumC99904lX, 5);
                String string2 = new JSONObject(C100314mH.A04(new ContactEntryModel(contactValuesModel, contactValuesSourceModel, enumC99904lX, str, str2, strA0P, str3, str4, str5))).toString();
                C24750yX.A0C(string2);
                jSONArray.put(string2);
            }
            i = i2;
        }
        AbstractC99654l4.A02(this.A00, this.A0D, jSONArray.toString());
    }
}
