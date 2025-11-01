package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Ths, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59079Ths implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ CB5 A02;
    public final /* synthetic */ Boolean A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public C59079Ths(MailboxFutureImpl mailboxFutureImpl, CB5 cb5, Boolean bool, Number number, String str, String str2, String str3, String str4, long j) {
        this.A02 = cb5;
        this.A01 = mailboxFutureImpl;
        this.A00 = j;
        this.A04 = number;
        this.A03 = bool;
        this.A06 = str;
        this.A08 = str2;
        this.A07 = str3;
        this.A05 = str4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A01, false, 0, 1, "MCAMailboxODDetectionPersistentStoreCQL", "PersistSafetyCheckReviewResult", C56229Ryd.A00(this, 38));
    }
}
