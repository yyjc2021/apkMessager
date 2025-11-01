package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.activity.HsmPinSetupOrResetActivity;

/* renamed from: X.CcO */
/* loaded from: classes6.dex */
public abstract class AbstractC26372CcO {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Intent A00(Context context, EnumC25999CMt enumC25999CMt, boolean z, boolean z2, boolean z3) {
        boolean z4;
        C24750yX.A0G(context, 0);
        Intent intentA0E = C18N.A0E(context, HsmPinSetupOrResetActivity.class);
        intentA0E.putExtra("reset_pin", z);
        intentA0E.putExtra("from_setting", z2);
        intentA0E.putExtra("show_success_bottomsheet", z3);
        if (enumC25999CMt == EnumC25999CMt.A08 || enumC25999CMt == EnumC25999CMt.A09) {
            z4 = true;
        } else {
            z4 = false;
            if (enumC25999CMt == EnumC25999CMt.A0g) {
            }
        }
        intentA0E.putExtra("is_eotr_flow", z4);
        intentA0E.putExtra("ENTRY_POINT", enumC25999CMt.name());
        intentA0E.putExtra("is_from_deep_link", false);
        return intentA0E;
    }
}
