package p000X;

import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Tex, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58917Tex implements OWG {
    public String A00;
    public final /* synthetic */ C110815Ho A01;

    public C58917Tex(C110815Ho c110815Ho, String str) {
        this.A01 = c110815Ho;
        this.A00 = str;
    }

    @Override // p000X.OWG
    public void C4e(Throwable th, int i) {
        C110815Ho c110815Ho = this.A01;
        int i2 = C110815Ho.A0A;
        synchronized (c110815Ho.A08) {
            C110835Hq c110835Hq = c110815Ho.A01;
            if (c110835Hq.A01 == this) {
                AbstractC56225RyY.A1D(c110835Hq, c110815Ho);
            } else {
                c110815Ho.A03.A01("onFailure_HeaderPing", this.A00);
            }
        }
        c110815Ho.A03.A03("msisdn_fetch_failed", this.A00, th, i);
        C110815Ho.A01(c110815Ho);
        c110815Ho.A04.A00("ZeroHeaderRequestController-MsisdnFetchFailure", AbstractC56224RyX.A0k(th), th);
    }

    @Override // p000X.OWG
    public void CYA(String str, int i) throws Throwable {
        String string;
        String string2;
        long j;
        String strSubstring = str;
        C110815Ho c110815Ho = this.A01;
        int i2 = C110815Ho.A0A;
        synchronized (c110815Ho.A08) {
            C110835Hq c110835Hq = c110815Ho.A01;
            if (c110835Hq.A01 != this) {
                c110815Ho.A03.A01("onSuccess_HeaderPing", this.A00);
                return;
            }
            c110835Hq.A01 = null;
            String str2 = this.A00;
            if (str == null) {
                c110815Ho.A03.A03("msisdn_fetch_empty_response", str2, ECF.A1I("msisdn_fetch_empty_response"), i);
                AbstractC56224RyX.A0t(c110815Ho);
                return;
            }
            try {
                if (strSubstring.startsWith("for (;;);")) {
                    strSubstring = strSubstring.substring(9);
                }
                JSONObject jSONObject = new JSONObject(strSubstring);
                c110815Ho.A03.A03("msisdn_fetch_success", str2, null, i);
                C110785Hl c110785Hl = c110815Ho.A02;
                try {
                    string = jSONObject.getString("use_for_login");
                } catch (JSONException unused) {
                    string = null;
                }
                try {
                    string2 = jSONObject.getString("use_for_fos");
                } catch (JSONException unused2) {
                    string2 = null;
                }
                String string3 = "";
                try {
                    string3 = jSONObject.getString("next_cursor");
                } catch (JSONException unused3) {
                }
                C110795Hm c110795Hm = c110785Hl.A01;
                try {
                    synchronized (c110795Hm) {
                        try {
                            HashMap mapA12 = AbstractC50863Ofy.A12(AbstractC50863Ofy.A12(c110795Hm.A0E));
                            try {
                                JSONArray jSONArray = jSONObject.getJSONArray("entries");
                                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                    JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                                    long j2 = jSONObject2.getLong("created_at");
                                    String string4 = jSONObject2.getString("encrypted");
                                    String string5 = jSONObject2.getString("masked");
                                    try {
                                        try {
                                            j = jSONObject2.getLong("entry_ttl_days");
                                        } catch (JSONException e) {
                                            e = e;
                                            c110785Hl.A03.A00("ZeroHeadersStorageController-storeHPingResult-failed-to-parse-entries", e.getMessage(), e);
                                            c110785Hl.A02.A00.A02(str2, e.getMessage(), C0RG.A02, null);
                                            c110795Hm.A0C = string;
                                            c110795Hm.A0B = string2;
                                            c110795Hm.A08 = string3;
                                            C110785Hl.A02(c110785Hl);
                                            c110785Hl.A03(c110815Ho.A00.now(), true);
                                            C110815Ho.A02(c110815Ho);
                                            C110815Ho.A03(c110815Ho);
                                        }
                                    } catch (JSONException unused4) {
                                        j = 30;
                                    }
                                    C118455hk c118455hk = new C118455hk();
                                    c118455hk.A01 = j2;
                                    c118455hk.A02 = string4;
                                    c118455hk.A03 = string5;
                                    c118455hk.A00 = (int) j;
                                    mapA12.put(jSONObject2.getString("key"), c118455hk);
                                }
                                c110795Hm.A0E = mapA12;
                                C110775Hk c110775Hk = c110785Hl.A02;
                                C110725Hf c110725Hf = c110775Hk.A00;
                                Integer num = C0RG.A1O;
                                Integer num2 = C0RG.A00;
                                c110725Hf.A01(num, str2, null);
                                C110715He c110715He = c110775Hk.A01;
                                c110715He.A04("msisdn_data_stored");
                                c110715He.A01(num2);
                            } catch (JSONException e2) {
                                e = e2;
                            }
                            c110795Hm.A0C = string;
                            c110795Hm.A0B = string2;
                            c110795Hm.A08 = string3;
                            C110785Hl.A02(c110785Hl);
                            c110785Hl.A03(c110815Ho.A00.now(), true);
                            C110815Ho.A02(c110815Ho);
                            C110815Ho.A03(c110815Ho);
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (JSONException e3) {
                C110775Hk c110775Hk2 = c110815Ho.A03;
                C110725Hf c110725Hf2 = c110775Hk2.A00;
                Integer num3 = C0RG.A1G;
                Integer num4 = C0RG.A00;
                c110725Hf2.A02(str2, e3.getMessage(), num3, null);
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("error_message", e3.getMessage());
                C110715He c110715He2 = c110775Hk2.A01;
                c110715He2.A05("msisdn_data_store_parse_error", mapA0w);
                c110715He2.A00(num4);
                c110815Ho.A04.A00("ZeroHeaderRequestController-MsisdnParseError", AbstractC56224RyX.A0k(e3), e3);
                AbstractC56224RyX.A0t(c110815Ho);
                C110815Ho.A01(c110815Ho);
            }
        }
    }
}
