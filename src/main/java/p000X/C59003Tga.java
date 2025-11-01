package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Tga, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59003Tga implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C9Sy A03;
    public final /* synthetic */ MailboxFutureImpl A04;

    public C59003Tga(C9Sy c9Sy, MailboxFutureImpl mailboxFutureImpl, int i, int i2, int i3) {
        this.A03 = c9Sy;
        this.A04 = mailboxFutureImpl;
        this.A02 = i;
        this.A01 = i2;
        this.A00 = i3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A04, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxInbox", "GetInboxUnreadMessages", C56231Ryf.A00(this, 142));
    }
}
