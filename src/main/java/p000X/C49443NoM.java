package p000X;

import android.os.Bundle;
import com.facebook.account.common.model.ContactPointSuggestions;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Locale;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.NoM */
/* loaded from: classes9.dex */
public final class C49443NoM implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "ContactPointSuggestionsMethod";
    public LFt A00;
    public C97454hG A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public String A04;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C1NL c1nl = (C1NL) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        LFt lFt = this.A00;
        String upperCase = AbstractC44812L6r.A12(lFt.A04).toUpperCase(Locale.US);
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A03);
        C1G8 c1g8A01 = lFt.A01.A01(C1QL.A0F);
        String str = c1g8A01 != null ? c1g8A01.A01 : null;
        arrayListA0t.add(new BasicNameValuePair(AbstractC50862Ofx.A00(115), this.A04));
        arrayListA0t.add(new BasicNameValuePair("phone_id", upperCase));
        arrayListA0t.add(new BasicNameValuePair("family_id", str));
        if (c1nl != null) {
            Bundle bundle = c1nl.A00;
            String string = bundle.getString("fetch_type");
            String string2 = bundle.getString("header_usage_source");
            if (string != null) {
                arrayListA0t.add(new BasicNameValuePair("fetch_type", string));
            }
            if (string2 != null) {
                arrayListA0t.add(new BasicNameValuePair("header_usage_source", string2));
            }
            arrayListA0t.add(new BasicNameValuePair("format", "json"));
        }
        if (C97454hG.A00(this.A01)) {
            C57261Sjt c57261SjtA08 = AbstractC36435HSq.A13(this.A02).A08(fbUserSessionA0F, "contact_suggestion");
            arrayListA0t.add(new BasicNameValuePair("encrypted_msisdn", c57261SjtA08 != null ? c57261SjtA08.A02 : ""));
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "contactPointSuggestions");
        c864640tA0G.A0F = "app/prefill_or_autocomplete_contactpoint";
        c864640tA0G.A02();
        return AbstractC44812L6r.A0V(c864640tA0G, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44814L6t.A0e(c867842a).A1G(ContactPointSuggestions.class);
    }
}
