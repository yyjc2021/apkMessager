package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.simplejni.NativeHolder;
import com.facebook.threadactionsystem.mca.MailboxThreadActionSystemJNI;

/* loaded from: classes5.dex */
public final class AF6 implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ C9T6 A03;
    public final /* synthetic */ C9T2 A04;
    public final /* synthetic */ boolean A05;

    public AF6(MailboxFutureImpl mailboxFutureImpl, C9T6 c9t6, C9T2 c9t2, long j, long j2, boolean z) {
        this.A04 = c9t2;
        this.A01 = j;
        this.A00 = j2;
        this.A03 = c9t6;
        this.A05 = z;
        this.A02 = mailboxFutureImpl;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NativeHolder nativeHolder = (NativeHolder) MailboxThreadActionSystemJNI.dispatchOJJOOZ(0, this.A01, this.A00, obj, new C187208rO(this, 36), this.A05);
        MailboxFutureImpl mailboxFutureImpl = this.A02;
        C9T6 c9t6 = this.A03;
        c9t6.A01(nativeHolder);
        mailboxFutureImpl.setResult(c9t6);
    }
}
