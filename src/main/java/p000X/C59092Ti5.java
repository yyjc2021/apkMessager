package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Ti5, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59092Ti5 implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ C46264LvG A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;

    public C59092Ti5(MailboxFutureImpl mailboxFutureImpl, C46264LvG c46264LvG, String str, String str2, String str3, String str4, String str5, long j, long j2, long j3, long j4) {
        this.A05 = c46264LvG;
        this.A04 = mailboxFutureImpl;
        this.A03 = j;
        this.A00 = j2;
        this.A01 = j3;
        this.A02 = j4;
        this.A06 = str;
        this.A07 = str2;
        this.A09 = str3;
        this.A0A = str4;
        this.A08 = str5;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A04;
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 55);
        String strA00 = ECE.A00(114);
        L7B l7b = C46264LvG.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, strA00, "SendOpgP2PTransaction", c56229RydA00);
    }
}
