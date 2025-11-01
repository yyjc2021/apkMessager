package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;

/* loaded from: classes7.dex */
public final class GDO {
    public final C273418w A01 = C273518x.A00(100493);
    public final C273418w A00 = ECF.A0b();

    public final void A00(PendingIntent pendingIntent) {
        ((C34020G0l) C273418w.A0D(this.A01)).A00 = pendingIntent;
    }

    public final void A01(Context context, FbUserSession fbUserSession, MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo, String str, String str2) {
        AbstractC93754aD.A1K(fbUserSession, str);
        C28051Cd c28051Cd = SwitchAccountActivity.A0G;
        Intent intentPutExtra = C18N.A0E(context, SwitchAccountActivity.class).putExtra("extra_account_switch_redirect_source", str2);
        C24750yX.A0C(intentPutExtra);
        if (messengerAccountSwitchUiInfo == null) {
            intentPutExtra.putExtra("extra_account_switch_target_uid", str);
        } else {
            intentPutExtra.putExtra("extra_account_switch_target_ui_info", messengerAccountSwitchUiInfo);
        }
        C1OF c1of = (C1OF) C273418w.A0D(this.A00);
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("extra_account_switch_target_uid", str);
        if (messengerAccountSwitchUiInfo != null) {
            intentA03.putExtra("extra_account_switch_target_ui_info", messengerAccountSwitchUiInfo);
        }
        intentA03.setAction("com.facebook.orca.ACTION_notification_to_account_switch");
        C1OF.A02(intentA03, c1of);
        AbstractC10200Or.A09(context, intentPutExtra);
    }

    public final void A02(Intent intent) {
        ((C34020G0l) C273418w.A0D(this.A01)).A01 = intent;
    }
}
