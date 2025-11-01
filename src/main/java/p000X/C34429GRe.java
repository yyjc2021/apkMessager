package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.GRe */
/* loaded from: classes7.dex */
public final class C34429GRe {
    public int A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public String A05;
    public C03R A06;
    public C03R A07;
    public boolean A08;

    private final int A00() throws JSONException {
        int i;
        C273418w.A0G(this.A03);
        String strA0k = C18O.A0k(C1CO.A08(), 36875906304639625L);
        if (strA0k.length() != 0 && this.A00 == -1) {
            try {
                JSONObject jSONObjectA18 = C18N.A18(strA0k);
                int i2 = jSONObjectA18.getInt("defaultLimit");
                if (i2 <= 0) {
                    i2 = -1;
                }
                this.A00 = i2;
                if (jSONObjectA18.has("contentSchema")) {
                    JSONArray jSONArray = jSONObjectA18.getJSONArray("contentSchema");
                    int length = jSONArray.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                        String string = jSONObjectOptJSONObject.getString("type");
                        String str = this.A05;
                        if (C24750yX.areEqual(string, C24750yX.areEqual(str, AbstractC33432FpX.A00(C0RG.A00)) ? "text" : C24750yX.areEqual(str, AbstractC33432FpX.A00(C0RG.A01)) ? "image" : C24750yX.areEqual(str, AbstractC33432FpX.A00(C0RG.A0C)) ? "video" : "defaultLimit") && (i = jSONObjectOptJSONObject.getInt("limit")) > 0) {
                            this.A00 = i;
                        }
                    }
                }
            } catch (JSONException e) {
                C273418w.A06(this.A02).softReport("FORWARD_LIMIT_CHECKER", "Error in Forward Limit Checker: Schema JSON error: ", e);
                this.A00 = -1;
            }
        }
        return this.A00;
    }

    private final int A01(boolean z) throws JSONException {
        Number number;
        C03R c03rA03 = this.A06;
        if (c03rA03 == null) {
            C273418w.A0G(this.A03);
            String strBGU = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(z ? C1DO.A09 : C1DO.A0A, 36875906304836234L);
            C24750yX.A0C(strBGU);
            c03rA03 = A03(strBGU);
            this.A06 = c03rA03;
        }
        if (c03rA03 == null || (number = (Number) c03rA03.first) == null) {
            return 5;
        }
        return number.intValue();
    }

    private final Integer A02(JSONObject jSONObject) {
        C273418w.A0G(this.A03);
        if (!C18N.A1X(C1CO.A08(), 36312956352010435L) || jSONObject.has("groupLimit")) {
            return Integer.valueOf(jSONObject.optInt("groupLimit"));
        }
        return null;
    }

    private final C03R A03(String str) throws JSONException {
        Integer numA02 = null;
        int iOptInt = 5;
        int iValueOf = 5;
        if (str.length() != 0) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    String string = jSONObjectOptJSONObject.getString("contentType");
                    String str2 = this.A05;
                    if (C24750yX.areEqual(string, C24750yX.areEqual(str2, AbstractC33432FpX.A00(C0RG.A00)) ? "text" : C24750yX.areEqual(str2, AbstractC33432FpX.A00(C0RG.A01)) ? "image" : C24750yX.areEqual(str2, AbstractC33432FpX.A00(C0RG.A0C)) ? "video" : "all")) {
                        iOptInt = jSONObjectOptJSONObject.optInt("limit");
                        numA02 = A02(jSONObjectOptJSONObject);
                        break;
                    }
                    if (string.equals("all")) {
                        iOptInt = jSONObjectOptJSONObject.optInt("limit");
                        numA02 = A02(jSONObjectOptJSONObject);
                        break;
                    }
                    i++;
                }
                iValueOf = Integer.valueOf(iOptInt);
            } catch (JSONException e) {
                C273418w.A06(this.A02).softReport("FORWARD_LIMIT_CHECKER", "Error in Forward Limit Checker: Schema JSON error: ", e);
                return C18N.A17(5, null);
            }
        }
        return C18N.A17(iValueOf, numA02);
    }

    public final int A04() throws JSONException {
        C273418w.A0G(this.A04);
        if (C18P.A1O()) {
            C273418w.A0G(this.A04);
            return C18N.A08(C1CO.A0A(this.A01), 36597631077650436L);
        }
        FbUserSession fbUserSession = this.A01;
        C273418w.A0G(this.A03);
        if (!C18N.A1X(C1CO.A0B(fbUserSession, 0), 36312956350437562L)) {
            return Integer.MAX_VALUE;
        }
        C273418w.A0G(this.A03);
        if (C18N.A1X(C1CO.A08(), 36312956351551679L)) {
            return A01(false);
        }
        int iA00 = A00();
        if (iA00 <= 0) {
            return 5;
        }
        C273418w.A0G(this.A03);
        if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36312956351158462L)) {
            return iA00;
        }
        return 5;
    }

    public final boolean A05(int i) throws JSONException {
        int iA04;
        Number number;
        C273418w.A0G(this.A04);
        if (C18P.A1O()) {
            C273418w.A0G(this.A04);
            if (i < C18N.A08(C1CO.A0B(this.A01, 0), 36597631077650436L)) {
                return false;
            }
        } else {
            FbUserSession fbUserSession = this.A01;
            C273418w.A0G(this.A03);
            if (!C18N.A1X(C1CO.A0B(fbUserSession, 0), 36312956350437562L)) {
                return false;
            }
            C273418w.A0G(this.A03);
            if (C18N.A1X(C1CO.A08(), 36312956351551679L)) {
                C03R c03rA03 = this.A07;
                if (c03rA03 == null) {
                    C273418w.A0G(this.A03);
                    String strBGU = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(C1DO.A0A, 36875906305229451L);
                    C24750yX.A0C(strBGU);
                    c03rA03 = A03(strBGU);
                    this.A07 = c03rA03;
                }
                if (i < ((c03rA03 == null || (number = (Number) c03rA03.first) == null) ? 5 : number.intValue())) {
                    return false;
                }
                iA04 = A01(true);
            } else {
                int iA00 = A00();
                if (iA00 > 0) {
                    if (i != iA00) {
                        return false;
                    }
                    C273418w.A0G(this.A03);
                    return C18N.A1V(C1DO.A09, C1CO.A08(), 36312956351158462L);
                }
                iA04 = A04();
            }
            if (i != iA04) {
                return false;
            }
        }
        return true;
    }

    public final boolean A06(int i) throws JSONException {
        Number number;
        Number number2;
        C273418w.A0G(this.A04);
        if (C18P.A1O() || !this.A08) {
            return false;
        }
        C273418w.A0G(this.A03);
        if (!C18N.A1X(C1CO.A0B(this.A01, 0), 36312956351551679L)) {
            return false;
        }
        C03R c03rA03 = this.A07;
        if (c03rA03 == null) {
            C273418w.A0G(this.A03);
            String strBGU = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(C1DO.A0A, 36875906305229451L);
            C24750yX.A0C(strBGU);
            c03rA03 = A03(strBGU);
            this.A07 = c03rA03;
        }
        if (i < ((c03rA03 == null || (number2 = (Number) c03rA03.second) == null) ? 5 : number2.intValue())) {
            return false;
        }
        C03R c03rA032 = this.A06;
        if (c03rA032 == null) {
            C273418w.A0G(this.A03);
            String strBGU2 = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(C1DO.A09, 36875906304836234L);
            C24750yX.A0C(strBGU2);
            c03rA032 = A03(strBGU2);
            this.A06 = c03rA032;
        }
        return i == ((c03rA032 == null || (number = (Number) c03rA032.second) == null) ? 5 : number.intValue());
    }
}
