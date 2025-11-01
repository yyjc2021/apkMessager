package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.mapbox.mapboxsdk.C0424R;
import java.util.HashMap;

/* renamed from: X.Gye */
/* loaded from: classes7.dex */
public final class C35681Gye implements MailboxCallback {

    /* renamed from: $t */
    public final int f1991$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    public C35681Gye(int i, long j, Object obj, Object obj2) {
        this.f1991$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
    }

    public static C35681Gye A00(Object obj, Object obj2, int i, long j) {
        return new C35681Gye(i, j, obj, obj2);
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA02;
        String strA00;
        String str;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA022;
        String strA002;
        String str2;
        int i2;
        switch (this.f1991$t) {
            case 0:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, AbstractC165617oR.A0R(), 0, 0, "MCAMailboxAccountInformation", "GetAccountCapabilities", ECV.A02(this, 0));
                break;
            case 1:
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R2 = AbstractC165617oR.A0R();
                ECV ecvA02 = ECV.A02(this, 3);
                String strA003 = AbstractC56223RyW.A00(70);
                L7B l7b = C1XD.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl3, mailboxNullableA0R2, 0, 0, strA003, "FetchMinosKeysForContact", ecvA02);
                break;
            case 2:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C1XD.A00, 5);
                NotificationScope notificationScopeA00 = C35687Gyl.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 1);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                MailboxAdvancedCryptoTransportJNI.dispatchVJOO(4, this.A00, accountSession, notificationScopeA00);
                break;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 4);
                strA00 = "MCAMailboxAIBots";
                str = "AIBotFacebookProfile";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, strA00, str, dbConnectionResolutionCallbackA02);
                break;
            case 4:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 7);
                strA002 = "MCAMailboxAIBots";
                str2 = "VerifyBotEmbodimentExists";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 14);
                strA00 = "MCAMailboxCallHistory";
                str = "UnseenMissedCallsCountForThread";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, strA00, str, dbConnectionResolutionCallbackA02);
                break;
            case 6:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 18);
                strA002 = "MCAMailboxCallHistory";
                str2 = "PurgeCallLog";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 7:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 19);
                strA00 = "MCAMailboxCharacterActivities";
                str = "GetAiGroupAuthoritativeThread";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, strA00, str, dbConnectionResolutionCallbackA02);
                break;
            case 8:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 34);
                strA002 = "MCAMailboxCommunity";
                str2 = "LocalOptimisticDeleteCommunityChannel";
                i2 = 1;
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 9:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 49);
                strA002 = "MCAMailboxCommunity";
                str2 = "UnarchiveContainer";
                i2 = 1;
                L7B l7b22 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 10:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 52);
                strA002 = "MCAMailboxCommunity";
                str2 = "UpdateCommunityCapabilitiesV2";
                i2 = 1;
                L7B l7b222 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 11:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 69);
                strA002 = "MCAMailboxCommunity";
                str2 = "AddCommunityToInbox";
                i2 = 1;
                L7B l7b2222 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 12:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 70);
                strA002 = "MCAMailboxCommunity";
                str2 = "AddThreadToInbox";
                i2 = 1;
                L7B l7b22222 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 13:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 71);
                strA002 = "MCAMailboxCommunity";
                str2 = "ArchiveContainer";
                i2 = 1;
                L7B l7b222222 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 14:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 78);
                strA002 = "MCAMailboxCommunityMessagingTrending";
                str2 = "FetchTrendingCommunities";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 15:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 83);
                strA002 = "MCAMailboxCutoverInternal";
                str2 = "CutoverOpenThread";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 16:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 92);
                strA00 = AbstractC56223RyW.A00(71);
                str = "GamesBotGetThreadCta";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, strA00, str, dbConnectionResolutionCallbackA02);
                break;
            case 17:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 99);
                strA00 = "MCAMailboxGroupThread";
                str = "HasGroupThreadCreatedInServer";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, strA00, str, dbConnectionResolutionCallbackA02);
                break;
            case 18:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 106);
                strA00 = "MCAMailboxMagicWords";
                str = "ThreadMagicWords";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, strA00, str, dbConnectionResolutionCallbackA02);
                break;
            case 19:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, MinidumpReader.MODULE_FULL_SIZE);
                strA00 = "MCAMailboxMarketplaceMakeOffer";
                str = "GetMarketplaceListing";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, strA00, str, dbConnectionResolutionCallbackA02);
                break;
            case 20:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 109);
                strA002 = "MCAMailboxMarketplaceMakeOffer";
                str2 = "FetchListing";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 21:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 113);
                strA00 = AbstractC56223RyW.A00(74);
                str = "TAMFetchFirstE2EEMessageTimestamp";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, strA00, str, dbConnectionResolutionCallbackA02);
                break;
            case 22:
                C71933Se c71933Se = (C71933Se) this.A01;
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A02;
                long j = this.A00;
                if (Boolean.TRUE.equals(((MailboxNullable) obj).value) && !abstractC62992t9.isDone() && !c71933Se.A00.getAndSet(true)) {
                    C114285Ys c114285Ys = (C114285Ys) c71933Se.A03.A0Q.get();
                    abstractC62992t9.setFuture(C2AA.A01(ECW.A00(c114285Ys, 23), C114285Ys.A00(ThreadKey.A0H(j), c114285Ys, null, false)));
                    break;
                }
                break;
            case 23:
                FY6 fy6 = (FY6) this.A01;
                AbstractC62992t9 abstractC62992t92 = (AbstractC62992t9) this.A02;
                long j2 = this.A00;
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null) {
                    abstractC62992t92.setException(AnonymousClass001.A0P("Failed to fetch raw group thread names"));
                    C18960nH.A0B(FY6.class, "FetchAllRawGroupNames result is null. It took %dms", C18N.A1a(System.currentTimeMillis() - j2));
                    break;
                } else {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    int iA04 = C18N.A04(ecsA0e);
                    for (int i3 = 0; i3 < iA04; i3++) {
                        Long nullableLong = ecsA0e.mResultSet.getNullableLong(i3, 1);
                        Long nullableLong2 = ecsA0e.mResultSet.getNullableLong(i3, 2);
                        String strA16 = AbstractC93734aB.A16(ecsA0e, i3, 0);
                        if (nullableLong != null) {
                            mapA0w.put(nullableLong, strA16);
                        } else if (nullableLong2 != null) {
                            mapA0w2.put(nullableLong2, strA16);
                        } else {
                            C18960nH.A0C(FY6.class, "Both thread key and thread pk are null for %s", strA16);
                        }
                    }
                    fy6.A00.now();
                    abstractC62992t92.set(new C34336GIs(fy6, mapA0w, mapA0w2));
                    break;
                }
            case 24:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 128);
                strA00 = "MCAMailboxNamoji";
                str = "ContactNamoji";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, strA00, str, dbConnectionResolutionCallbackA02);
                break;
            case 25:
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R3 = AbstractC165617oR.A0R();
                ECV ecvA022 = ECV.A02(this, 133);
                L7B l7b3 = C46264LvG.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl4, mailboxNullableA0R3, 0, 0, "MCAMailboxPayments", "PaymentsP2mPaymentDetectionData", ecvA022);
                break;
            case 26:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 138);
                strA002 = AbstractC22351AkC.A00(42);
                str2 = "UnarchiveBroadcastChannel";
                i2 = 1;
                L7B l7b4 = SJ0.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 27:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 146);
                strA002 = "MCAMailboxPushNotifications";
                str2 = "OptimisticallyUpdateGlobalMuteUntil";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 28:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = ECV.A02(this, 151);
                strA002 = "MCAMailboxQPDebugger";
                str2 = "DebuggerEvaluateAllPromotions";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
            case 29:
                MailboxFutureImpl mailboxFutureImpl5 = (MailboxFutureImpl) this.A02;
                G4K g4k = new G4K();
                C30184ECb c30184ECbA00 = C30184ECb.A00(this, 32);
                L7B l7b5 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl5, g4k, 0, 1, "MCAMailboxShim", "SHIMGetTamThreadCapabilities", c30184ECbA00);
                break;
            case 30:
                MailboxFutureImpl mailboxFutureImpl6 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R4 = AbstractC165617oR.A0R();
                C30184ECb c30184ECbA002 = C30184ECb.A00(this, 36);
                L7B l7b6 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl6, mailboxNullableA0R4, 0, 0, "MCAMailboxShim", "SHIMThreadsGetOTIDFromClientMessagePk", c30184ECbA002);
                break;
            case 31:
                MailboxFutureImpl mailboxFutureImpl7 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R5 = AbstractC165617oR.A0R();
                C30184ECb c30184ECbA003 = C30184ECb.A00(this, 38);
                L7B l7b7 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl7, mailboxNullableA0R5, 0, 1, "MCAMailboxShim", "SHIMThreadsGetThreadCutoverArmadilloId", c30184ECbA003);
                break;
            case 32:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 42);
                strA00 = "MCAMailboxStella";
                str = "MediaAttachment";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, strA00, str, dbConnectionResolutionCallbackA02);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA022 = C30184ECb.A00(this, 63);
                strA002 = "MCAMailboxThread";
                str2 = "UnpauseThread";
                i2 = 1;
                L7B l7b8 = F86.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, z, i, i2, strA002, str2, dbConnectionResolutionCallbackA022);
                break;
        }
    }
}
