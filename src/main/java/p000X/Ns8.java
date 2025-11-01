package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.encryptedbackupsnetworkverification.mca.MailboxEncryptedBackupsNetworkVerificationJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.minos.plugins.pushdatahandler.MessengerMinosPushDataHandlerImpl;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.reactionv2.mca.MailboxReactionV2JNI;
import com.facebook.simplejni.NativeHolder;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class Ns8 implements MailboxCallback {

    /* renamed from: $t */
    public final int f2918$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    @NeverInline
    public Ns8(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f2918$t = i;
        this.A00 = obj;
        this.A03 = str;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        L7S l7sA00;
        String strA00;
        String str;
        int i;
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        Object obj2;
        String str2;
        int i2;
        AbstractC62992t9 abstractC62992t9;
        C27201CqW c27201CqWA04;
        C71L c71l;
        switch (this.f2918$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 7);
                strA00 = "MCAMailboxCommunity";
                str = "GetSeenCountForMessage";
                i = 0;
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i, strA00, str, l7sA00);
                return;
            case 1:
                accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C2S9.A00, 40);
                notificationScopeA00 = C44816L6x.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G, 1);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                obj2 = this.A01;
                str2 = this.A03;
                i2 = 9;
                MailboxCoreJNI.dispatchVOOOO(i2, accountSession, obj2, str2, notificationScopeA00);
                return;
            case 2:
                accountSession = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C2S9.A00, 41);
                notificationScopeA00 = C44816L6x.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 2);
                ECF.A1U(notificationScopeA00, this.A02, strA1G2);
                obj2 = this.A01;
                str2 = this.A03;
                i2 = 10;
                MailboxCoreJNI.dispatchVOOOO(i2, accountSession, obj2, str2, notificationScopeA00);
                return;
            case 3:
                Mailbox mailbox2 = (Mailbox) obj;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, (MailboxFutureImpl) this.A01, false, 0, 1, MailboxFeature.listenForTaskCompletion(CBS.A00, (MailboxFutureImpl) this.A02, mailbox2), null, "MCAMailboxCuckoo", "CheckInteropUsernameAvailability", L7S.A00(this, 9));
                return;
            case 4:
                AccountSession accountSession2 = (AccountSession) obj;
                String strA1G3 = ECF.A1G(CBR.A00, 0);
                NotificationScope notificationScopeA002 = C44816L6x.A00(accountSession2.getSessionedNotificationCenterCallbackManager(), this, strA1G3, 16);
                ECF.A1U(notificationScopeA002, this.A02, strA1G3);
                MailboxEncryptedBackupsNetworkVerificationJNI.dispatchVOOOO(0, accountSession2, this.A03, this.A01, notificationScopeA002);
                return;
            case 5:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n == null || C18N.A04(ecsA0n) == 0) {
                    return;
                }
                int iA04 = C18N.A04(ecsA0n);
                for (int i3 = 0; i3 < iA04; i3++) {
                    String string = ecsA0n.mResultSet.getString(i3, 0);
                    String str3 = this.A03;
                    if (C24750yX.areEqual(string, str3)) {
                        int integer = ecsA0n.mResultSet.getInteger(i3, 1);
                        if (integer != 1) {
                            C71Q c71q = (C71Q) this.A02;
                            FbUserSession fbUserSession = (FbUserSession) this.A00;
                            C71Q.A00(fbUserSession, c71q);
                            if (integer == 2) {
                                C71Q.A02(fbUserSession, c71q, (SettableFuture) this.A01, str3);
                                return;
                            } else {
                                if (integer == 3) {
                                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                                    c27201CqWA04 = c71q.A04(null);
                                    abstractC62992t9.set(c27201CqWA04);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 6:
                Number number = (Number) AbstractC22359AkK.A0z(obj);
                if (number != null) {
                    long jLongValue = number.longValue();
                    C56332fO c56332fO = (C56332fO) this.A00;
                    c56332fO.A0C("event_type", AbstractC165597oP.A00(695));
                    c56332fO.A0C("thread_id", String.valueOf(jLongValue));
                    c56332fO.A0C(TraceFieldType.TransportType, this.A03);
                    c56332fO.A0E(null);
                    c56332fO.A0C("thread_type", ((ThreadKey) this.A02).A06.toString());
                    c56332fO.A0C("entry_point", null);
                    c56332fO.A0F((HashMap) this.A01);
                    c56332fO.Beo();
                    return;
                }
                return;
            case 7:
                C03G c03g = (C03G) this.A01;
                Object obj3 = ((MailboxNullable) obj).value;
                c03g.element = obj3;
                byte[] bArr = (byte[]) obj3;
                if (bArr == null || bArr.length == 0) {
                    C18960nH.A0E("MessengerMinosPushDataHandlerImpl", "[Labyrinth][Android] Failed to decrypt message");
                    MessengerMinosPushDataHandlerImpl.A00((MessengerMinosPushDataHandlerImpl) this.A02).A01(this.A03, "decryption failed, no plaintext bytes");
                    return;
                }
                MessengerMinosPushDataHandlerImpl messengerMinosPushDataHandlerImpl = (MessengerMinosPushDataHandlerImpl) this.A02;
                C48650NEo c48650NEoA00 = MessengerMinosPushDataHandlerImpl.A00(messengerMinosPushDataHandlerImpl);
                String str4 = this.A03;
                Object obj4 = c03g.element;
                C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                int length = ((byte[]) obj4).length;
                Number numberA0m = C18N.A0m(str4, c48650NEoA00.A01);
                if (numberA0m != null) {
                    UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c48650NEoA00.A00);
                    long jLongValue2 = numberA0m.longValue();
                    userFlowLoggerA0O.flowMarkPoint(jLongValue2, "message_decryption_end");
                    AbstractC93744aC.A0O(c48650NEoA00.A00).flowAnnotate(jLongValue2, "decrypted_size_bytes", length);
                }
                MailboxFeature mailboxFeature = (MailboxFeature) this.A00;
                Object obj5 = c03g.element;
                if (obj5 == null) {
                    throw AnonymousClass001.A0O();
                }
                InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeature);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
                C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C49639Nrz(11, obj5, mailboxFeature, mailboxFutureImplA04));
                mailboxFutureImplA04.addResultCallback(new C49636Nrw(str4, messengerMinosPushDataHandlerImpl, 0));
                return;
            case 8:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = new C47939Mqq();
                i = 0;
                l7sA00 = L7S.A00(this, 42);
                strA00 = ECE.A00(325);
                str = "OrcaThreadListAndSyncGroupInfo";
                L7B l7b2 = C1TG.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i, strA00, str, l7sA00);
                return;
            case 9:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 56);
                strA00 = "MCAMailboxReactionV2";
                str = "GetReactionsV2DetailsRange";
                i = 0;
                L7B l7b3 = C46268LvK.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i, strA00, str, l7sA00);
                return;
            case 10:
                NativeHolder nativeHolder = (NativeHolder) MailboxReactionV2JNI.dispatchOOOO(0, obj, this.A03, new L8H(this, 26));
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A01;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                return;
            case 11:
                boolean zA1U = AnonymousClass001.A1U(obj);
                OV3 ov3 = (OV3) this.A00;
                if (ov3 != null) {
                    ov3.CGb(zA1U);
                }
                if (this.A01 == C0RG.A0C) {
                    ((C37781kC) this.A02).A09(this.A03, Long.parseLong("1107390527603029"));
                    return;
                }
                return;
            case 12:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                OV3 ov32 = (OV3) this.A00;
                if (ov32 != null) {
                    ov32.CGb(zA1U2);
                }
                if (this.A01 == C0RG.A0C) {
                    ((C46259LvB) this.A02).A00(this.A03, Long.parseLong("1107390527603029"));
                    return;
                }
                return;
            case 13:
                ((OV3) this.A00).CGb(AnonymousClass001.A1U(obj));
                if (this.A01 == C0RG.A0C) {
                    ((C37781kC) this.A02).A0A(this.A03, Long.parseLong("1107390527603029"));
                    return;
                }
                return;
            case 14:
                ECS ecs = (ECS) AbstractC22359AkK.A0z(obj);
                if (ecs == null || C18N.A04(ecs) == 0) {
                    return;
                }
                int iA042 = C18N.A04(ecs);
                for (int i4 = 0; i4 < iA042; i4++) {
                    int integer2 = ecs.mResultSet.getInteger(i4, 2);
                    c71l = (C71L) this.A02;
                    if (integer2 == c71l.A06) {
                        int integer3 = ecs.mResultSet.getInteger(i4, 1);
                        if (integer3 != 1) {
                            FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                            C71L.A04(fbUserSession2, c71l);
                            if (integer3 == 2) {
                                C71L.A05(fbUserSession2, c71l, (SettableFuture) this.A01, this.A03);
                                return;
                            }
                            abstractC62992t9 = (AbstractC62992t9) this.A01;
                            c27201CqWA04 = C71L.A02(c71l.A05);
                            abstractC62992t9.set(c27201CqWA04);
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                if (!AnonymousClass001.A1U(obj)) {
                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                    c71l = (C71L) this.A02;
                    c27201CqWA04 = C71L.A02(c71l.A05);
                    abstractC62992t9.set(c27201CqWA04);
                    return;
                }
                C71L c71l2 = (C71L) this.A02;
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                String str5 = this.A03;
                SettableFuture settableFuture = (SettableFuture) this.A01;
                C71L.A04(fbUserSession3, c71l2);
                C46255Lv7 c46255Lv7 = new C46255Lv7(fbUserSession3, c71l2, settableFuture, str5);
                c71l2.A00 = c46255Lv7;
                AbstractC45281yp.A00(c46255Lv7, AbstractC22357AkI.A0a(fbUserSession3));
                return;
        }
    }
}
