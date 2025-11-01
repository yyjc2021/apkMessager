package p000X;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qj7 */
/* loaded from: classes10.dex */
public final class C53928Qj7 {
    public int A00;
    public long A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public Collection A08;
    public HashMap A09;
    public Map A0A;

    public C53928Qj7(JSONObject jSONObject) throws JSONException {
        this.A05 = jSONObject.optString("mSuccessfulResult", "");
        this.A03 = jSONObject.optString("mResponse", "");
        int iA0B = AbstractC50866Og1.A0B("mDedupState", jSONObject);
        this.A02 = iA0B != 1 ? iA0B != 2 ? C0RG.A00 : C0RG.A0C : C0RG.A01;
        String strOptString = jSONObject.optString("mUploadId", "");
        this.A07 = strOptString.length() == 0 ? null : strOptString;
        String strOptString2 = jSONObject.optString("mStatus", "");
        this.A04 = strOptString2.length() == 0 ? null : strOptString2;
        String strOptString3 = jSONObject.optString("mUploadDomain", "");
        this.A06 = strOptString3.length() == 0 ? null : strOptString3;
        this.A01 = AbstractC50866Og1.A0B("mDedupDigestComputeTimeMs", jSONObject);
        this.A09 = null;
        this.A08 = null;
        this.A0A = C05A.A0E();
        this.A00 = jSONObject.optInt("mStatusCode", 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return 0;
        }
    }

    public static final boolean A01(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        if (obj2 != null) {
            return obj.equals(obj2);
        }
        return false;
    }

    public final JSONObject A02() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("mSuccessfulResult", this.A05);
        jSONObjectA15.put("mResponse", this.A03);
        jSONObjectA15.put("mDedupState", A00(this.A02));
        jSONObjectA15.put("mUploadId", this.A07);
        jSONObjectA15.put("mStatus", this.A04);
        jSONObjectA15.put("mUploadDomain", this.A06);
        jSONObjectA15.put("mDedupDigestComputeTimeMs", this.A01);
        jSONObjectA15.put("mStatusCode", this.A00);
        return jSONObjectA15;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C53928Qj7 c53928Qj7 = (C53928Qj7) obj;
                if (this.A01 != c53928Qj7.A01 || !C24750yX.areEqual(this.A05, c53928Qj7.A05) || !C24750yX.areEqual(this.A03, c53928Qj7.A03) || A00(this.A02) != A00(c53928Qj7.A02) || this.A00 != c53928Qj7.A00 || !A01(this.A07, c53928Qj7.A07) || !A01(this.A04, c53928Qj7.A04) || !A01(this.A09, c53928Qj7.A09) || !A01(this.A0A, c53928Qj7.A0A) || !A01(this.A08, c53928Qj7.A08) || !A01(this.A06, c53928Qj7.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A05, this.A03, Integer.valueOf(A00(this.A02)), Long.valueOf(this.A01), this.A07, this.A04, this.A09, Integer.valueOf(this.A00), this.A0A, this.A08, this.A06});
    }

    public String toString() {
        String str;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("mSuccessfulResult", this.A05);
        mapA0w.put("mResponse", this.A03);
        switch (this.A02.intValue()) {
            case 1:
                str = "FOUND";
                break;
            case 2:
                str = "NOT_FOUND";
                break;
            default:
                str = "NOT_ATTEMPTED";
                break;
        }
        mapA0w.put("mDedupState", str);
        mapA0w.put("mUploadId", this.A07);
        mapA0w.put("mStatus", this.A04);
        HashMap map = this.A09;
        mapA0w.put("xSharingNonces", map != null ? map.toString() : null);
        mapA0w.put("mStatusCode", String.valueOf(this.A00));
        Map map2 = this.A0A;
        mapA0w.put("mResponseHeaders", map2 != null ? map2.toString() : null);
        return mapA0w.toString();
    }
}
