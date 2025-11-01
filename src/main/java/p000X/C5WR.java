package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5WR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5WR implements InterfaceC163897lF {
    public static final C5WR A00 = new C5WR();
    public static final C5WS A01 = C5WS.A00;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    @Override // p000X.InterfaceC163897lF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A6l(EES ees, InterfaceC118405he interfaceC118405he) throws JSONException {
        boolean z;
        C24750yX.A0I(ees, interfaceC118405he);
        C154437Jg c154437Jg = (C154437Jg) interfaceC118405he;
        if (c154437Jg.A02) {
            z = c154437Jg.A03;
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Boolean boolValueOf = Boolean.valueOf(z);
        try {
            if (boolValueOf == null) {
                AbstractC93734aB.A1Z("is_e2ee_summon_message", jSONObjectA15);
            } else {
                jSONObjectA15.put("is_e2ee_summon_message", boolValueOf.booleanValue());
            }
        } catch (JSONException unused) {
        }
        String str = c154437Jg.A01;
        try {
            if (str == null) {
                AbstractC93734aB.A1Z("thread_session_id", jSONObjectA15);
            } else {
                jSONObjectA15.put("thread_session_id", str);
            }
        } catch (JSONException unused2) {
        }
        boolean z2 = c154437Jg.A04;
        try {
            if (Boolean.valueOf(z2) == null) {
                AbstractC93734aB.A1Z("is_subsequent_send", jSONObjectA15);
            } else {
                jSONObjectA15.put("is_subsequent_send", z2);
            }
        } catch (JSONException unused3) {
        }
        String str2 = c154437Jg.A00;
        try {
            if (str2 == null) {
                AbstractC93734aB.A1Z("entrypoint", jSONObjectA15);
            } else {
                jSONObjectA15.put("entrypoint", str2);
            }
        } catch (JSONException unused4) {
        }
        try {
            AbstractC93734aB.A1O(ees, jSONObjectA15, "ai_bot_summon_metadata");
        } catch (JSONException unused5) {
        }
    }

    @Override // p000X.InterfaceC163897lF
    public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
        return A01;
    }
}
