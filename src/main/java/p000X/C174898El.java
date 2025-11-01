package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.8El, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174898El {
    public static final C174908Em A0A = new C174908Em();
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;

    public C174898El(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
        this.A08 = C273518x.A00(65727);
        this.A07 = C273518x.A00(66303);
        this.A09 = C273518x.A00(68522);
    }

    public void A00(String str, String str2) {
        JSONObject jSONObjectA18;
        C24750yX.A0G(str, 0);
        if (this.A06) {
            return;
        }
        if (str2 != null) {
            try {
                jSONObjectA18 = C18N.A18(str2);
            } catch (JSONException e) {
                if (e.getMessage() != null) {
                    C273418w.A06(this.A08).DBI("AREngineServices::CameraARAnalyticsLogger::onLoggedRawEvent", e.getMessage());
                }
            }
        } else {
            jSONObjectA18 = null;
        }
        C63082tI c63082tIA02 = C1MV.A02((C1MV) C273418w.A0D(this.A07), C0RG.A00, null, str, false);
        C24750yX.A0C(c63082tIA02);
        if (c63082tIA02.A0F()) {
            c63082tIA02.A0D("camera_product_name", this.A00);
            c63082tIA02.A0D("product_session_id", this.A05);
            c63082tIA02.A0D("effect_id", this.A02);
            c63082tIA02.A0D("effect_instance_id", this.A03);
            c63082tIA02.A0D("delivery_operation_id", this.A01);
            c63082tIA02.A0D("effect_session_id", this.A04);
            if (jSONObjectA18 != null) {
                try {
                    C06T c06tA07 = c63082tIA02.A07();
                    C24750yX.A0C(c06tA07);
                    C174908Em.A00(A0A, c06tA07, jSONObjectA18);
                } catch (JSONException e2) {
                    if (e2.getMessage() != null) {
                        C273418w.A06(this.A08).DBI("AREngineServices::CameraARAnalyticsLogger::logWithEventBuilder", e2.getMessage());
                    }
                }
            }
            c63082tIA02.A09();
        }
    }

    public C174898El() {
        this("");
    }
}
