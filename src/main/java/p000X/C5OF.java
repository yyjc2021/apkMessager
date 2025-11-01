package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.5OF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5OF extends AnonymousClass794 {
    public InterfaceC880948m A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final C4D0 A03;
    public final FbUserSession A04;

    public C5OF(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = threadKey;
        this.A04 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66234);
        this.A03 = AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00));
    }
}
