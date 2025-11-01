package p000X;

import com.facebook.messaging.accountlogin.fragment.operation.FirstPartySsoContextResult;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.NpN */
/* loaded from: classes9.dex */
public final class C49494NpN implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FirstPartySsoContextApiMethod";
    public final C0M4 A00 = AbstractC44811L6q.A0F();
    public final C02S A01 = AbstractC44812L6r.A0N();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) throws Exception {
        C46794MQf c46794MQf = (C46794MQf) obj;
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        String[] strArr = c46794MQf.A01;
        int length = strArr.length;
        if (length == 0) {
            throw new Exception("No passed user Ids");
        }
        String[] strArr2 = c46794MQf.A00;
        if (strArr2.length != length) {
            throw new Exception("Number of passed user Ids does not match the number of access tokens");
        }
        int i = 0;
        do {
            jSONArrayA12.put(AnonymousClass001.A15().put("uid", strArr[i]).put(ECE.A00(683), strArr2[i]));
            i++;
        } while (i < length);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("access_token", strArr2[0]));
        arrayListA0t.add(new BasicNameValuePair("accounts", jSONArrayA12.toString()));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A00)), arrayListA0t);
        ECF.A1P(c864640tA0M, "orca_first_party_sso_context");
        ECH.A1H(c864640tA0M, "me/messenger_accounts", arrayListA0t);
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        JSONArray jSONArray = new JSONArray(AbstractC93734aB.A0u(ECG.A0h(c867842a), "accounts").toString());
        int length = jSONArray.length();
        int[] iArr = new int[length];
        int[] iArr2 = new int[length];
        int[] iArr3 = new int[length];
        int[] iArr4 = new int[length];
        int[] iArr5 = new int[length];
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = (JSONObject) jSONArray.get(i);
            iArr[i] = jSONObject.getInt("badge_count");
            iArr2[i] = jSONObject.getInt("online_friends_count");
            iArr3[i] = jSONObject.getInt("unread_messages_count");
            iArr4[i] = jSONObject.getInt(AbstractC22351AkC.A00(772));
            iArr5[i] = jSONObject.getInt("unseen_messages_count");
        }
        FirstPartySsoContextResult firstPartySsoContextResult = new FirstPartySsoContextResult();
        firstPartySsoContextResult.A00 = iArr;
        firstPartySsoContextResult.A01 = iArr2;
        firstPartySsoContextResult.A02 = iArr3;
        firstPartySsoContextResult.A04 = iArr4;
        firstPartySsoContextResult.A03 = iArr5;
        return firstPartySsoContextResult;
    }
}
