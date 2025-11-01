package p000X;

import com.facebook.growth.model.Contactpoint;
import com.facebook.messaging.contactacquisition.GmailConfirmationMethod$Params;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Gh9 */
/* loaded from: classes7.dex */
public final class C34894Gh9 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GmailConfirmationMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        GmailConfirmationMethod$Params gmailConfirmationMethod$Params = (GmailConfirmationMethod$Params) obj;
        Contactpoint contactpoint = gmailConfirmationMethod$Params.A00;
        Preconditions.checkNotNull(contactpoint);
        BasicNameValuePair basicNameValuePair = new BasicNameValuePair("email", contactpoint.normalized);
        BasicNameValuePair basicNameValuePair2 = new BasicNameValuePair("id_token", gmailConfirmationMethod$Params.A03);
        Integer num = gmailConfirmationMethod$Params.A01;
        Preconditions.checkNotNull(num);
        BasicNameValuePair basicNameValuePair3 = new BasicNameValuePair("flow", NHP.A01(num));
        Preconditions.checkNotNull(gmailConfirmationMethod$Params.A02);
        ArrayList arrayListA03 = AbstractC29301Ir.A03(basicNameValuePair, basicNameValuePair2, basicNameValuePair3, new BasicNameValuePair("provider", "google"));
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "openidConnectEmailConfirmation");
        ECH.A1H(c864640t, "auth/openidconnect_email_confirmation", arrayListA03);
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0G = ECG.A0h(c867842a).A0G("success");
        return Boolean.valueOf(abstractC38141kxA0G != null ? abstractC38141kxA0G.A0R() : false);
    }
}
