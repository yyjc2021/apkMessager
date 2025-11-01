package p000X;

import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.simplejni.NativeHolder;

/* loaded from: classes6.dex */
public final class DTH implements MailboxCallback {

    /* renamed from: $t */
    public final int f1342$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public DTH(int i, long j, long j2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1342$t = i;
        this.A02 = obj2;
        this.A01 = j;
        this.A00 = j2;
        this.A04 = obj4;
        this.A05 = obj;
        this.A03 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f1342$t != 0) {
            NativeHolder nativeHolder = (NativeHolder) MailboxCommunityJNI.dispatchOJJOOO(12, this.A01, this.A00, obj, this.A04, C22388Ako.A00(this, 20));
            MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A03;
            AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A05;
            abstractC89134Dp.A01(nativeHolder);
            mailboxObservableImpl.setResult(abstractC89134Dp);
            return;
        }
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A04;
        PrivacyContext privacyContext = (PrivacyContext) this.A05;
        C22420AlK c22420AlKA01 = C22420AlK.A01(this, 18);
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, null, privacyContext, "MCAMailboxCommunity", "RemoveCommunityMember", c22420AlKA01);
    }
}
