package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.The, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59065The implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ long A04;
    public final /* synthetic */ C119555kK A05;
    public final /* synthetic */ MailboxFutureImpl A06;
    public final /* synthetic */ String A07;

    public C59065The(C119555kK c119555kK, MailboxFutureImpl mailboxFutureImpl, String str, long j, long j2, long j3, long j4, long j5) {
        this.A05 = c119555kK;
        this.A06 = mailboxFutureImpl;
        this.A00 = j;
        this.A02 = j2;
        this.A03 = j3;
        this.A04 = j4;
        this.A01 = j5;
        this.A07 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A06, false, 0, 1, "MCAMailboxLocationSharing", "LocationSharingUpsertClientLiveLocationSession", C56231Ryf.A00(this, 163));
    }
}
