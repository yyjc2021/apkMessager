package p000X;

import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.advancedcryptotransportcorecrypto.mca.MailboxAdvancedCryptoTransportCoreCryptoJNI;
import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.messaging.communitymessaging.plugins.groupchatupgrades.seecommunitythreadviewbannerctahandler.C0134xd7f80ac2;
import com.facebook.messaging.marketplace.banner.plugins.opennativecta.MarketplaceOpenNativeCtaHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.plugins.core.msysmutation.PollMutationMsysImplementation;
import com.facebook.messaging.polling.plugins.core.tammutation.PollMutationTamImplementation;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mca.SlimMailbox;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Ryg */
/* loaded from: classes11.dex */
public final class C56232Ryg implements MailboxCallback {

    /* renamed from: $t */
    public final int f3255$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C56232Ryg(C22I c22i, C22K c22k, int i) {
        this.f3255$t = i;
        if (16 - i != 0) {
            this.A00 = c22i;
            this.A01 = c22k;
        } else {
            this.A01 = c22k;
            this.A00 = c22i;
        }
    }

    public static void A00(Object obj, Object obj2) {
        C56232Ryg c56232Ryg = (C56232Ryg) obj;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj2);
        if (ecsA0e == null || C18N.A04(ecsA0e) <= 0) {
            return;
        }
        if (ecsA0e.mResultSet.getString(0, 5) != null || ecsA0e.mResultSet.getString(0, 6) != null) {
            MarketplaceOpenNativeCtaHandler marketplaceOpenNativeCtaHandler = (MarketplaceOpenNativeCtaHandler) c56232Ryg.A01;
            Fg1 fg1 = (Fg1) C273418w.A0D(marketplaceOpenNativeCtaHandler.A03);
            FbUserSession fbUserSession = marketplaceOpenNativeCtaHandler.A01;
            String string = ecsA0e.mResultSet.getString(0, 5);
            if (string == null) {
                string = "";
            }
            String string2 = ecsA0e.mResultSet.getString(0, 6);
            fg1.A01(fbUserSession, string, string2 != null ? string2 : "");
        }
        MarketplaceOpenNativeCtaHandler marketplaceOpenNativeCtaHandler2 = (MarketplaceOpenNativeCtaHandler) c56232Ryg.A01;
        if (C18N.A1X(C1CO.A08(), 36319136812186612L)) {
            return;
        }
        A21 a21 = (A21) C273418w.A0D(marketplaceOpenNativeCtaHandler2.A02);
        ThreadKey threadKey = (ThreadKey) c56232Ryg.A00;
        C273418w.A0E(a21.A00).execute(new RunnableC59704Tvq(a21, threadKey != null ? Long.valueOf(threadKey.A04) : null, ecsA0e.mResultSet.getString(0, 7)));
    }

    public static void A01(Object obj, Object obj2) {
        C56232Ryg c56232Ryg = (C56232Ryg) obj;
        boolean zA1U = AnonymousClass001.A1U(obj2);
        C22K c22k = (C22K) c56232Ryg.A01;
        if (!zA1U) {
            C22K.A00(c22k).A06("TRIGGER_EXPIRATION_ENABLE_QUERY_THREW_FAIL");
            return;
        }
        Object obj3 = c56232Ryg.A00;
        C273418w.A0G(c22k.A02);
        if (C18N.A1X(C1CO.A08(), 36320661522629272L) && obj3 != C0RG.A06) {
            C22K.A01(c22k).A0A(true);
        }
        TVh tVhA01 = C22K.A01(c22k);
        TVh.A06(tVhA01, TVh.A01(tVhA01), C1DM.A6p, true);
        TVh tVhA012 = C22K.A01(c22k);
        TVh.A06(tVhA012, TVh.A01(tVhA012), C1DM.A6o, true);
        C22K.A00(c22k).A07("TRIGGER_EXPIRATION_ENABLE_SUCCESSFUL");
        C22K.A00(c22k).A03();
    }

    public static void A02(Object obj, Object obj2) {
        C56232Ryg c56232Ryg = (C56232Ryg) obj;
        Sg6 sg6 = (Sg6) obj2;
        boolean z = sg6 != null ? sg6.A02 : false;
        C22K c22k = (C22K) c56232Ryg.A01;
        int iA0E = AbstractC36436HSr.A0E(c22k.A04(), 0);
        boolean z2 = true;
        if (iA0E != 3 && iA0E != 4) {
            z2 = false;
        }
        if (sg6 != null && sg6.A01) {
            C22K.A01(c22k).A0A(z || z2);
        }
        C22K.A01(c22k).A09(!((CZS) C273418w.A0D(c22k.A04)).A04());
        ((C22I) c56232Ryg.A00).A05(C11260To.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(Object obj, Object obj2) {
        C22I c22i;
        Object c0up;
        C56232Ryg c56232Ryg = (C56232Ryg) obj;
        Sg7 sg7 = (Sg7) obj2;
        if (sg7 != null) {
            boolean z = sg7.A02;
            if (!sg7.A01) {
                c22i = (C22I) c56232Ryg.A00;
                c0up = new C0UP(null);
            } else {
                if (z) {
                    C22K c22k = (C22K) c56232Ryg.A01;
                    MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c22k.A01);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeatureA0Z);
                    MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rA0I);
                    C18P.A19(mailboxFutureImpl, interfaceExecutorC879147rA0I, new C56232Ryg(mailboxFeatureA0Z, mailboxFutureImpl, 4));
                    mailboxFutureImpl.addResultCallback(new C56232Ryg((C22I) c56232Ryg.A00, c22k, 17));
                    return;
                }
                c22i = (C22I) c56232Ryg.A00;
                c0up = C11260To.A00;
            }
        }
        c22i.A05(c0up);
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object objA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        int i2;
        D9I d9iA00;
        String str3;
        C22I c22i;
        Object c0up;
        U9Z u9z;
        Executor executorA0E;
        Runnable runnableC59662Tus;
        PollMutationTamImplementation pollMutationTamImplementation;
        boolean zA1S;
        Long nullableLong;
        String string;
        switch (this.f3255$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C1XD.A00, 3);
                NotificationScope notificationScopeA00 = C56233Ryh.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 1);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                MailboxAdvancedCryptoTransportJNI.dispatchVOO(9, accountSession, notificationScopeA00);
                break;
            case 1:
                MailboxAdvancedCryptoTransportJNI.dispatchVO(25, obj);
                ((MailboxObservableImpl) this.A01).setResult(null);
                break;
            case 2:
                AccountSession accountSession2 = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C56585SIz.A00, 3);
                NotificationScope notificationScopeA002 = C56233Ryh.A00((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G2, 7);
                ECF.A1U(notificationScopeA002, this.A01, strA1G2);
                MailboxAdvancedCryptoTransportCoreCryptoJNI.dispatchVOO(0, accountSession2, notificationScopeA002);
                break;
            case 3:
                AccountSession accountSession3 = (AccountSession) obj;
                String strA1G3 = ECF.A1G(C99364kY.A00, 1);
                NotificationScope notificationScopeA01 = ((C41651s1) accountSession3.getNotificationCenterCallbackManager()).A01(new C56243Rys(strA1G3, this, 3), strA1G3, 1);
                ECF.A1U(notificationScopeA01, this.A01, strA1G3);
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOO(9, accountSession3, notificationScopeA01);
                break;
            case 4:
                AccountSession accountSession4 = (AccountSession) obj;
                String strA1G4 = ECF.A1G(C99364kY.A00, 3);
                NotificationScope notificationScopeA003 = C56243Rys.A00((C41651s1) accountSession4.getNotificationCenterCallbackManager(), this, strA1G4, 6);
                ECF.A1U(notificationScopeA003, this.A01, strA1G4);
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOO(12, accountSession4, notificationScopeA003);
                break;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                objA0R = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 29);
                str = "MCAMailboxBusinessInbox";
                str2 = "ResnapshotMailboxFromClient";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 6:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 31);
                str = "MCAMailboxBusinessInbox";
                str2 = "SavedReplyList";
                i = 0;
                i2 = i;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 7:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 115);
                str = "MCAMailboxCuckoo";
                str2 = "CUKQueryOnboardingState";
                i = 0;
                L7B l7b = CBS.A00;
                i2 = i;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 8:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 118);
                str = "MCAMailboxCutover";
                str2 = "CutoverFetchOldestCutoverTimestamp";
                i = 0;
                i2 = i;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 9:
                AccountSession accountSession5 = (AccountSession) obj;
                String strA1G5 = ECF.A1G(C22C.A00, 5);
                NotificationScope notificationScopeA012 = ((C41651s1) accountSession5.getNotificationCenterCallbackManager()).A01(new C56243Rys(strA1G5, this, 17), strA1G5, AbstractC56224RyX.A05());
                ECF.A1U(notificationScopeA012, this.A01, strA1G5);
                MailboxEncryptedBackupsJNI.dispatchVOO(12, accountSession5, notificationScopeA012);
                break;
            case 10:
                AccountSession accountSession6 = (AccountSession) obj;
                String strA1G6 = ECF.A1G(C22C.A00, 12);
                NotificationScope notificationScopeA013 = C56233Ryh.A01((C41651s1) accountSession6.getNotificationCenterCallbackManager(), this, strA1G6, 13, AbstractC56224RyX.A05());
                ECF.A1U(notificationScopeA013, this.A01, strA1G6);
                MailboxEncryptedBackupsJNI.dispatchVOOO(16, accountSession6, null, notificationScopeA013);
                break;
            case 11:
                AccountSession accountSession7 = (AccountSession) obj;
                String strA1G7 = ECF.A1G(C22C.A00, 52);
                NotificationScope notificationScopeA004 = C56233Ryh.A00((C41651s1) accountSession7.getNotificationCenterCallbackManager(), this, strA1G7, 19);
                ECF.A1U(notificationScopeA004, this.A01, strA1G7);
                MailboxEncryptedBackupsJNI.dispatchVOOO(37, accountSession7, notificationScopeA004, null);
                break;
            case 12:
                AccountSession accountSession8 = (AccountSession) obj;
                String strA1G8 = ECF.A1G(C22C.A00, 47);
                NotificationScope notificationScopeA005 = C56243Rys.A00((C41651s1) accountSession8.getNotificationCenterCallbackManager(), this, strA1G8, 30);
                ECF.A1U(notificationScopeA005, this.A01, strA1G8);
                MailboxEncryptedBackupsJNI.dispatchVOO(40, accountSession8, notificationScopeA005);
                break;
            case 13:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                ECS ecs = (ECS) mailboxNullable.value;
                if (ecs != null && C18N.A04(ecs) != 0) {
                    long j = ecs.mResultSet.getLong(0, 0);
                    C27800D4x.A00(((C0134xd7f80ac2) this.A01).A00, (C27800D4x) C273418w.A0D((C273418w) this.A00), null, String.valueOf(j));
                    break;
                }
                break;
            case 14:
                A00(this, obj);
                break;
            case 15:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                ECS ecs2 = (ECS) mailboxNullable2.value;
                if (ecs2 != null) {
                    if (C18N.A04(ecs2) > 0 && (nullableLong = ecs2.mResultSet.getNullableLong(0, 0)) != null && (string = nullableLong.toString()) != null) {
                        ((C58396TCx) this.A01).A03 = string;
                    }
                    ((Function0) this.A00).invoke();
                    break;
                }
                break;
            case 16:
                A02(this, obj);
                break;
            case 17:
                if (AnonymousClass001.A1U(obj)) {
                    C22K c22k = (C22K) this.A01;
                    TVh tVhA01 = C22K.A01(c22k);
                    TVh.A06(tVhA01, TVh.A01(tVhA01), C1DM.A6p, false);
                    d9iA00 = C22K.A00(c22k);
                    str3 = "DISABLE_MEDIA_EXPIRATION_SUCCESSFUL";
                    d9iA00.A07(str3);
                    c22i = (C22I) this.A00;
                    c0up = C11260To.A00;
                    c22i.A05(c0up);
                    break;
                }
                c22i = (C22I) this.A00;
                c0up = new C0UP(null);
                c22i.A05(c0up);
            case 18:
                A03(this, obj);
                break;
            case 19:
                if (AnonymousClass001.A1U(obj)) {
                    C22K c22k2 = (C22K) this.A01;
                    TVh tVhA012 = C22K.A01(c22k2);
                    TVh.A06(tVhA012, TVh.A01(tVhA012), C1DM.A73, false);
                    d9iA00 = C22K.A00(c22k2);
                    str3 = "TRIGGER_EXPIRATION_DISABLE_SUCCESSFUL";
                    d9iA00.A07(str3);
                    c22i = (C22I) this.A00;
                    c0up = C11260To.A00;
                    c22i.A05(c0up);
                    break;
                }
                c22i = (C22I) this.A00;
                c0up = new C0UP(null);
                c22i.A05(c0up);
            case 20:
                A01(this, obj);
                break;
            case 21:
                boolean zA1U = AnonymousClass001.A1U(obj);
                u9z = (U9Z) this.A01;
                AnonymousClass066.A00(u9z);
                if (!zA1U) {
                    u9z.onFailure(ECF.A1I("Delete item not successful"));
                    break;
                }
                u9z.onSuccess();
                break;
            case 22:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                u9z = (U9Z) this.A01;
                if (!zA1U2) {
                    u9z.onFailure(ECF.A1I("Create item not successful"));
                    break;
                }
                u9z.onSuccess();
                break;
            case 23:
                boolean zA1U3 = AnonymousClass001.A1U(obj);
                u9z = (U9Z) this.A01;
                if (!zA1U3) {
                    u9z.onFailure(ECF.A1I("Update item not successful"));
                    break;
                }
                u9z.onSuccess();
                break;
            case 24:
            case 25:
                PollMutationMsysImplementation pollMutationMsysImplementation = (PollMutationMsysImplementation) this.A01;
                boolean zA1O = AnonymousClass001.A1O(((C5RU) obj).A00);
                UAG uag = (UAG) this.A00;
                executorA0E = C273418w.A0E(pollMutationMsysImplementation.A05);
                runnableC59662Tus = new RunnableC59662Tus(uag, zA1O);
                executorA0E.execute(runnableC59662Tus);
                break;
            case 26:
                TC3 tc3 = (TC3) obj;
                C24750yX.A0G(tc3, 0);
                pollMutationTamImplementation = (PollMutationTamImplementation) this.A01;
                zA1S = AnonymousClass001.A1S(tc3.A01);
                UAG uag2 = (UAG) this.A00;
                executorA0E = C273418w.A0E(pollMutationTamImplementation.A04);
                runnableC59662Tus = new RunnableC59663Tut(uag2, zA1S);
                executorA0E.execute(runnableC59662Tus);
                break;
            case 27:
                zA1S = AnonymousClass001.A1U(obj);
                pollMutationTamImplementation = (PollMutationTamImplementation) this.A01;
                UAG uag22 = (UAG) this.A00;
                executorA0E = C273418w.A0E(pollMutationTamImplementation.A04);
                runnableC59662Tus = new RunnableC59663Tut(uag22, zA1S);
                executorA0E.execute(runnableC59662Tus);
                break;
            case 28:
            case 29:
                executorA0E = ((SlimMailbox) obj).mCallbackExecutor;
                runnableC59662Tus = (Runnable) this.A01;
                executorA0E.execute(runnableC59662Tus);
                break;
            case 30:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                objA0R = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 42);
                str = "MCAMailboxODDetectionPersistentStoreCQL";
                str2 = "RemoveAllOnDeviceSafetyCheckData";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, dbConnectionResolutionCallbackA00);
                break;
            case 31:
                C59271TlF c59271TlF = (C59271TlF) this.A01;
                executorA0E = C273418w.A0E(c59271TlF.A01);
                runnableC59662Tus = new RunnableC59712Tvy((InterfaceC60126U9q) this.A00, c59271TlF, (Boolean) obj);
                executorA0E.execute(runnableC59662Tus);
                break;
            case 32:
                C59271TlF c59271TlF2 = (C59271TlF) this.A01;
                executorA0E = C273418w.A0E(c59271TlF2.A01);
                runnableC59662Tus = new Tw0((MailboxNullable) obj, (InterfaceC60126U9q) this.A00, c59271TlF2);
                executorA0E.execute(runnableC59662Tus);
                break;
        }
    }

    @NeverInline
    public C56232Ryg(C22C c22c, MailboxFutureImpl mailboxFutureImpl, int i) {
        this.f3255$t = i;
        this.A00 = c22c;
        this.A01 = mailboxFutureImpl;
    }

    @NeverInline
    public C56232Ryg(Object obj, Object obj2, int i) {
        this.f3255$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }
}
