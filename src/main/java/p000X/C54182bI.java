package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.2bI */
/* loaded from: classes2.dex */
public final class C54182bI {
    public final C273418w A00 = C273518x.A00(67424);
    public final C273418w A01 = C273518x.A00(131141);

    /* JADX WARN: Removed duplicated region for block: B:39:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(ThreadKey threadKey) {
        boolean z;
        boolean z2;
        boolean z3;
        if (threadKey == null) {
            return false;
        }
        if (ThreadKey.A0r(threadKey)) {
            this.A00.A00.get();
            z = true;
        } else {
            z = false;
        }
        boolean zA0i = ThreadKey.A0i(threadKey);
        if (ThreadKey.A0Z(threadKey)) {
            this.A00.A00.get();
            z2 = true;
        } else {
            z2 = false;
        }
        if (ThreadKey.A0Y(threadKey)) {
            z3 = this.A01.A00.get() == C02P.A0D;
        }
        return z || zA0i || z2 || z3;
    }
}
