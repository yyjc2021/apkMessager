package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.bottomsheet.activity.EbIrbProgressBottomSheetActivity;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.EbOneTimeCodeGenerateFlowActivity;
import com.facebook.messaging.encryptedbackups.pinreset.EbPinResetFlowActivity;
import com.facebook.messaging.encryptedbackups.sdkdebug.EncryptedBackupsSdkDebugActivity;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.activity.Web2MobileOnboardingActivity;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.activity.Web2MobileResetActivity;

/* renamed from: X.CuL */
/* loaded from: classes6.dex */
public final class C27398CuL {
    public final Intent A00(Context context, String str, String str2) {
        Intent intentAddFlags;
        Intent intentAddFlags2;
        Intent intentAddFlags3;
        C24750yX.A0G(context, 0);
        if ("setup_pin".equalsIgnoreCase(str)) {
            return AbstractC26372CcO.A00(context, EnumC25999CMt.A0S, false, false, false);
        }
        if ("reset_pin".equalsIgnoreCase(str)) {
            return AbstractC26372CcO.A00(context, EnumC25999CMt.A0S, true, false, false);
        }
        if ("restore".equalsIgnoreCase(str)) {
            CJR cjr = CJR.A03;
            EnumC25999CMt enumC25999CMtA00 = AbstractC26376CcS.A00(str2);
            if (enumC25999CMtA00 == null) {
                enumC25999CMtA00 = EnumC25999CMt.A0f;
            }
            return AbstractC26378CcU.A00(context, enumC25999CMtA00, cjr, false, true);
        }
        if ("settings".equalsIgnoreCase(str)) {
            return AbstractC26398Ccp.A00(context, AbstractC26376CcS.A00(str2), true);
        }
        boolean zA1W = C18O.A1W(AbstractC26376CcS.A00(str2), EnumC25999CMt.A0M);
        if ("one_time_code".equalsIgnoreCase(str)) {
            Intent intentAddFlags4 = C18N.A0E(context, EbOneTimeCodeGenerateFlowActivity.class).addFlags(65536);
            C24750yX.A0C(intentAddFlags4);
            intentAddFlags4.putExtra("is_push_notif_off", zA1W);
            return intentAddFlags4;
        }
        if ("sdk_debug".equalsIgnoreCase(str)) {
            return C18N.A0E(context, EncryptedBackupsSdkDebugActivity.class);
        }
        if ("pin_reset".equalsIgnoreCase(str) && (intentAddFlags3 = C18N.A0E(context, EbPinResetFlowActivity.class).addFlags(65536)) != null) {
            return intentAddFlags3;
        }
        if ("web2mobile_onboarding".equalsIgnoreCase(str) && (intentAddFlags2 = C18N.A0E(context, Web2MobileOnboardingActivity.class).addFlags(65536)) != null) {
            return intentAddFlags2;
        }
        if (AbstractC93724aA.A00(1710).equalsIgnoreCase(str)) {
            Intent intentA0E = C18N.A0E(context, Web2MobileResetActivity.class);
            intentA0E.addFlags(603979776);
            Intent intentAddFlags5 = intentA0E.addFlags(65536);
            if (intentAddFlags5 != null) {
                return intentAddFlags5;
            }
        }
        if (!"irb_progress_bottom_sheet".equalsIgnoreCase(str) || (intentAddFlags = C18N.A0E(context, EbIrbProgressBottomSheetActivity.class).addFlags(65536)) == null) {
            return null;
        }
        return intentAddFlags;
    }
}
