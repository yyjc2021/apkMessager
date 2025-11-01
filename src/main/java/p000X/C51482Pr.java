package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2Pr */
/* loaded from: classes2.dex */
public final class C51482Pr {
    public C137166bk A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final InterfaceC76223ei A04;
    public final Map A05;
    public final Map A06;
    public final FbUserSession A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;

    public C51482Pr(FbUserSession fbUserSession) {
        this.A02 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 66237);
        this.A08 = new C271818c(67887);
        this.A09 = new C271818c(67424);
        this.A01 = new C271818c(16421);
        this.A0A = new C271918d(66713);
        this.A05 = Collections.synchronizedMap(new HashMap());
        this.A06 = Collections.synchronizedMap(new HashMap());
        this.A04 = new C62622sW(this, 3);
        this.A07 = fbUserSession;
        Integer num = C1C7.A00;
        this.A03 = new C29931Lm(fbUserSession, 65744);
    }

    private void A00(Long l) {
        MailboxFeature mailboxFeature = (MailboxFeature) this.A02.get();
        long jLongValue = l.longValue();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C56245Ryu(9, jLongValue, mailboxFeature, mailboxFutureImpl))) {
            mailboxFutureImpl.cancel(false);
        }
        mailboxFutureImpl.addResultCallback(new C62912sz(this, l, 7));
    }

    public ImmutableList A01(ThreadKey threadKey) {
        if (threadKey == null) {
            Preconditions.checkNotNull(threadKey);
            throw C0RU.createAndThrow();
        }
        long j = threadKey.A02;
        Long lValueOf = Long.valueOf(j);
        A02();
        User userA00 = ((C48332Ba) this.A03.get()).A00(new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(j)));
        if (userA00 != null && userA00.A0D()) {
            C0M4 c0m4 = this.A09;
            c0m4.get();
            c0m4.get();
            C76953hj c76953hj = (C76953hj) this.A06.get(lValueOf);
            if (c76953hj == null) {
                A00(lValueOf);
            } else {
                this.A0A.get();
                if (c76953hj.A00 || c76953hj.A01) {
                }
            }
            ImmutableList immutableList = (ImmutableList) this.A05.get(lValueOf);
            if (immutableList != null) {
                return immutableList;
            }
            MailboxFeature mailboxFeature = (MailboxFeature) this.A02.get();
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            if (!interfaceExecutorC879147rARm.CtE(new C56245Ryu(8, j, mailboxFeature, mailboxFutureImpl))) {
                mailboxFutureImpl.cancel(false);
            }
            mailboxFutureImpl.addResultCallback(new C62912sz(this, lValueOf, 6));
        }
        return ImmutableList.m410of();
    }

    public void A02() {
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315082359055790L)) {
            return;
        }
        this.A08.get();
    }

    public boolean A03(ThreadKey threadKey) {
        long j = threadKey.A02;
        Long lValueOf = Long.valueOf(j);
        A02();
        User userA00 = ((C48332Ba) this.A03.get()).A00(new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(j)));
        if (userA00 != null && userA00.A0D()) {
            if (((C76953hj) this.A06.get(lValueOf)) != null) {
                return !r0.A01;
            }
            A00(lValueOf);
        }
        return true;
    }
}
