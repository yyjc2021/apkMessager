package p000X;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.facebook.http.interfaces.RequestPriority;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NFS {
    public C47753Mnc A01;
    public final C0M4 A09 = C271918d.A00(16418);
    public final C0M4 A0A = C271918d.A00(16396);
    public final C0M4 A08 = C271818c.A00(16900);
    public final C0M4 A05 = C271818c.A00(132704);
    public final HashMap A06 = AnonymousClass001.A0w();
    public final HashSet A07 = AnonymousClass001.A0x();
    public Integer A02 = C0RG.A00;
    public String A03 = "";
    public int A00 = 0;
    public String A04 = "";

    /* JADX WARN: Code restructure failed: missing block: B:63:0x017e, code lost:
    
        r0 = p000X.C0RG.A0j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0181, code lost:
    
        r0 = p000X.C0RG.A0j;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(NFS nfs, Integer num, String str, String str2, String str3, HashMap map, int i, boolean z) {
        JSONObject jSONObject;
        C0M4 c0m4;
        NLV nlvA0M;
        String str4;
        Integer num2;
        C50268OJf c50268OJf = new C50268OJf(nfs);
        HttpPost httpPost = new HttpPost(str2);
        httpPost.addHeader("content-type", AbstractC76793hO.A00(5));
        int iIntValue = num.intValue();
        httpPost.addHeader("X-Hub-Signature", AbstractC10760Rg.A0k(iIntValue != 0 ? "user_action" : "direct_send", ":", str3));
        httpPost.setEntity(new ByteArrayEntity(str.getBytes(Charset.forName("UTF-8"))));
        C2q2 c2q2A00 = C61402qR.A00("pii_http_request", c50268OJf, httpPost);
        c2q2A00.A07 = RequestPriority.INTERACTIVE;
        c2q2A00.A04 = 15000L;
        try {
            try {
                jSONObject = (JSONObject) ((C60192oE) nfs.A08.get()).A01(c2q2A00.A00());
                if (iIntValue == 0) {
                    c0m4 = nfs.A05;
                    nlvA0M = AbstractC44810L6p.A0M(c0m4);
                    str4 = "pii_user_data_sent";
                } else if (iIntValue != 1) {
                    c0m4 = nfs.A05;
                    nlvA0M = AbstractC44810L6p.A0M(c0m4);
                    str4 = "pii_user_action_close_form_sent";
                } else {
                    c0m4 = nfs.A05;
                    nlvA0M = AbstractC44810L6p.A0M(c0m4);
                    str4 = "pii_user_action_open_form_sent";
                }
                nlvA0M.A02(str4, null);
            } catch (Throwable th) {
                if (!z) {
                    AbstractC93734aB.A0I(nfs.A0A).post(new O8C(nfs));
                }
                throw th;
            }
        } catch (IOException e) {
            NLV.A01(nfs.A05, e);
            if (z) {
                return;
            }
        }
        if (z) {
            return;
        }
        if (jSONObject == null) {
            nfs.A02 = C0RG.A0Y;
        } else {
            try {
                nfs.A04 = jSONObject.getString("status");
                NLV nlvA0M2 = AbstractC44810L6p.A0M(c0m4);
                String str5 = nfs.A04;
                nlvA0M2.A05 = str5;
                if (str5.contentEquals("success") || nfs.A04.contentEquals(AnonymousClass000.A00(256))) {
                    nfs.A02 = C0RG.A00;
                } else if (nfs.A04.contentEquals("error")) {
                    try {
                        if (!TextUtils.isEmpty(jSONObject.getString("description"))) {
                            nfs.A02 = C0RG.A0N;
                            nfs.A03 = jSONObject.getString("description");
                        }
                    } catch (JSONException unused) {
                        if (map != null) {
                            try {
                                JSONArray jSONArray = jSONObject.getJSONArray("errors");
                                HashMap map2 = nfs.A06;
                                map2.clear();
                                HashSet hashSet = nfs.A07;
                                hashSet.clear();
                                int i2 = 0;
                                loop0: while (true) {
                                    if (i2 >= jSONArray.length()) {
                                        num2 = C0RG.A01;
                                        break;
                                    }
                                    JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                                    int i3 = jSONObject2.getInt("screen_id");
                                    if (i3 < 0 || i3 >= i) {
                                        break;
                                    }
                                    AnonymousClass001.A1J(hashSet, i3);
                                    JSONObject jSONObject3 = jSONObject2.getJSONObject("questions");
                                    Iterator<String> itKeys = jSONObject3.keys();
                                    while (itKeys.hasNext()) {
                                        String strA0h = AnonymousClass001.A0h(itKeys);
                                        HashMap map3 = (HashMap) map.get(strA0h);
                                        Object obj = jSONObject3.get(strA0h);
                                        if (map3 == null) {
                                            num2 = C0RG.A0j;
                                            break loop0;
                                        }
                                        if (obj instanceof String) {
                                            if (map3.get("type") == null || !AbstractC93734aB.A17("type", map3).contentEquals("text")) {
                                                break loop0;
                                            } else {
                                                map2.put(strA0h, obj);
                                            }
                                        } else if (obj instanceof JSONObject) {
                                            JSONObject jSONObject4 = (JSONObject) obj;
                                            HashMap mapA0w = AnonymousClass001.A0w();
                                            Iterator<String> itKeys2 = jSONObject4.keys();
                                            while (itKeys2.hasNext()) {
                                                String strA0h2 = AnonymousClass001.A0h(itKeys2);
                                                if (!map3.containsKey(strA0h2)) {
                                                    num2 = C0RG.A0j;
                                                    break loop0;
                                                }
                                                AbstractC93744aC.A1M(jSONObject4.get(strA0h2), strA0h2, mapA0w);
                                            }
                                            map2.put(strA0h, mapA0w);
                                        } else {
                                            continue;
                                        }
                                    }
                                    i2++;
                                }
                            } catch (JSONException e2) {
                                NLV.A01(c0m4, e2);
                                num2 = C0RG.A0Y;
                            }
                            nfs.A02 = num2;
                        }
                    }
                } else {
                    nfs.A02 = C0RG.A0j;
                }
            } catch (JSONException e3) {
                nfs.A02 = C0RG.A0Y;
                NLV.A01(c0m4, e3);
            }
        }
        AbstractC44810L6p.A0M(c0m4).A02("pii_business_response_handle_success", null);
        AbstractC93734aB.A0I(nfs.A0A).post(new O8C(nfs));
    }

    public void A01(Bundle bundle, Integer num, String str, String str2, String str3, boolean z) {
        ((Handler) this.A09.get()).post(new RunnableC50187OFv(bundle, this, num, str, str2, str3, z));
    }
}
