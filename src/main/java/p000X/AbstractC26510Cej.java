package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Cej */
/* loaded from: classes6.dex */
public abstract class AbstractC26510Cej {
    public static final B68 A00(ThreadKey threadKey, boolean z) {
        C24750yX.A0G(threadKey, 0);
        B68 b68 = new B68();
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
        bundleA0A.putString("entry_point", "THREAD_SETTINGS");
        bundleA0A.putBoolean("is_cutover_thread", z);
        b68.setArguments(bundleA0A);
        return b68;
    }
}
