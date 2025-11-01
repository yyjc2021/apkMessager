package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Ti3, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59090Ti3 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C56308S0a A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;

    public C59090Ti3(C56308S0a c56308S0a, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, String str, String str2, String str3, String str4, int i, int i2, long j) {
        this.A03 = c56308S0a;
        this.A04 = mailboxFutureImpl;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A0A = str;
        this.A07 = str2;
        this.A08 = str3;
        this.A06 = number;
        this.A09 = str4;
        this.A05 = number2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A04;
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 10);
        L7B l7b = C56308S0a.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, "MCAMailboxMediaReceiverFetch", "MediaReceiverFetchTransportInsertReceiverFetchResponse", c56229RydA00);
    }
}
