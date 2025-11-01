package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5Hl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110785Hl {
    public final InterfaceC17960lN A00;
    public final C110795Hm A01;
    public final C110775Hk A02;
    public final C5Hb A03;
    public final C5Hc A04;
    public final String A05 = getClass().getSimpleName();

    public C110785Hl(InterfaceC17960lN interfaceC17960lN, C110775Hk c110775Hk, C5Hb c5Hb, C5Hc c5Hc) throws JSONException {
        String string;
        String string2;
        String string3;
        String string4;
        HashMap mapA0w;
        String string5;
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        C110795Hm c110795Hm;
        long j;
        this.A00 = interfaceC17960lN;
        this.A04 = c5Hc;
        this.A03 = c5Hb;
        this.A02 = c110775Hk;
        String string6 = null;
        String strBGI = ((FbSharedPreferences) c5Hc.A00.get()).BGI(C5Hc.A02, null);
        if (strBGI != null) {
            try {
                JSONObject jSONObject = new JSONObject(strBGI);
                try {
                    string = jSONObject.getString("cursor");
                } catch (JSONException unused) {
                    string = null;
                }
                long j2 = jSONObject.getLong("cooldownOnSuccess");
                long j3 = jSONObject.getLong("cooldownOnFailure");
                long j4 = jSONObject.getLong("lastRunAt");
                boolean z4 = jSONObject.getBoolean("wasLastRunSuccessful");
                try {
                    string2 = jSONObject.getString("useForLoginKey");
                } catch (JSONException unused2) {
                    string2 = null;
                }
                try {
                    string3 = jSONObject.getString("useForFOSKey");
                } catch (JSONException unused3) {
                    string3 = null;
                }
                try {
                    string4 = jSONObject.getString("headwindStorageKey");
                } catch (JSONException unused4) {
                    string4 = null;
                }
                try {
                    string6 = jSONObject.getString("transparencyDesign");
                } catch (JSONException unused5) {
                }
                int i2 = jSONObject.getInt("transparencyContentType");
                try {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("transparencyContent");
                    mapA0w = AnonymousClass001.A0w();
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(itKeys);
                        mapA0w.put(strA0h, jSONObject2.getString(strA0h));
                    }
                } catch (JSONException unused6) {
                    mapA0w = AnonymousClass001.A0w();
                }
                JSONArray jSONArray = jSONObject.getJSONArray("entries");
                HashMap map = new HashMap();
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                    String string7 = jSONObject3.getString("key");
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("entryData");
                    long j5 = jSONObject4.getLong("createdAt");
                    String string8 = jSONObject4.getString("encrypted");
                    String string9 = jSONObject4.getString("masked");
                    try {
                        j = jSONObject4.getLong("entryTtlDays");
                    } catch (JSONException unused7) {
                        j = 30;
                    }
                    int i4 = (int) j;
                    C118455hk c118455hk = new C118455hk();
                    c118455hk.A01 = j5;
                    c118455hk.A02 = string8;
                    c118455hk.A03 = string9;
                    c118455hk.A00 = i4;
                    map.put(string7, c118455hk);
                }
                try {
                    string5 = jSONObject.getString("carrierName");
                } catch (JSONException unused8) {
                    string5 = null;
                }
                try {
                    z = jSONObject.getBoolean("consentRequired");
                } catch (JSONException unused9) {
                    z = false;
                }
                try {
                    z2 = jSONObject.getBoolean("userSignalRequired");
                } catch (JSONException unused10) {
                    z2 = false;
                }
                try {
                    i = jSONObject.getInt("carrierID");
                } catch (JSONException unused11) {
                    i = 0;
                }
                C110805Hn c110805HnA00 = C110795Hm.A00(jSONObject.getJSONObject("clientHeaderParams"));
                try {
                    z3 = jSONObject.getBoolean("useServerOptinState");
                } catch (JSONException unused12) {
                    z3 = false;
                }
                JSONArray jSONArray2 = jSONObject.getJSONArray("enabledUseCases");
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < jSONArray2.length(); i5++) {
                    arrayList.add(jSONArray2.getString(i5));
                }
                c110795Hm = new C110795Hm();
                c110795Hm.A08 = string;
                c110795Hm.A03 = j2;
                c110795Hm.A02 = j3;
                c110795Hm.A05 = j4;
                c110795Hm.A0J = z4;
                c110795Hm.A0C = string2;
                c110795Hm.A0B = string3;
                c110795Hm.A09 = string4;
                c110795Hm.A0E = map;
                c110795Hm.A0A = string6;
                c110795Hm.A01 = i2;
                c110795Hm.A0F = mapA0w;
                c110795Hm.A07 = string5;
                c110795Hm.A0G = z;
                c110795Hm.A0I = z2;
                c110795Hm.A00 = i;
                c110795Hm.A06 = c110805HnA00;
                c110795Hm.A0H = z3;
                c110795Hm.A0D = arrayList;
            } catch (JSONException e) {
                this.A03.A00("ZeroHeadersStorageController-CacheDeserializeError", e.getMessage(), e);
            }
        } else {
            c110795Hm = new C110795Hm();
        }
        this.A01 = c110795Hm;
    }

    public static C118455hk A00(C110785Hl c110785Hl, String str) {
        if (str != null) {
            C118455hk c118455hk = (C118455hk) new HashMap(c110785Hl.A01.A0E).get(str);
            if (c118455hk != null) {
                return c118455hk;
            }
            C5Hb c5Hb = c110785Hl.A03;
            C18N.A0I(c5Hb.A00).DBI(c110785Hl.A05, "getFOSHeadersEntry-key-not-found-in-entry-list");
        }
        return null;
    }

    public static void A01(C118455hk c118455hk, C110785Hl c110785Hl, String str, String str2) {
        C110775Hk c110775Hk = c110785Hl.A02;
        if (c118455hk == null) {
            c110775Hk.A00.A01(C0RG.A0B, null, AbstractC10760Rg.A0x("entry_type: ", str, " | consumer: ", str2));
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("consumer", str2);
            mapA0w.put("entry_type", str);
            C110715He c110715He = c110775Hk.A01;
            Integer num = C0RG.A01;
            c110715He.A02(num);
            c110715He.A03(num, "msisdn_entry_not_available", mapA0w);
            c110715He.A00(num);
            return;
        }
        c110775Hk.A00.A01(C0RG.A0A, null, AbstractC10760Rg.A0x("entry_type: ", str, " | consumer: ", str2));
        HashMap mapA0w2 = AnonymousClass001.A0w();
        mapA0w2.put("consumer", str2);
        mapA0w2.put("entry_type", str);
        C110715He c110715He2 = c110775Hk.A01;
        Integer num2 = C0RG.A01;
        c110715He2.A02(num2);
        c110715He2.A03(num2, "msisdn_entry_read", mapA0w2);
        c110715He2.A01(num2);
    }

    public static void A02(C110785Hl c110785Hl) throws JSONException {
        try {
            C110795Hm c110795Hm = c110785Hl.A01;
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("cooldownOnSuccess", c110795Hm.A03);
            jSONObjectA15.put("cooldownOnFailure", c110795Hm.A02);
            jSONObjectA15.put("cursor", c110795Hm.A08);
            jSONObjectA15.put("lastRunAt", c110795Hm.A05);
            jSONObjectA15.put("wasLastRunSuccessful", c110795Hm.A0J);
            jSONObjectA15.put("useForLoginKey", c110795Hm.A0C);
            jSONObjectA15.put("useForFOSKey", c110795Hm.A0B);
            jSONObjectA15.put("headwindStorageKey", c110795Hm.A09);
            JSONArray jSONArray = new JSONArray();
            Iterator itA12 = AnonymousClass001.A12(c110795Hm.A0E);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                jSONObjectA152.put("key", entryA13.getKey());
                C118455hk c118455hk = (C118455hk) entryA13.getValue();
                JSONObject jSONObjectA153 = AnonymousClass001.A15();
                jSONObjectA153.put("createdAt", c118455hk.A01);
                jSONObjectA153.put("encrypted", c118455hk.A02);
                jSONObjectA153.put("masked", c118455hk.A03);
                jSONObjectA153.put("entryTtlDays", c118455hk.A00);
                jSONObjectA152.put("entryData", jSONObjectA153);
                jSONArray.put(jSONObjectA152);
            }
            jSONObjectA15.put("entries", jSONArray);
            jSONObjectA15.put("transparencyDesign", c110795Hm.A0A);
            jSONObjectA15.put("transparencyContentType", c110795Hm.A01);
            jSONObjectA15.put("transparencyContent", new JSONObject(c110795Hm.A0F));
            jSONObjectA15.put("carrierName", c110795Hm.A07);
            jSONObjectA15.put("consentRequired", c110795Hm.A0G);
            jSONObjectA15.put("userSignalRequired", c110795Hm.A0I);
            jSONObjectA15.put("carrierID", c110795Hm.A00);
            C110805Hn c110805Hn = c110795Hm.A06;
            JSONObject jSONObjectA154 = AnonymousClass001.A15();
            try {
                jSONObjectA154.put("is_jio_headers_enabled", c110805Hn.A04);
                jSONObjectA154.put("header_request_api", c110805Hn.A03);
                jSONObjectA154.put("api_key", c110805Hn.A00);
                jSONObjectA154.put("msisdn_cached_time", c110805Hn.A01);
                jSONObjectA154.put("encrypted_device_id", c110805Hn.A02);
            } catch (JSONException unused) {
            }
            jSONObjectA15.put("clientHeaderParams", jSONObjectA154);
            jSONObjectA15.put("useServerOptinState", c110795Hm.A0H);
            jSONObjectA15.put("enabledUseCases", new JSONArray((Collection) c110795Hm.A0D));
            String string = jSONObjectA15.toString();
            C48c c48cA0V = C18P.A0V(c110785Hl.A04.A00);
            c48cA0V.CkF(C5Hc.A02, string);
            c48cA0V.commit();
        } catch (JSONException e) {
            c110785Hl.A03.A00("ZeroHeadersStorageController-CacheSerializeError", e.getMessage(), e);
        }
    }

    public void A03(long j, boolean z) {
        C110795Hm c110795Hm = this.A01;
        synchronized (c110795Hm) {
            c110795Hm.A0J = z;
            c110795Hm.A05 = j;
            A02(this);
        }
    }

    public boolean A04() {
        boolean zA1S;
        C110795Hm c110795Hm = this.A01;
        synchronized (c110795Hm) {
            zA1S = false;
            if (c110795Hm.A06.A01 != null) {
                long j = Integer.parseInt(r1) * 86400;
                long j2 = c110795Hm.A04;
                if (j != 0 && j2 != 0) {
                    zA1S = AbstractC93754aD.A1S(((this.A00.now() - j2) > (j * 1000) ? 1 : ((this.A00.now() - j2) == (j * 1000) ? 0 : -1)));
                }
            }
        }
        return zA1S;
    }
}
