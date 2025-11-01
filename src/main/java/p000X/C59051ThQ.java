package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.ThQ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59051ThQ implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ C5Y4 A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C59051ThQ(MailboxFutureImpl mailboxFutureImpl, C5Y4 c5y4, String str, String str2, String str3, String str4, long j) {
        this.A02 = c5y4;
        this.A01 = mailboxFutureImpl;
        this.A00 = j;
        this.A04 = str;
        this.A05 = str2;
        this.A03 = str3;
        this.A06 = str4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A01, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxPushNotifications", "AddDisplayedNotification", C56229Ryd.A00(this, 72));
    }
}
