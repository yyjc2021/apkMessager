package p000X;

import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.messaging.marketplace.banner.plugins.servermutationcta.MarketplaceServerMutationCtaHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.polls.mca.MailboxPollsJNI;
import com.facebook.secureauthplatformpake.mca.MailboxSecureAuthPlatformPakeJNI;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: X.Rz5 */
/* loaded from: classes11.dex */
public final class C56253Rz5 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3271$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C56253Rz5(int i, Object obj, Object obj2, Object obj3) {
        this.f3271$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        int i;
        Mailbox mailbox;
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl;
        int i2;
        Object mailboxNullable;
        C56231Ryf c56231RyfA00;
        PrivacyContext privacyContext;
        String str;
        String str2;
        int i3;
        AccountSession accountSession2;
        NotificationScope notificationScopeA002;
        int i4;
        int iA04;
        switch (this.f3271$t) {
            case 0:
                accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C99364kY.A00, 5);
                notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 5);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                i = 11;
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOO(i, accountSession, this.A02, notificationScopeA00);
                break;
            case 1:
                accountSession = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C99364kY.A00, 26);
                notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G2, 9);
                ECF.A1U(notificationScopeA00, this.A01, strA1G2);
                i = 15;
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOO(i, accountSession, this.A02, notificationScopeA00);
                break;
            case 2:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(CBS.A00, mailbox, this.A02);
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i2 = 0;
                mailboxNullable = false;
                c56231RyfA00 = C56231Ryf.A00(this, 109);
                privacyContext = null;
                str = "MCAMailboxCuckoo";
                str2 = "FetchIntegratorList";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, i2, i3, notificationScopeA0Z, privacyContext, str, str2, c56231RyfA00);
                break;
            case 3:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(CBS.A00, mailbox, this.A02);
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i2 = 0;
                mailboxNullable = false;
                c56231RyfA00 = C56231Ryf.A00(this, 110);
                privacyContext = null;
                str = "MCAMailboxCuckoo";
                str2 = "FetchIsUserConsentedToDataCombination";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, i2, i3, notificationScopeA0Z, privacyContext, str, str2, c56231RyfA00);
                break;
            case 4:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(CBS.A00, mailbox, this.A02);
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i2 = 0;
                mailboxNullable = false;
                c56231RyfA00 = C56231Ryf.A00(this, 111);
                privacyContext = null;
                str = "MCAMailboxCuckoo";
                str2 = "FetchOnboardingStateForOptedOutDevice";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, i2, i3, notificationScopeA0Z, privacyContext, str, str2, c56231RyfA00);
                break;
            case 5:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(CBS.A00, mailbox, this.A02);
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i2 = 0;
                mailboxNullable = false;
                c56231RyfA00 = C56231Ryf.A00(this, 113);
                privacyContext = null;
                str = "MCAMailboxCuckoo";
                str2 = "OptOutInteropForUser";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, i2, i3, notificationScopeA0Z, privacyContext, str, str2, c56231RyfA00);
                break;
            case 6:
                accountSession2 = (AccountSession) obj;
                String strA1G3 = ECF.A1G(C22C.A00, 48);
                notificationScopeA002 = C56243Rys.A00((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G3, 24);
                ECF.A1U(notificationScopeA002, this.A01, strA1G3);
                i4 = 26;
                MailboxEncryptedBackupsJNI.dispatchVOOO(i4, accountSession2, this.A02, notificationScopeA002);
                break;
            case 7:
                accountSession2 = (AccountSession) obj;
                String strA1G4 = ECF.A1G(C22C.A00, 11);
                notificationScopeA002 = C56233Ryh.A01((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G4, 14, AbstractC56224RyX.A05());
                ECF.A1U(notificationScopeA002, this.A01, strA1G4);
                i4 = 0;
                MailboxEncryptedBackupsJNI.dispatchVOOO(i4, accountSession2, this.A02, notificationScopeA002);
                break;
            case 8:
                AccountSession accountSession3 = (AccountSession) obj;
                String strA1G5 = ECF.A1G(C22C.A00, 75);
                NotificationScope notificationScopeA003 = C56243Rys.A00((C41651s1) accountSession3.getNotificationCenterCallbackManager(), this, strA1G5, 29);
                ECF.A1U(notificationScopeA003, this.A02, strA1G5);
                MailboxEncryptedBackupsJNI.dispatchVOOOO(39, accountSession3, this.A01, null, notificationScopeA003);
                break;
            case 9:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                notificationScopeA0Z = null;
                mailboxNullable = new MailboxNullable(null);
                privacyContext = (PrivacyContext) this.A02;
                c56231RyfA00 = new C56231Ryf(this, 126);
                str = "MCAMailboxFeatureLimits";
                str2 = "ActiveReadOnlyFeatureLimit";
                i2 = 0;
                i3 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, i2, i3, notificationScopeA0Z, privacyContext, str, str2, c56231RyfA00);
                break;
            case 10:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, false, 0, 1, "MCAMailboxJewelNotification", "MarkJewelNotificationsAsSeen", C56231Ryf.A00(this, 162));
                break;
            case 11:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null && C18N.A04(ecsA0e) > 0) {
                    String string = ecsA0e.mResultSet.getString(0, 7);
                    if (string != null && string.length() != 0) {
                        try {
                            JSONObject jSONObject = new JSONObject(string);
                            if (jSONObject.has("marketplace_cta_type")) {
                                String string2 = jSONObject.get("marketplace_cta_type").toString();
                                if (string2 != null) {
                                    C9Sz c9Sz = new C9Sz((C4GJ) AbstractC29061Hl.A06(((MarketplaceServerMutationCtaHandler) this.A02).A01, 16585));
                                    MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z((C273418w) this.A00);
                                    long j = ecsA0e.mResultSet.getLong(0, 0);
                                    long j2 = ecsA0e.mResultSet.getLong(0, 1);
                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                                    MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rA0P);
                                    C18P.A19(mailboxFutureImpl2, interfaceExecutorC879147rA0P, new Ns5(0, j, j2, mailboxFeatureA0Z, mailboxFutureImpl2));
                                    long j3 = ((ThreadKey) this.A01).A04;
                                    Long lValueOf = Long.valueOf(ecsA0e.mResultSet.getLong(0, 1));
                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c9Sz, 0);
                                    MailboxFutureImpl mailboxFutureImpl3 = new MailboxFutureImpl(interfaceExecutorC879147rA0P2);
                                    C18P.A19(mailboxFutureImpl3, interfaceExecutorC879147rA0P2, new C59117TiU(c9Sz, mailboxFutureImpl3, lValueOf, string2, 0, j3));
                                }
                            }
                        } catch (Exception e) {
                            C18960nH.A0H("MarketplaceServerMutationCtaHandler", "Failed to parse marketplace_cta_type from blob", e);
                        }
                    }
                    MarketplaceServerMutationCtaHandler marketplaceServerMutationCtaHandler = (MarketplaceServerMutationCtaHandler) this.A02;
                    if (!C18N.A1X(C1CO.A08(), 36319136812186612L)) {
                        A21 a21 = (A21) C273418w.A0D(marketplaceServerMutationCtaHandler.A02);
                        C273418w.A0E(a21.A00).execute(new RunnableC59704Tvq(a21, Long.valueOf(((ThreadKey) this.A01).A04), ecsA0e.mResultSet.getString(0, 7)));
                        break;
                    }
                }
                break;
            case 12:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 != null && (iA04 = C18N.A04(ecsA0e2)) != 0) {
                    ((C26152CUh) this.A02).A04 = true;
                    List listSynchronizedList = Collections.synchronizedList(AnonymousClass001.A0t());
                    List listSynchronizedList2 = Collections.synchronizedList(AnonymousClass001.A0t());
                    AtomicInteger atomicInteger = new AtomicInteger(iA04);
                    for (int i5 = 0; i5 < iA04; i5++) {
                        String string3 = ecsA0e2.mResultSet.getString(i5, 3);
                        C24750yX.A0C(string3);
                        Long lA0g = AbstractC18180ln.A0g(string3);
                        if (lA0g != null) {
                            long jLongValue = lA0g.longValue();
                            String string4 = ecsA0e2.mResultSet.getString(i5, 2);
                            C24750yX.A0C(string4);
                            MailboxFeature mailboxFeatureA0Z2 = AbstractC22357AkI.A0Z((C273418w) this.A01);
                            C56323S0r c56323S0r = new C56323S0r(this.A00, listSynchronizedList2, listSynchronizedList, atomicInteger, string4, 3);
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z2.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c56323S0r);
                            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C59013Tgk(mailboxFeatureA0Z2, mailboxFutureImplA06, string4, 1, jLongValue), false);
                        }
                    }
                    break;
                } else {
                    ((C27519Cwb) this.A00).A00();
                    break;
                }
                break;
            case 13:
                MailboxPollsJNI.dispatchVOO(1, obj, ((AbstractC89134Dp) this.A02).A00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                break;
            default:
                AccountSession accountSession4 = (AccountSession) obj;
                String strA1G6 = ECF.A1G(C5LI.A00, 6);
                NotificationScope notificationScopeA004 = C56243Rys.A00((C41651s1) accountSession4.getNotificationCenterCallbackManager(), this, strA1G6, 43);
                ECF.A1U(notificationScopeA004, this.A02, strA1G6);
                MailboxSecureAuthPlatformPakeJNI.dispatchVOOO(9, accountSession4, this.A01, notificationScopeA004);
                break;
        }
    }
}
