package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class EGZ implements MailboxCallback {

    /* renamed from: $t */
    public final int f1659$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    public EGZ(int i, long j, Object obj, Object obj2) {
        this.f1659$t = i;
        this.A01 = obj2;
        this.A02 = obj;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Object c34037G1f;
        C30184ECb c30184ECbA00;
        String str;
        String str2;
        int i;
        int i2;
        int i3 = this.f1659$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
        switch (i3) {
            case 0:
                c34037G1f = new C34037G1f();
                c30184ECbA00 = C30184ECb.A00(this, 39);
                str = "MCAMailboxShim";
                str2 = "SHIMThreadsGetClientThreadPkAndJidFromFbid";
                i = 0;
                L7B l7b = C112715Pz.A00;
                i2 = i;
                break;
            case 1:
                i = 0;
                c34037G1f = false;
                c30184ECbA00 = C30184ECb.A00(this, 47);
                str = "MCAMailboxStories";
                str2 = "StoryOptimisticDelete";
                i2 = 1;
                L7B l7b2 = C2TU.A00;
                break;
            case 2:
                c34037G1f = AbstractC165617oR.A0R();
                c30184ECbA00 = C30184ECb.A00(this, 55);
                str = "MCAMailboxStories";
                str2 = "StorySettingsByOwnerId";
                i = 0;
                L7B l7b3 = C2TU.A00;
                i2 = i;
                break;
            default:
                i = 0;
                c34037G1f = false;
                c30184ECbA00 = C30184ECb.A00(this, 72);
                str = "MCAMailboxVoiceMessages";
                str2 = "DeleteOldVoiceMessagesProgress";
                i2 = 1;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c34037G1f, i, i2, str, str2, c30184ECbA00);
    }
}
