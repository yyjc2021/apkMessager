package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;

/* renamed from: X.G9m */
/* loaded from: classes7.dex */
public final class C34151G9m {
    public final C273418w A01 = C273318u.A00(101073);
    public final C273418w A00 = ECG.A0J();

    public final boolean A00(ThreadKey threadKey, User user) {
        if (AbstractC93754aD.A1Y(this.A00) || user.A05) {
            return false;
        }
        if ((threadKey == null || !threadKey.A1O()) && user.A1R == null) {
            return C18N.A1X(C180958fI.A00((C180958fI) C273418w.A0D(this.A01)), 36317470360875583L);
        }
        return true;
    }
}
