package p000X;

import com.facebook.messaging.service.model.SetSettingsParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhM */
/* loaded from: classes7.dex */
public final class C34907GhM implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SetUserSettingsMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        SetSettingsParams setSettingsParams = (SetSettingsParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        if (setSettingsParams.A01) {
            arrayListA0t.add(new BasicNameValuePair("mute_until", Long.toString(setSettingsParams.A00.A00())));
        }
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "setUserSettings");
        c864640t.A0F = "messaging_set_settings";
        c864640t.A0J = arrayListA0t;
        c864640t.A06 = C0RG.A00;
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
