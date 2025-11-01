package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.109, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass109 {
    public final C273418w A02 = C1CO.A01();
    public final C273418w A01 = C273518x.A00(16518);
    public final C273418w A00 = C273518x.A00(65727);

    public final void A04(Intent intent, Context context) {
        JSONObject jSONObject;
        C24750yX.A0G(context, 1);
        if (((MobileConfigUnsafeContext) A03()).Ac4(36314545488142878L)) {
            C56332fO c56332fOA01 = A01(A00());
            if (C0JZ.A00(c56332fOA01)) {
                try {
                    C08800Hc c08800HcA00 = C0HZ.A00(intent, null, null);
                    if (c08800HcA00 == null || (jSONObject = c08800HcA00.A01) == null) {
                        return;
                    }
                    c56332fOA01.A0C("intent", jSONObject.toString());
                    c56332fOA01.A0C("call_site", context.getPackageName());
                    c56332fOA01.Beo();
                } catch (JSONException e) {
                    A02().softReport("OutgoingIntentLogger", "Error parsing outgoing intent.", e);
                }
            }
        }
    }

    private final InterfaceC12540aG A00() {
        return (InterfaceC12540aG) this.A01.A0L();
    }

    public static C56332fO A01(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "android_security_fb4a_intent_logging_outgoing"), 5);
    }

    private final C0NH A02() {
        return (C0NH) this.A00.A0L();
    }

    private final InterfaceC90164Io A03() {
        return (InterfaceC90164Io) this.A02.A0L();
    }
}
