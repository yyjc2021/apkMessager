package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* renamed from: X.Thz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59086Thz implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C52742Wq A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ List A0A;

    public C59086Thz(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, String str, String str2, String str3, String str4, List list, long j) {
        this.A01 = c52742Wq;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
        this.A09 = str;
        this.A06 = str2;
        this.A07 = str3;
        this.A0A = list;
        this.A03 = number;
        this.A05 = number2;
        this.A08 = str4;
        this.A04 = number3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A02;
        C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 47);
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, "MCAMailboxCommunity", "CreateCommunityChatSuggestion", c56231RyfA00);
    }
}
