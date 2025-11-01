package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.encryptedbackups.setting.activity.EncryptedBackupsSettingActivity;

/* renamed from: X.Ccp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26398Ccp {
    public static final Intent A00(Context context, EnumC25999CMt enumC25999CMt, boolean z) {
        Intent intentA0E = C18N.A0E(context, EncryptedBackupsSettingActivity.class);
        intentA0E.putExtra("is_from_deep_link", z);
        intentA0E.putExtra("entry_point_key", enumC25999CMt != null ? enumC25999CMt.name() : null);
        return intentA0E;
    }
}
