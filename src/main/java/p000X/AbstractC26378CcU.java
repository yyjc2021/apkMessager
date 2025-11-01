package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.encryptedbackups.nux.activity.EncryptedBackupsNuxActivity;

/* renamed from: X.CcU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26378CcU {
    public static final Intent A00(Context context, EnumC25999CMt enumC25999CMt, CJR cjr, boolean z, boolean z2) {
        Intent intentA0E = C18N.A0E(context, EncryptedBackupsNuxActivity.class);
        intentA0E.putExtra("initial_state", cjr.name());
        intentA0E.putExtra("is_generate_new_recovery_code_flow", z);
        intentA0E.putExtra("is_from_deep_link", z2);
        intentA0E.putExtra("entry_point_key", enumC25999CMt.name());
        return intentA0E;
    }
}
