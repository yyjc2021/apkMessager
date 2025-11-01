package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.ThP, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59050ThP implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ SJ0 A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C59050ThP(MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, SJ0 sj0, String str, String str2, long j, long j2) {
        this.A04 = sj0;
        this.A03 = mailboxFutureImpl;
        this.A02 = mailboxFutureImpl2;
        this.A00 = j;
        this.A01 = j2;
        this.A06 = str;
        this.A05 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, this.A02, false, 0, 1, MailboxFeature.listenForTaskCompletion(SJ0.A00, this.A03, mailbox), null, "MCAMailboxPublicChats", "SetContentBrandingMetadata", C56229Ryd.A00(this, 66));
    }
}
