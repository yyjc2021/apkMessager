package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.CuJ */
/* loaded from: classes6.dex */
public final class C27396CuJ {
    public final B69 A00(ThreadKey threadKey, Integer num) {
        C24750yX.A0I(threadKey, num);
        Bundle bundleA0G = C18N.A0G();
        AbstractC22363AkO.A0x(bundleA0G, threadKey, "thread_key");
        bundleA0G.putString("list_parent_surface", AbstractC26350Cc2.A00(num));
        B69 b69 = new B69();
        b69.setArguments(bundleA0G);
        return b69;
    }
}
