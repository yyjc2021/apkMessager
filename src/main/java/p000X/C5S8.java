package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.simplejni.NativeHolder;
import com.facebook.threadtheme.mca.MailboxThreadThemeJNI;

/* renamed from: X.5S8 */
/* loaded from: classes4.dex */
public final class C5S8 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ C5S7 A03;
    public final /* synthetic */ C113045Rr A04;
    public final /* synthetic */ Number A05;

    public C5S8(MailboxFutureImpl mailboxFutureImpl, C5S7 c5s7, C113045Rr c113045Rr, Number number, int i, long j) {
        this.A04 = c113045Rr;
        this.A00 = i;
        this.A01 = j;
        this.A05 = number;
        this.A03 = c5s7;
        this.A02 = mailboxFutureImpl;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NativeHolder nativeHolder = (NativeHolder) MailboxThreadThemeJNI.dispatchOIJOOO(0, this.A00, this.A01, obj, this.A05, new C187358rd(this, 31));
        MailboxFutureImpl mailboxFutureImpl = this.A02;
        C5S7 c5s7 = this.A03;
        c5s7.A01(nativeHolder);
        mailboxFutureImpl.setResult(c5s7);
    }
}
