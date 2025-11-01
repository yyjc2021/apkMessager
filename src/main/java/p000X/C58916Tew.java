package p000X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.inject.FbInjector;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Tew, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58916Tew implements OWG {
    public String A00;
    public final /* synthetic */ C110815Ho A01;

    public C58916Tew(C110815Ho c110815Ho, String str) {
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
                c110815Ho.A03.A01("onFailure_ConfigFetch", this.A00);
            }
        }
        c110815Ho.A03.A02(null, "config_fetch_failed", this.A00, th, i);
        C110815Ho.A01(c110815Ho);
        c110815Ho.A04.A00("ZeroHeaderRequestController-HeadersConfigFetchFailure", AbstractC56224RyX.A0k(th), th);
        C110815Ho.A03(c110815Ho);
    }

    /* JADX WARN: Removed duplicated region for block: B:265:0x03f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.OWG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CYA(String str, int i) throws JSONException {
        long j;
        long j2;
        String string;
        boolean z;
        boolean z2;
        ArrayList arrayListA0t;
        String string2;
        String string3;
        String string4;
        int i2;
        String string5;
        boolean z3;
        boolean z4;
        String string6;
        int i3;
        HashMap mapA0w;
        C110805Hn c110805Hn;
        boolean z5;
        Boolean boolValueOf;
        ArrayList arrayListA0t2;
        HashSet hashSet;
        int i4;
        C110805Hn c110805Hn2;
        C110805Hn c110805Hn3;
        C110805Hn c110805Hn4;
        Executor executor;
        Runnable runnableC59687TvY;
        String str2;
        C110815Ho c110815Ho = this.A01;
        int i5 = C110815Ho.A0A;
        Object obj = c110815Ho.A08;
        synchronized (obj) {
            C110835Hq c110835Hq = c110815Ho.A01;
            if (c110835Hq.A01 != this) {
                c110815Ho.A03.A01("onSuccess_ConfigFetch", this.A00);
                return;
            }
            c110835Hq.A01 = null;
            String str3 = this.A00;
            if (str == null) {
                c110815Ho.A03.A02(null, "config_fetch_empty", str3, ECF.A1I("config_fetch_empty"), i);
                AbstractC56224RyX.A0t(c110815Ho);
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    C110785Hl c110785Hl = c110815Ho.A02;
                    try {
                        j = jSONObject.getLong("cooldown_on_success");
                    } catch (JSONException unused) {
                        j = 60;
                    }
                    try {
                        j2 = jSONObject.getLong("cooldown_on_failure");
                    } catch (JSONException unused2) {
                        j2 = 60;
                    }
                    String string7 = "";
                    try {
                        string = jSONObject.getString("next_cursor");
                    } catch (JSONException unused3) {
                        string = "";
                    }
                    try {
                        z = jSONObject.getBoolean("clear");
                    } catch (JSONException unused4) {
                        z = false;
                    }
                    try {
                        z2 = jSONObject.getBoolean("use_server_optin_state");
                    } catch (JSONException unused5) {
                        z2 = false;
                    }
                    try {
                        JSONArray jSONArray = jSONObject.getJSONArray("remove_keys");
                        arrayListA0t = AnonymousClass001.A0t();
                        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                            arrayListA0t.add(jSONArray.getString(i6));
                        }
                    } catch (JSONException unused6) {
                        arrayListA0t = null;
                    }
                    try {
                        string2 = jSONObject.getString("use_for_login");
                    } catch (JSONException unused7) {
                        string2 = null;
                    }
                    try {
                        string3 = jSONObject.getString("use_for_fos");
                    } catch (JSONException unused8) {
                        string3 = null;
                    }
                    try {
                        string4 = jSONObject.getString("headwind_storage");
                    } catch (JSONException unused9) {
                        string4 = null;
                    }
                    try {
                        i2 = jSONObject.getInt("transparency_content_type");
                    } catch (JSONException unused10) {
                        i2 = 1;
                    }
                    try {
                        string5 = jSONObject.getString("transparency_design");
                    } catch (JSONException unused11) {
                        string5 = null;
                    }
                    try {
                        z3 = jSONObject.getBoolean("consent_required");
                    } catch (JSONException unused12) {
                        z3 = false;
                    }
                    try {
                        z4 = jSONObject.getBoolean("user_signal_required");
                    } catch (JSONException unused13) {
                        z4 = false;
                    }
                    try {
                        string6 = jSONObject.getString("carrier_name");
                    } catch (JSONException unused14) {
                        string6 = null;
                    }
                    try {
                        i3 = jSONObject.getInt("carrier_id");
                    } catch (JSONException unused15) {
                        i3 = 0;
                    }
                    try {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("transparency_content");
                        mapA0w = AnonymousClass001.A0w();
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(itKeys);
                            mapA0w.put(strA0h, jSONObject2.getString(strA0h));
                        }
                    } catch (JSONException unused16) {
                        mapA0w = AnonymousClass001.A0w();
                    }
                    try {
                        c110805Hn = C110795Hm.A00(jSONObject.getJSONObject("client_header_params"));
                    } catch (JSONException unused17) {
                        c110805Hn = new C110805Hn();
                    }
                    String strA00 = AbstractC93724aA.A00(378);
                    if (jSONObject.isNull(strA00)) {
                        boolValueOf = null;
                    } else {
                        try {
                            z5 = jSONObject.getBoolean(strA00);
                        } catch (JSONException unused18) {
                            z5 = false;
                        }
                        boolValueOf = Boolean.valueOf(z5);
                    }
                    try {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("enabled_use_cases");
                        arrayListA0t2 = AnonymousClass001.A0t();
                        for (int i7 = 0; i7 < jSONArray2.length(); i7++) {
                            arrayListA0t2.add(jSONArray2.getString(i7));
                        }
                    } catch (JSONException unused19) {
                        arrayListA0t2 = null;
                    }
                    C110795Hm c110795Hm = c110785Hl.A01;
                    synchronized (c110795Hm) {
                        c110795Hm.A03 = j;
                        c110795Hm.A02 = j2;
                        c110795Hm.A08 = string;
                        c110795Hm.A0C = string2;
                        c110795Hm.A0B = string3;
                        c110795Hm.A09 = string4;
                        c110795Hm.A01 = i2;
                        c110795Hm.A0A = string5;
                        c110795Hm.A0F = mapA0w;
                        c110795Hm.A07 = string6;
                        c110795Hm.A0G = z3;
                        c110795Hm.A0I = z4;
                        c110795Hm.A00 = i3;
                        c110795Hm.A06 = c110805Hn;
                        c110795Hm.A0H = z2;
                        if (z) {
                            c110795Hm.A0E = AnonymousClass001.A0w();
                        } else if (arrayListA0t != null) {
                            new HashMap(c110795Hm.A0E);
                            HashMap mapA12 = AbstractC50863Ofy.A12(AbstractC50863Ofy.A12(c110795Hm.A0E));
                            mapA12.keySet().removeAll(arrayListA0t);
                            c110795Hm.A0E = mapA12;
                        }
                        if (!c110805Hn.A04 && c110785Hl.A04()) {
                            c110795Hm.A04 = 0L;
                        }
                        if (boolValueOf != null) {
                            C18N.A1I(C18P.A0V(c110785Hl.A04.A00), JK7.A0A, boolValueOf.booleanValue());
                        }
                        if (arrayListA0t2 != null) {
                            c110795Hm.A0D = arrayListA0t2;
                        }
                        C110785Hl.A02(c110785Hl);
                    }
                    C110775Hk c110775Hk = c110815Ho.A03;
                    c110775Hk.A02(str, "config_fetch_success", str3, null, i);
                    HashSet hashSet2 = c110815Ho.A09;
                    synchronized (hashSet2) {
                        hashSet = new HashSet(hashSet2);
                    }
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((C47990Mrf) it.next()).A00.A00();
                    }
                    synchronized (c110795Hm) {
                        i4 = c110795Hm.A00;
                    }
                    if (i4 > 0) {
                        try {
                            String string8 = jSONObject.getString("headwind_program");
                            String string9 = jSONObject.getString("headwind_storage");
                            if (!TextUtils.isEmpty(string8)) {
                                if (!TextUtils.isEmpty(string9)) {
                                    C110725Hf c110725Hf = c110775Hk.A00;
                                    Integer num = C0RG.A03;
                                    Integer num2 = C0RG.A00;
                                    c110725Hf.A01(num, str3, null);
                                    C110715He c110715He = c110775Hk.A01;
                                    c110715He.A04("headwind_program_received");
                                    synchronized (obj) {
                                        if (C110815Ho.A05(c110815Ho)) {
                                            c110775Hk.A01("otherProgramRunning_notStarting", str3);
                                        } else {
                                            try {
                                                String strOptString = jSONObject.optString("headwind_action", "ping");
                                                String string10 = jSONObject.getString("headwind_program");
                                                String string11 = jSONObject.getString("headwind_storage");
                                                boolean z6 = jSONObject.getBoolean("headwind_immediate");
                                                if (!z6) {
                                                    C110815Ho.A0A = 0;
                                                }
                                                String strA002 = C110815Ho.A00(c110815Ho);
                                                Preconditions.checkNotNull(strOptString);
                                                if (!strOptString.equals("ping") || strA002 == null) {
                                                    c110835Hq.A00 = c110815Ho.A00.now();
                                                    C58919Tez c58919Tez = new C58919Tez(c110815Ho, str3, z6);
                                                    c110835Hq.A01 = c58919Tez;
                                                    c110725Hf.A01(C0RG.A06, str3, null);
                                                    HashMap mapA0w2 = AnonymousClass001.A0w();
                                                    mapA0w2.put("ping_type", "headwind");
                                                    mapA0w2.put("storage_key", string11);
                                                    mapA0w2.put("immediate", String.valueOf(z6));
                                                    c110715He.A05("msisdn_fetch_started", mapA0w2);
                                                    C110745Hh c110745Hh = c110815Ho.A06;
                                                    C1E6.A0C(c110745Hh.A03, new L9u(c58919Tez, c110745Hh, 12), AbstractC93754aD.A0P(c110745Hh.A01, AbstractC93754aD.A0N(FbInjector.A00())).A01(string10, string11));
                                                } else {
                                                    c110725Hf.A01(C0RG.A05, str3, strA002);
                                                    c110715He.A04("msisdn_ping_not_allowed");
                                                    c110715He.A00(num2);
                                                }
                                            } catch (JSONException e) {
                                                c110775Hk.A04(str3, null, e, true, true);
                                            } catch (Exception e2) {
                                                c110775Hk.A04(str3, null, e2, true, true);
                                            }
                                        }
                                    }
                                    return;
                                }
                            }
                        } catch (Exception e3) {
                            c110775Hk.A04(str3, null, e3, false, false);
                        }
                        synchronized (c110795Hm) {
                            c110805Hn2 = c110795Hm.A06;
                        }
                        synchronized (obj) {
                            if (C110815Ho.A05(c110815Ho)) {
                                c110775Hk.A01("sendPing", str3);
                            } else {
                                String strA003 = C110815Ho.A00(c110815Ho);
                                if (strA003 != null) {
                                    C110725Hf c110725Hf2 = c110775Hk.A00;
                                    Integer num3 = C0RG.A0j;
                                    Integer num4 = C0RG.A00;
                                    c110725Hf2.A01(num3, str3, strA003);
                                    C110715He c110715He2 = c110775Hk.A01;
                                    c110715He2.A04("msisdn_ping_not_allowed");
                                    c110715He2.A00(num4);
                                } else {
                                    try {
                                        string7 = jSONObject.getString(TraceFieldType.Uri);
                                    } catch (Exception unused20) {
                                    }
                                    synchronized (c110795Hm) {
                                        try {
                                            c110805Hn3 = c110795Hm.A06;
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    if (c110805Hn3.A04) {
                                        c110835Hq.A00 = c110815Ho.A00.now();
                                        synchronized (c110795Hm) {
                                            try {
                                                c110805Hn4 = c110795Hm.A06;
                                            } finally {
                                            }
                                        }
                                        if (!c110805Hn4.A04) {
                                            c110775Hk.A00.A01(C0RG.A0u, str3, null);
                                            HashMap mapA0w3 = AnonymousClass001.A0w();
                                            mapA0w3.put("ping_type", "hping");
                                            c110775Hk.A01.A05("msisdn_fetch_started", mapA0w3);
                                            c110835Hq.A01 = new C58917Tex(c110815Ho, str3);
                                            C110745Hh c110745Hh2 = c110815Ho.A06;
                                            boolean zA00 = c110815Ho.A05.A00();
                                            OWG owg = c110835Hq.A01;
                                            executor = (Executor) c110745Hh2.A03.get();
                                            runnableC59687TvY = new RunnableC59727TwO(owg, c110745Hh2, string7, str3, zA00);
                                        } else if (c110785Hl.A04()) {
                                            C110725Hf c110725Hf3 = c110775Hk.A00;
                                            Integer num5 = C0RG.A0j;
                                            Integer num6 = C0RG.A00;
                                            c110725Hf3.A01(num5, str3, "jio_valid_cache");
                                            C110715He c110715He3 = c110775Hk.A01;
                                            c110715He3.A04("jio_header_ping_aborted_valid_cache");
                                            c110715He3.A01(num6);
                                            C110815Ho.A03(c110815Ho);
                                        } else {
                                            c110775Hk.A00.A01(C0RG.A0u, str3, "jio_ping_start");
                                            HashMap mapA0w4 = AnonymousClass001.A0w();
                                            mapA0w4.put("ping_type", "jio");
                                            c110775Hk.A01.A05("msisdn_fetch_started", mapA0w4);
                                            C58918Tey c58918Tey = new C58918Tey(c110815Ho, str3);
                                            c110835Hq.A01 = c58918Tey;
                                            C110745Hh c110745Hh3 = c110815Ho.A06;
                                            executor = (Executor) c110745Hh3.A03.get();
                                            runnableC59687TvY = new RunnableC59687TvY(c110805Hn2, c58918Tey, c110745Hh3);
                                        }
                                        executor.execute(runnableC59687TvY);
                                    } else if (TextUtils.isEmpty(string7)) {
                                        C110725Hf c110725Hf4 = c110775Hk.A00;
                                        Integer num7 = C0RG.A0j;
                                        Integer num8 = C0RG.A00;
                                        c110725Hf4.A01(num7, str3, "empty_uri");
                                        C110715He c110715He4 = c110775Hk.A01;
                                        c110715He4.A04("headers_config_empty_uri");
                                        c110715He4.A01(num8);
                                        c110785Hl.A03(c110815Ho.A00.now(), true);
                                        C110815Ho.A03(c110815Ho);
                                    } else {
                                        Uri.Builder builderBuildUpon = C0C4.A05(string7).buildUpon();
                                        synchronized (c110795Hm) {
                                            try {
                                                str2 = c110795Hm.A08;
                                            } finally {
                                            }
                                        }
                                        if (str2 != null) {
                                            builderBuildUpon.appendQueryParameter("c", str2);
                                        }
                                        C110705Hd c110705Hd = c110815Ho.A05;
                                        HashMap mapA0w5 = AnonymousClass001.A0w();
                                        C40920JXz c40920JXz = (C40920JXz) c110705Hd.A03.get();
                                        ((C110765Hj) c110705Hd.A0A.get()).A03();
                                        mapA0w5.put("hc", String.valueOf(C18N.A0Q(c40920JXz.A00).Atr(JK7.A0B, AbstractC57465Snv.A00(C0RG.A00))));
                                        mapA0w5.put("ni", AbstractC36438HSt.A0v(c110705Hd.A0B));
                                        Iterator itA10 = AnonymousClass001.A10(mapA0w5);
                                        while (itA10.hasNext()) {
                                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                            builderBuildUpon.appendQueryParameter(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                                        }
                                        string7 = builderBuildUpon.toString();
                                        c110835Hq.A00 = c110815Ho.A00.now();
                                        synchronized (c110795Hm) {
                                        }
                                    }
                                }
                            }
                        }
                        return;
                    }
                    C110725Hf c110725Hf5 = c110775Hk.A00;
                    Integer num9 = C0RG.A0j;
                    Integer num10 = C0RG.A00;
                    c110725Hf5.A01(num9, str3, "ineligible_carrier");
                    C110715He c110715He5 = c110775Hk.A01;
                    c110715He5.A04("headers_ineligible_carrier");
                    c110715He5.A01(num10);
                } catch (JSONException e4) {
                    c110815Ho.A04.A00("ZeroHeadersStorageController-FailedDeserializingHeadersConfig", AbstractC56224RyX.A0k(e4), e4);
                    C110775Hk c110775Hk2 = c110815Ho.A03;
                    C110725Hf c110725Hf6 = c110775Hk2.A00;
                    Integer num11 = C0RG.A0Y;
                    Integer num12 = C0RG.A00;
                    c110725Hf6.A02(str3, e4.getMessage(), num11, null);
                    HashMap mapA0w6 = AnonymousClass001.A0w();
                    mapA0w6.put(AbstractC93724aA.A00(1523), str);
                    mapA0w6.put("error_message", e4.getMessage());
                    C110715He c110715He6 = c110775Hk2.A01;
                    c110715He6.A05("config_fetch_parse_error", mapA0w6);
                    c110715He6.A00(num12);
                    AbstractC56224RyX.A0t(c110815Ho);
                    return;
                }
            }
            C110815Ho.A03(c110815Ho);
        }
    }
}
