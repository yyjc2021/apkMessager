package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.Tgv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59024Tgv implements MailboxCallback {
    public final /* synthetic */ C9T0 A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ PrivacyContext A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C59024Tgv(C9T0 c9t0, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, String str, String str2, String str3) {
        this.A00 = c9t0;
        this.A01 = mailboxFutureImpl;
        this.A02 = privacyContext;
        this.A03 = str;
        this.A04 = str2;
        this.A05 = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A01, false, 0, 1, null, this.A02, "MCAMailboxMessageList", "SetOpenVoiceMessageTranscription", C56229Ryd.A00(this, 25));
    }
}
