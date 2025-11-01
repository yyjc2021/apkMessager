package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.memories.mca.MailboxMemoriesJNI;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.simplejni.NativeHolder;

/* loaded from: classes6.dex */
public final class DTI implements MailboxCallback {

    /* renamed from: $t */
    public final int f1343$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public DTI(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, long j) {
        this.f1343$t = i;
        this.A04 = obj3;
        this.A00 = j;
        this.A05 = str;
        this.A02 = obj2;
        this.A03 = obj4;
        this.A01 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f1343$t) {
            case 0:
                NativeHolder nativeHolder = (NativeHolder) MailboxMemoriesJNI.dispatchOJOOOO(8, this.A00, obj, this.A05, this.A03, C22388Ako.A00(this, 25));
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A04;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                return;
            case 1:
                if (AnonymousClass001.A1U(obj)) {
                    C118315hS c118315hSA0e = AbstractC22359AkK.A0e();
                    C23374B5v c23374B5v = (C23374B5v) this.A04;
                    FbUserSession fbUserSession = c23374B5v.A00;
                    if (fbUserSession == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    Long lValueOf = Long.valueOf(this.A00);
                    String str = this.A05;
                    CO7 co7 = (CO7) this.A02;
                    ThreadViewParams threadViewParams = (ThreadViewParams) this.A03;
                    c118315hSA0e.A0C(co7, fbUserSession, lValueOf, str, threadViewParams.A0E.name());
                    C273418w.A0E(c23374B5v.A0C).execute(new RunnableC28821DhK((Context) this.A01, c23374B5v, threadViewParams));
                    return;
                }
                return;
            case 2:
                Mailbox mailbox = (Mailbox) obj;
                NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(C56582SIw.A00, (MailboxFutureImpl) this.A04, mailbox);
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A02, false, 0, 1, notificationScopeListenForTaskCompletion, null, AbstractC56223RyW.A00(77), "IssuePollCreationForThreadTask", C22420AlK.A01(this, 74));
                return;
            default:
                return;
        }
    }
}
