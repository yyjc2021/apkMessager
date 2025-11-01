package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.storagemanagement.setting.activity.StorageManagementSettingActivity;

/* renamed from: X.Ceq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26517Ceq {
    public static final Intent A00(Context context, Integer num) {
        C24750yX.A0G(num, 1);
        Intent intentA0E = C18N.A0E(context, StorageManagementSettingActivity.class);
        intentA0E.putExtra("ENTRY_POINT", AbstractC26516Cep.A00(num));
        return intentA0E;
    }
}
