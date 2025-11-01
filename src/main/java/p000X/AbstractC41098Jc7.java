package p000X;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Jc7 */
/* loaded from: classes8.dex */
public abstract class AbstractC41098Jc7 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static final String A00(C40962JZr c40962JZr) {
        ?? A1R;
        C24750yX.A0G(c40962JZr, 0);
        List<JZK> list = c40962JZr.A0B;
        if (list != null) {
            A1R = AnonymousClass177.A1R(list);
            for (JZK jzk : list) {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                String str = jzk.A02;
                if (str == null) {
                    try {
                        AbstractC93734aB.A1Z("title", jSONObjectA15);
                    } catch (JSONException unused) {
                    }
                } else {
                    jSONObjectA15.put("title", str);
                }
                String str2 = jzk.A03;
                if (str2 == null) {
                    try {
                        AbstractC93734aB.A1Z("url", jSONObjectA15);
                    } catch (JSONException unused2) {
                    }
                } else {
                    jSONObjectA15.put("url", str2);
                }
                A1R.add(new EZM(null, jSONObjectA15));
            }
        } else {
            A1R = C17700kr.A00;
        }
        String str3 = c40962JZr.A07;
        JAL jal = c40962JZr.A01;
        String str4 = jal != null ? jal.A01 : null;
        String str5 = jal != null ? jal.A03 : null;
        String str6 = c40962JZr.A0A;
        String str7 = c40962JZr.A08;
        String str8 = c40962JZr.A09;
        String str9 = c40962JZr.A05;
        String strValueOf = String.valueOf(c40962JZr.A00);
        String str10 = c40962JZr.A04;
        Integer num = c40962JZr.A02;
        String str11 = c40962JZr.A03;
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        try {
            if (strValueOf == null) {
                AbstractC93734aB.A1Z("url", jSONObjectA152);
            } else {
                jSONObjectA152.put("url", strValueOf);
            }
        } catch (JSONException unused3) {
        }
        JSONObject jSONObjectA153 = AnonymousClass001.A15();
        String strValueOf2 = String.valueOf(str6);
        C24750yX.A0G(strValueOf2, 0);
        try {
            jSONObjectA153.put("title", strValueOf2);
        } catch (JSONException unused4) {
        }
        try {
            if (str7 == null) {
                AbstractC93734aB.A1Z("subtitle", jSONObjectA153);
            } else {
                jSONObjectA153.put("subtitle", str7);
            }
        } catch (JSONException unused5) {
        }
        String strA00 = ECE.A00(84);
        try {
            if (str8 == null) {
                AbstractC93734aB.A1Z(strA00, jSONObjectA153);
            } else {
                jSONObjectA153.put(strA00, str8);
            }
        } catch (JSONException unused6) {
        }
        try {
            jSONObjectA153.put("image", jSONObjectA152);
        } catch (JSONException unused7) {
        }
        String strA0s = AbstractC93754aD.A0s(str9 != null ? AbstractC18180ln.A0g(str9) : null);
        try {
            if (strA0s == null) {
                AbstractC93734aB.A1Z("media_id", jSONObjectA153);
            } else {
                jSONObjectA153.put("media_id", strA0s);
            }
        } catch (JSONException unused8) {
        }
        String strA002 = C18M.A00(149);
        try {
            jSONObjectA153.put(strA002, "GenAICompactEntityPrimitive");
        } catch (JSONException unused9) {
        }
        JSONObject jSONObjectA154 = AnonymousClass001.A15();
        String strValueOf3 = String.valueOf(str11);
        C24750yX.A0G(strValueOf3, 0);
        try {
            jSONObjectA154.put("text", strValueOf3);
        } catch (JSONException unused10) {
        }
        try {
            jSONObjectA154.put(strA002, "GenAIMarkdownTextUXPrimitive");
        } catch (JSONException unused11) {
        }
        JSONObject jSONObjectA155 = AnonymousClass001.A15();
        try {
            jSONObjectA155.put("primitive", jSONObjectA153);
        } catch (JSONException unused12) {
        }
        JSONObject jSONObjectA156 = AnonymousClass001.A15();
        try {
            jSONObjectA156.put("primitive", jSONObjectA154);
        } catch (JSONException unused13) {
        }
        JSONObject jSONObjectA157 = AnonymousClass001.A15();
        try {
            jSONObjectA155.put(strA002, "GenAISingleLayoutViewModel");
        } catch (JSONException unused14) {
        }
        try {
            jSONObjectA157.put("view_model", jSONObjectA155);
        } catch (JSONException unused15) {
        }
        JSONObject jSONObjectA158 = AnonymousClass001.A15();
        try {
            jSONObjectA156.put(strA002, "GenAISingleLayoutViewModel");
        } catch (JSONException unused16) {
        }
        try {
            jSONObjectA158.put("view_model", jSONObjectA156);
        } catch (JSONException unused17) {
        }
        EZY ezy = new EZY(null, jSONObjectA157);
        EZY ezy2 = new EZY(null, jSONObjectA158);
        JSONObject jSONObjectA159 = AnonymousClass001.A15();
        String strA003 = C18M.A00(556);
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = A1R.iterator();
            while (it.hasNext()) {
                jSONArray.put(((EEM) it.next()).A00);
            }
            jSONObjectA159.put(strA003, jSONArray);
        } catch (JSONException unused18) {
        }
        String strValueOf4 = String.valueOf(str3);
        C24750yX.A0G(strValueOf4, 0);
        try {
            jSONObjectA159.put(AbstractC22351AkC.A00(85), strValueOf4);
        } catch (JSONException unused19) {
        }
        String strA004 = AbstractC22351AkC.A00(52);
        try {
            if (str4 == null) {
                AbstractC93734aB.A1Z(strA004, jSONObjectA159);
            } else {
                jSONObjectA159.put(strA004, str4);
            }
        } catch (JSONException unused20) {
        }
        try {
            if (str5 == null) {
                AbstractC93734aB.A1Z("search_query", jSONObjectA159);
            } else {
                jSONObjectA159.put("search_query", str5);
            }
        } catch (JSONException unused21) {
        }
        try {
            if (str10 == null) {
                AbstractC93734aB.A1Z("contextToken", jSONObjectA159);
            } else {
                jSONObjectA159.put("contextToken", str10);
            }
        } catch (JSONException unused22) {
        }
        try {
            if (num == null) {
                AbstractC93734aB.A1Z("contextTokenType", jSONObjectA159);
            } else {
                jSONObjectA159.put("contextTokenType", num.intValue());
            }
        } catch (JSONException unused23) {
        }
        JSONObject jSONObjectA1510 = AnonymousClass001.A15();
        String strValueOf5 = String.valueOf(c40962JZr.A06);
        C24750yX.A0G(strValueOf5, 0);
        try {
            jSONObjectA1510.put("response_id", strValueOf5);
        } catch (JSONException unused24) {
        }
        List listA1H = AbstractC16250gj.A1H(ezy, ezy2);
        try {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = listA1H.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(((EEM) it2.next()).A00);
            }
            jSONObjectA1510.put("sections", jSONArray2);
        } catch (JSONException unused25) {
        }
        JSONObject jSONObjectA1511 = AnonymousClass001.A15();
        try {
            jSONObjectA1511.put(AbstractC165597oP.A00(719), jSONObjectA159);
        } catch (JSONException unused26) {
        }
        try {
            jSONObjectA1511.put(AbstractC165597oP.A00(759), jSONObjectA1510);
        } catch (JSONException unused27) {
        }
        return jSONObjectA1511.toString();
    }

    public static final String A01(String str) throws UnsupportedEncodingException {
        String strDecode;
        String query = AbstractC93734aB.A0F(str).getQuery();
        String strA0Y = query != null ? AbstractC18140lj.A0Y(query, "+", "%20") : null;
        if (strA0Y != null) {
            try {
                strDecode = URLDecoder.decode(AbstractC22352AkD.A0y("%(?![0-9a-fA-F]{2})").A01(strA0Y, "%25"), "UTF-8");
            } catch (Exception e) {
                C18960nH.A0H(AbstractC165597oP.A00(284), "Encountered Exception when parsing a string to unified response.", e);
                return null;
            }
        } else {
            strDecode = null;
        }
        return String.valueOf(strDecode != null ? AbstractC18130li.A0H(strDecode, "serialized_unified_response=", strDecode) : null);
    }
}
