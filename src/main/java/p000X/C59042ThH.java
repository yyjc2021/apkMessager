package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.ThH, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59042ThH implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C25728CAs A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C59042ThH(C25728CAs c25728CAs, MailboxFutureImpl mailboxFutureImpl, Number number, String str, String str2, String str3, long j) {
        this.A01 = c25728CAs;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
        this.A06 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A03 = number;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A02, false, 0, 1, "MCAMailboxComposer", "SaveComposerState", C56231Ryf.A00(this, 97));
    }
}
