package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class GxO implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ C32248F7z A04;
    public final /* synthetic */ MailboxFutureImpl A05;
    public final /* synthetic */ String A06;

    public GxO(C32248F7z c32248F7z, MailboxFutureImpl mailboxFutureImpl, String str, int i, int i2, int i3, long j) {
        this.A04 = c32248F7z;
        this.A05 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A03 = j;
        this.A06 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A05, false, 0, 1, "MCAMailboxInboxFollowupPrompts", "UpdatePromptImpression", ECV.A02(this, 103));
    }
}
