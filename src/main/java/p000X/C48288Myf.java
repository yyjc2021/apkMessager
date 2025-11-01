package p000X;

import com.facebook.breakpad.BreakpadManager;
import com.facebook.proxygen.TraceFieldType;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Myf */
/* loaded from: classes9.dex */
public final class C48288Myf {
    public final C273418w A00 = AbstractC93734aB.A0d();

    public final void A00(String str) {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("game_id", str);
            jSONObjectA15.put(TraceFieldType.StartTime, C273418w.A00(this.A00));
        } catch (JSONException unused) {
        } catch (Throwable th) {
            BreakpadManager.setCustomData("current_instant_game", jSONObjectA15.toString(), C18N.A1Z());
            throw th;
        }
        BreakpadManager.setCustomData("current_instant_game", jSONObjectA15.toString(), C18N.A1Z());
    }
}
