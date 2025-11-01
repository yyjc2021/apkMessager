package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.81u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1721381u implements InterfaceC30531Og {
    public final C273418w A00;
    public final ThreadKey A01;
    public final FbUserSession A02;

    @NeverInline
    public C1721381u(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = threadKey;
        this.A02 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 68556);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
            throw C18P.A0c(str);
        }
        ((C1279661a) this.A00.A00.get()).Aid(this.A01).A01.A00(C130466Ca.A01);
    }
}
