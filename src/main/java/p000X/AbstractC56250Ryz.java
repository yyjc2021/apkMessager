package p000X;

import android.util.Base64;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Ryz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC56250Ryz {
    public String A00;
    public String A01;

    public AbstractC56250Ryz(String str) {
        StringBuilder sbA0n;
        if ("".length() == 0) {
            this.A00 = AbstractC10760Rg.A0Z("acs_storage_manager_cached_token:", str);
            sbA0n = AnonymousClass001.A0n("acs_storage_manager_server_config:");
            sbA0n.append(str);
        } else {
            this.A00 = AbstractC10760Rg.A0n("acs_storage_manager_cached_token:", str, "", ':');
            sbA0n = AnonymousClass001.A0n("acs_storage_manager_server_config:");
            sbA0n.append(str);
            sbA0n.append(':');
            sbA0n.append("");
        }
        this.A01 = sbA0n.toString();
    }

    public static final HashMap A00(AbstractC56250Ryz abstractC56250Ryz) throws JSONException {
        HashMap mapA0w = AnonymousClass001.A0w();
        String strA04 = abstractC56250Ryz.A04(abstractC56250Ryz.A01);
        if (strA04 != null && strA04.length() != 0) {
            JSONObject jSONObject = new JSONObject(strA04);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(itKeys.next());
                String string = jSONObject2.getString("server_config_id");
                int i = jSONObject2.getInt("cipher_suite");
                byte[] bArrDecode = Base64.decode(jSONObject2.getString(DevicePkeKeypairStoreImplKt.PUBLIC_KEY_JSON_KEY), 2);
                int i2 = jSONObject2.getInt("max_evals");
                int i3 = jSONObject2.getInt("max_redemptions");
                long j = jSONObject2.getLong("config_expires_on");
                long j2 = jSONObject2.getLong("token_ttl");
                C57190SiM c57190SiM = new C57190SiM();
                c57190SiM.A05 = string;
                c57190SiM.A00 = i;
                c57190SiM.A06 = bArrDecode;
                c57190SiM.A01 = i2;
                c57190SiM.A02 = i3;
                c57190SiM.A03 = j;
                c57190SiM.A04 = j2;
                mapA0w.put(string, c57190SiM);
            }
        }
        return mapA0w;
    }

    public static final HashMap A01(AbstractC56250Ryz abstractC56250Ryz) throws JSONException {
        HashMap mapA0w = AnonymousClass001.A0w();
        String strA04 = abstractC56250Ryz.A04(abstractC56250Ryz.A00);
        if (strA04 != null && strA04.length() != 0) {
            JSONObject jSONObject = new JSONObject(strA04);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                JSONObject jSONObject2 = jSONObject.getJSONObject(strA0h);
                HashMap mapA0w2 = AnonymousClass001.A0w();
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String strA0h2 = AnonymousClass001.A0h(itKeys2);
                    Object obj = jSONObject2.get(strA0h2);
                    C24750yX.A0K(obj, C18M.A00(518));
                    JSONObject jSONObject3 = (JSONObject) obj;
                    String string = jSONObject3.getString("server_config_id");
                    byte[] bArrDecode = Base64.decode(jSONObject3.getString("nonce"), 2);
                    byte[] bArrDecode2 = Base64.decode(jSONObject3.getString("shared_secret"), 2);
                    long j = jSONObject3.getLong("token_expires_on");
                    int i = jSONObject3.getInt("max_redemptions");
                    int i2 = jSONObject3.getInt("number_redemptions");
                    C57264Sjx c57264Sjx = new C57264Sjx();
                    c57264Sjx.A03 = string;
                    c57264Sjx.A04 = bArrDecode;
                    c57264Sjx.A05 = bArrDecode2;
                    c57264Sjx.A02 = j;
                    c57264Sjx.A00 = i;
                    c57264Sjx.A01 = i2;
                    mapA0w2.put(strA0h2, c57264Sjx);
                }
                mapA0w.put(strA0h, mapA0w2);
            }
        }
        return mapA0w;
    }

    public static final void A02(AbstractC56250Ryz abstractC56250Ryz, Map map) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            C57190SiM c57190SiM = (C57190SiM) entryA13.getValue();
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("server_config_id", c57190SiM.A05);
            jSONObjectA152.put("cipher_suite", c57190SiM.A00);
            jSONObjectA152.put(DevicePkeKeypairStoreImplKt.PUBLIC_KEY_JSON_KEY, Base64.encodeToString(c57190SiM.A06, 2));
            jSONObjectA152.put("max_evals", c57190SiM.A01);
            jSONObjectA152.put("max_redemptions", c57190SiM.A02);
            jSONObjectA152.put("config_expires_on", c57190SiM.A03);
            jSONObjectA152.put("token_ttl", c57190SiM.A04);
            jSONObjectA15.put(strA0j, jSONObjectA152);
        }
        abstractC56250Ryz.A07(abstractC56250Ryz.A01, C24750yX.A03(jSONObjectA15));
    }

    private final void A03(Map map) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator itA12 = AnonymousClass001.A12(map);
        int i = 0;
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Map map2 = (Map) entryA13.getValue();
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            Iterator itA0u = C18O.A0u(map2);
            while (itA0u.hasNext()) {
                C57264Sjx c57264Sjx = (C57264Sjx) itA0u.next();
                if (c57264Sjx.A00()) {
                    if (i >= 50) {
                        break;
                    }
                    i++;
                    JSONObject jSONObjectA153 = AnonymousClass001.A15();
                    jSONObjectA153.put("server_config_id", c57264Sjx.A03);
                    byte[] bArr = c57264Sjx.A04;
                    jSONObjectA153.put("nonce", Base64.encodeToString(bArr, 2));
                    jSONObjectA153.put("shared_secret", Base64.encodeToString(c57264Sjx.A05, 2));
                    jSONObjectA153.put("token_expires_on", c57264Sjx.A02);
                    jSONObjectA153.put("max_redemptions", c57264Sjx.A00);
                    jSONObjectA153.put("number_redemptions", c57264Sjx.A01);
                    jSONObjectA152.put(Base64.encodeToString(bArr, 2), jSONObjectA153);
                }
            }
            if (jSONObjectA152.length() > 0) {
                jSONObjectA15.put(strA0j, jSONObjectA152);
            }
        }
        A07(this.A00, C24750yX.A03(jSONObjectA15));
    }

    public abstract String A04(String str);

    public abstract void A05();

    public synchronized void A06(C57264Sjx c57264Sjx) {
        HashMap mapA01;
        Map map;
        try {
            mapA01 = A01(this);
            map = (Map) mapA01.get(c57264Sjx.A03);
        } catch (IllegalArgumentException | JSONException unused) {
            A05();
        }
        if (map != null) {
            map.remove(Base64.encodeToString(c57264Sjx.A04, 2));
            A03(mapA01);
        }
    }

    public abstract void A07(String str, String str2);

    public synchronized void A08(List list) {
        C24750yX.A0G(list, 0);
        try {
            HashMap mapA01 = A01(this);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C57264Sjx c57264Sjx = (C57264Sjx) it.next();
                String str = c57264Sjx.A03;
                Map mapA0w = (Map) mapA01.get(str);
                if (mapA0w == null) {
                    mapA0w = AnonymousClass001.A0w();
                    mapA01.put(str, mapA0w);
                }
                mapA0w.put(Base64.encodeToString(c57264Sjx.A04, 2), c57264Sjx);
            }
            A03(mapA01);
        } catch (IllegalArgumentException | JSONException unused) {
            A05();
        }
    }
}
