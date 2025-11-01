package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DaH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28425DaH implements InterfaceC30531Og {
    public final C273418w A00;
    public final ThreadKey A01;
    public final FbUserSession A02;

    public C28425DaH(FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1I(fbUserSession, threadKey);
        this.A02 = fbUserSession;
        this.A01 = threadKey;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 69493);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened")) {
            throw C18P.A0c(str);
        }
        C27489Cvy c27489Cvy = (C27489Cvy) C273418w.A0D(this.A00);
        ThreadKey threadKey = this.A01;
        C22408Al8 c22408Al8A08 = C22408Al8.A08(threadKey, c27489Cvy, 20);
        if (C24750yX.areEqual(c27489Cvy.A01, threadKey)) {
            c22408Al8A08.invoke();
        }
    }
}
