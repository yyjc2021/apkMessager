package p000X;

import com.facebook.auth.credentials.FacebookAccountCredentials;
import com.facebook.auth.protocol.FacebookAccountInfoResult;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collections;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Np3 */
/* loaded from: classes9.dex */
public final class C49483Np3 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FacebookAccountInfoMethod";
    public final C30851Pw A00 = AbstractC44812L6r.A0P();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MQ0 mq0 = (MQ0) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        String strA0j = AbstractC44810L6p.A0j(this.A00);
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        for (FacebookAccountCredentials facebookAccountCredentials : mq0.A01) {
            jSONArrayA12.put(AnonymousClass001.A15().put("user_id", facebookAccountCredentials.A02).put("token", facebookAccountCredentials.A00).put("credential_type", facebookAccountCredentials.A01));
        }
        arrayListA0t.add(new BasicNameValuePair("session_info_list", jSONArrayA12.toString()));
        arrayListA0t.add(new BasicNameValuePair("device_id", strA0j));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair(Property.SYMBOL_Z_ORDER_SOURCE, mq0.A00), arrayListA0t);
        String strA00 = C18M.A00(182);
        ECF.A1P(c864640tA0M, strA00);
        return AbstractC44813L6s.A0E(c864640tA0M, strA00, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) throws JSONException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbstractC38141kx abstractC38141kxA0G = c867842a.A01().A0G("account_info");
        if (abstractC38141kxA0G != null) {
            JSONArray jSONArray = new JSONArray(abstractC38141kxA0G.toString());
            if (jSONArray.length() != 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectA18 = C18N.A18(jSONArray.getString(i));
                    String string = jSONObjectA18.getString("user_id");
                    String string2 = jSONObjectA18.getString("name");
                    String string3 = jSONObjectA18.getString("profile_pic_url");
                    if (!string2.isEmpty() && !string.isEmpty()) {
                        FacebookAccountInfoResult facebookAccountInfoResult = new FacebookAccountInfoResult();
                        facebookAccountInfoResult.A02 = string;
                        facebookAccountInfoResult.A00 = string2;
                        facebookAccountInfoResult.A01 = string3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(facebookAccountInfoResult);
                    }
                }
                return arrayListA0t;
            }
        }
        return Collections.emptyList();
    }
}
