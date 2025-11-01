package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.ThJ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59044ThJ implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C79463md A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public C59044ThJ(C79463md c79463md, MailboxFutureImpl mailboxFutureImpl, Number number, String str, long j, boolean z, boolean z2) {
        this.A01 = c79463md;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
        this.A04 = str;
        this.A03 = number;
        this.A06 = z;
        this.A05 = z2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A02, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxFTS", "MessengerFTSACTQueryMessages", C56231Ryf.A00(this, 130));
    }
}
