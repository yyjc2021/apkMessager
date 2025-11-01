package p000X;

import com.facebook.forker.Process;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5eW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116945eW {
    public static final C116945eW A00 = new C116945eW();

    public final C116785eE A00(String str) throws JSONException {
        if (str.length() == 0) {
            EnumC116775eD enumC116775eD = EnumC116775eD.A0K;
            C08540Fu c08540FuA0E = C05A.A0E();
            EnumC116765eC enumC116765eC = EnumC116765eC.A03;
            C24750yX.A0G(c08540FuA0E, 2);
            return new C116785eE(enumC116765eC, enumC116775eD, c08540FuA0E);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            EnumC116775eD enumC116775eDValueOf = EnumC116775eD.A0K;
            C08540Fu c08540FuA0E2 = C05A.A0E();
            EnumC116765eC enumC116765eC2 = EnumC116765eC.A03;
            C24750yX.A0G(c08540FuA0E2, 2);
            try {
                if (jSONObject.has("type")) {
                    String string = jSONObject.getString("type");
                    C24750yX.A0C(string);
                    enumC116775eDValueOf = EnumC116775eD.valueOf(string);
                }
            } catch (JSONException unused) {
            }
            C24750yX.A0G(enumC116775eDValueOf, 0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (EnumC116935eV enumC116935eV : EnumC116935eV.A00) {
                String string2 = enumC116935eV.toString();
                int i = Process.WAIT_RESULT_STOPPED;
                try {
                    if (jSONObject.has(string2)) {
                        i = jSONObject.getInt(string2);
                    }
                } catch (JSONException unused2) {
                }
                linkedHashMap.put(enumC116935eV, Integer.valueOf(i));
            }
            try {
                if (jSONObject.has("eligibleContext")) {
                    String string3 = jSONObject.getString("eligibleContext");
                    C24750yX.A0C(string3);
                    EnumC116765eC enumC116765eCA00 = AbstractC132266Ke.A00(string3);
                    if (enumC116765eCA00 != null) {
                        enumC116765eC2 = enumC116765eCA00;
                    }
                }
            } catch (JSONException unused3) {
            }
            return new C116785eE(enumC116765eC2, enumC116775eDValueOf, linkedHashMap);
        } catch (ExceptionInInitializerError | RuntimeException | JSONException unused4) {
            EnumC116775eD enumC116775eD2 = EnumC116775eD.A0K;
            C08540Fu c08540FuA0E3 = C05A.A0E();
            EnumC116765eC enumC116765eC3 = EnumC116765eC.A03;
            C24750yX.A0G(c08540FuA0E3, 2);
            return new C116785eE(enumC116765eC3, enumC116775eD2, c08540FuA0E3);
        }
    }
}
