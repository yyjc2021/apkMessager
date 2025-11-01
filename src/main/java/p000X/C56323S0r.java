package p000X;

import com.facebook.cuckoo.mca.MailboxCuckooJNI;
import com.facebook.messagerequestssdk.mca.MailboxMessageRequestsSDKJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.S0r, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56323S0r implements MailboxCallback {

    /* renamed from: $t */
    public final int f3300$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C56323S0r(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f3300$t = i;
        this.A03 = obj4;
        this.A00 = obj;
        this.A04 = str;
        this.A01 = obj3;
        this.A02 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String string;
        Object obj2;
        String string2;
        Object obj3;
        switch (this.f3300$t) {
            case 0:
                Mailbox mailbox = (Mailbox) obj;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A01, ECF.A0x(null), 0, 1, AbstractC56224RyX.A0Z(LAD.A00, mailbox, this.A02), null, "MCAMailboxAvatarArtifacto", "IssueAvatarTemplatePackArtifactsRequestForWholePack", C56231Ryf.A00(this, 20));
                break;
            case 1:
                Mailbox mailbox2 = (Mailbox) obj;
                String strA1G = ECF.A1G(CBS.A00, 0);
                NotificationScope notificationScopeA00 = C56243Rys.A00(mailbox2.getSessionedNotificationCenterCallbackManager(), this, strA1G, 15);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                MailboxCuckooJNI.dispatchVOOOOO(0, mailbox2, this.A04, this.A03, this.A01, notificationScopeA00);
                break;
            case 2:
                Mailbox mailbox3 = (Mailbox) obj;
                L7B l7b = C56580SIu.A00;
                NotificationScope notificationScopeA0Z = AbstractC56224RyX.A0Z(l7b, mailbox3, this.A02);
                String strA1G2 = ECF.A1G(l7b, 0);
                NotificationScope notificationScopeA002 = C56233Ryh.A00(mailbox3.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 25);
                ECF.A1U(notificationScopeA002, this.A01, strA1G2);
                MailboxMessageRequestsSDKJNI.dispatchVOOOOOO(0, mailbox3, this.A03, this.A04, null, notificationScopeA002, notificationScopeA0Z);
                break;
            case 3:
                ((List) (AnonymousClass001.A1U(obj) ? this.A01 : this.A02)).add(this.A04);
                if (((AtomicInteger) this.A03).decrementAndGet() <= 0) {
                    C27519Cwb c27519Cwb = (C27519Cwb) this.A00;
                    C24750yX.A0F(this.A01);
                    C24750yX.A0F(this.A02);
                    c27519Cwb.A00();
                    break;
                }
                break;
            case 4:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C0Ma c0Ma = (C0Ma) this.A00;
                C24750yX.A0F(c0Ma);
                if (mailboxNullable == null || (obj2 = mailboxNullable.value) == null || (string = obj2.toString()) == null) {
                    string = "-1";
                }
                String str = this.A04;
                if (str == null) {
                    str = "";
                }
                EnumC56823SXl enumC56823SXl = (EnumC56823SXl) this.A01;
                EnumC77263iL enumC77263iL = (EnumC77263iL) this.A02;
                S9L s9l = new S9L();
                s9l.A07("thread_id", string);
                s9l.A07("exception_message", str);
                AbstractC56225RyY.A1C(enumC56823SXl, enumC77263iL, c0Ma, s9l);
                break;
            default:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C56332fO c56332fO = (C56332fO) this.A01;
                C24750yX.A0F(c56332fO);
                if (mailboxNullable2 == null || (obj3 = mailboxNullable2.value) == null || (string2 = obj3.toString()) == null) {
                    string2 = "-1";
                }
                String str2 = this.A04;
                EnumC198449Za enumC198449Za = (EnumC198449Za) this.A00;
                EnumC56823SXl enumC56823SXl2 = EnumC56823SXl.TEXT_POLL;
                EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00((ThreadKey) this.A02);
                S9R s9r = new S9R();
                C24750yX.A0F(str2);
                s9r.A07("question_id", str2);
                if (enumC198449Za == null) {
                    enumC198449Za = EnumC198449Za.UNKNOWN;
                }
                s9r.A01(enumC198449Za, "entry_point");
                s9r.A01(enumC56823SXl2, "poll_type");
                s9r.A07("thread_id", string2);
                AbstractC56224RyX.A0r(enumC77263iLA00, c56332fO, s9r);
                break;
        }
    }
}
