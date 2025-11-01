package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadsettings.intent.ThreadSettingsActivityIntent$Builder;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.F6c, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC32223F6c extends ThreadSettingsActivityIntent$Builder {
    public static Intent A00(Context context, ThreadKey threadKey, ParcelableSecondaryData parcelableSecondaryData, String str, String str2, int i, boolean z, boolean z2) {
        if (!z && (Build.VERSION.SDK_INT < 31 || AbstractC40711qG.A00(context) != EnumC40731qI.A02)) {
            Intent intentPutExtra = AbstractC76803hP.A03().setAction("com.facebook.orca.notify.SECURE_VIEW").setData(AbstractC93734aB.A0H(AbstractC165597oP.A00(38))).putExtra(AbstractC165597oP.A00(19), threadKey).putExtra(AbstractC93724aA.A00(203), i).putExtra(AbstractC22351AkC.A00(12), z2);
            C24750yX.A0C(intentPutExtra);
            return intentPutExtra;
        }
        Intent intentA00 = ((G6x) AbstractC272018e.A05(69331)).A00(context, threadKey, parcelableSecondaryData, str2, str, i, z2);
        if (Build.VERSION.SDK_INT >= 31 && AbstractC40711qG.A00(context) == EnumC40731qI.A02) {
            intentA00.putExtra(C18M.A00(19), true);
        }
        return intentA00;
    }
}
