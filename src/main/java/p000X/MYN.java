package p000X;

import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;

@Deprecated(message = "Use AutofillInteractionEventData instead")
/* loaded from: classes9.dex */
public final class MYN {
    public int A00;
    public long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public Map A0G;
    public Map A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    public final HashMap A00() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("action", "BrowserLiteIntent.IAB_AUTOFILL_INTERACTION");
        mapA0w.put("user_action", this.A0E);
        String str = this.A07;
        if (str != null && str.length() != 0) {
            mapA0w.put("iab_session_id", str);
        }
        String str2 = this.A0C;
        if (str2 != null) {
            mapA0w.put("selected_field_tag", str2);
        }
        String str3 = this.A0B;
        if (str3 != null) {
            mapA0w.put("requested_fields", str3);
        }
        String str4 = this.A03;
        if (str4 != null) {
            mapA0w.put("all_fields", str4);
        }
        String str5 = this.A04;
        if (str5 != null) {
            mapA0w.put("available_fields", str5);
        }
        String str6 = this.A05;
        if (str6 != null) {
            mapA0w.put("current_url", str6);
        }
        String str7 = this.A08;
        if (str7 != null) {
            mapA0w.put("origin_host", str7);
        }
        String str8 = this.A06;
        if (str8 != null) {
            mapA0w.put("form_session_id", str8);
        }
        String str9 = this.A0F;
        if (str9 != null) {
            mapA0w.put("user_credentials_status", str9);
        }
        String strValueOf = String.valueOf(false);
        mapA0w.put("has_helium", strValueOf);
        String str10 = this.A0D;
        if (str10 != null) {
            mapA0w.put("type", str10);
        }
        String str11 = this.A09;
        if (str11 != null) {
            mapA0w.put("payment_credential_ids", str11);
        }
        mapA0w.put("with_ads_disclosure", String.valueOf(this.A0K));
        long j = this.A01;
        if (j != 0) {
            AbstractC44810L6p.A1N("form_completion_duration", mapA0w, j);
        }
        int i = this.A00;
        if (i != 0) {
            AbstractC44810L6p.A1M("event_times", mapA0w, i);
        }
        Map map = this.A0H;
        if (map != null) {
            map.put("is_bloks_screen", strValueOf);
            String strA09 = new Gson().A09(map, new MED().type);
            C24750yX.A0C(strA09);
            mapA0w.put("enhanced_regex_new_fields_metadata", strA09);
        }
        mapA0w.put("is_payment_opt_in", String.valueOf(this.A0J));
        mapA0w.put("is_contact_opt_in", String.valueOf(this.A0I));
        mapA0w.put("has_helium", strValueOf);
        String str12 = this.A02;
        if (str12 != null) {
            mapA0w.put("ad_id", str12);
        }
        Map map2 = this.A0G;
        if (map2 != null) {
            String strA092 = new Gson().A09(map2, new MEC().type);
            C24750yX.A0C(strA092);
            mapA0w.put("experiments", strA092);
        }
        String str13 = this.A0A;
        if (str13 != null) {
            mapA0w.put("prompt_autofill_type", str13);
        }
        return mapA0w;
    }
}
