package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;

/* loaded from: classes7.dex */
public final class GAX {
    public final C273418w A02 = C273518x.A00(98427);
    public final C273418w A03 = C273318u.A00(101293);
    public final C273418w A01 = AbstractC22354AkF.A09();
    public final C273418w A00 = C273318u.A00(147798);

    public final void A00(Context context, FbUserSession fbUserSession, BTP btp, int i) {
        AbstractC93754aD.A1L(fbUserSession, btp);
        C273418w.A0G(this.A00);
        EEG eeg = (EEG) btp.A00;
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        if (((C85323yF) C273418w.A0D(this.A02)).B2j() > 0) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C34130G8h) C273418w.A0D(this.A03)).A00), "profile_engagement");
            if (c62112rgA0A.isSampled()) {
                ECI.A1I(c62112rgA0A, "click");
                c62112rgA0A.A7f("profile_id", str);
                c62112rgA0A.A7f("profile_product_bucket", "messenger_profile_account_switcher");
                c62112rgA0A.A7f("profile_subsurface", "messenger_options");
                c62112rgA0A.A6Z("event_metadata", ECI.A15("notification_num", String.valueOf(i)));
                c62112rgA0A.Beo();
            }
        }
        C28051Cd c28051Cd = SwitchAccountActivity.A0G;
        C24750yX.A0G(context, 0);
        Intent intentA0E = C18N.A0E(context, SwitchAccountActivity.class);
        intentA0E.putExtra("extra_account_switch_redirect_source", eeg.sourceName);
        AbstractC22362AkN.A15(context, intentA0E, this.A01);
    }
}
