package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1jn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37591jn extends C63422tx {
    public final long A00;
    public final C32471a2 A01;

    public C37591jn(C32471a2 c32471a2, C1S3 c1s3, String str, long j) {
        super(c1s3, str);
        this.A01 = c32471a2;
        this.A00 = j;
    }

    public static C37591jn A00(JSONObject jSONObject) {
        C24750yX.A0G(jSONObject, 0);
        boolean zOptBoolean = jSONObject.optBoolean("userid_in_path", true);
        C1S3 c1s3 = jSONObject.optBoolean("keep_data_on_account_removal", false) ? C1S3.A07 : jSONObject.optBoolean("keep_data_between_sessions", false) ? C1S3.A06 : jSONObject.optBoolean("is_underlying_account_scoped", false) ? zOptBoolean ? C1S3.A08 : C1S3.A09 : zOptBoolean ? C1S3.A05 : jSONObject.optBoolean("is_user_scoped", true) ? C1S3.A0A : C1S3.A0B;
        if (!c1s3.A02) {
            return null;
        }
        String strOptString = jSONObject.optString("user_id", "__invalid__");
        String strOptString2 = jSONObject.optString("feature_name");
        if (strOptString2 == null || strOptString2.length() == 0) {
            strOptString2 = "n/a";
        }
        return new C37591jn(new C32471a2(strOptString, jSONObject.optString("owner_user_id", strOptString)), c1s3, strOptString2, jSONObject.optLong("last_access_time", -1L));
    }

    @Override // p000X.C63422tx, p000X.InterfaceC881348r
    public JSONObject DF8() throws JSONException {
        JSONObject jSONObjectDF8 = super.DF8();
        C32471a2 c32471a2 = this.A01;
        String str = c32471a2.A01;
        jSONObjectDF8.put("user_id", str != null ? str : "__invalid__");
        String str2 = c32471a2.A00;
        jSONObjectDF8.put("owner_user_id", str2 != null ? str2 : "__invalid__");
        jSONObjectDF8.put("last_access_time", this.A00);
        return jSONObjectDF8;
    }
}
