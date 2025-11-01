package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.7uZ */
/* loaded from: classes5.dex */
public final class C168647uZ implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ PrivacyContext A02;
    public final /* synthetic */ C140196hD A03;
    public final /* synthetic */ Boolean A04;
    public final /* synthetic */ String A05;

    public C168647uZ(MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, C140196hD c140196hD, Boolean bool, String str, long j) {
        this.A03 = c140196hD;
        this.A01 = mailboxFutureImpl;
        this.A02 = privacyContext;
        this.A00 = j;
        this.A05 = str;
        this.A04 = bool;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A01, false, 0, 1, null, this.A02, "MCAMailboxProactiveWarnings", "FetchClientThreadProactiveWarningContactLevelIfNeeded", new C188468uX(this, 0));
    }
}
