package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.Tgu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59023Tgu implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C9T0 A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ PrivacyContext A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C59023Tgu(C9T0 c9t0, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, String str, String str2, long j) {
        this.A01 = c9t0;
        this.A02 = mailboxFutureImpl;
        this.A03 = privacyContext;
        this.A00 = j;
        this.A04 = str;
        this.A05 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A02, false, 0, 1, null, this.A03, "MCAMailboxMessageList", "SetE2eeVoiceMessageTranscription", C56229Ryd.A00(this, 24));
    }
}
