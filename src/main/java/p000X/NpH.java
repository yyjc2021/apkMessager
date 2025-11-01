package p000X;

import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NpH implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GetLinkedFBUserFromIgSessionMethod";
    public MUE A00;
    public final C0M4 A01 = AbstractC44811L6q.A0F();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) throws JSONException {
        MUE mue = (MUE) obj;
        this.A00 = mue;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String str = mue.A00;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair(Property.SYMBOL_Z_ORDER_SOURCE, str));
        }
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        int i = 0;
        while (true) {
            List list = mue.A03;
            if (i >= list.size()) {
                arrayListA0t.add(new BasicNameValuePair("ig_session_infos", jSONArrayA12.toString()));
                C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A01)), arrayListA0t);
                ECF.A1P(c864640tA0M, C18M.A00(1365));
                ECH.A1H(c864640tA0M, "/linked_fb_user_from_ig_session", arrayListA0t);
                return c864640tA0M.A01();
            }
            JSONObject jSONObjectPut = AnonymousClass001.A15().put("igsessionid", list.get(i)).put("ig_account_status", mue.A02.get(i));
            List list2 = this.A00.A01;
            if (list2 != null) {
                jSONObjectPut.put("access_token_index", list2.get(i));
            }
            jSONArrayA12.put(jSONObjectPut);
            i++;
        }
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) throws JSONException {
        AbstractC38141kx abstractC38141kxA0G = c867842a.A01().A0G("sso_infos");
        if (abstractC38141kxA0G == null || this.A00 == null) {
            throw AnonymousClass001.A0q("Can't resolve GetLinkedFBUserFromIgSessionMethod response");
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        JSONArray jSONArray = new JSONArray(abstractC38141kxA0G.toString());
        if (jSONArray.length() == 0) {
            throw AnonymousClass001.A0q("Found no credential");
        }
        int iA09 = 0;
        while (iA09 < jSONArray.length()) {
            JSONObject jSONObjectA18 = C18N.A18(jSONArray.getString(iA09));
            MUE mue = this.A00;
            String strA0c = AnonymousClass001.A0c(jSONObjectA18.getString(mue.A01 != null ? "access_token_index" : "ig_username"), mue.A04);
            String string = jSONObjectA18.getString("fb_user_id");
            String string2 = jSONObjectA18.getString("name");
            String string3 = jSONObjectA18.getString("profile_pic_url");
            boolean z = jSONObjectA18.getBoolean("sso_enabled");
            boolean z2 = jSONObjectA18.getBoolean("is_account_business_or_shared");
            int i = jSONObjectA18.getInt(C18M.A00(601));
            String string4 = jSONObjectA18.getString(AbstractC22351AkC.A00(155));
            LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo = new LinkedFbUserFromIgSessionInfo();
            linkedFbUserFromIgSessionInfo.A02 = string;
            linkedFbUserFromIgSessionInfo.A04 = string4;
            linkedFbUserFromIgSessionInfo.A03 = string2;
            linkedFbUserFromIgSessionInfo.A05 = string3;
            linkedFbUserFromIgSessionInfo.A07 = z;
            linkedFbUserFromIgSessionInfo.A06 = z2;
            linkedFbUserFromIgSessionInfo.A00 = i;
            linkedFbUserFromIgSessionInfo.A01 = strA0c;
            iA09 = ECK.A09(linkedFbUserFromIgSessionInfo, arrayListA0t, iA09);
        }
        return arrayListA0t;
    }
}
