package p000X;

import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5WL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5WL implements InterfaceC163897lF {
    public final C5WM A00 = C5WM.A00;

    @Override // p000X.InterfaceC163897lF
    public void A6l(EES ees, InterfaceC118405he interfaceC118405he) {
        C24750yX.A0I(ees, interfaceC118405he);
        WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata = (WearablesAttributionMessageMetadata) interfaceC118405he;
        int i = wearablesAttributionMessageMetadata.A00;
        boolean z = wearablesAttributionMessageMetadata.A02;
        String str = wearablesAttributionMessageMetadata.A01;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        String strValueOf = String.valueOf(i);
        try {
            if (strValueOf == null) {
                AbstractC93734aB.A1Z("device_type", jSONObjectA15);
            } else {
                jSONObjectA15.put("device_type", strValueOf);
            }
        } catch (JSONException unused) {
        }
        try {
            if (Boolean.valueOf(z) == null) {
                AbstractC93734aB.A1Z("is_sent_from_glasses", jSONObjectA15);
            } else {
                jSONObjectA15.put("is_sent_from_glasses", z);
            }
        } catch (JSONException unused2) {
        }
        try {
            if (str == null) {
                AbstractC93734aB.A1Z("device_serial_number_prefix", jSONObjectA15);
            } else {
                jSONObjectA15.put("device_serial_number_prefix", str);
            }
        } catch (JSONException unused3) {
        }
        try {
            AbstractC93734aB.A1O(ees, jSONObjectA15, "wearables_attribution_metadata");
        } catch (JSONException unused4) {
        }
    }

    @Override // p000X.InterfaceC163897lF
    public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
        return this.A00;
    }
}
