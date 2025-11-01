package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collections;
import java.util.List;

/* renamed from: X.5Py */
/* loaded from: classes4.dex */
public final class C112705Py {
    public C273418w A00;

    /* JADX WARN: Removed duplicated region for block: B:22:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4H6 A00(User user, boolean z) {
        boolean z2;
        C24750yX.A0G(user, 0);
        if (!z) {
            z2 = user.A08();
        }
        boolean zA09 = user.A09();
        UserKey userKey = user.A0n;
        if (userKey.type != EnumC27841Bf.FACEBOOK) {
            IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L("Unsupported user type in resolveThreadType");
            FJ2 fj2 = new FJ2();
            fj2.setException(illegalArgumentExceptionA0L);
            return fj2;
        }
        String str = userKey.f3830id;
        C24750yX.A0C(str);
        long j = Long.parseLong(str);
        C479529d c479529d = new C479529d();
        C112715Pz c112715Pz = (C112715Pz) this.A00.A00.get();
        List listSingletonList = Collections.singletonList(Long.valueOf(j));
        C24750yX.A0C(listSingletonList);
        C17700kr c17700kr = C17700kr.A00;
        C22406Al6 c22406Al6 = new C22406Al6(c479529d.A00(C5Q0.A00, true, false), 11);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c112715Pz.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(c22406Al6);
        if (!interfaceExecutorC879147rARm.CtE(new C59035ThA(mailboxFutureImpl, c112715Pz, listSingletonList, c17700kr, z2, zA09))) {
            mailboxFutureImpl.cancel(false);
        }
        return c479529d.A00;
    }

    public final SettableFuture A01(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 1);
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        C479529d c479529d = new C479529d();
        ((C112715Pz) C273418w.A0D(this.A00)).A02(new C22406Al6(new C29728DxL(4, c479529d, c479529d, new C22549AnT(35, threadKey, threadSummary, this), false), 11), threadKey.A04);
        return c479529d.A00;
    }
}
