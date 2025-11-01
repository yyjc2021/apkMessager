package p000X;

import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5WV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5WV implements InterfaceC163897lF {
    public final C5WW A00 = C5WW.A00;

    @Override // p000X.InterfaceC163897lF
    public void A6l(EES ees, InterfaceC118405he interfaceC118405he) {
        C24750yX.A0I(ees, interfaceC118405he);
        AiForwardedMetadata aiForwardedMetadata = (AiForwardedMetadata) interfaceC118405he;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        boolean z = aiForwardedMetadata.A00;
        try {
            if (Boolean.valueOf(z) == null) {
                AbstractC93734aB.A1Z("is_generated_by_meta_ai", jSONObjectA15);
            } else {
                jSONObjectA15.put("is_generated_by_meta_ai", z);
            }
        } catch (JSONException unused) {
        }
        boolean z2 = aiForwardedMetadata.A01;
        try {
            if (Boolean.valueOf(z2) == null) {
                AbstractC93734aB.A1Z("is_meta_ai_attributed", jSONObjectA15);
            } else {
                jSONObjectA15.put("is_meta_ai_attributed", z2);
            }
        } catch (JSONException unused2) {
        }
        try {
            AbstractC93734aB.A1O(ees, jSONObjectA15, "ai_forwarded_metadata");
        } catch (JSONException unused3) {
        }
    }

    @Override // p000X.InterfaceC163897lF
    public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
        return this.A00;
    }
}
