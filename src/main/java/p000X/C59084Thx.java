package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Thx */
/* loaded from: classes11.dex */
public final class C59084Thx implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ CBN A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ Number A09;

    public C59084Thx(CBN cbn, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, int i, long j) {
        this.A02 = cbn;
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A07 = number;
        this.A05 = number2;
        this.A04 = number3;
        this.A06 = number4;
        this.A09 = number5;
        this.A08 = number6;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A03, false, 0, 1, AbstractC22351AkC.A00(109), "FilteredThreadsRangesQuery", C56231Ryf.A00(this, StringTreeSet.OFFSET_BASE_ENCODING));
    }
}
