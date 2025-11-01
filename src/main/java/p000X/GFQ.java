package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class GFQ {
    public static final String A00(Integer num, Integer num2, Integer num3, String str, String str2) {
        String string;
        String string2;
        String string3;
        if (num3 == null || (string = num3.toString()) == null) {
            string = StrictModeDI.empty;
        }
        C03R c03rA17 = C18N.A17("attempted_candidate_count", string);
        if (num == null || (string2 = num.toString()) == null) {
            string2 = StrictModeDI.empty;
        }
        C03R c03rA172 = C18N.A17("total_candidate_count", string2);
        if (str == null) {
            str = StrictModeDI.empty;
        }
        C03R c03rA173 = C18N.A17("original_list", str);
        if (num2 == null || (string3 = num2.toString()) == null) {
            string3 = StrictModeDI.empty;
        }
        C03R c03rA174 = C18N.A17("last_reason_code", string3);
        if (str2 == null) {
            str2 = StrictModeDI.empty;
        }
        try {
            return new JSONObject(C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, C18N.A17("ineligible_reason_extra_data", str2))).toString();
        } catch (JSONException e) {
            C18960nH.A0H("ExtraDataBuilder", "Failed to build extra info string", e);
            return null;
        }
    }
}
