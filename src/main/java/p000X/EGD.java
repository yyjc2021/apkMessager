package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.memories.mca.MailboxMemoriesJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.notify.MessengerStoriesFailedToUploadNotification;
import com.facebook.messaging.montage.notify.plugins.storyuploadfailed.handler.MessengerStoriesFailedToUploadNotificationHandlerImplementation;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messengerrankingextension.mca.MailboxMessengerRankingExtensionJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.replyreminder.mca.MailboxReplyReminderJNI;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class EGD implements MailboxCallback {

    /* renamed from: $t */
    public final int f1651$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public EGD(int i, Object obj, Object obj2, Object obj3) {
        this.f1651$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static void A00(Object obj, Object obj2) {
        EGD egd = (EGD) obj;
        MailboxNullable mailboxNullable = (MailboxNullable) obj2;
        C24750yX.A0G(mailboxNullable, 0);
        List list = (List) mailboxNullable.value;
        if (list == null || list.isEmpty()) {
            C32146Ezm c32146Ezm = (C32146Ezm) C273418w.A0D(((C5QX) egd.A02).A0F);
            c32146Ezm.A04(AbstractC93744aC.A0O(c32146Ezm.A00), "Failed to ensure act contacts before removing participants");
            throw AnonymousClass001.A0T("Failed to ensure act contacts before removing participants");
        }
        C5QX c5qx = (C5QX) egd.A02;
        C273418w.A0G(c5qx.A0G);
        if (C30341Nf.A07()) {
            Iterator itA10 = AbstractC22353AkE.A10(egd.A00);
            while (itA10.hasNext()) {
                long jA07 = ECI.A07(itA10);
                ((C877146l) C273418w.A0D(c5qx.A09)).A07(Long.valueOf(jA07), ((C112785Qg) C273418w.A0D(c5qx.A0A)).A01((ThreadKey) egd.A01)).addResultCallback(GyP.A00);
            }
        } else {
            C30276EGe c30276EGeA02 = C5QX.A02(c5qx);
            ThreadKey threadKey = (ThreadKey) egd.A01;
            MailboxFeature mailboxFeature = (MailboxFeature) c30276EGeA02.A05.get();
            long j = threadKey.A01;
            HashSet hashSetA0y = C18N.A0y(list);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
            int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientRequestParticipantsRemove");
            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new Th4(iA02, 11, j, mailboxFeature, hashSetA0y, c1070751eA07), false), iA02);
            c1070751eA07.addResultCallback(new C35640Gwp(c30276EGeA02, threadKey, "Failed to remove participants for ", 6));
        }
        C32146Ezm c32146Ezm2 = (C32146Ezm) C273418w.A0D(c5qx.A0F);
        c32146Ezm2.A01(AbstractC93744aC.A0O(c32146Ezm2.A00));
    }

    public static void A01(Object obj, Object obj2) {
        ECS ecs;
        EGD egd = (EGD) obj;
        MailboxNullable mailboxNullable = (MailboxNullable) obj2;
        C24750yX.A0G(mailboxNullable, 0);
        Object obj3 = mailboxNullable.value;
        if (obj3 == null || ((ecs = (ECS) obj3) != null && C18N.A04(ecs) == 0)) {
            C18960nH.A0F("MessengerStoriesFailedToUploadNotificationHandlerImplementation", "story fetch result from msys is null or empty");
            return;
        }
        Object obj4 = mailboxNullable.value;
        if (obj4 == null) {
            throw AnonymousClass001.A0O();
        }
        ECS ecs2 = (ECS) obj4;
        Intent intentPutExtra = AbstractC76803hP.A03().setFlags(67108864).setAction("com.facebook.orca.notify.SECURE_VIEW").setData(C122035or.A02(String.valueOf(ecs2.mResultSet.getLong(0, 0)), String.valueOf(ecs2.mResultSet.getLong(0, 5)), "", null)).putExtra("from_notification", true);
        C24750yX.A0C(intentPutExtra);
        MessengerStoriesFailedToUploadNotificationHandlerImplementation messengerStoriesFailedToUploadNotificationHandlerImplementation = (MessengerStoriesFailedToUploadNotificationHandlerImplementation) egd.A02;
        C126775xz c126775xz = (C126775xz) C273418w.A0D(messengerStoriesFailedToUploadNotificationHandlerImplementation.A04);
        MessagingNotification messagingNotification = (MessagingNotification) egd.A01;
        PendingIntent pendingIntentA06 = c126775xz.A06(intentPutExtra, messagingNotification, C0RG.A00, 10235);
        C100474md c100474md = (C100474md) C273418w.A0D(messengerStoriesFailedToUploadNotificationHandlerImplementation.A03);
        FbUserSession fbUserSession = messengerStoriesFailedToUploadNotificationHandlerImplementation.A01;
        Context context = messengerStoriesFailedToUploadNotificationHandlerImplementation.A00;
        C5V0 c5v0A02 = c100474md.A02(context, fbUserSession, messagingNotification, 10235);
        c5v0A02.A0K(ECK.A1B(context));
        c5v0A02.A0J(context.getResources().getString(2132029318));
        c5v0A02.A0L(ECG.A0v(context, 2132029318));
        c5v0A02.A0A(pendingIntentA06);
        ((C1518078k) c5v0A02).A03 = 1;
        c5v0A02.A0M(true);
        ((C876846i) C273418w.A0D(messengerStoriesFailedToUploadNotificationHandlerImplementation.A05)).A09(new GoE(c5v0A02, messengerStoriesFailedToUploadNotificationHandlerImplementation, messagingNotification), ((MessengerStoriesFailedToUploadNotification) egd.A00).A01);
    }

    public static void A02(Object obj, Object obj2) {
        EGD egd = (EGD) obj;
        C32270F8v c32270F8v = (C32270F8v) ((MailboxNullable) obj2).value;
        if (c32270F8v != null) {
            C33973FzB c33973FzB = (C33973FzB) C273418w.A0D(((C142886mD) egd.A02).A03);
            C31750Ers c31750ErsA00 = C31750Ers.A03.A00(c32270F8v);
            C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c33973FzB.A00), C18M.A00(1492)), 71);
            if (C0JZ.A00(c56332fOA0I)) {
                ECJ.A0v(c56332fOA0I, c31750ErsA00);
            }
        }
        C142886mD.A00((FbUserSession) egd.A00, (ThreadKey) egd.A01, (C142886mD) egd.A02, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x01d9  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ThreadKey threadKeyA01;
        Context contextA00;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object g58;
        ECV ecvA02;
        String str;
        String str2;
        switch (this.f1651$t) {
            case 0:
                MailboxMemoriesJNI.dispatchVOO(7, obj, ((AbstractC89134Dp) this.A02).A00);
                break;
            case 1:
                A01(this, obj);
                return;
            case 2:
                A00(this, obj);
                return;
            case 3:
                Object obj2 = this.A01;
                Integer num = C0RG.A00;
                Object obj3 = this.A02;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                if (obj2 != num) {
                    C41331rM.A06(fbUserSession, 1);
                    return;
                }
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 98328);
                EDK edkA01 = EDK.A01(fbUserSession, obj3, 46);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, EDK.A01(mailboxFeature, mailboxFutureImplA04, 5), false);
                mailboxFutureImplA04.addResultCallback(edkA01);
                return;
            case 4:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                Object obj4 = mailboxNullable.value;
                if (obj4 == null) {
                    C273418w.A06(((C52X) this.A02).A01).DBI(C52X.__redex_internal_original_name, "Failed to load recent threads from MSYS!");
                    return;
                }
                ECS ecs = (ECS) obj4;
                if (ecs != null) {
                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A01;
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    int iA04 = C18N.A04(ecs);
                    for (int i2 = 0; i2 < iA04; i2++) {
                        Long nullableLong = ecs.mResultSet.getNullableLong(i2, 0);
                        if (nullableLong != null) {
                            long jLongValue = nullableLong.longValue();
                            int integer = ecs.mResultSet.getInteger(i2, 1);
                            boolean zAreEqual = C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(i2, 31), true);
                            if (integer == -2) {
                                threadKeyA01 = ThreadKey.A01(jLongValue);
                            } else if (integer != -1) {
                                if (integer == 1) {
                                    threadKeyA01 = ThreadKey.A0N(jLongValue, Long.parseLong(((FbUserSessionImpl) fbUserSession2).A00));
                                } else if (integer == 2) {
                                    threadKeyA01 = ThreadKey.A0A(jLongValue);
                                } else if (integer == 18) {
                                    threadKeyA01 = ThreadKey.A05(jLongValue);
                                } else if (integer == 201) {
                                    threadKeyA01 = ThreadKey.A0K(jLongValue, AbstractC76803hP.A01(fbUserSession2));
                                }
                            } else if (!zAreEqual) {
                                threadKeyA01 = ThreadKey.A02(jLongValue);
                            }
                            C24750yX.A0F(threadKeyA01);
                            if (threadKeyA01.A1F()) {
                                long jA0w = threadKeyA01.A15() ? threadKeyA01.A01 : threadKeyA01.A0w();
                                C1CP c1cp = new C1CP();
                                c1cp.A01(EnumC27841Bf.FACEBOOK, AbstractC10760Rg.A0X("", jA0w, ""));
                                c1cp.A0S = new Name(ecs.mResultSet.getString(i2, 2));
                                c1cp.A1U = ecs.mResultSet.getString(i2, 5);
                                c1cp.A15 = ecs.mResultSet.getString(i2, 17);
                                builderA0x.add((Object) new User(c1cp));
                            }
                        }
                    }
                    abstractC62992t9.set(C1C4.A01(builderA0x));
                    return;
                }
                return;
            case 5:
                A02(this, obj);
                return;
            case 6:
                C32270F8v c32270F8v = (C32270F8v) ((MailboxNullable) obj).value;
                if (c32270F8v == null) {
                    return;
                }
                C142886mD c142886mD = (C142886mD) this.A02;
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                ThreadKey threadKey = (ThreadKey) this.A01;
                String string = c32270F8v.mResultSet.getString(0, 1);
                if (C24750yX.areEqual(string, AbstractC47202MeB.A00(C0RG.A00)) || C24750yX.areEqual(string, AbstractC47202MeB.A00(C0RG.A01))) {
                    C273418w.A0C(AbstractC165607oQ.A0L()).currentMonotonicTimestamp();
                    if (FbInjector.A02 != null) {
                        contextA00 = FbInjector.A02;
                    }
                    AbstractC165637oT.A12(contextA00);
                    if (!C142886mD.A04(AbstractC93734aB.A16(c32270F8v, 0, 1))) {
                        C33973FzB c33973FzB = (C33973FzB) C273418w.A0D(c142886mD.A03);
                        C31750Ers c31750ErsA00 = C31750Ers.A03.A00(c32270F8v);
                        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c33973FzB.A00), C18M.A00(1494)), 73);
                        if (C0JZ.A00(c56332fOA0I)) {
                            ECJ.A0v(c56332fOA0I, c31750ErsA00);
                            return;
                        }
                        return;
                    }
                    C34313GHr c34313GHr = (C34313GHr) C273418w.A0D(c142886mD.A04);
                    String strA16 = AbstractC93734aB.A16(c32270F8v, 0, 1);
                    boolean zA1B = threadKey.A1B();
                    String strA0t = AbstractC22357AkI.A0t(c32270F8v, 0);
                    String str3 = ((FbUserSessionImpl) fbUserSession3).A00;
                    if (C18O.A0A(AbstractC187008qz.A01(), "safety_notices_logs").isSampled()) {
                        C34313GHr.A00(EnumC32518FNu.PROACTIVE_WARNING_BANNER_SHOWN, threadKey, c34313GHr, strA16, "in_thread", strA0t, str3, zA1B);
                        return;
                    }
                    return;
                }
                if (C24750yX.areEqual(string, AbstractC47202MeB.A00(C0RG.A0Y))) {
                    C273418w.A0C(AbstractC165607oQ.A0L()).currentMonotonicTimestamp();
                }
                if (!C142886mD.A04(AbstractC93734aB.A16(c32270F8v, 0, 1))) {
                }
                contextA00 = FbInjector.A00();
                AbstractC165637oT.A12(contextA00);
                if (!C142886mD.A04(AbstractC93734aB.A16(c32270F8v, 0, 1))) {
                }
                break;
            case 7:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C32270F8v c32270F8v2 = (C32270F8v) mailboxNullable2.value;
                if (c32270F8v2 != null) {
                    C142886mD c142886mD2 = (C142886mD) this.A02;
                    ThreadKey threadKey2 = (ThreadKey) this.A01;
                    FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                    if (C142886mD.A04(c32270F8v2.mResultSet.getString(0, 1))) {
                        C34313GHr c34313GHr2 = (C34313GHr) C273418w.A0D(c142886mD2.A04);
                        String string2 = c32270F8v2.mResultSet.getString(0, 1);
                        boolean zA1B2 = threadKey2.A1B();
                        c32270F8v2.mResultSet.getString(0, 7);
                        String str4 = ((FbUserSessionImpl) fbUserSession4).A00;
                        if (C18O.A0A(AbstractC187008qz.A01(), "safety_notices_logs").isSampled()) {
                            C34313GHr.A00(EnumC32518FNu.PROACTIVE_WARNING_BANNER_DISMISS, threadKey2, c34313GHr2, string2, AbstractC76793hO.A00(64), str4, null, zA1B2);
                        }
                        if (AbstractC47202MeB.A00(C0RG.A0u).equals(c32270F8v2.mResultSet.getString(0, 1))) {
                            ((C34417GQj) AbstractC93754aD.A0m(c142886mD2.A00, fbUserSession4, 99643)).A03(FOB.SCAM_DETECTION_ON_SHEET, threadKey2);
                        }
                    } else {
                        C273418w.A0G(c142886mD2.A05);
                        if (C18N.A1X(C1CO.A0A(fbUserSession4), 36315060885398957L)) {
                            C33973FzB c33973FzB2 = (C33973FzB) C273418w.A0D(c142886mD2.A03);
                            C31750Ers c31750ErsA002 = C31750Ers.A03.A00(c32270F8v2);
                            C56332fO c56332fOA0I2 = ECF.A0I(C18O.A0A(C273418w.A03(c33973FzB2.A00), C18M.A00(1491)), 70);
                            if (C0JZ.A00(c56332fOA0I2)) {
                                ECJ.A0v(c56332fOA0I2, c31750ErsA002);
                            }
                        }
                    }
                }
                C142886mD c142886mD3 = (C142886mD) this.A02;
                FbUserSession fbUserSession5 = (FbUserSession) this.A00;
                ThreadKey threadKey3 = (ThreadKey) this.A01;
                ECS ecs2 = (ECS) mailboxNullable2.value;
                C142886mD.A00(fbUserSession5, threadKey3, c142886mD3, ecs2 != null ? ecs2.mResultSet.getString(0, 1) : null);
                return;
            case 8:
                MailboxMessengerRankingExtensionJNI.dispatchVOOO(2, obj, "mldw_key", this.A02);
                break;
            case 9:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                g58 = false;
                ecvA02 = ECV.A02(this, 119);
                str = "MCAMailboxMessengerSafeBrowsing";
                str2 = "UpdateUrlProcessingRulesetList";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, g58, i, 1, str, str2, ecvA02);
                return;
            case 10:
                Mailbox mailbox2 = (Mailbox) obj;
                String strA1G = ECF.A1G(C5Y9.A00, 0);
                NotificationScope notificationScopeA00 = ECO.A00(mailbox2.getSessionedNotificationCenterCallbackManager(), this, strA1G, 10);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                MailboxReplyReminderJNI.dispatchVOOO(0, mailbox2, this.A02, notificationScopeA00);
                return;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                g58 = new G58();
                ecvA02 = ECV.A02(this, 165);
                str = "MCAMailboxReplyReminderDigest";
                str2 = "IsThreadEligibleCandidateList";
                i = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, g58, i, 1, str, str2, ecvA02);
                return;
        }
        ((MailboxObservableImpl) this.A01).setResult(null);
    }
}
