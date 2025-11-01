package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadsettings2.activity.ThreadSettingsActivity;
import com.facebook.messaging.threadsettings2.params.ThreadSettingsParams;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G6x {
    public Intent A00(Context context, ThreadKey threadKey, ParcelableSecondaryData parcelableSecondaryData, String str, String str2, int i, boolean z) {
        C24750yX.A0I(context, threadKey);
        C24750yX.A0G(parcelableSecondaryData, 4);
        ThreadSettingsParams threadSettingsParams = new ThreadSettingsParams();
        threadSettingsParams.A01 = threadKey;
        threadSettingsParams.A00 = i;
        threadSettingsParams.A05 = z;
        threadSettingsParams.A02 = parcelableSecondaryData;
        threadSettingsParams.A04 = str;
        threadSettingsParams.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Intent intentPutExtra = C18N.A0E(context, ThreadSettingsActivity.class).putExtra("params", threadSettingsParams);
        C24750yX.A0C(intentPutExtra);
        return intentPutExtra;
    }
}
