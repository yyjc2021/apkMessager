package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8Ul */
/* loaded from: classes5.dex */
public final class C8Ul {
    public final C273418w A00 = C273518x.A00(131091);

    public final boolean A00(ThreadKey threadKey, boolean z) {
        boolean z2 = true;
        if (!threadKey.A19() && !threadKey.A17()) {
            z2 = false;
            if (!threadKey.A1J() && threadKey.A1T()) {
                return ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A00.A00.get())).Ac4(z ? 36322366623730518L : 36322366623796055L);
            }
        }
        return z2;
    }
}
