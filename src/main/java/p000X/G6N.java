package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* loaded from: classes7.dex */
public final class G6N {
    public final void A00(InterfaceC875145m interfaceC875145m, ThreadKey threadKey, ParcelableSecondaryData parcelableSecondaryData) {
        C24750yX.A0G(interfaceC875145m, 0);
        if (interfaceC875145m.Baj()) {
            Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
            bundleA0A.putParcelable("extra_data", parcelableSecondaryData);
            EVl eVl = new EVl();
            eVl.setArguments(bundleA0A);
            interfaceC875145m.DA5(eVl, EVl.__redex_internal_original_name);
        }
    }
}
