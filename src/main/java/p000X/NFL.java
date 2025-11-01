package p000X;

import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NFL {
    public C02P A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public NOB A06;

    public static String A00(NFL nfl, C79183m8 c79183m8, String str) {
        String strA02;
        NDD ndd;
        JSONObject jSONObject;
        NOB.A01((Nj4) nfl.A02.get(), (N20) nfl.A03.get(), nfl.A00 == C02P.A0Q ? C0RG.A0j : C0RG.A01, C18N.A1X(C18N.A0N(nfl.A04), 2324153494178912225L));
        NOB nob = nfl.A06;
        ApiErrorResult apiErrorResult = c79183m8.result;
        if (apiErrorResult == null || (strA02 = apiErrorResult.A02()) == null) {
            throw AnonymousClass001.A0L("Api exception has no data.");
        }
        try {
            JSONObject jSONObjectA18 = C18N.A18(strA02);
            try {
                int i = jSONObjectA18.getInt("error_subcode");
                try {
                    jSONObject = jSONObjectA18.getJSONObject("pwd_enc_key_pkg");
                } catch (JSONException unused) {
                }
                if (jSONObject != null) {
                    C48120Mu5 c48120Mu5 = NDD.A02;
                    ndd = new NDD(new C48120Mu5(jSONObject.getInt("key_id"), jSONObject.getString(DevicePkeKeypairStoreImplKt.PUBLIC_KEY_JSON_KEY), jSONObject.getLong("seconds_to_live")), i);
                } else {
                    ndd = new NDD(null, i);
                }
                return nob.A04(str, ndd).A00;
            } catch (JSONException unused2) {
                throw AnonymousClass001.A0L("Error must contain a subcode");
            }
        } catch (JSONException unused3) {
            throw AnonymousClass001.A0L("Error data cannot be parsed.");
        }
    }

    public static void A01(NFL nfl, int i, int i2) {
        ((L8B) nfl.A01.get()).A08(i, i2);
    }

    public String A02(String str) {
        return NOB.A03(str, this.A06, null).A00;
    }
}
