package p000X;

import android.webkit.JavascriptInterface;
import com.facebook.iabadscontext.IABBwPayPalExtension;
import com.facebook.proxygen.TraceFieldType;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.MWn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46924MWn {
    public C47901MqB A00;
    public AbstractC45171LUo A01;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void postMessage(String str) {
        C47901MqB c47901MqB;
        C62112rg c62112rgA0A;
        LOI loi;
        String str2;
        AbstractC45171LUo abstractC45171LUo;
        Integer num;
        String str3;
        AbstractC45171LUo abstractC45171LUo2;
        C24750yX.A0G(str, 0);
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            String strOptString = jSONObjectA18.optString(TraceFieldType.AdhocEventName, "UNKNOWN_ERROR");
            String strOptString2 = jSONObjectA18.optString("paypal_version", null);
            C48710NLy c48710NLy = NBY.A01;
            C48710NLy.A01(c48710NLy, AbstractC10760Rg.A0x("Received message ", str, ", for event ", strOptString));
            if (strOptString != null) {
                switch (strOptString.hashCode()) {
                    case -1017195997:
                        if (strOptString.equals("IABPaypalButtonVisible")) {
                            AbstractC45171LUo abstractC45171LUo3 = this.A01;
                            abstractC45171LUo3.A01();
                            c47901MqB = this.A00;
                            String str4 = abstractC45171LUo3.A03;
                            C47901MqB.A00(c47901MqB);
                            c62112rgA0A = C18O.A0A(c47901MqB.A00, "client_poll_acctlinkingiabinteraction_success");
                            if (c62112rgA0A.isSampled()) {
                                loi = new LOI();
                                loi.A07("event_target", AbstractC47022Map.A00(C0RG.A0C));
                                AbstractC44815L6u.A1A(loi);
                                if (str4 != null) {
                                    loi.A07("iab_session_id", str4);
                                }
                                if (strOptString2 != null) {
                                    loi.A07("sdk_version", strOptString2);
                                }
                                C48125MuD.A00(loi);
                                AbstractC93734aB.A1L(c62112rgA0A, c47901MqB.A01);
                                AbstractC22363AkO.A15(EnumC56835SXy.A0M, loi, c62112rgA0A);
                                c62112rgA0A.Beo();
                                return;
                            }
                            return;
                        }
                        break;
                    case -707162418:
                        str2 = "IABPaypalButtonNotVisible";
                        if (strOptString.equals(str2)) {
                            this.A01.A01();
                            return;
                        }
                        break;
                    case -623414824:
                        if (strOptString.equals("IABPaypalButtonClicked")) {
                            abstractC45171LUo = this.A01;
                            IABBwPayPalExtension iABBwPayPalExtension = abstractC45171LUo.A01;
                            if (iABBwPayPalExtension != null && iABBwPayPalExtension.A05) {
                                C47901MqB c47901MqB2 = ((LUn) abstractC45171LUo).A02;
                                synchronized (c47901MqB2) {
                                    String str5 = abstractC45171LUo.A03;
                                    C47901MqB.A00(c47901MqB2);
                                    C62112rg c62112rgA0A2 = C18O.A0A(c47901MqB2.A00, "client_collapse_acctlinkingiabinteraction_atomic");
                                    if (c62112rgA0A2.isSampled()) {
                                        LOI loi2 = new LOI();
                                        loi2.A07("event_target", AbstractC47022Map.A00(C0RG.A01));
                                        AbstractC44815L6u.A1A(loi2);
                                        if (str5 != null) {
                                            loi2.A07("iab_session_id", str5);
                                        }
                                        C48125MuD.A00(loi2);
                                        AbstractC93734aB.A1L(c62112rgA0A2, c47901MqB2.A01);
                                        AbstractC22363AkO.A15(EnumC56835SXy.A0M, loi2, c62112rgA0A2);
                                        c62112rgA0A2.Beo();
                                    }
                                }
                            }
                            c47901MqB = this.A00;
                            num = C0RG.A01;
                            str3 = abstractC45171LUo.A03;
                            C24750yX.A0G(num, 0);
                            C47901MqB.A00(c47901MqB);
                            c62112rgA0A = C18O.A0A(c47901MqB.A00, "client_click_acctlinkingiabinteraction_atomic");
                            if (c62112rgA0A.isSampled()) {
                                return;
                            }
                            loi = new LOI();
                            loi.A07("event_target", AbstractC47022Map.A00(num));
                            AbstractC44815L6u.A1A(loi);
                            if (str3 != null) {
                                loi.A07("iab_session_id", str3);
                            }
                            if (strOptString2 != null) {
                                loi.A07("sdk_version", strOptString2);
                            }
                            C48125MuD.A00(loi);
                            AbstractC93734aB.A1L(c62112rgA0A, c47901MqB.A01);
                            AbstractC22363AkO.A15(EnumC56835SXy.A0M, loi, c62112rgA0A);
                            c62112rgA0A.Beo();
                            return;
                        }
                        break;
                    case 241537847:
                        str2 = "IABPaypalSmartButtonNotDetected";
                        if (strOptString.equals(str2)) {
                        }
                        break;
                    case 418622720:
                        if (strOptString.equals("IABPaypalSmartButtonDetected")) {
                            c47901MqB = this.A00;
                            str3 = this.A01.A03;
                            C47901MqB.A00(c47901MqB);
                            c62112rgA0A = C18O.A0A(c47901MqB.A00, "client_poll_acctlinkingiabinteraction_atomic");
                            if (c62112rgA0A.isSampled()) {
                                loi = new LOI();
                                num = C0RG.A0C;
                                loi.A07("event_target", AbstractC47022Map.A00(num));
                                AbstractC44815L6u.A1A(loi);
                                if (str3 != null) {
                                }
                                if (strOptString2 != null) {
                                }
                                C48125MuD.A00(loi);
                                AbstractC93734aB.A1L(c62112rgA0A, c47901MqB.A01);
                                AbstractC22363AkO.A15(EnumC56835SXy.A0M, loi, c62112rgA0A);
                                c62112rgA0A.Beo();
                                return;
                            }
                            return;
                        }
                        break;
                    case 705541916:
                        if (strOptString.equals("IABExistingPaypalButtonDetected")) {
                            abstractC45171LUo2 = this.A01;
                            synchronized (abstractC45171LUo2) {
                                IABBwPayPalExtension iABBwPayPalExtension2 = abstractC45171LUo2.A01;
                                if (iABBwPayPalExtension2 != null && iABBwPayPalExtension2.A05) {
                                    abstractC45171LUo2.A00();
                                }
                                return;
                            }
                        }
                        break;
                    case 1514468093:
                        if (strOptString.equals("IABNoExistingPaypalButtonDetected")) {
                            abstractC45171LUo2 = this.A01;
                            synchronized (abstractC45171LUo2) {
                                IABBwPayPalExtension iABBwPayPalExtension3 = abstractC45171LUo2.A01;
                                if (iABBwPayPalExtension3 != null && iABBwPayPalExtension3.A05) {
                                    abstractC45171LUo2.A00();
                                }
                                return;
                            }
                        }
                        break;
                    case 1846120355:
                        if (strOptString.equals("IABPaypalButtonWillBeClicked")) {
                            abstractC45171LUo = this.A01;
                            c47901MqB = this.A00;
                            num = C0RG.A0C;
                            str3 = abstractC45171LUo.A03;
                            C24750yX.A0G(num, 0);
                            C47901MqB.A00(c47901MqB);
                            c62112rgA0A = C18O.A0A(c47901MqB.A00, "client_click_acctlinkingiabinteraction_atomic");
                            if (c62112rgA0A.isSampled()) {
                            }
                        }
                        break;
                }
            }
            c48710NLy.A04("BwPayPalWebMessageListener", AbstractC10760Rg.A0Z("Unknown event ", strOptString), new Object[0]);
        } catch (JSONException unused) {
            NBY.A01.A04("BwPayPalWebMessageListener", AbstractC10760Rg.A0Z("Ill-formatted message ", str), new Object[0]);
        }
    }
}
