package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;
import com.facebook.tam.mca.MailboxTamJNI;

/* renamed from: X.L9j, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44870L9j implements MailboxCallback {

    /* renamed from: $t */
    public final int f2667$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C44870L9j(C1070751e c1070751e, C37781kC c37781kC, String str, int i, int i2) {
        this.f2667$t = i2;
        this.A01 = c37781kC;
        this.A00 = i;
        if (3 - i2 != 0) {
            this.A03 = str;
            this.A02 = c1070751e;
        } else {
            this.A02 = c1070751e;
            this.A03 = str;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        int i;
        String str;
        int i2;
        switch (this.f2667$t) {
            case 0:
                accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C2S9.A00, 7);
                notificationScopeA00 = C44816L6x.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G, 10);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                i = this.A00;
                str = this.A03;
                i2 = 51;
                break;
            case 1:
                accountSession = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C2S9.A00, 6);
                notificationScopeA00 = C44816L6x.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 12);
                ECF.A1U(notificationScopeA00, this.A02, strA1G2);
                i = this.A00;
                str = this.A03;
                i2 = 55;
                break;
            case 2:
                Mailbox mailbox = (Mailbox) obj;
                String strA1G3 = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 38);
                NotificationScope notificationScopeA002 = C44816L6x.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G3, 26);
                ECF.A1U(notificationScopeA002, this.A02, strA1G3);
                MailboxSDKJNI.dispatchVOOO(90, mailbox, this.A03, notificationScopeA002);
                return;
            case 3:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                L7S l7sA00 = L7S.A00(this, 69);
                L7B l7b = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0R, 0, 0, "MCAMailboxTam", "TamClientQuerySavedSticker", l7sA00);
                return;
            default:
                AbstractC1070851f.A06(this.A00);
                ((MailboxObservableImpl) this.A02).setResult(MailboxTamJNI.dispatchOOOOO(9, obj, this.A03, null, null));
                return;
        }
        MailboxCoreJNI.dispatchVIOOO(i2, i, accountSession, str, notificationScopeA00);
    }

    public C44870L9j(Object obj, Object obj2, String str, int i, int i2) {
        this.f2667$t = i2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = i;
        this.A03 = str;
    }
}
