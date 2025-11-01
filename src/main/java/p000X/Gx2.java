package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class Gx2 implements MailboxCallback {
    public final /* synthetic */ double A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ C32245F7w A03;
    public final /* synthetic */ String A04;

    public Gx2(MailboxFutureImpl mailboxFutureImpl, C32245F7w c32245F7w, String str, double d, long j) {
        this.A03 = c32245F7w;
        this.A02 = mailboxFutureImpl;
        this.A00 = d;
        this.A01 = j;
        this.A04 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A02, false, 0, 1, "MCAMailboxVoiceMessages", "InsertVoiceMessagesProgress", C30184ECb.A00(this, 74));
    }
}
