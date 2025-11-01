package p000X;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.3ML, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3ML {
    public final Map A00 = AnonymousClass001.A0w();

    public static C3LT A00(C3LT c3lt, String str) {
        C3ML c3ml = new C3ML();
        c3ml.A03(str);
        if (!(!c3ml.A00.isEmpty()) || c3lt == null || c3lt.A03.isEmpty()) {
            return null;
        }
        return c3ml.A02(c3lt);
    }

    public static void A01(C3ML c3ml, JSONArray jSONArray) throws JSONException, NumberFormatException {
        for (int i = 0; i < jSONArray.length(); i++) {
            String string = jSONArray.getString(i);
            if (string != null) {
                String[] strArrSplit = string.split(":", -1);
                int i2 = Integer.parseInt(strArrSplit[0]);
                String str = strArrSplit[1];
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put(-2, str);
                for (int i3 = 2; i3 < strArrSplit.length; i3 += 2) {
                    int i4 = Integer.parseInt(strArrSplit[i3]);
                    mapA0w.put(Integer.valueOf(i4), strArrSplit[i3 + 1]);
                }
                C18N.A1M(mapA0w, c3ml.A00, i2);
            }
        }
    }

    public C3LT A02(C3LT c3lt) {
        List<C78023jr> list = c3lt.A03;
        ArrayList arrayListA0r = C18O.A0r(list);
        for (C78023jr c78023jr : list) {
            if (!C3KI.A00(c78023jr.A00) || !C3KI.A01(c78023jr.A01)) {
                Map map = this.A00;
                int i = c78023jr.A03;
                Map mapA12 = C18N.A12(Integer.valueOf(i), map);
                if (mapA12 != null) {
                    String str = "";
                    String strA0c = C3KI.A00(c78023jr.A00) ? c78023jr.A00 : mapA12.containsKey(-2) ? AnonymousClass001.A0c(-2, mapA12) : "";
                    if (C3KI.A01(c78023jr.A01)) {
                        str = c78023jr.A01;
                    } else {
                        Integer numValueOf = Integer.valueOf(c78023jr.A04);
                        if (mapA12.containsKey(numValueOf)) {
                            str = (String) mapA12.get(numValueOf);
                        }
                    }
                    if (strA0c == null || str == null) {
                        C18960nH.A0E("MobileConfigIdNameMappingLoader", "failed to parse and get namedParamsMapList, name is null");
                    }
                    arrayListA0r.add(new C78023jr(strA0c, str, c78023jr.A04, c78023jr.A02, c78023jr.A05, c78023jr.A07, c78023jr.A06, c78023jr.A08, i, c78023jr.A0A, c78023jr.A0B, c78023jr.A09));
                }
            }
            arrayListA0r.add(c78023jr);
        }
        return new C3LT(arrayListA0r);
    }

    public void A03(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        File fileA0G = AnonymousClass001.A0G(str);
        if (fileA0G.isDirectory()) {
            fileA0G = new File(str, "id_name_mapping.json");
            if (!fileA0G.exists()) {
                fileA0G = AnonymousClass001.A0F(new File(str, "mobileconfig"), "id_name_mapping.json");
            }
        }
        if (!fileA0G.exists()) {
            return;
        }
        try {
            String string = fileA0G.toString();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            BufferedReader bufferedReader = new BufferedReader(new FileReader(string));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        A01(this, new JSONArray(sbA0k.toString()));
                        return;
                    } else {
                        sbA0k.append(line);
                        sbA0k.append("\n");
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            }
        } catch (IOException | NumberFormatException | JSONException e) {
            C18960nH.A0Q("MobileConfigIdNameMappingLoader", e, "loadIdNameMappingFile failed");
        }
    }

    public void A04(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("id_to_names");
            if (jSONArrayOptJSONArray != null) {
                A01(this, jSONArrayOptJSONArray);
            }
        } catch (NumberFormatException | JSONException e) {
            C18960nH.A0Q("MobileConfigIdNameMappingLoader", e, "loadJsonResponseObject failed");
        }
    }
}
