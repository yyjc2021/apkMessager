package p000X;

import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.simplejni.NativeHolder;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ThG, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59041ThG implements MailboxCallback {
    public final /* synthetic */ C34Q A00;
    public final /* synthetic */ C52742Wq A01;
    public final /* synthetic */ MailboxCallback A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ PrivacyContext A04;
    public final /* synthetic */ Boolean A05;
    public final /* synthetic */ Number A06;

    @NeverInline
    public C59041ThG(C34Q c34q, C52742Wq c52742Wq, MailboxCallback mailboxCallback, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, Boolean bool, Number number) {
        this.A01 = c52742Wq;
        this.A06 = number;
        this.A05 = bool;
        this.A04 = privacyContext;
        this.A00 = c34q;
        this.A02 = mailboxCallback;
        this.A03 = mailboxFutureImpl;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NativeHolder nativeHolder = (NativeHolder) MailboxCommunityJNI.dispatchOOOOOO(8, obj, this.A06, this.A05, this.A04, new C56244Ryt(this, 0));
        MailboxFutureImpl mailboxFutureImpl = this.A03;
        C34Q c34q = this.A00;
        c34q.A01(nativeHolder);
        mailboxFutureImpl.setResult(c34q);
    }
}
