package p000X;

import android.content.Context;
import android.util.Log;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KER implements InterfaceC44309KuU {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public boolean A06;

    public static void A00(KER ker, Exception exc, String str, boolean z) throws JSONException {
        String string;
        String string2;
        String string3;
        String str2 = str;
        String string4 = "";
        if (str == null) {
            str2 = "UnknownCallsite";
        }
        C18N.A0I(ker.A01).CqN(EnumC16870jG.FAIL_FUNCTIONAL, StringFormatUtil.formatStrLocaleSafe("NativeTemplates:%s", str2), "caught an exception", exc);
        try {
            String string5 = C18N.A18(str2).getString("callsite");
            InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) ker.A05.get()).ACl(string5, 817905239);
            JSONObject jSONObjectA18 = C18N.A18(string5);
            try {
                string = jSONObjectA18.getString("product");
            } catch (JSONException unused) {
                string = "";
            }
            try {
                string2 = jSONObjectA18.getString(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE);
            } catch (JSONException unused2) {
                string2 = "";
            }
            try {
                string3 = jSONObjectA18.getString("oncall");
            } catch (JSONException unused3) {
                string3 = "";
            }
            try {
                string4 = jSONObjectA18.getString("integration");
            } catch (JSONException unused4) {
            }
            interfaceC09250JqACl.A8c("product", string);
            interfaceC09250JqACl.A8c(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, string2);
            interfaceC09250JqACl.A8c("oncall", string3);
            interfaceC09250JqACl.A8c("integration", string4);
            interfaceC09250JqACl.CxF(exc);
            interfaceC09250JqACl.report();
        } catch (JSONException unused5) {
            InterfaceC09250Jq interfaceC09250JqACl2 = ((C0NX) ker.A05.get()).ACl(str2, 817905239);
            interfaceC09250JqACl2.CxF(exc);
            interfaceC09250JqACl2.report();
        }
        InterfaceC12540aG interfaceC12540aGA0J = AbstractC93734aB.A0J(ker.A02);
        if (interfaceC12540aGA0J != null && str != null) {
            C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aGA0J, C18M.A00(1916));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("logging_identifier", str);
                c62112rgA0A.A7f("endpoint", C19510oB.A01());
                c62112rgA0A.A7f("exception_trace", Log.getStackTraceString(exc));
                if (exc != null) {
                    c62112rgA0A.A7f(AbstractC44809L6o.A00(406), AnonymousClass001.A0X(exc));
                    c62112rgA0A.A7f("exception_message", exc.getMessage());
                }
                c62112rgA0A.Beo();
            }
        }
        if (ker.A00 == null || !AnonymousClass001.A1U(ker.A04.get())) {
            return;
        }
        C18960nH.A08(C36600HaB.class, "NativeTemplates|%s", exc, str);
        if (ker.A06) {
            C42033JuD.A07(new KY1(ker, exc, str, z));
        }
    }

    @Override // p000X.InterfaceC44309KuU
    public void BQM(Exception exc, String str) throws JSONException {
        A00(this, exc, str, false);
    }
}
