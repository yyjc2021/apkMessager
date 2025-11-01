package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.JXd */
/* loaded from: classes8.dex */
public final class C40900JXd {
    public final C273418w A00 = AbstractC93734aB.A0b();

    public final boolean A00(ThreadKey threadKey) {
        boolean z = true;
        if (threadKey == null || (!threadKey.A15() && !threadKey.A1D())) {
            z = false;
        }
        return C18N.A1X(AbstractC93744aC.A0L(this.A00), z ? 36310452386070882L : 36310452385022303L);
    }

    public final boolean A01(ThreadKey threadKey) {
        if (threadKey != null) {
            return (threadKey.A15() || threadKey.A1D()) && C18N.A1X(AbstractC93744aC.A0L(this.A00), 36310452386201955L);
        }
        return false;
    }
}
