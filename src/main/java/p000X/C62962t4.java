package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.securemessage.mca.MailboxSecureMessageJNI;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;

/* renamed from: X.2t4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62962t4 implements MailboxCallback {

    /* renamed from: $t */
    public final int f216$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public C62962t4(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f216$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A01 = obj4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ImmutableList immutableListA02;
        switch (this.f216$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                PrivacyContext privacyContext = (PrivacyContext) this.A03;
                ECV ecv = new ECV(this, 59);
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, null, privacyContext, "MCAMailboxCommunity", "VerifyCommunityListSynced", ecv);
                break;
            case 1:
                AccountSession accountSession = (AccountSession) obj;
                String str = (String) C2S9.A00.A00(48);
                NotificationScope notificationScopeA00 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A00(new ECO(str, this, 4), str);
                ((MailboxFutureImpl) this.A01).setNotification(str, notificationScopeA00);
                MailboxCoreJNI.dispatchVOOOO(5, accountSession, this.A03, this.A02, notificationScopeA00);
                break;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                try {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    C477928l c477928l = (C477928l) this.A01;
                    if (c477928l.A0C && (immutableListA02 = c477928l.A02()) != null) {
                        hashSetA0x.addAll(immutableListA02);
                    }
                    C2JU c2ju = (C2JU) mailboxNullable.value;
                    ImmutableList.Builder builder = new ImmutableList.Builder();
                    if (c2ju != null) {
                        for (int i = 0; i < c2ju.mResultSet.getCount(); i++) {
                            builder.add(((InterfaceC90764Lk) this.A03).Apy(((C475527g) this.A00).A00, c2ju, i));
                            hashSetA0x.remove(Long.valueOf(c2ju.mResultSet.getLong(i, 0)));
                        }
                    }
                    C475527g.A04((C475527g) this.A00, hashSetA0x);
                    ImmutableList immutableListBuild = builder.build();
                    immutableListBuild.size();
                    ((SettableFuture) this.A02).set(immutableListBuild);
                    break;
                } catch (Throwable th) {
                    C18960nH.A0Q("MsysContactAdapterImpl", th, "loadContactList failed");
                    ((AbstractC62992t9) this.A02).setException(th);
                    return;
                }
                break;
            default:
                Mailbox mailbox = (Mailbox) obj;
                String str2 = (String) F85.A00.A00(53);
                NotificationScope notificationScopeA002 = mailbox.getSessionedNotificationCenterCallbackManager().A00(new ECO(str2, this, 42), str2);
                ((MailboxFutureImpl) this.A01).setNotification(str2, notificationScopeA002);
                MailboxSecureMessageJNI.dispatchVOOOO(18, mailbox, this.A03, this.A02, notificationScopeA002);
                break;
        }
    }
}
