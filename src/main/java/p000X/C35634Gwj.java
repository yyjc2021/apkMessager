package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Gwj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35634Gwj implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C131266Fs A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ boolean A03;

    public C35634Gwj(C131266Fs c131266Fs, MailboxFutureImpl mailboxFutureImpl, long j, boolean z) {
        this.A01 = c131266Fs;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
        this.A03 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A02, new G33(), 0, 0, AbstractC56223RyW.A00(23), "CutoverFetchOpenNavigationDataFromMessagePk", ECV.A02(this, 82));
    }
}
