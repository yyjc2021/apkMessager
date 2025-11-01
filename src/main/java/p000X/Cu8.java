package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class Cu8 {
    public final void A00(InterfaceC875145m interfaceC875145m, ThreadKey threadKey, String str) {
        Bundle bundleA0C = AbstractC22356AkH.A0C(interfaceC875145m, 1);
        AbstractC22364AkP.A0o(bundleA0C, threadKey);
        bundleA0C.putString("parent_surface", str);
        C23335B4f c23335B4f = new C23335B4f();
        c23335B4f.setArguments(bundleA0C);
        interfaceC875145m.DA5(c23335B4f, C23335B4f.__redex_internal_original_name);
    }
}
