package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes6.dex */
public final class DLS implements InterfaceC36339HOo {
    public final /* synthetic */ B69 A00;
    public final /* synthetic */ B69 A01;
    public final /* synthetic */ ThreadKey A02;

    public DLS(B69 b69, B69 b692, ThreadKey threadKey) {
        this.A01 = b69;
        this.A02 = threadKey;
        this.A00 = b692;
    }

    @Override // p000X.InterfaceC36339HOo
    public void CCQ() {
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0036  */
    @Override // p000X.InterfaceC36339HOo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CCp(ThreadSummary threadSummary) {
        boolean z;
        B69 b69 = this.A01;
        C273418w.A0G(b69.A0D);
        ThreadKey threadKey = this.A02;
        String strA0y = AbstractC22353AkE.A0y(threadSummary);
        FbUserSession fbUserSession = b69.A01;
        if (fbUserSession != null) {
            EnumC28201Db enumC28201Db = EnumC28201Db.A0N;
            C273418w.A0G(b69.A0K);
            FbUserSession fbUserSession2 = b69.A01;
            if (fbUserSession2 != null) {
                if (C113005Rn.A00(fbUserSession2)) {
                    z = C18N.A1X(C1CO.A08(), 36320794666484560L);
                }
                C30431EMu c30431EMuA00 = C34240GEj.A00(fbUserSession, enumC28201Db, threadKey, strA0y, z, false);
                b69.A00 = c30431EMuA00;
                c30431EMuA00.observe(this.A00, b69.A0B);
                LiveData liveData = b69.A00;
                B69.A06(b69, liveData != null ? (U9T) liveData.getValue() : null);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
