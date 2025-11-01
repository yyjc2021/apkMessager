package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Thg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59067Thg implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ C5Y4 A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public C59067Thg(MailboxFutureImpl mailboxFutureImpl, C5Y4 c5y4, Number number, Number number2, String str, String str2, String str3, long j) {
        this.A02 = c5y4;
        this.A01 = mailboxFutureImpl;
        this.A00 = j;
        this.A06 = str;
        this.A04 = number;
        this.A03 = number2;
        this.A05 = str2;
        this.A07 = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A01, new TBB(), 0, 1, "MCAMailboxPushNotifications", "AddNotificationDedupByNotifType", C56229Ryd.A00(this, 75));
    }
}
