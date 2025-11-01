package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.settings.plugins.interfaces.mesettings.settingsitem.MeSettingsKey;

/* loaded from: classes7.dex */
public final class GC1 {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(FbUserSession fbUserSession, @MeSettingsKey String str) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_account_settings_event");
        if (c62112rgA0A.isSampled()) {
            AbstractC22352AkD.A1D(c62112rgA0A, "item_click");
            c62112rgA0A.A7f("setting_type", str);
            c62112rgA0A.Beo();
        }
    }

    public final void A01(String str, int i) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1529));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("me_setting_row_type", str);
            c62112rgA0A.A6X("count", C18N.A0l(i));
            c62112rgA0A.Beo();
        }
    }
}
