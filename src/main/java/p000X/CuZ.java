package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class CuZ {
    public final void A00(InterfaceC875145m interfaceC875145m, ThreadKey threadKey) {
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
        B48 b48 = new B48();
        b48.setArguments(bundleA0A);
        Bundle bundle = b48.mArguments;
        if (bundle != null) {
            bundle.putBoolean("from_content_manager", true);
        }
        AbstractC22352AkD.A17(b48, interfaceC875145m, "PinnedMessagesListViewFragment");
    }
}
