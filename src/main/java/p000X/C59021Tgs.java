package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Tgs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59021Tgs implements MailboxCallback {
    public final /* synthetic */ double A00;
    public final /* synthetic */ double A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ C119555kK A04;
    public final /* synthetic */ MailboxFutureImpl A05;

    public C59021Tgs(C119555kK c119555kK, MailboxFutureImpl mailboxFutureImpl, double d, double d2, long j, long j2) {
        this.A04 = c119555kK;
        this.A05 = mailboxFutureImpl;
        this.A00 = d;
        this.A01 = d2;
        this.A03 = j;
        this.A02 = j2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A05, false, 0, 1, "MCAMailboxLocationSharing", "UpdateLiveLocationSessionCoordinates", C56231Ryf.A00(this, 167));
    }
}
