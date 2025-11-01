package p000X;

import com.facebook.aibots.mca.MailboxAIBotsJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.marketplacemakeoffer.mca.MailboxMarketplaceMakeOfferJNI;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quickreply.mca.MailboxQuickReplyJNI;
import com.facebook.simplejni.NativeHolder;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gwv */
/* loaded from: classes7.dex */
public final class C35646Gwv implements MailboxCallback {

    /* renamed from: $t */
    public final int f1964$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public C35646Gwv(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f1964$t = i;
        this.A01 = obj2;
        this.A00 = j;
        this.A03 = obj;
        this.A02 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f1964$t) {
            case 0:
                long j = this.A00;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A03;
                EPK epk = new EPK();
                epk.A00 = abstractC89134Dp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                NativeHolder nativeHolder = (NativeHolder) MailboxAIBotsJNI.dispatchOJOO(22, j, obj, epk);
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                return;
            case 1:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, false, 0, 1, null, (PrivacyContext) this.A03, "MCAMailboxCallHistory", "MarkMissedCallsAsSeenForThreadKey", ECV.A02(this, 12));
                return;
            case 2:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, false, 0, 1, null, (PrivacyContext) this.A03, "MCAMailboxCallHistory", "MarkMissedCallsAsSeenForArmadilloThreadKey", ECV.A02(this, 13));
                return;
            case 3:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0x = ECF.A0x(null);
                PrivacyContext privacyContext = (PrivacyContext) this.A03;
                ECV ecvA02 = ECV.A02(this, 23);
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0x, 0, 0, null, privacyContext, "MCAMailboxCommunity", "GetCommunityRules", ecvA02);
                return;
            case 4:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                ECV ecvA022 = ECV.A02(this, 30);
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, false, 0, 1, "MCAMailboxCommunity", "IssueCommunityMemberChatBadgesFetch", ecvA022);
                return;
            case 5:
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0x2 = ECF.A0x(null);
                PrivacyContext privacyContext2 = (PrivacyContext) this.A03;
                ECV ecvA023 = ECV.A02(this, 28);
                L7B l7b3 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl3, mailboxNullableA0x2, 0, 0, null, privacyContext2, "MCAMailboxCommunity", "GetAllInvitePresets", ecvA023);
                return;
            case 6:
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A02;
                PrivacyContext privacyContext3 = (PrivacyContext) this.A03;
                ECV ecvA024 = ECV.A02(this, 31);
                L7B l7b4 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl4, false, 0, 1, null, privacyContext3, "MCAMailboxCommunity", "IssueCommunityThreadBlockedContactsFetch", ecvA024);
                return;
            case 7:
                MailboxFutureImpl mailboxFutureImpl5 = (MailboxFutureImpl) this.A02;
                PrivacyContext privacyContext4 = (PrivacyContext) this.A03;
                ECV ecvA025 = ECV.A02(this, 40);
                L7B l7b5 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl5, false, 0, 1, null, privacyContext4, "MCAMailboxCommunity", "RemoveThreadFromInbox", ecvA025);
                return;
            case 8:
                MailboxFutureImpl mailboxFutureImpl6 = (MailboxFutureImpl) this.A02;
                PrivacyContext privacyContext5 = (PrivacyContext) this.A03;
                ECV ecvA026 = ECV.A02(this, 42);
                L7B l7b6 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl6, false, 0, 1, null, privacyContext5, "MCAMailboxCommunity", "ResetCommunityMemberEngagementNotificationStatus", ecvA026);
                return;
            case 9:
                MailboxFutureImpl mailboxFutureImpl7 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0x3 = ECF.A0x(null);
                PrivacyContext privacyContext6 = (PrivacyContext) this.A03;
                ECV ecvA027 = ECV.A02(this, 39);
                L7B l7b7 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl7, mailboxNullableA0x3, 0, 0, null, privacyContext6, "MCAMailboxCommunity", "GetChannelCreationStatusByTaskId", ecvA027);
                return;
            case 10:
                Mailbox mailbox = (Mailbox) obj;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A02, false, 0, 1, MailboxFeature.listenForTaskCompletion(C52742Wq.A00, (MailboxFutureImpl) this.A03, mailbox), null, "MCAMailboxCommunity", "UnpauseChannel", ECV.A02(this, 51));
                return;
            case 11:
                MailboxFutureImpl mailboxFutureImpl8 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0x4 = ECF.A0x(null);
                PrivacyContext privacyContext7 = (PrivacyContext) this.A03;
                ECV ecvA028 = ECV.A02(this, 61);
                L7B l7b8 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl8, mailboxNullableA0x4, 0, 0, null, privacyContext7, "MCAMailboxCommunity", "GetCommunityCreationStatus", ecvA028);
                return;
            case 12:
                MailboxFutureImpl mailboxFutureImpl9 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0x5 = ECF.A0x(null);
                PrivacyContext privacyContext8 = (PrivacyContext) this.A03;
                ECV ecvA029 = ECV.A02(this, 63);
                L7B l7b9 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl9, mailboxNullableA0x5, 0, 0, null, privacyContext8, "MCAMailboxCommunity", "GetCommunityJoinedChannel", ecvA029);
                return;
            case 13:
                MailboxFutureImpl mailboxFutureImpl10 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0x6 = ECF.A0x(null);
                PrivacyContext privacyContext9 = (PrivacyContext) this.A03;
                ECV ecvA0210 = ECV.A02(this, 64);
                L7B l7b10 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl10, mailboxNullableA0x6, 0, 0, null, privacyContext9, "MCAMailboxCommunity", "GetPendingMemberChatSuggestionRequests", ecvA0210);
                return;
            case 14:
                Mailbox mailbox2 = (Mailbox) obj;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, (MailboxFutureImpl) this.A02, false, 0, 1, MailboxFeature.listenForTaskCompletion(F87.A00, (MailboxFutureImpl) this.A03, mailbox2), null, "MCAMailboxGroupLinks", "CancelCommunityJoinRequest", ECV.A02(this, 94));
                return;
            case 15:
                Mailbox mailbox3 = (Mailbox) obj;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, (MailboxFutureImpl) this.A02, false, 0, 1, MailboxFeature.listenForTaskCompletion(F87.A00, (MailboxFutureImpl) this.A03, mailbox3), null, "MCAMailboxGroupLinks", "CancelCommunityParticipationControlRequest", ECV.A02(this, 95));
                return;
            case 16:
                MailboxFutureImpl mailboxFutureImpl11 = (MailboxFutureImpl) this.A02;
                PrivacyContext privacyContext10 = (PrivacyContext) this.A03;
                ECV ecvA0211 = ECV.A02(this, 98);
                L7B l7b11 = F87.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl11, false, 0, 1, null, privacyContext10, "MCAMailboxGroupLinks", "OptimisticResetThreadInviteLinksMode", ecvA0211);
                return;
            case 17:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A03, "MCAMailboxIntegrityBlock", "GetMnUserBlockActionState", ECV.A02(this, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1));
                return;
            case 18:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A03, "MCAMailboxIntegrityBlock", "GetFbUserBlockActionState", ECV.A02(this, 105));
                return;
            case 19:
                NativeHolder nativeHolder2 = (NativeHolder) MailboxMarketplaceMakeOfferJNI.dispatchOJOO(0, this.A00, obj, ECr.A00(this, 7));
                MailboxObservableImpl mailboxObservableImpl2 = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp2 = (AbstractC89134Dp) this.A03;
                abstractC89134Dp2.A01(nativeHolder2);
                mailboxObservableImpl2.setResult(abstractC89134Dp2);
                return;
            case 20:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null) {
                    int integer = ecsA0e.mResultSet.getInteger(0, 0);
                    if (integer == 0) {
                        ((C34445GSt) this.A03).A0D.A03("report_completed");
                        ((FeedbackReportFragment) this.A02).A1Y((FLF) this.A01);
                        return;
                    }
                    if (integer == 1) {
                        C34445GSt.A04((C34445GSt) this.A03, (FLF) this.A01, null);
                        return;
                    }
                    if (integer == 2) {
                        C34445GSt c34445GSt = (C34445GSt) this.A03;
                        C135286Vy c135286Vy = c34445GSt.A07;
                        FbUserSession fbUserSession = c34445GSt.A01;
                        ThreadKey threadKey = c34445GSt.A0G;
                        String strValueOf = String.valueOf(this.A00);
                        c135286Vy.A0B(fbUserSession, c34445GSt.A09, threadKey, C34445GSt.A00(c34445GSt), strValueOf, strValueOf);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n == null || C18N.A04(ecsA0n) <= 0 || ecsA0n.mResultSet.getNullableLong(0, 0) == null) {
                    return;
                }
                ((C4GJ) ((C0M4) this.A02).get()).A09(ECr.A00(this.A03, 68));
                C24750yX.A0C(String.format(Locale.US, "Completed loading the message in thread pk = %d", Arrays.copyOf(C18N.A1a(this.A00), 1)));
                HND hnd = (HND) this.A01;
                Long nullableLong = ecsA0n.mResultSet.getNullableLong(0, 0);
                if (nullableLong == null) {
                    throw AnonymousClass001.A0O();
                }
                hnd.Bwk(nullableLong);
                return;
            case 22:
                boolean zA1O = AnonymousClass001.A1O(((C5RU) obj).A00);
                C82J c82j = (C82J) this.A03;
                GBu gBu = (GBu) C273418w.A0D(c82j.A03);
                Integer num = (Integer) this.A01;
                FbUserSession fbUserSession2 = c82j.A00;
                gBu.A01(fbUserSession2, num, zA1O);
                if (C2TH.A07((ThreadSummary) this.A02)) {
                    C82J.A02(c82j);
                    long j2 = this.A00;
                    if (zA1O) {
                        C22369AkV.A07(Long.valueOf(j2), 151, 3, 19);
                        return;
                    } else {
                        C24750yX.A0G(fbUserSession2, 0);
                        C22369AkV.A07(Long.valueOf(j2), 152, 3, 19);
                        return;
                    }
                }
                return;
            case 23:
                Mailbox mailbox4 = (Mailbox) obj;
                NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(F89.A00, (MailboxFutureImpl) this.A03, mailbox4);
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox4, (MailboxFutureImpl) this.A02, false, 0, 1, notificationScopeListenForTaskCompletion, null, AbstractC22351AkC.A00(110), "OptimisticUnpinThreadForCommunityUser", ECV.A02(this, 135));
                return;
            case 24:
                Mailbox mailbox5 = (Mailbox) obj;
                NotificationScope notificationScopeListenForTaskCompletion2 = MailboxFeature.listenForTaskCompletion(F89.A00, (MailboxFutureImpl) this.A03, mailbox5);
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox5, (MailboxFutureImpl) this.A02, false, 0, 1, notificationScopeListenForTaskCompletion2, null, AbstractC22351AkC.A00(110), "OptimisticallyRemovePinnedThread", ECV.A02(this, 137));
                return;
            case 25:
                NativeHolder nativeHolder3 = (NativeHolder) MailboxQuickReplyJNI.dispatchOJOO(0, this.A00, obj, ECr.A00(this, 115));
                MailboxObservableImpl mailboxObservableImpl3 = (MailboxObservableImpl) this.A02;
                AbstractC89134Dp abstractC89134Dp3 = (AbstractC89134Dp) this.A03;
                abstractC89134Dp3.A01(nativeHolder3);
                mailboxObservableImpl3.setResult(abstractC89134Dp3);
                return;
            case 26:
                MailboxFutureImpl mailboxFutureImpl12 = (MailboxFutureImpl) this.A03;
                G5X g5x = new G5X();
                ECV ecvA0212 = ECV.A02(this, 162);
                L7B l7b12 = C5Y9.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl12, g5x, 0, 1, "MCAMailboxReplyReminder", "EligibleClientMessagesForReminderCandidateList", ecvA0212);
                return;
            case 27:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A03, C18M.A00(141), "RtcContactSocialContext", ECV.A02(this, 168));
                return;
            case 28:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, false, 0, 1, null, (PrivacyContext) this.A03, C18M.A00(141), "FetchSocialContext", ECV.A02(this, 169));
                return;
            case 29:
                MailboxFutureImpl mailboxFutureImpl13 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                C30184ECb c30184ECbA00 = C30184ECb.A00(this, 21);
                L7B l7b13 = F85.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl13, mailboxNullableA0R, 0, 0, "MCAMailboxSecureMessage", "SecureMessageDevices", c30184ECbA00);
                return;
            case 30:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A03, "MCAMailboxSharing", "ShouldFetchLifeEventsOnDemand", C30184ECb.A00(this, 27));
                return;
            case 31:
                MailboxFutureImpl mailboxFutureImpl14 = (MailboxFutureImpl) this.A02;
                PrivacyContext privacyContext11 = (PrivacyContext) this.A03;
                C30184ECb c30184ECbA002 = C30184ECb.A00(this, 41);
                String strA00 = AbstractC22351AkC.A00(337);
                L7B l7b14 = C476027o.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl14, false, 0, 1, null, privacyContext11, strA00, "RichStatusRevoke", c30184ECbA002);
                return;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A03, "MCAMailboxUserRestrict", "GetMessengerRestrictActionState", C30184ECb.A00(this, 69));
                return;
        }
    }
}
