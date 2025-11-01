package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Gwt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35644Gwt implements MailboxCallback {

    /* renamed from: $t */
    public final int f1962$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    @NeverInline
    public C35644Gwt(Object obj, Object obj2, String str, int i, boolean z) {
        this.f1962$t = i;
        this.A00 = obj;
        this.A02 = str;
        this.A01 = obj2;
        this.A03 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object g2r;
        ECV ecvA02;
        String str;
        String str2;
        Object obj2;
        switch (this.f1962$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                g2r = false;
                ecvA02 = ECV.A02(this, 112);
                str = "MCAMailboxMemories";
                str2 = "UpdateMemoriesIsOptIn";
                break;
            case 1:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (obj2 = mailboxNullable.value) == null) {
                    return;
                }
                String str3 = this.A02;
                ThreadKey threadKey = (ThreadKey) this.A01;
                boolean z = this.A03;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_customthreads_picker_open");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("picker_type", "chat_colors_picker");
                    c62112rgA0A.A7f("thread_key", obj2.toString());
                    c62112rgA0A.A7f("nav_source", str3);
                    AbstractC22361AkM.A18(c62112rgA0A, threadKey);
                    c62112rgA0A.A7f("thread_id", obj2.toString());
                    c62112rgA0A.A5N(AbstractC44809L6o.A00(StringTreeSet.OFFSET_BASE_ENCODING), Boolean.valueOf(z));
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                g2r = new G2r();
                ecvA02 = ECV.A02(this, 164);
                str = "MCAMailboxReplyReminderDigest";
                str2 = "IsThreadEligible";
                i = 0;
                break;
            default:
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, g2r, i, 1, str, str2, ecvA02);
    }
}
