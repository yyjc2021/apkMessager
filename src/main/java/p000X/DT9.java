package p000X;

import com.facebook.msgpinnedmessages.mca.MailboxMSGPinnedMessagesJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes6.dex */
public final class DT9 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ C46266LvI A04;
    public final /* synthetic */ MailboxFutureImpl A05;

    public DT9(C46266LvI c46266LvI, MailboxFutureImpl mailboxFutureImpl, int i, long j, long j2, long j3) {
        this.A04 = c46266LvI;
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
        this.A03 = j3;
        this.A05 = mailboxFutureImpl;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxMSGPinnedMessagesJNI.dispatchVIJJJO(2, this.A00, this.A01, this.A02, this.A03, obj);
        this.A05.setResult(null);
    }
}
