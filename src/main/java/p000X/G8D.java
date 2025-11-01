package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadsettings2.params.ThreadSettingsParams;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G8D {
    public final C0M4 A00 = C271918d.A00(69331);

    @NeverInline
    public G8D() {
    }

    public C30446ENl A00(ThreadKey threadKey, String str, int i) {
        this.A00.get();
        C24750yX.A0G(threadKey, 0);
        int i2 = C30446ENl.A0E;
        ParcelableSecondaryData parcelableSecondaryData = ParcelableSecondaryData.A01;
        C24750yX.A0G(parcelableSecondaryData, 4);
        ThreadSettingsParams threadSettingsParams = new ThreadSettingsParams();
        threadSettingsParams.A01 = threadKey;
        threadSettingsParams.A00 = i;
        threadSettingsParams.A05 = false;
        threadSettingsParams.A02 = parcelableSecondaryData;
        threadSettingsParams.A04 = null;
        threadSettingsParams.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C30446ENl c30446ENl = new C30446ENl();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("params", threadSettingsParams);
        c30446ENl.setArguments(bundleA0G);
        return c30446ENl;
    }
}
