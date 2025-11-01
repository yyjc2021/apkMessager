package p000X;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.http.historical.NetworkInfoMap;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.user.model.User;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class MZ3 {
    public Context A00;
    public TelephonyManager A01;
    public C4BJ A02;
    public FbDataConnectionManager A03;
    public C0NH A04;
    public C48370N0n A05;
    public InterfaceC90164Io A06;
    public String A07;

    public HashMap A00() {
        C116195dH c116195dH;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("rule_version", this.A07);
        InterfaceC90164Io interfaceC90164Io = this.A06;
        String strA0v = C18N.A0v(interfaceC90164Io, 36874089535635755L);
        if (!TextUtils.isEmpty(strA0v)) {
            mapA0w.put("configuration", strA0v.toLowerCase(Locale.getDefault()));
        }
        NetworkInfoMap networkInfoMap = this.A05.A02;
        synchronized (networkInfoMap) {
            c116195dH = networkInfoMap.A02;
        }
        long j = c116195dH != null ? c116195dH.A00 : -1L;
        FbDataConnectionManager fbDataConnectionManager = this.A03;
        double dA02 = fbDataConnectionManager.A02();
        if (j > 0) {
            AbstractC44810L6p.A1N(AbstractC93724aA.A00(1676), mapA0w, j);
        }
        if (dA02 > 0.0d) {
            mapA0w.put("connection_bandwidth", String.valueOf((int) dA02));
        }
        if (!TextUtils.isEmpty(fbDataConnectionManager.A06().name())) {
            mapA0w.put(AnonymousClass000.A00(122), AbstractC44814L6t.A0p(fbDataConnectionManager.A06()));
        }
        if (!TextUtils.isEmpty(fbDataConnectionManager.A07())) {
            mapA0w.put(AbstractC76793hO.A00(146), fbDataConnectionManager.A07().toLowerCase());
        }
        boolean zA1X = C18N.A1X(interfaceC90164Io, 36311139582479128L);
        User userAwz = this.A02.Awz();
        String str = userAwz != null ? userAwz.A1L : "";
        TelephonyManager telephonyManager = this.A01;
        String networkCountryIso = telephonyManager.getNetworkCountryIso();
        if (!zA1X ? !TextUtils.isEmpty(networkCountryIso) : TextUtils.isEmpty(str)) {
            str = networkCountryIso;
        }
        if (!TextUtils.isEmpty(str)) {
            mapA0w.put("country", str.toLowerCase());
        }
        if (!TextUtils.isEmpty(telephonyManager.getNetworkOperatorName())) {
            mapA0w.put("carrier", telephonyManager.getNetworkOperatorName().toLowerCase());
        }
        mapA0w.put(AnonymousClass000.A00(MapboxConstants.ANIMATION_DURATION_SHORT), String.valueOf(C063805w.A00(this.A00)));
        return mapA0w;
    }

    public boolean A01(String str) throws JSONException {
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            String string = jSONObjectA18.getString(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
            if (string == null || string.equals(this.A07)) {
                return true;
            }
            if (this instanceof C46236LuU) {
                C46236LuU c46236LuU = (C46236LuU) this;
                synchronized (this) {
                    try {
                        List list = c46236LuU.A00;
                        list.clear();
                        Iterator<String> itKeys = jSONObjectA18.keys();
                        while (itKeys.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(itKeys);
                            if (!strA0h.equals(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY)) {
                                try {
                                    JSONObject jSONObject = (JSONObject) jSONObjectA18.get(strA0h);
                                    C46234LuS c46234LuS = new C46234LuS(strA0h, jSONObject);
                                    c46234LuS.A00 = new C48097Mte(c46234LuS);
                                    if (jSONObject.has("max_dim")) {
                                        c46234LuS.A00.A02 = jSONObject.getInt("max_dim");
                                    }
                                    if (jSONObject.has("bitrate_kpbs")) {
                                        c46234LuS.A00.A00 = jSONObject.getInt("bitrate_kpbs");
                                    }
                                    if (jSONObject.has("fps")) {
                                        c46234LuS.A00.A01 = jSONObject.getInt("fps");
                                    }
                                    list.add(c46234LuS);
                                } catch (Exception unused) {
                                    c46236LuU.A04.DBI("media_quality_adaptive_rule_parasing", strA0h);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.A07 = string;
                return true;
            }
            C46235LuT c46235LuT = (C46235LuT) this;
            synchronized (this) {
                try {
                    List list2 = c46235LuT.A00;
                    list2.clear();
                    Iterator<String> itKeys2 = jSONObjectA18.keys();
                    while (itKeys2.hasNext()) {
                        String strA0h2 = AnonymousClass001.A0h(itKeys2);
                        if (!strA0h2.equals(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY)) {
                            try {
                                list2.add(new N0T(strA0h2, (JSONObject) jSONObjectA18.get(strA0h2)));
                            } catch (Exception unused2) {
                                c46235LuT.A04.DBI("media_quality_adaptive_rule_parasing", strA0h2);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.A07 = string;
            return true;
        } catch (JSONException e) {
            AbstractC19000nL.A04("AdaptiveQualityHelper", "Failed to parse adaptive quality rules JSON", e);
            return false;
        }
    }
}
