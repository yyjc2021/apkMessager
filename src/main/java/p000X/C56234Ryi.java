package p000X;

import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.util.NotificationScope;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.Ryi */
/* loaded from: classes11.dex */
public final class C56234Ryi implements MailboxCallback {

    /* renamed from: $t */
    public final int f3257$t;
    public final Object A00;
    public final Object A01;

    public C56234Ryi(C22C c22c, MailboxFutureImpl mailboxFutureImpl, int i) {
        this.f3257$t = i;
        this.A00 = c22c;
        this.A01 = mailboxFutureImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x013a  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        int i;
        AccountSession accountSession2;
        NotificationScope notificationScopeA01;
        int i2;
        C22I c22i;
        Object c0up;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullable;
        MailboxFeature.DbConnectionResolutionCallback c56229Ryd;
        String str;
        String str2;
        switch (this.f3257$t) {
            case 0:
                accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C1XD.A00, 15);
                notificationScopeA00 = C56233Ryh.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 0);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                i = 8;
                MailboxAdvancedCryptoTransportJNI.dispatchVOO(i, accountSession, notificationScopeA00);
                return;
            case 1:
                accountSession = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C1XD.A00, 16);
                notificationScopeA00 = C56233Ryh.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G2, 5);
                ECF.A1U(notificationScopeA00, this.A01, strA1G2);
                i = 13;
                MailboxAdvancedCryptoTransportJNI.dispatchVOO(i, accountSession, notificationScopeA00);
                return;
            case 2:
                AccountSession accountSession3 = (AccountSession) obj;
                String str3 = (String) C99364kY.A00.A00(8);
                NotificationScope notificationScopeA002 = ((C41651s1) accountSession3.getNotificationCenterCallbackManager()).A00(new C56243Rys(str3, this, 8), str3);
                ((MailboxFutureImpl) this.A01).setNotification(str3, notificationScopeA002);
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOO(14, accountSession3, notificationScopeA002);
                return;
            case 3:
                accountSession2 = (AccountSession) obj;
                String strA1G3 = ECF.A1G(C22C.A00, 20);
                notificationScopeA01 = C56233Ryh.A01((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G3, 10, AbstractC56224RyX.A05());
                ECF.A1U(notificationScopeA01, this.A01, strA1G3);
                i2 = 9;
                MailboxEncryptedBackupsJNI.dispatchVOO(i2, accountSession2, notificationScopeA01);
                return;
            case 4:
                accountSession2 = (AccountSession) obj;
                String str4 = (String) C22C.A00.A00(22);
                notificationScopeA01 = ((C41651s1) accountSession2.getNotificationCenterCallbackManager()).A01(new C56233Ryh(this, 11), str4, Execution.getExecutionContext() != 0 ? Execution.getExecutionContext() : 1);
                ((MailboxFutureImpl) this.A01).setNotification(str4, notificationScopeA01);
                i2 = 10;
                MailboxEncryptedBackupsJNI.dispatchVOO(i2, accountSession2, notificationScopeA01);
                return;
            case 5:
                accountSession2 = (AccountSession) obj;
                String strA1G4 = ECF.A1G(C22C.A00, 14);
                notificationScopeA01 = ((C41651s1) accountSession2.getNotificationCenterCallbackManager()).A01(new C56243Rys(strA1G4, this, 18), strA1G4, AbstractC56224RyX.A05());
                ECF.A1U(notificationScopeA01, this.A01, strA1G4);
                i2 = 17;
                MailboxEncryptedBackupsJNI.dispatchVOO(i2, accountSession2, notificationScopeA01);
                return;
            case 6:
                accountSession2 = (AccountSession) obj;
                String strA1G5 = ECF.A1G(C22C.A00, 63);
                notificationScopeA01 = C56243Rys.A00((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G5, 22);
                ECF.A1U(notificationScopeA01, this.A01, strA1G5);
                i2 = 23;
                MailboxEncryptedBackupsJNI.dispatchVOO(i2, accountSession2, notificationScopeA01);
                return;
            case 7:
                accountSession2 = (AccountSession) obj;
                String strA1G6 = ECF.A1G(C22C.A00, 73);
                notificationScopeA01 = C56243Rys.A00((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G6, 23);
                ECF.A1U(notificationScopeA01, this.A01, strA1G6);
                i2 = 24;
                MailboxEncryptedBackupsJNI.dispatchVOO(i2, accountSession2, notificationScopeA01);
                return;
            case 8:
                accountSession2 = (AccountSession) obj;
                String strA1G7 = ECF.A1G(C22C.A00, 60);
                notificationScopeA01 = C56233Ryh.A00((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G7, 17);
                ECF.A1U(notificationScopeA01, this.A01, strA1G7);
                i2 = 32;
                MailboxEncryptedBackupsJNI.dispatchVOO(i2, accountSession2, notificationScopeA01);
                return;
            case 9:
                accountSession2 = (AccountSession) obj;
                String strA1G8 = ECF.A1G(C22C.A00, 59);
                notificationScopeA01 = C56233Ryh.A00((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G8, 18);
                ECF.A1U(notificationScopeA01, this.A01, strA1G8);
                i2 = 36;
                MailboxEncryptedBackupsJNI.dispatchVOO(i2, accountSession2, notificationScopeA01);
                return;
            case 10:
                AccountSession accountSession4 = (AccountSession) obj;
                String str5 = (String) C22C.A00.A00(10);
                NotificationScope notificationScopeA012 = ((C41651s1) accountSession4.getNotificationCenterCallbackManager()).A01(new C56233Ryh(this, 16), str5, Execution.getExecutionContext() != 0 ? Execution.getExecutionContext() : 1);
                ((MailboxFutureImpl) this.A01).setNotification(str5, notificationScopeA012);
                MailboxEncryptedBackupsJNI.dispatchVOO(1, accountSession4, notificationScopeA012);
                return;
            case 11:
                accountSession2 = (AccountSession) obj;
                String strA1G9 = ECF.A1G(C22C.A00, 17);
                notificationScopeA01 = C56233Ryh.A01((C41651s1) accountSession2.getNotificationCenterCallbackManager(), this, strA1G9, 20, AbstractC56224RyX.A05());
                ECF.A1U(notificationScopeA01, this.A01, strA1G9);
                i2 = 2;
                MailboxEncryptedBackupsJNI.dispatchVOO(i2, accountSession2, notificationScopeA01);
                return;
            case 12:
                AccountSession accountSession5 = (AccountSession) obj;
                String str6 = (String) C22C.A00.A00(18);
                NotificationScope notificationScopeA013 = ((C41651s1) accountSession5.getNotificationCenterCallbackManager()).A01(new C56233Ryh(this, 22), str6, Execution.getExecutionContext() != 0 ? Execution.getExecutionContext() : 1);
                ((MailboxFutureImpl) this.A01).setNotification(str6, notificationScopeA013);
                MailboxEncryptedBackupsJNI.dispatchVOOO(5, accountSession5, "ENCRYPTED_BACKUP_ONBOARDED_KEY", notificationScopeA013);
                return;
            case 13:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 30);
                L7B l7b = C56580SIu.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, false, 0, 1, "MCAMailboxMessageRequestsSDK", "UpdateInboxShortcutState", c56229RydA00);
                return;
            case 14:
                Sg6 sg6 = (Sg6) obj;
                if (sg6 != null) {
                    boolean z = sg6.A02;
                    if (!sg6.A01) {
                        c22i = (C22I) this.A00;
                        c0up = new C0UP(null);
                    } else {
                        if (z) {
                            C22K c22k = (C22K) this.A01;
                            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c22k.A01);
                            InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeatureA0Z);
                            MailboxFutureImpl mailboxFutureImpl3 = new MailboxFutureImpl(interfaceExecutorC879147rA0I);
                            C18P.A19(mailboxFutureImpl3, interfaceExecutorC879147rA0I, new C56232Ryg(mailboxFeatureA0Z, mailboxFutureImpl3, 3));
                            mailboxFutureImpl3.addResultCallback(new C56232Ryg((C22I) this.A00, c22k, 19));
                            return;
                        }
                        c22i = (C22I) this.A00;
                        c0up = C11260To.A00;
                    }
                }
                c22i.A05(c0up);
                return;
            case 15:
                C2Vx c2Vx = (C2Vx) this.A00;
                InterfaceC76403fG interfaceC76403fG = (InterfaceC76403fG) this.A01;
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2.value != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    for (int i3 = 0; i3 < ((ECS) mailboxNullable2.value).mResultSet.getCount(); i3++) {
                        int integer = ((ECS) mailboxNullable2.value).mResultSet.getInteger(i3, 0);
                        Map map = c2Vx.A01;
                        Integer numValueOf = Integer.valueOf(integer);
                        if (!map.containsKey(numValueOf)) {
                            map.put(numValueOf, new C2YX());
                        }
                        ((ECS) mailboxNullable2.value).mResultSet.getNullableLong(i3, 3);
                        long j = ((ECS) mailboxNullable2.value).mResultSet.getLong(i3, 2);
                        int integer2 = ((ECS) mailboxNullable2.value).mResultSet.getInteger(i3, 1);
                        Object obj2 = map.get(numValueOf);
                        Preconditions.checkNotNull(obj2);
                        C2YX c2yx = (C2YX) obj2;
                        boolean z2 = jCurrentTimeMillis >= j;
                        synchronized (c2yx) {
                            c2yx.A04 = true;
                            c2yx.A02 = integer2;
                            if (!c2yx.A05) {
                                c2yx.A03 = z2;
                            }
                            c2yx.A00 = 0;
                            c2yx.A01 = 0;
                        }
                        interfaceC76403fG.CZ5(integer);
                    }
                    return;
                }
                return;
            case 16:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable = new MailboxNullable(null);
                c56229Ryd = new C56229Ryd(this, 88);
                str = "MCAMailboxRtcCallEvents";
                str2 = "RtcCallEventsHandleNew";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, 0, 1, str, str2, c56229Ryd);
                return;
            case 17:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, new MailboxNullable(null), 0, 0, "MCAMailboxTopBanners", "MessageExpirationBannersList", new C56230Rye(this, 37));
                return;
            case 18:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable = new MailboxNullable(null);
                c56229Ryd = new C56230Rye(this, 38);
                str = "MCAMailboxTopBanners";
                str2 = "EncryptedBackupsBannersList";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, 0, 1, str, str2, c56229Ryd);
                return;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable = new MailboxNullable(null);
                c56229Ryd = new C56230Rye(this, 39);
                str = "MCAMailboxTopBanners";
                str2 = "InfiniteRetroactiveBackupOngoingBanner";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, 0, 1, str, str2, c56229Ryd);
                return;
        }
    }

    @NeverInline
    public C56234Ryi(Object obj, Object obj2, int i) {
        this.f3257$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }
}
