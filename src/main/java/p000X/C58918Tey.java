package p000X;

import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Tey, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58918Tey implements OWG {
    public String A00;
    public final /* synthetic */ C110815Ho A01;

    public C58918Tey(C110815Ho c110815Ho, String str) {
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
                c110815Ho.A03.A01("onFailure_JioHeaderPing", this.A00);
            }
        }
        c110815Ho.A04.A00("ZeroHeaderRequestController-JioMsisdnFetchFailure", AbstractC56224RyX.A0k(th), th);
    }

    @Override // p000X.OWG
    public void CYA(String str, int i) throws JSONException {
        C110815Ho c110815Ho = this.A01;
        int i2 = C110815Ho.A0A;
        synchronized (c110815Ho.A08) {
            C110835Hq c110835Hq = c110815Ho.A01;
            if (c110835Hq.A01 != this) {
                c110815Ho.A03.A01("onSuccess_JioHeaderPing", this.A00);
                return;
            }
            c110835Hq.A01 = null;
            String str2 = this.A00;
            if (str == null || i != 200) {
                c110815Ho.A03.A03("jio_header_ping_failed", str2, null, i);
                AbstractC56224RyX.A0t(c110815Ho);
                return;
            }
            C110775Hk c110775Hk = c110815Ho.A03;
            c110775Hk.A03("jio_header_ping_success", str2, null, i);
            try {
                JSONObject jSONObject = new JSONObject(str);
                C110785Hl c110785Hl = c110815Ho.A02;
                try {
                    jSONObject.getString("unique1");
                } catch (JSONException unused) {
                }
                try {
                    jSONObject.getString("unique2");
                } catch (JSONException unused2) {
                }
                try {
                    jSONObject.getString("unique3");
                } catch (JSONException unused3) {
                }
                try {
                    jSONObject.getString("unique4");
                } catch (JSONException unused4) {
                }
                try {
                    jSONObject.getString("signature1");
                } catch (JSONException unused5) {
                }
                try {
                    jSONObject.getString("signature2");
                } catch (JSONException unused6) {
                }
                try {
                    jSONObject.getString("msisdn");
                } catch (JSONException unused7) {
                }
                try {
                    jSONObject.getString("info");
                } catch (JSONException unused8) {
                }
                try {
                    jSONObject.getString("maskedPhoneNumber");
                } catch (JSONException unused9) {
                }
                c110785Hl.A01.A04 = c110785Hl.A00.now();
                C110785Hl.A02(c110785Hl);
                C110725Hf c110725Hf = c110775Hk.A00;
                Integer num = C0RG.A1O;
                Integer num2 = C0RG.A00;
                c110725Hf.A01(num, str2, "jio");
                C110715He c110715He = c110775Hk.A01;
                c110715He.A04("jio_header_data_stored");
                c110715He.A01(num2);
                c110785Hl.A03(c110815Ho.A00.now(), true);
                C110815Ho.A02(c110815Ho);
                C110815Ho.A03(c110815Ho);
            } catch (JSONException e) {
                C110725Hf c110725Hf2 = c110775Hk.A00;
                Integer num3 = C0RG.A02;
                Integer num4 = C0RG.A00;
                c110725Hf2.A02(str2, e.getMessage(), num3, null);
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("error_message", e.getMessage());
                C110715He c110715He2 = c110775Hk.A01;
                c110715He2.A05("jio_header_data_parse_error", mapA0w);
                c110715He2.A00(num4);
                c110815Ho.A04.A00("ZeroHeaderRequestController-JioMsisdnParseError", AbstractC56224RyX.A0k(e), e);
                AbstractC56224RyX.A0t(c110815Ho);
                C110815Ho.A01(c110815Ho);
            }
        }
    }
}
