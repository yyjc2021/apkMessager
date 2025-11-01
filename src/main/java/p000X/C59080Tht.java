package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Tht, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59080Tht implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ CB7 A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public C59080Tht(MailboxFutureImpl mailboxFutureImpl, CB7 cb7, String str, String str2, String str3, String str4, String str5, String str6, long j) {
        this.A02 = cb7;
        this.A01 = mailboxFutureImpl;
        this.A00 = j;
        this.A05 = str;
        this.A08 = str2;
        this.A07 = str3;
        this.A04 = str4;
        this.A03 = str5;
        this.A06 = str6;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A01, false, 0, 1, "MCAMailboxProfileDirectory", "SendFbProfileDirectoryItemXmaMessage", C56229Ryd.A00(this, 63));
    }
}
