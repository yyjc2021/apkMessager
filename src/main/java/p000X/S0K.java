package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes11.dex */
public final class S0K implements MailboxCallback {

    /* renamed from: $t */
    public final int f3288$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    public S0K(Object obj, Object obj2, Object obj3, String str, String str2, int i, long j) {
        this.f3288$t = i;
        this.A01 = obj;
        this.A00 = j;
        this.A05 = str;
        this.A03 = obj2;
        this.A04 = str2;
        this.A02 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        boolean z;
        Mailbox mailbox;
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z2;
        C56230Rye c56230RyeA00;
        PrivacyContext privacyContext;
        String str;
        String str2;
        switch (this.f3288$t) {
            case 0:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, false, 0, 1, "MCAMailboxBusinessInbox", "EditBusinessSavedReplies", C56231Ryf.A00(this, 26));
                return;
            case 1:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                C02M.A05("MessageThreadEventLogger.impression.e2ee", 1197059681);
                Number number = (Number) mailboxNullable.value;
                if (number != null) {
                    z = AbstractC93744aC.A0Y(number) != null;
                }
                C56332fO c56332fO = (C56332fO) this.A01;
                c56332fO.A0C("event_type", "thread_impression_event");
                c56332fO.A0C("thread_id", String.valueOf(this.A00));
                c56332fO.A0C(TraceFieldType.TransportType, this.A05);
                c56332fO.A0E(Boolean.valueOf(z));
                c56332fO.A0C("thread_type", ((ThreadKey) this.A03).A06.toString());
                c56332fO.A0C("entry_point", this.A04);
                c56332fO.A0A("is_default_e2ee", (Boolean) this.A02);
                c56332fO.Beo();
                C02M.A00(-28927995);
                return;
            case 2:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C56584SIy.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z2 = false;
                c56230RyeA00 = C56230Rye.A00(this, 41);
                privacyContext = null;
                str = "MCAMailboxTranslation";
                str2 = "TranslateMessageInE2EEThread";
                break;
            default:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C56584SIy.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z2 = false;
                c56230RyeA00 = C56230Rye.A00(this, 42);
                privacyContext = null;
                str = "MCAMailboxTranslation";
                str2 = "TranslateMessageInThread";
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z2, i, 1, notificationScopeA0Z, privacyContext, str, str2, c56230RyeA00);
    }
}
