package p000X;

import com.facebook.messagerequestssdk.mca.MailboxMessageRequestsSDKJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.ThV */
/* loaded from: classes11.dex */
public final class C59056ThV implements MailboxCallback {

    /* renamed from: $t */
    public final int f3397$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public C59056ThV(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        this.f3397$t = i;
        this.A04 = obj5;
        this.A01 = obj;
        this.A00 = obj3;
        this.A02 = obj4;
        this.A05 = str;
        this.A03 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String string;
        Object obj2;
        switch (this.f3397$t) {
            case 0:
                Mailbox mailbox = (Mailbox) obj;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A01, ECF.A0x(null), 0, 1, AbstractC56224RyX.A0Z(LAD.A00, mailbox, this.A02), null, "MCAMailboxAvatarArtifacto", "IssueAvatarTemplatePackArtifactsRequestForTemplateNames", C56231Ryf.A00(this, 19));
                break;
            case 1:
                Mailbox mailbox2 = (Mailbox) obj;
                L7B l7b = C56580SIu.A00;
                NotificationScope notificationScopeA0Z = AbstractC56224RyX.A0Z(l7b, mailbox2, this.A04);
                String strA1G = ECF.A1G(l7b, 1);
                NotificationScope notificationScopeA01 = mailbox2.getSessionedNotificationCenterCallbackManager().A01(new C56243Rys(strA1G, this, 41), strA1G, 1);
                ECF.A1U(notificationScopeA01, this.A01, strA1G);
                MailboxMessageRequestsSDKJNI.dispatchVOOOOOO(1, mailbox2, this.A03, this.A05, this.A02, notificationScopeA01, notificationScopeA0Z);
                break;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C0Ma c0Ma = (C0Ma) this.A01;
                C24750yX.A0F(c0Ma);
                EnumC198449Za enumC198449Za = (EnumC198449Za) this.A00;
                if (mailboxNullable == null || (obj2 = mailboxNullable.value) == null || (string = obj2.toString()) == null) {
                    string = "-1";
                }
                EnumC56823SXl enumC56823SXl = (EnumC56823SXl) this.A02;
                String str = this.A05;
                if (str == null) {
                    str = "";
                }
                EnumC77263iL enumC77263iL = (EnumC77263iL) this.A03;
                S9P s9p = new S9P();
                AbstractC56224RyX.A0s(enumC198449Za, s9p, string);
                s9p.A01(enumC56823SXl, "poll_type");
                s9p.A07("exception_message", str);
                AbstractC56224RyX.A0r(enumC77263iL, c0Ma, s9p);
                break;
        }
    }
}
