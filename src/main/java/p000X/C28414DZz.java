package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DZz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28414DZz implements InterfaceC30531Og {
    public FbUserSession A00;
    public ThreadKey A01;

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zA0V = C24750yX.A0V(interfaceC872644c, str);
        if (!AbstractC22353AkE.A1b(str)) {
            throw C18P.A0c(str);
        }
        ThreadKey threadKey = this.A01;
        if (threadKey.A13()) {
            AbstractC272018e.A05(82664);
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0G(fbUserSession, zA0V ? 1 : 0);
            long j = threadKey.A02;
            ((CBL) AbstractC29061Hl.A06(fbUserSession, 82479)).A00(C18N.A0g(), j);
        }
    }
}
