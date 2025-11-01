package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.DSx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28277DSx implements MailboxCallback {

    /* renamed from: $t */
    public final int f1329$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public C28277DSx(int i, Object obj, Object obj2, boolean z) {
        this.f1329$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C22420AlK c22420AlKA01;
        String str;
        String str2;
        int i = this.f1329$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A01;
        switch (i) {
            case 0:
                c22420AlKA01 = C22420AlK.A01(this, 65);
                str = "MCAMailboxMessagingPrivacySettings";
                str2 = "UpdateAIEntityLookupSettings";
                break;
            case 1:
                c22420AlKA01 = C22420AlK.A01(this, 66);
                str = "MCAMailboxMessagingPrivacySettings";
                str2 = "UpdateSharedWithYouSettings";
                break;
            default:
                c22420AlKA01 = C22420AlK.A01(this, 84);
                str = "MCAMailboxPushNotifications";
                str2 = "OptimisticallyUpdateMessengerMemoriesNotifEnabled";
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, str, str2, c22420AlKA01);
    }
}
