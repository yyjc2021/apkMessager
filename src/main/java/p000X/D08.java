package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public abstract class D08 {
    public static final C23340B4k A00(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
        bundleA0A.putString("thread_type", "COMMUNITY_MESSAGING");
        C23340B4k c23340B4k = new C23340B4k();
        c23340B4k.setArguments(bundleA0A);
        return c23340B4k;
    }

    public static final C23340B4k A01(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
        bundleA0A.putString("thread_type", "PUBLIC_CHATS");
        C23340B4k c23340B4k = new C23340B4k();
        c23340B4k.setArguments(bundleA0A);
        return c23340B4k;
    }
}
