package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messengerpsi.mca.MailboxMessengerPSIJNI;
import com.facebook.messengerrankingextension.mca.MailboxMessengerRankingExtensionJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Gws */
/* loaded from: classes7.dex */
public final class C35643Gws implements MailboxCallback {

    /* renamed from: $t */
    public final int f1961$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public C35643Gws(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1961$t = i;
        this.A00 = obj;
        this.A03 = obj2;
        this.A01 = obj3;
        this.A02 = obj4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA06;
        MailboxCallback c59118TiV;
        switch (this.f1961$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                ECV ecvA02 = ECV.A02(this, 33);
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, "MCAMailboxCommunity", "IssueUpdateCommunityListNewBadgeSeenCount", ecvA02);
                return;
            case 1:
                if (!AnonymousClass001.A1U(obj)) {
                    ECG.A1S((AbstractC62992t9) this.A01, false);
                    return;
                }
                C1738789y c1738789y = (C1738789y) this.A03;
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c1738789y.A02);
                ThreadKey threadKey = (ThreadKey) this.A02;
                long jA0x = threadKey.A0x();
                C30265EFs c30265EFs = new C30265EFs(4, this.A01, threadKey, this.A00, c1738789y);
                z = false;
                interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c30265EFs);
                c59118TiV = new C59118TiV(2, jA0x, mailboxFeatureA0Z, mailboxFutureImplA06);
                break;
            case 2:
                if (AnonymousClass001.A1U(obj)) {
                    MailboxFeature mailboxFeature = (MailboxFeature) this.A02;
                    ThreadKey threadKey2 = (ThreadKey) this.A03;
                    long j = threadKey2.A02;
                    EDN edn = new EDN(26, this.A01, this.A00, threadKey2);
                    z = false;
                    interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, edn);
                    c59118TiV = C35681Gye.A00(mailboxFeature, mailboxFutureImplA06, 16, j);
                    break;
                } else {
                    return;
                }
            case 3:
                AtomicInteger atomicInteger = (AtomicInteger) this.A01;
                atomicInteger.incrementAndGet();
                if (!((Boolean) obj).booleanValue()) {
                    ((AtomicBoolean) this.A02).set(true);
                }
                if (atomicInteger.get() == ((AbstractCollection) this.A03).size()) {
                    ((HO7) this.A00).CQT(!((AtomicBoolean) this.A02).get());
                    return;
                }
                return;
            case 4:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C101754p6.A00, 19);
                NotificationScope notificationScopeA00 = C35687Gyl.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 8);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                MailboxMessengerPSIJNI.dispatchVOOOO(14, accountSession, this.A02, this.A03, notificationScopeA00);
                return;
            default:
                Mailbox mailbox = (Mailbox) obj;
                String strA1G2 = ECF.A1G(C5XP.A00, 2);
                NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new ECO(strA1G2, this, 7), strA1G2, 1);
                ECF.A1U(notificationScopeA01, this.A01, strA1G2);
                MailboxMessengerRankingExtensionJNI.dispatchVOOOOOZ(1, mailbox, "mldw_key", this.A02, this.A03, notificationScopeA01, false);
                return;
        }
        if (interfaceExecutorC879147rARm.CtE(c59118TiV)) {
            return;
        }
        mailboxFutureImplA06.cancel(z);
    }
}
