package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.ThK, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59045ThK implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C118445hi A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ boolean A06;

    public C59045ThK(C118445hi c118445hi, MailboxFutureImpl mailboxFutureImpl, Number number, int i, long j, long j2, boolean z) {
        this.A03 = c118445hi;
        this.A04 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
        this.A05 = number;
        this.A06 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A04, false, 0, 1, "MCAMailboxJewelNotification", "SetJewelSecurityAlert", C56231Ryf.A00(this, 157));
    }
}
