package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Thf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59066Thf implements MailboxCallback {
    public final /* synthetic */ double A00;
    public final /* synthetic */ double A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ long A04;
    public final /* synthetic */ long A05;
    public final /* synthetic */ C119555kK A06;
    public final /* synthetic */ MailboxFutureImpl A07;

    public C59066Thf(C119555kK c119555kK, MailboxFutureImpl mailboxFutureImpl, double d, double d2, long j, long j2, long j3, long j4) {
        this.A06 = c119555kK;
        this.A07 = mailboxFutureImpl;
        this.A00 = d;
        this.A01 = d2;
        this.A05 = j;
        this.A03 = j2;
        this.A04 = j3;
        this.A02 = j4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A07, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxLocationSharing", "OptimisticInsertLiveLocationSession", C56231Ryf.A00(this, 166));
    }
}
