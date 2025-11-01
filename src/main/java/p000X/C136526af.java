package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.6af */
/* loaded from: classes4.dex */
public final class C136526af {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;

    public C136526af(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 66639);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 16670);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 65584);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC78183kB A00(ThreadSummary threadSummary, User user) {
        InterfaceC78183kB interfaceC78183kBA0D;
        if (threadSummary != null) {
            C182588ia c182588ia = (C182588ia) this.A00.A00.get();
            ThreadKey threadKey = threadSummary.A0i;
            if (ThreadKey.A0q(threadKey) || ThreadKey.A0n(threadKey)) {
                boolean z = ((C182588ia.A00(c182588ia) & ((long) C182588ia.A04.A00)) >> 2) == 1;
                interfaceC78183kBA0D = ((C36571hz) this.A02.A00.get()).A0G(threadSummary, 60, z, z);
            }
        } else if (user != null) {
            boolean zA1O = AnonymousClass001.A1O((((C182588ia.A00((C182588ia) C273418w.A0D(this.A00)) & C182588ia.A04.A00) >> 2) > 1L ? 1 : (((C182588ia.A00((C182588ia) C273418w.A0D(this.A00)) & C182588ia.A04.A00) >> 2) == 1L ? 0 : -1)));
            interfaceC78183kBA0D = ((C36571hz) C273418w.A0D(this.A02)).A0R(user, 60, zA1O, zA1O);
        } else {
            interfaceC78183kBA0D = ((C36571hz) this.A02.A00.get()).A0D();
        }
        C24750yX.A0C(interfaceC78183kBA0D);
        return interfaceC78183kBA0D;
    }
}
