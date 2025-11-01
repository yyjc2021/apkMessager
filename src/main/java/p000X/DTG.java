package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.sharedalbum.mca.MailboxSharedAlbumJNI;
import java.util.List;

/* loaded from: classes6.dex */
public final class DTG implements MailboxCallback {

    /* renamed from: $t */
    public final int f1341$t;
    public final long A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public DTG(MailboxFutureImpl mailboxFutureImpl, CBE cbe, List list, int i, long j, long j2, long j3) {
        this.f1341$t = i;
        this.A03 = cbe;
        this.A01 = j;
        this.A02 = j2;
        this.A00 = j3;
        this.A05 = list;
        this.A04 = mailboxFutureImpl;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.f1341$t;
        MailboxSharedAlbumJNI.dispatchVJJJOO(i != 0 ? 15 : 14, this.A01, this.A02, this.A00, obj, this.A05);
        ((MailboxObservableImpl) this.A04).setResult(null);
    }
}
