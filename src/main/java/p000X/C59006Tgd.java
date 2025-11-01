package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.Tgd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59006Tgd implements MailboxCallback {
    public final /* synthetic */ MailboxFutureImpl A00;
    public final /* synthetic */ PrivacyContext A01;
    public final /* synthetic */ C2OJ A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public C59006Tgd(MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, C2OJ c2oj, String str, boolean z) {
        this.A02 = c2oj;
        this.A00 = mailboxFutureImpl;
        this.A01 = privacyContext;
        this.A03 = str;
        this.A04 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A00, false, 0, 1, null, this.A01, "MCAMailboxPresence", "ReportUserPresenceSetting", C56229Ryd.A00(this, 58));
    }
}
