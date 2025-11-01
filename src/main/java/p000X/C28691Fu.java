package p000X;

import android.util.JsonReader;
import android.util.JsonToken;
import com.facebook.xanalytics.XAnalyticsAdapter;
import com.facebook.xanalytics.XAnalyticsAdapterHolder;
import com.facebook.xanalytics.XAnalyticsHolder;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Fu */
/* loaded from: classes2.dex */
public final class C28691Fu implements InterfaceC873644t {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final XAnalyticsAdapterHolder A03;

    public C28691Fu() {
        XAnalyticsAdapterHolder xAnalyticsAdapterHolder = XAnalyticsAdapterHolder.$redex_init_class;
        this.A03 = new XAnalyticsAdapterHolder(new XAnalyticsAdapter() { // from class: X.1Fw
            public C28701Fw() {
            }

            public static final void A00(C63082tI c63082tI, String str) throws IOException {
                try {
                    Charset charsetForName = Charset.forName("UTF8");
                    C24750yX.A0C(charsetForName);
                    byte[] bytes = str.getBytes(charsetForName);
                    C24750yX.A0C(bytes);
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                    try {
                        JsonReader jsonReader = new JsonReader(new InputStreamReader(byteArrayInputStream));
                        try {
                            C06T c06tA07 = c63082tI.A07();
                            C24750yX.A0C(c06tA07);
                            if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                                jsonReader.beginObject();
                                C76893hd.A01(jsonReader, c06tA07, C76893hd.A00);
                            }
                            jsonReader.close();
                            byteArrayInputStream.close();
                        } finally {
                        }
                    } finally {
                    }
                } catch (IOException unused) {
                } catch (AssertionError e) {
                    C18960nH.A08(C28691Fu.class, "AssertionError from JsonReader.peek() for : %s ", e, str);
                    throw e;
                }
            }

            @Override // com.facebook.xanalytics.XAnalyticsAdapter
            public void cleanup() {
            }

            @Override // com.facebook.xanalytics.XAnalyticsAdapter
            public void flush() {
            }

            @Override // com.facebook.xanalytics.XAnalyticsAdapter
            public String getStructureSamplingConfig(String str) throws JSONException {
                int length;
                C24750yX.A0G(str, 0);
                HashMap mapAYZ = ((C1F2) C273418w.A0D(this.A00.A01)).A03.A00.AYZ();
                String string = "";
                try {
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    Iterator itA10 = AnonymousClass001.A10(mapAYZ);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        if (AnonymousClass001.A0j(entryA13).equals(str)) {
                            jSONObjectA15.put("*", AnonymousClass001.A01(entryA13.getValue()));
                        } else if (AnonymousClass001.A0j(entryA13).startsWith(AbstractC10760Rg.A0Z(str, ":"))) {
                            int iA01 = AnonymousClass001.A01(entryA13.getValue());
                            String strSubstring = AnonymousClass001.A0j(entryA13).substring(str.length() + 1);
                            if (strSubstring.contains(":")) {
                                String[] strArrSplit = strSubstring.split(":");
                                JSONObject jSONObjectOptJSONObject = jSONObjectA15;
                                int i = 0;
                                while (true) {
                                    length = strArrSplit.length - 1;
                                    if (i >= length) {
                                        break;
                                    }
                                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optJSONObject(strArrSplit[i]) == null) {
                                        jSONObjectOptJSONObject = jSONObjectOptJSONObject.put(strArrSplit[i], AnonymousClass001.A15());
                                    }
                                    if (jSONObjectOptJSONObject != null) {
                                        jSONObjectOptJSONObject = jSONObjectOptJSONObject.optJSONObject(strArrSplit[i]);
                                    }
                                    i++;
                                }
                                if (jSONObjectOptJSONObject != null) {
                                    jSONObjectOptJSONObject.put(strArrSplit[length], iA01);
                                }
                            } else {
                                JSONObject jSONObjectOptJSONObject2 = jSONObjectA15.optJSONObject(strSubstring);
                                if (jSONObjectOptJSONObject2 == null) {
                                    jSONObjectOptJSONObject2 = AnonymousClass001.A15();
                                    jSONObjectA15.put(strSubstring, jSONObjectOptJSONObject2);
                                }
                                jSONObjectOptJSONObject2.put("*", iA01);
                            }
                        }
                    }
                    if (jSONObjectA15.length() != 0) {
                        string = jSONObjectA15.toString();
                    }
                } catch (JSONException e) {
                    AbstractC19000nL.A04("LightPrefsSamplingConfigAccessor", "Failed to build event config JSON", e);
                }
                C24750yX.A0C(string);
                return string;
            }

            @Override // com.facebook.xanalytics.XAnalyticsAdapter
            public void logCounter(String str, double d) {
                C24750yX.A0G(str, 0);
                ((C35261ff) C273418w.A0D(this.A00.A02)).A02(str, (long) d, "core_counters");
            }

            @Override // com.facebook.xanalytics.XAnalyticsAdapter
            public void logEvent(String str, String str2, String str3, boolean z, double d) throws IOException {
                C24750yX.A0G(str, 0);
                C63082tI c63082tIA02 = C1MV.A02((C1MV) this.A00.A00.A00.get(), C0RG.A00, null, str, z);
                C24750yX.A0C(c63082tIA02);
                if (c63082tIA02.A0F()) {
                    c63082tIA02.A03 = C1SA.A00(C0RG.A0Y) | c63082tIA02.A03;
                    if (str2 != null) {
                        A00(c63082tIA02, str2);
                    }
                    c63082tIA02.A09();
                }
            }

            @Override // com.facebook.xanalytics.XAnalyticsAdapter
            public void logEventBypassSampling(String str, String str2) throws IOException {
                C24750yX.A0G(str, 0);
                C1MV c1mv = (C1MV) this.A00.A00.A00.get();
                C63082tI c63082tIA01 = C1MV.A01(c1mv, c1mv.A09.D86(str), C0RG.A00, str, false);
                c63082tIA01.A03 = C1SA.A00(C0RG.A0Y) | c63082tIA01.A03;
                if (str2 != null) {
                    A00(c63082tIA01, str2);
                }
                c63082tIA01.A09();
            }

            @Override // com.facebook.xanalytics.XAnalyticsAdapter
            public boolean shouldLog(String str) {
                C24750yX.A0G(str, 0);
                return ((C1MV) this.A00.A00.A00.get()).A09.D86(str).A01();
            }

            @Override // com.facebook.xanalytics.XAnalyticsAdapter
            public void logCounter(String str, double d, String str2) {
                C24750yX.A0G(str, 0);
                C24750yX.A0G(str2, 2);
                ((C35261ff) this.A00.A02.A00.get()).A02(str, (long) d, str2);
            }
        });
        this.A00 = C273518x.A00(66303);
        this.A02 = C273518x.A00(16661);
        this.A01 = C273518x.A00(65550);
    }

    @Override // p000X.InterfaceC873644t
    public XAnalyticsHolder BP9() {
        return this.A03;
    }
}
