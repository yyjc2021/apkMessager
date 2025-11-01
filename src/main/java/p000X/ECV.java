package p000X;

import com.facebook.accountinformation.mca.MailboxAccountInformationJNI;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.advancedcryptostaging.mca.MailboxAdvancedCryptoStagingJNI;
import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.aibots.mca.MailboxAIBotsJNI;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.badgecount.mca.MailboxBadgeCountJNI;
import com.facebook.broadcastflow.mca.MailboxBroadcastFlowJNI;
import com.facebook.businessthreadmanagement.mca.MailboxBusinessThreadManagementJNI;
import com.facebook.callhistory.mca.MailboxCallHistoryJNI;
import com.facebook.characteractivities.mca.MailboxCharacterActivitiesJNI;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.communitymessagingpresence.mca.MailboxCommunityMessagingPresenceJNI;
import com.facebook.communitymessagingtrending.mca.MailboxCommunityMessagingTrendingJNI;
import com.facebook.contentreplyreminder.mca.MailboxContentReplyReminderJNI;
import com.facebook.cutover.mca.MailboxCutoverJNI;
import com.facebook.cutoverinternal.mca.MailboxCutoverInternalJNI;
import com.facebook.echoreaders.mca.MailboxEchoReadersJNI;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbmessagingsharewithyou.mca.MailboxFBMessagingShareWithYouJNI;
import com.facebook.fts.mca.MailboxFTSJNI;
import com.facebook.gamesbotthread.mca.MailboxGamesBotThreadJNI;
import com.facebook.grouplinks.mca.MailboxGroupLinksJNI;
import com.facebook.groupthread.mca.MailboxGroupThreadJNI;
import com.facebook.ignoremessages.mca.MailboxIgnoreMessagesJNI;
import com.facebook.inboxfolders.mca.MailboxInboxFoldersJNI;
import com.facebook.inboxfollowupprompts.mca.MailboxInboxFollowupPromptsJNI;
import com.facebook.integrityblock.mca.MailboxIntegrityBlockJNI;
import com.facebook.magicwords.mca.MailboxMagicWordsJNI;
import com.facebook.marketplacemakeoffer.mca.MailboxMarketplaceMakeOfferJNI;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.memories.mca.MailboxMemoriesJNI;
import com.facebook.messagelist.mca.MailboxMessageListJNI;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messengerfoldermetadata.mca.MailboxMessengerFolderMetadataJNI;
import com.facebook.messengersafebrowsing.mca.MailboxMessengerSafeBrowsingJNI;
import com.facebook.messengersafetyinterventionplatform.mca.MailboxMessengerSafetyInterventionPlatformJNI;
import com.facebook.msplit.mca.MailboxMsplitJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.namoji.mca.MailboxNamojiJNI;
import com.facebook.orcacontactlist.mca.MailboxOrcaContactListJNI;
import com.facebook.orcaslim.mca.MailboxOrcaSlimJNI;
import com.facebook.p099qp.mca.MailboxQPJNI;
import com.facebook.payments.mca.MailboxPaymentsJNI;
import com.facebook.pinnedthreads.mca.MailboxPinnedThreadsJNI;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.publicchats.mca.MailboxPublicChatsJNI;
import com.facebook.pushnotifications.mca.MailboxPushNotificationsJNI;
import com.facebook.qpdebugger.mca.MailboxQPDebuggerJNI;
import com.facebook.ranking.mca.MailboxRankingJNI;
import com.facebook.reactionv2.mca.MailboxReactionV2JNI;
import com.facebook.replyreminder.mca.MailboxReplyReminderJNI;
import com.facebook.replyreminderdigest.mca.MailboxReplyReminderDigestJNI;
import com.facebook.rooms.mca.MailboxRoomsJNI;
import com.facebook.rtc.mca.MailboxRTCJNI;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ECV implements MailboxFeature.DbConnectionResolutionCallback {

    /* renamed from: $t */
    public final int f1598$t;
    public final Object A00;

    @NeverInline
    public ECV(Object obj, int i) {
        this.f1598$t = i;
        this.A00 = obj;
    }

    public static long A00(Object obj) {
        return ((C35646Gwv) ((ECV) obj).A00).A00;
    }

    public static long A01(Object obj) {
        return ((C35681Gye) ((ECV) obj).A00).A00;
    }

    public static ECV A02(Object obj, int i) {
        return new ECV(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0693  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A03(int i, Object obj, Object obj2) {
        Object f91;
        G2r g2r;
        switch (i) {
            case 80:
                Gx3 gx3 = (Gx3) ((ECV) obj).A00;
                Object[] objArr = (Object[]) MailboxContentReplyReminderJNI.dispatchCqlOJJOOO(2, gx3.A01, gx3.A00, gx3.A05, gx3.A04, obj2);
                Number number = (Number) objArr[0];
                Number number2 = (Number) objArr[1];
                Number number3 = (Number) objArr[2];
                C34048G1u c34048G1u = new C34048G1u();
                c34048G1u.A02 = number;
                c34048G1u.A00 = number2;
                c34048G1u.A01 = number3;
                g2r = c34048G1u;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g2r;
            case 81:
                Object[] objArr2 = (Object[]) MailboxContentReplyReminderJNI.dispatchCqlOJO(4, ((C30401ELk) ((ECV) obj).A00).A00, obj2);
                Number number4 = (Number) objArr2[0];
                Number number5 = (Number) objArr2[1];
                Number number6 = (Number) objArr2[2];
                Number number7 = (Number) objArr2[3];
                G31 g31 = new G31();
                g31.A02 = number4;
                g31.A01 = number5;
                g31.A03 = number6;
                g31.A00 = number7;
                g2r = g31;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g2r;
            case 82:
                C35634Gwj c35634Gwj = (C35634Gwj) ((ECV) obj).A00;
                Object[] objArr3 = (Object[]) MailboxCutoverJNI.dispatchCqlOJOZ(5, c35634Gwj.A00, obj2, c35634Gwj.A03);
                Number number8 = (Number) objArr3[0];
                Boolean bool = (Boolean) objArr3[1];
                String str = (String) objArr3[2];
                Number number9 = (Number) objArr3[4];
                G33 g33 = new G33();
                g33.A01 = number8;
                g33.A00 = bool;
                g33.A03 = str;
                g33.A02 = number9;
                g2r = g33;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g2r;
            case 83:
                return MailboxCutoverInternalJNI.dispatchCqlOJO(0, A01(obj), obj2);
            case 84:
                f91 = MailboxEchoReadersJNI.dispatchCqlOOO(7, ((C35640Gwp) ((ECV) obj).A00).A02, obj2);
                return ECF.A0x(f91);
            case 85:
                f91 = MailboxFBMessagingShareWithYouJNI.dispatchCqlOOO(4, ((C35637Gwm) ((ECV) obj).A00).A02, obj2);
                return ECF.A0x(f91);
            case 86:
                return MailboxFTSJNI.dispatchCqlOO(13, obj2);
            case 87:
                return MailboxFTSJNI.dispatchCqlOIO(15, ((ED9) ((ECV) obj).A00).A00, obj2);
            case 88:
                Object[] objArr4 = (Object[]) MailboxFTSJNI.dispatchCqlOO(16, obj2);
                Number number10 = (Number) objArr4[0];
                Boolean bool2 = (Boolean) objArr4[1];
                C127375zL c127375zL = new C127375zL();
                c127375zL.A01 = number10;
                c127375zL.A00 = bool2;
                g2r = c127375zL;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g2r;
            case 89:
                return MailboxFTSJNI.dispatchCqlOIO(17, ((ED9) ((ECV) obj).A00).A00, obj2);
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return MailboxFTSJNI.dispatchCqlOIJOOZ(20, 10, Long.MAX_VALUE, ((C35640Gwp) ((ECV) obj).A00).A02, obj2, false);
            case 91:
                Object[] objArr5 = (Object[]) MailboxFTSJNI.dispatchCqlOO(6, obj2);
                Number number11 = (Number) objArr5[0];
                Number number12 = (Number) objArr5[1];
                Number number13 = (Number) objArr5[2];
                Number number14 = (Number) objArr5[3];
                C122285pJ c122285pJ = new C122285pJ();
                c122285pJ.A03 = number11;
                c122285pJ.A01 = number12;
                c122285pJ.A00 = number13;
                c122285pJ.A02 = number14;
                g2r = c122285pJ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g2r;
            case 92:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxGamesBotThreadJNI.dispatchCqlOJO(0, A01(obj), obj2);
                f91 = cQLResultSet != null ? new C32263F8o(cQLResultSet) : null;
                return ECF.A0x(f91);
            case 93:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxGroupLinksJNI.dispatchCqlOOO(0, ((C35640Gwp) ((ECV) obj).A00).A02, obj2);
                if (cQLResultSet2 != null) {
                    f91 = new CCR(cQLResultSet2);
                }
                return ECF.A0x(f91);
            case 94:
                return MailboxGroupLinksJNI.dispatchDasmOJO(0, A00(obj), obj2);
            case 95:
                return MailboxGroupLinksJNI.dispatchDasmOJO(1, A00(obj), obj2);
            case 96:
                GxN gxN = (GxN) ((ECV) obj).A00;
                return MailboxGroupLinksJNI.dispatchDasmOOOOOO(2, gxN.A06, gxN.A05, gxN.A04, gxN.A03, obj2);
            case 97:
                Gx5 gx5 = (Gx5) ((ECV) obj).A00;
                return MailboxGroupLinksJNI.dispatchDasmOIJOOOOOOZ(3, gx5.A00, 0L, gx5.A05, gx5.A04, null, null, null, obj2, false);
            case 98:
                return MailboxGroupLinksJNI.dispatchDasmOJO(4, A00(obj), obj2);
            case 99:
                f91 = MailboxGroupThreadJNI.dispatchCqlOJO(0, A01(obj), obj2);
                return ECF.A0x(f91);
            case 100:
                GxF gxF = (GxF) ((ECV) obj).A00;
                return MailboxIgnoreMessagesJNI.dispatchDasmOJOO(0, gxF.A00, gxF.A04, obj2);
            case 101:
                return MailboxInboxFoldersJNI.dispatchDasmOO(0, obj2);
            case 102:
                C35652Gxb c35652Gxb = (C35652Gxb) ((ECV) obj).A00;
                return MailboxInboxFollowupPromptsJNI.dispatchCqlOIIIJOOOZ(3, 0, c35652Gxb.A00, c35652Gxb.A01, c35652Gxb.A02, c35652Gxb.A05, null, obj2, c35652Gxb.A06);
            case 103:
                GxO gxO = (GxO) ((ECV) obj).A00;
                return MailboxInboxFollowupPromptsJNI.dispatchCqlOIIIJOO(4, gxO.A00, gxO.A01, gxO.A02, gxO.A03, gxO.A06, obj2);
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                f91 = MailboxIntegrityBlockJNI.dispatchCqlOJO(0, A00(obj), obj2);
                return ECF.A0x(f91);
            case 105:
                f91 = MailboxIntegrityBlockJNI.dispatchCqlOJO(2, A00(obj), obj2);
                return ECF.A0x(f91);
            case 106:
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxMagicWordsJNI.dispatchCqlOJO(1, A01(obj), obj2);
                if (cQLResultSet3 != null) {
                    f91 = new C112395Og(cQLResultSet3);
                }
                return ECF.A0x(f91);
            case 107:
                GxE gxE = (GxE) ((ECV) obj).A00;
                return MailboxMagicWordsJNI.dispatchDasmOJOOO(0, gxE.A00, gxE.A03, gxE.A04, obj2);
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxMarketplaceMakeOfferJNI.dispatchCqlOJO(0, A01(obj), obj2);
                if (cQLResultSet4 != null) {
                    f91 = new C32264F8p(cQLResultSet4);
                }
                return ECF.A0x(f91);
            case 109:
                return MailboxMarketplaceMakeOfferJNI.dispatchDasmOJO(0, A01(obj), obj2);
            case 110:
                return MailboxMemoriesJNI.dispatchDasmOO(0, obj2);
            case 111:
            case 124:
            case 126:
            case 130:
            case 131:
            default:
                return null;
            case 112:
                C35644Gwt c35644Gwt = (C35644Gwt) ((ECV) obj).A00;
                return MailboxMemoriesJNI.dispatchDasmOOOZ(10, c35644Gwt.A02, obj2, c35644Gwt.A03);
            case 113:
                f91 = MailboxMessageListJNI.dispatchCqlOJO(0, A01(obj), obj2);
                return ECF.A0x(f91);
            case 114:
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxMessengerFolderMetadataJNI.dispatchCqlOO(1, obj2);
                if (cQLResultSet5 != null) {
                    f91 = new C32261F8m(cQLResultSet5);
                }
                return ECF.A0x(f91);
            case 115:
                CQLResultSet cQLResultSet6 = (CQLResultSet) MailboxMessengerFolderMetadataJNI.dispatchCqlOO(3, obj2);
                if (cQLResultSet6 != null) {
                    f91 = new C32262F8n(cQLResultSet6);
                }
                return ECF.A0x(f91);
            case 116:
                return MailboxMessengerFolderMetadataJNI.dispatchDasmOJO(0, ((C35636Gwl) ((ECV) obj).A00).A00, obj2);
            case 117:
                return MailboxMessengerSafeBrowsingJNI.dispatchCqlOO(11, obj2);
            case 118:
                Object[] objArr6 = (Object[]) MailboxMessengerSafeBrowsingJNI.dispatchCqlOO(13, obj2);
                Number number15 = (Number) objArr6[0];
                Number number16 = (Number) objArr6[1];
                Number number17 = (Number) objArr6[2];
                C34056G2g c34056G2g = new C34056G2g();
                c34056G2g.A00 = number15;
                c34056G2g.A01 = number16;
                c34056G2g.A02 = number17;
                g2r = c34056G2g;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g2r;
            case 119:
                return MailboxMessengerSafeBrowsingJNI.dispatchCqlOOO(15, ((EGD) ((ECV) obj).A00).A02, obj2);
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                return MailboxMessengerSafeBrowsingJNI.dispatchCqlOO(16, obj2);
            case 121:
                f91 = MailboxMessengerSafeBrowsingJNI.dispatchCqlOOO(0, ((C35640Gwp) ((ECV) obj).A00).A02, obj2);
                return ECF.A0x(f91);
            case 122:
                GxI gxI = (GxI) ((ECV) obj).A00;
                Object[] objArr7 = (Object[]) MailboxMessengerSafeBrowsingJNI.dispatchCqlOOOO(21, gxI.A02, gxI.A03, gxI.A04);
                Boolean bool3 = (Boolean) objArr7[0];
                Object obj3 = objArr7[1];
                G1R g1r = new G1R();
                g1r.A00 = bool3;
                g1r.A01 = obj3;
                g2r = g1r;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g2r;
            case 123:
                return MailboxMessengerSafeBrowsingJNI.dispatchCqlOOO(4, ((EDN) ((ECV) obj).A00).A02, obj2);
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                GxG gxG = (GxG) ((ECV) obj).A00;
                return MailboxMessengerSafetyInterventionPlatformJNI.dispatchCqlOOOOO(3, gxG.A04, gxG.A02, gxG.A03, obj2);
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                CQLResultSet cQLResultSet7 = (CQLResultSet) MailboxMsplitJNI.dispatchCqlOO(1, obj2);
                if (cQLResultSet7 != null) {
                    f91 = new C32265F8q(cQLResultSet7);
                }
                return ECF.A0x(f91);
            case 128:
                CQLResultSet cQLResultSet8 = (CQLResultSet) MailboxNamojiJNI.dispatchCqlOJO(0, A01(obj), obj2);
                if (cQLResultSet8 != null) {
                    f91 = new F9V(cQLResultSet8);
                }
                return ECF.A0x(f91);
            case 129:
                CQLResultSet cQLResultSet9 = (CQLResultSet) MailboxOrcaContactListJNI.dispatchCqlOOO(0, ((EDN) ((ECV) obj).A00).A01, obj2);
                if (cQLResultSet9 != null) {
                    f91 = new C32267F8s(cQLResultSet9);
                }
                return ECF.A0x(f91);
            case 132:
                C30265EFs c30265EFs = (C30265EFs) ((ECV) obj).A00;
                CQLResultSet cQLResultSet10 = (CQLResultSet) MailboxOrcaSlimJNI.dispatchCqlOIIOOOOOOZZZZZZZZZZZZZZZZZZZZZZZZZZ(0, 0, 1, null, c30265EFs.A01, c30265EFs.A02, null, null, obj2, true, false, true, false, false, false, true, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
                if (cQLResultSet10 != null) {
                    f91 = new C2JS(cQLResultSet10);
                }
                return ECF.A0x(f91);
            case 133:
                CQLResultSet cQLResultSet11 = (CQLResultSet) MailboxPaymentsJNI.dispatchCqlOJO(1, A01(obj), obj2);
                if (cQLResultSet11 != null) {
                    f91 = new C32269F8u(cQLResultSet11);
                }
                return ECF.A0x(f91);
            case 134:
                DTF dtf = (DTF) ((ECV) obj).A00;
                return MailboxPinnedThreadsJNI.dispatchDasmOJJO(0, dtf.A01, dtf.A00, obj2);
            case 135:
                return MailboxPinnedThreadsJNI.dispatchDasmOJO(1, A00(obj), obj2);
            case 136:
                DTF dtf2 = (DTF) ((ECV) obj).A00;
                return MailboxPinnedThreadsJNI.dispatchDasmOJJO(2, dtf2.A01, dtf2.A00, obj2);
            case 137:
                return MailboxPinnedThreadsJNI.dispatchDasmOJO(3, A00(obj), obj2);
            case 138:
                return MailboxPublicChatsJNI.dispatchDasmOJO(11, A01(obj), obj2);
            case 139:
                return MailboxPushNotificationsJNI.dispatchDasmOIO(1, ((EEI) ((ECV) obj).A00).A00, obj2);
            case 140:
                return MailboxPushNotificationsJNI.dispatchDasmOOZ(5, obj2, ((C35639Gwo) ((ECV) obj).A00).A02);
            case 141:
                return MailboxPushNotificationsJNI.dispatchDasmOOZ(6, obj2, ((C35639Gwo) ((ECV) obj).A00).A02);
            case 142:
                return MailboxPushNotificationsJNI.dispatchDasmOOZ(7, obj2, ((C35639Gwo) ((ECV) obj).A00).A02);
            case 143:
                return MailboxPushNotificationsJNI.dispatchDasmOOZ(8, obj2, ((C35639Gwo) ((ECV) obj).A00).A02);
            case 144:
                return MailboxPushNotificationsJNI.dispatchDasmOOZ(9, obj2, ((C35639Gwo) ((ECV) obj).A00).A02);
            case 145:
                return MailboxPushNotificationsJNI.dispatchDasmOOZ(10, obj2, ((C35639Gwo) ((ECV) obj).A00).A02);
            case 146:
                return MailboxPushNotificationsJNI.dispatchDasmOJO(12, A01(obj), obj2);
            case 147:
                return MailboxPushNotificationsJNI.dispatchDasmOOZ(16, obj2, ((C35639Gwo) ((ECV) obj).A00).A02);
            case 148:
                return MailboxPushNotificationsJNI.dispatchDasmOOZ(17, obj2, ((C35639Gwo) ((ECV) obj).A00).A02);
            case 149:
                CQLResultSet cQLResultSet12 = (CQLResultSet) MailboxPushNotificationsJNI.dispatchCqlOO(4, obj2);
                if (cQLResultSet12 != null) {
                    f91 = new C32271F8w(cQLResultSet12);
                }
                return ECF.A0x(f91);
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                CQLResultSet cQLResultSet13 = (CQLResultSet) MailboxQPJNI.dispatchCqlOJO(7, ((EG6) ((ECV) obj).A00).A00, obj2);
                if (cQLResultSet13 != null) {
                    f91 = new C32272F8x(cQLResultSet13);
                }
                return ECF.A0x(f91);
            case 151:
                return MailboxQPDebuggerJNI.dispatchCqlOJO(2, A01(obj), obj2);
            case 152:
                return MailboxRankingJNI.dispatchCqlOO(0, obj2);
            case 153:
                Gx7 gx7 = (Gx7) ((ECV) obj).A00;
                return MailboxRankingJNI.dispatchCqlODIJO(3, gx7.A00, gx7.A01, gx7.A03, obj2);
            case 154:
                GxV gxV = (GxV) ((ECV) obj).A00;
                return MailboxRankingJNI.dispatchDasmOOOOOO(2, gxV.A03, gxV.A04, gxV.A05, null, obj2);
            case 155:
                GxG gxG2 = (GxG) ((ECV) obj).A00;
                CQLResultSet cQLResultSet14 = (CQLResultSet) MailboxReactionV2JNI.dispatchCqlOOOOO(2, gxG2.A04, gxG2.A03, gxG2.A02, obj2);
                if (cQLResultSet14 != null) {
                    f91 = new C32273F8y(cQLResultSet14);
                }
                return ECF.A0x(f91);
            case 156:
                GxT gxT = (GxT) ((ECV) obj).A00;
                Object[] objArr8 = (Object[]) MailboxReplyReminderJNI.dispatchCqlOJJOOZ(9, gxT.A01, gxT.A00, gxT.A04, obj2, gxT.A05);
                String str2 = (String) objArr8[0];
                String str3 = (String) objArr8[1];
                Number number18 = (Number) objArr8[2];
                C34062G2o c34062G2o = new C34062G2o();
                c34062G2o.A02 = str2;
                c34062G2o.A01 = str3;
                c34062G2o.A00 = number18;
                g2r = c34062G2o;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g2r;
            case 157:
                GxT gxT2 = (GxT) ((ECV) obj).A00;
                Object[] objArr9 = (Object[]) MailboxReplyReminderJNI.dispatchCqlOJJOOZ(10, gxT2.A01, gxT2.A00, gxT2.A04, obj2, gxT2.A05);
                String str4 = (String) objArr9[0];
                String str5 = (String) objArr9[1];
                Number number19 = (Number) objArr9[2];
                C34063G2p c34063G2p = new C34063G2p();
                c34063G2p.A02 = str4;
                c34063G2p.A01 = str5;
                c34063G2p.A00 = number19;
                g2r = c34063G2p;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g2r;
            case 158:
                f91 = MailboxReplyReminderJNI.dispatchCqlOJO(12, 86400L, obj2);
                return ECF.A0x(f91);
            case 159:
                f91 = MailboxReplyReminderJNI.dispatchCqlOOO(13, ((EDN) ((ECV) obj).A00).A02, obj2);
                return ECF.A0x(f91);
            case 160:
                Object[] objArr10 = (Object[]) MailboxReplyReminderJNI.dispatchCqlOOO(0, ((C35638Gwn) ((ECV) obj).A00).A02, obj2);
                Number number20 = (Number) objArr10[0];
                Number number21 = (Number) objArr10[1];
                Number number22 = (Number) objArr10[2];
                List list = (List) objArr10[3];
                List list2 = (List) objArr10[4];
                Number number23 = (Number) objArr10[5];
                C34094G4q c34094G4q = new C34094G4q();
                c34094G4q.A03 = number20;
                c34094G4q.A02 = number21;
                c34094G4q.A01 = number22;
                c34094G4q.A04 = list;
                c34094G4q.A05 = list2;
                c34094G4q.A00 = number23;
                g2r = c34094G4q;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g2r;
            case 161:
                return A06(obj2, obj);
            case 162:
                return A04(obj2, obj);
            case 163:
                Object[] objArr11 = (Object[]) MailboxReplyReminderDigestJNI.dispatchCqlOOO(2, ((C35640Gwp) ((ECV) obj).A00).A02, obj2);
                Boolean bool4 = (Boolean) objArr11[0];
                Number number24 = (Number) objArr11[1];
                Number number25 = (Number) objArr11[2];
                C34064G2q c34064G2q = new C34064G2q();
                c34064G2q.A00 = bool4;
                c34064G2q.A01 = number24;
                c34064G2q.A02 = number25;
                g2r = c34064G2q;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g2r;
            case 164:
                C35644Gwt c35644Gwt2 = (C35644Gwt) ((ECV) obj).A00;
                Object[] objArr12 = (Object[]) MailboxReplyReminderDigestJNI.dispatchCqlOOOZ(3, c35644Gwt2.A02, obj2, c35644Gwt2.A03);
                Boolean bool5 = (Boolean) objArr12[0];
                Number number26 = (Number) objArr12[1];
                Number number27 = (Number) objArr12[2];
                G2r g2r2 = new G2r();
                g2r2.A00 = bool5;
                g2r2.A01 = number26;
                g2r2.A02 = number27;
                g2r = g2r2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g2r;
            case 165:
                return A05(obj2, obj);
            case 166:
                CQLResultSet cQLResultSet15 = (CQLResultSet) MailboxRoomsJNI.dispatchCqlOOOO(2, null, ((EDN) ((ECV) obj).A00).A02, obj2);
                if (cQLResultSet15 != null) {
                    f91 = new C32274F8z(cQLResultSet15);
                }
                return ECF.A0x(f91);
            case 167:
                CQLResultSet cQLResultSet16 = (CQLResultSet) MailboxRoomsJNI.dispatchCqlOOOO(3, null, ((EDN) ((ECV) obj).A00).A02, obj2);
                if (cQLResultSet16 != null) {
                    f91 = new F90(cQLResultSet16);
                }
                return ECF.A0x(f91);
            case 168:
                CQLResultSet cQLResultSet17 = (CQLResultSet) MailboxRTCJNI.dispatchCqlOJO(1, A00(obj), obj2);
                if (cQLResultSet17 != null) {
                    f91 = new F91(cQLResultSet17);
                }
                return ECF.A0x(f91);
            case 169:
                return MailboxRTCJNI.dispatchDasmOJO(0, A00(obj), obj2);
        }
    }

    public static Object A04(Object obj, Object obj2) {
        C35646Gwv c35646Gwv = (C35646Gwv) ((ECV) obj2).A00;
        Object[] objArr = (Object[]) MailboxReplyReminderJNI.dispatchCqlOJOOZ(2, c35646Gwv.A00, c35646Gwv.A02, obj, true);
        Number number = (Number) objArr[0];
        Number number2 = (Number) objArr[1];
        Number number3 = (Number) objArr[2];
        String str = (String) objArr[3];
        Number number4 = (Number) objArr[4];
        List list = (List) objArr[5];
        List list2 = (List) objArr[6];
        Number number5 = (Number) objArr[7];
        String str2 = (String) objArr[8];
        G5X g5x = new G5X();
        g5x.A00 = number;
        g5x.A04 = number2;
        g5x.A03 = number3;
        g5x.A06 = str;
        g5x.A02 = number4;
        g5x.A07 = list;
        g5x.A08 = list2;
        g5x.A01 = number5;
        g5x.A05 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return g5x;
    }

    public static Object A05(Object obj, Object obj2) {
        Object[] objArr = (Object[]) MailboxReplyReminderDigestJNI.dispatchCqlOOO(4, ((EGD) ((ECV) obj2).A00).A01, obj);
        Number number = (Number) objArr[0];
        String str = (String) objArr[1];
        Boolean bool = (Boolean) objArr[2];
        Boolean bool2 = (Boolean) objArr[3];
        Number number2 = (Number) objArr[4];
        Number number3 = (Number) objArr[5];
        String str2 = (String) objArr[6];
        G58 g58 = new G58();
        g58.A02 = number;
        g58.A06 = str;
        g58.A00 = bool;
        g58.A01 = bool2;
        g58.A03 = number2;
        g58.A04 = number3;
        g58.A05 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return g58;
    }

    public static Object A06(Object obj, Object obj2) {
        C35647Gww c35647Gww = (C35647Gww) ((ECV) obj2).A00;
        Object[] objArr = (Object[]) MailboxReplyReminderJNI.dispatchCqlOJOOZ(1, c35647Gww.A00, c35647Gww.A03, obj, true);
        Number number = (Number) objArr[0];
        Number number2 = (Number) objArr[1];
        Number number3 = (Number) objArr[2];
        List list = (List) objArr[3];
        List list2 = (List) objArr[4];
        Number number4 = (Number) objArr[5];
        String str = (String) objArr[6];
        G57 g57 = new G57();
        g57.A03 = number;
        g57.A02 = number2;
        g57.A01 = number3;
        g57.A05 = list;
        g57.A06 = list2;
        g57.A00 = number4;
        g57.A04 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return g57;
    }

    /* JADX WARN: Removed duplicated region for block: B:409:0x05c0  */
    @Override // com.facebook.msys.mca.MailboxFeature.DbConnectionResolutionCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object f8j;
        int i = this.f1598$t;
        switch (i) {
            case 0:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxAccountInformationJNI.dispatchCqlOJO(0, ((C35681Gye) this.A00).A00, sqliteHolder);
                f8j = cQLResultSet != null ? new F8J(cQLResultSet) : null;
                return new MailboxNullable(f8j);
            case 1:
                return MailboxAccountInformationJNI.dispatchDasmOJO(0, ((C35636Gwl) this.A00).A00, sqliteHolder);
            case 2:
                GxF gxF = (GxF) this.A00;
                f8j = MailboxAdvancedCryptoStagingJNI.dispatchCqlOJOO(0, gxF.A00, gxF.A04, sqliteHolder);
                return new MailboxNullable(f8j);
            case 3:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxAdvancedCryptoTransportJNI.dispatchCqlOJO(25, ((C35681Gye) this.A00).A00, sqliteHolder);
                if (cQLResultSet2 != null) {
                    f8j = new F9T(cQLResultSet2);
                }
                return new MailboxNullable(f8j);
            case 4:
                f8j = MailboxAIBotsJNI.dispatchCqlOJO(1, ((C35681Gye) this.A00).A00, sqliteHolder);
                return new MailboxNullable(f8j);
            case 5:
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxAIBotsJNI.dispatchCqlOJOZ(0, ((C30401ELk) this.A00).A00, sqliteHolder, true);
                if (cQLResultSet3 != null) {
                    f8j = new F8K(cQLResultSet3);
                }
                return new MailboxNullable(f8j);
            case 6:
                C35645Gwu c35645Gwu = (C35645Gwu) this.A00;
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxAIBotsJNI.dispatchCqlOIJO(3, c35645Gwu.A00, c35645Gwu.A01, sqliteHolder);
                if (cQLResultSet4 != null) {
                    f8j = new F8O(cQLResultSet4);
                }
                return new MailboxNullable(f8j);
            case 7:
                return MailboxAIBotsJNI.dispatchDasmOJO(1, ((C35681Gye) this.A00).A00, sqliteHolder);
            case 8:
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxBadgeCountJNI.dispatchCqlOOOZ(1, mailbox, sqliteHolder, true);
                if (cQLResultSet5 != null) {
                    f8j = new C124225t6(cQLResultSet5);
                }
                return new MailboxNullable(f8j);
            case 9:
                f8j = MailboxBroadcastFlowJNI.dispatchCqlOOO(0, ((C35640Gwp) this.A00).A02, sqliteHolder);
                return new MailboxNullable(f8j);
            case 10:
                CQLResultSet cQLResultSet6 = (CQLResultSet) MailboxBroadcastFlowJNI.dispatchCqlOO(2, sqliteHolder);
                if (cQLResultSet6 != null) {
                    f8j = new F8R(cQLResultSet6);
                }
                return new MailboxNullable(f8j);
            case 11:
                C35682Gyf c35682Gyf = (C35682Gyf) this.A00;
                return MailboxBusinessThreadManagementJNI.dispatchDasmOJJO(0, c35682Gyf.A01, c35682Gyf.A00, sqliteHolder);
            case 12:
                return MailboxCallHistoryJNI.dispatchCqlOJO(8, ((C35646Gwv) this.A00).A00, sqliteHolder);
            case 13:
                return MailboxCallHistoryJNI.dispatchCqlOJO(9, ((C35646Gwv) this.A00).A00, sqliteHolder);
            case 14:
                CQLResultSet cQLResultSet7 = (CQLResultSet) MailboxCallHistoryJNI.dispatchCqlOJO(11, ((C35681Gye) this.A00).A00, sqliteHolder);
                if (cQLResultSet7 != null) {
                    f8j = new F8T(cQLResultSet7);
                }
                return new MailboxNullable(f8j);
            case 15:
                return MailboxCallHistoryJNI.dispatchCqlOOO(1, ((EDN) this.A00).A02, sqliteHolder);
            case 16:
                return MailboxCallHistoryJNI.dispatchCqlOOO(2, ((EDN) this.A00).A02, sqliteHolder);
            case 17:
                C30265EFs c30265EFs = (C30265EFs) this.A00;
                CQLResultSet cQLResultSet8 = (CQLResultSet) MailboxCallHistoryJNI.dispatchCqlOOOO(4, c30265EFs.A03, c30265EFs.A02, sqliteHolder);
                if (cQLResultSet8 != null) {
                    f8j = new F8S(cQLResultSet8);
                }
                return new MailboxNullable(f8j);
            case 18:
                return MailboxCallHistoryJNI.dispatchCqlOJO(6, ((C35681Gye) this.A00).A00, sqliteHolder);
            case 19:
                f8j = MailboxCharacterActivitiesJNI.dispatchCqlOJO(1, ((C35681Gye) this.A00).A00, sqliteHolder);
                return new MailboxNullable(f8j);
            case 20:
                GxU gxU = (GxU) this.A00;
                Object[] objArr = (Object[]) MailboxCharacterActivitiesJNI.dispatchDasmOJOOOO(0, gxU.A00, gxU.A03, null, gxU.A05, sqliteHolder);
                Number number = (Number) objArr[0];
                Boolean bool = (Boolean) objArr[1];
                C34004Fzr c34004Fzr = new C34004Fzr();
                c34004Fzr.A01 = number;
                c34004Fzr.A00 = bool;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c34004Fzr;
            case 21:
                CQLResultSet cQLResultSet9 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOO(8, sqliteHolder);
                if (cQLResultSet9 != null) {
                    f8j = new C2XN(cQLResultSet9);
                }
                return new MailboxNullable(f8j);
            case 22:
                return MailboxCommunityJNI.dispatchDasmOO(13, sqliteHolder);
            case 23:
                CQLResultSet cQLResultSet10 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJO(9, ((C35646Gwv) this.A00).A00, sqliteHolder);
                if (cQLResultSet10 != null) {
                    f8j = new C32254F8f(cQLResultSet10);
                }
                return new MailboxNullable(f8j);
            case 24:
                return MailboxCommunityJNI.dispatchDasmOO(25, sqliteHolder);
            case 25:
                C35685Gyi c35685Gyi = (C35685Gyi) this.A00;
                CQLResultSet cQLResultSet11 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOIJJO(10, c35685Gyi.A00, c35685Gyi.A01, c35685Gyi.A02, sqliteHolder);
                if (cQLResultSet11 != null) {
                    f8j = new F8W(cQLResultSet11);
                }
                return new MailboxNullable(f8j);
            case 26:
                return MailboxCommunityJNI.dispatchDasmOOO(34, ((EDN) this.A00).A02, sqliteHolder);
            case 27:
                GxE gxE = (GxE) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOO(37, gxE.A00, gxE.A02, sqliteHolder);
            case 28:
                CQLResultSet cQLResultSet12 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJO(11, ((C35646Gwv) this.A00).A00, sqliteHolder);
                if (cQLResultSet12 != null) {
                    f8j = new F8X(cQLResultSet12);
                }
                return new MailboxNullable(f8j);
            case 29:
                DTF dtf = (DTF) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJJO(45, dtf.A00, dtf.A01, sqliteHolder);
            case 30:
                C35646Gwv c35646Gwv = (C35646Gwv) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOO(46, c35646Gwv.A00, c35646Gwv.A02, sqliteHolder);
            case 31:
                return MailboxCommunityJNI.dispatchDasmOJO(51, ((C35646Gwv) this.A00).A00, sqliteHolder);
            case 32:
                C35685Gyi c35685Gyi2 = (C35685Gyi) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIJJO(55, c35685Gyi2.A00, c35685Gyi2.A01, c35685Gyi2.A02, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C35643Gws c35643Gws = (C35643Gws) this.A00;
                return MailboxCommunityJNI.dispatchDasmOOOOO(62, null, c35643Gws.A01, c35643Gws.A02, sqliteHolder);
            case 34:
                return MailboxCommunityJNI.dispatchDasmOJO(71, ((C35681Gye) this.A00).A00, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C35682Gyf c35682Gyf2 = (C35682Gyf) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJJO(72, c35682Gyf2.A01, c35682Gyf2.A00, sqliteHolder);
            case 36:
                return MailboxCommunityJNI.dispatchDasmOJO(77, ((EG6) this.A00).A00, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ENI eni = (ENI) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIJJO(85, eni.A00, eni.A01, eni.A02, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                GxG gxG = (GxG) this.A00;
                return MailboxCommunityJNI.dispatchDasmOOOOO(86, gxG.A04, gxG.A01, gxG.A03, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                CQLResultSet cQLResultSet13 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJO(16, ((C35646Gwv) this.A00).A00, sqliteHolder);
                if (cQLResultSet13 != null) {
                    f8j = new F8Y(cQLResultSet13);
                }
                return new MailboxNullable(f8j);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return MailboxCommunityJNI.dispatchDasmOJO(91, ((C35646Gwv) this.A00).A00, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return MailboxCommunityJNI.dispatchDasmOJO(95, ((ELY) this.A00).A00, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return MailboxCommunityJNI.dispatchDasmOJO(96, ((C35646Gwv) this.A00).A00, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                GxM gxM = (GxM) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIJOOO(98, gxM.A00, gxM.A01, gxM.A06, gxM.A05, sqliteHolder);
            case 44:
                GxE gxE2 = (GxE) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOO(99, gxE2.A00, gxE2.A03, sqliteHolder);
            case 45:
                GxU gxU2 = (GxU) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOOOO(100, gxU2.A00, gxU2.A04, gxU2.A03, gxU2.A05, sqliteHolder);
            case 46:
                C35655Gxe c35655Gxe = (C35655Gxe) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOOOO(101, c35655Gxe.A00, c35655Gxe.A03, c35655Gxe.A05, c35655Gxe.A06, sqliteHolder);
            case 47:
                GxU gxU3 = (GxU) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOOOO(102, gxU3.A00, gxU3.A04, gxU3.A03, gxU3.A05, sqliteHolder);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                GxH gxH = (GxH) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOOO(106, gxH.A00, gxH.A03, gxH.A04, sqliteHolder);
            case 49:
                return MailboxCommunityJNI.dispatchDasmOJO(107, ((C35681Gye) this.A00).A00, sqliteHolder);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                CQLResultSet cQLResultSet14 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet14 != null) {
                    f8j = new F8U(cQLResultSet14);
                }
                return new MailboxNullable(f8j);
            case 51:
                return MailboxCommunityJNI.dispatchDasmOJO(MinidumpReader.MODULE_FULL_SIZE, ((C35646Gwv) this.A00).A00, sqliteHolder);
            case 52:
                return MailboxCommunityJNI.dispatchDasmOJO(111, ((C35681Gye) this.A00).A00, sqliteHolder);
            case 53:
                C35682Gyf c35682Gyf3 = (C35682Gyf) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJJO(117, c35682Gyf3.A00, c35682Gyf3.A01, sqliteHolder);
            case 54:
                CQLResultSet cQLResultSet15 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOOO(19, ((EDN) this.A00).A01, sqliteHolder);
                if (cQLResultSet15 != null) {
                    f8j = new F8Z(cQLResultSet15);
                }
                return new MailboxNullable(f8j);
            case 55:
                C35645Gwu c35645Gwu2 = (C35645Gwu) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIJOO(119, c35645Gwu2.A00, c35645Gwu2.A01, null, sqliteHolder);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return MailboxCommunityJNI.dispatchDasmOOO(124, ((C62942t2) this.A00).A02, sqliteHolder);
            case 57:
                return MailboxCommunityJNI.dispatchDasmOJO(StringTreeSet.OFFSET_BASE_ENCODING, ((EG6) this.A00).A00, sqliteHolder);
            case 58:
                return MailboxCommunityJNI.dispatchDasmOO(130, sqliteHolder);
            case 59:
                return MailboxCommunityJNI.dispatchDasmOOOO(131, null, ((C62962t4) this.A00).A01, sqliteHolder);
            case 60:
                CQLResultSet cQLResultSet16 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJO(24, ((EG6) this.A00).A00, sqliteHolder);
                if (cQLResultSet16 != null) {
                    f8j = new C32249F8a(cQLResultSet16);
                }
                return new MailboxNullable(f8j);
            case 61:
                CQLResultSet cQLResultSet17 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJO(28, ((C35646Gwv) this.A00).A00, sqliteHolder);
                if (cQLResultSet17 != null) {
                    f8j = new C32250F8b(cQLResultSet17);
                }
                return new MailboxNullable(f8j);
            case 62:
                CQLResultSet cQLResultSet18 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJO(29, ((EG6) this.A00).A00, sqliteHolder);
                if (cQLResultSet18 != null) {
                    f8j = new C32251F8c(cQLResultSet18);
                }
                return new MailboxNullable(f8j);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                CQLResultSet cQLResultSet19 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJO(33, ((C35646Gwv) this.A00).A00, sqliteHolder);
                if (cQLResultSet19 != null) {
                    f8j = new C32252F8d(cQLResultSet19);
                }
                return new MailboxNullable(f8j);
            case 64:
                CQLResultSet cQLResultSet20 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJO(45, ((C35646Gwv) this.A00).A00, sqliteHolder);
                if (cQLResultSet20 != null) {
                    f8j = new C32255F8g(cQLResultSet20);
                }
                return new MailboxNullable(f8j);
            case 65:
                CQLResultSet cQLResultSet21 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJO(48, ((ELY) this.A00).A00, sqliteHolder);
                if (cQLResultSet21 != null) {
                    f8j = new C32256F8h(cQLResultSet21);
                }
                return new MailboxNullable(f8j);
            case 66:
                CQLResultSet cQLResultSet22 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOOO(49, ((C35650Gwz) this.A00).A03, sqliteHolder);
                if (cQLResultSet22 != null) {
                    f8j = new C32257F8i(cQLResultSet22);
                }
                return new MailboxNullable(f8j);
            case 67:
                return MailboxCommunityJNI.dispatchCqlOO(54, sqliteHolder);
            case 68:
                CQLResultSet cQLResultSet23 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOIO(6, Integer.MAX_VALUE, sqliteHolder);
                if (cQLResultSet23 != null) {
                    f8j = new F8V(cQLResultSet23);
                }
                return new MailboxNullable(f8j);
            case 69:
                return MailboxCommunityJNI.dispatchDasmOJO(4, ((C35681Gye) this.A00).A00, sqliteHolder);
            case 70:
                return MailboxCommunityJNI.dispatchDasmOJO(5, ((C35681Gye) this.A00).A00, sqliteHolder);
            case 71:
                return MailboxCommunityJNI.dispatchDasmOJO(6, ((C35681Gye) this.A00).A00, sqliteHolder);
            case 72:
                CQLResultSet cQLResultSet24 = (CQLResultSet) MailboxCommunityMessagingPresenceJNI.dispatchCqlOOO(0, ((C30265EFs) this.A00).A03, sqliteHolder);
                if (cQLResultSet24 != null) {
                    f8j = new C9TD(cQLResultSet24);
                }
                return new MailboxNullable(f8j);
            case 73:
                CQLResultSet cQLResultSet25 = (CQLResultSet) MailboxCommunityMessagingPresenceJNI.dispatchCqlOOO(1, ((C30265EFs) this.A00).A01, sqliteHolder);
                if (cQLResultSet25 != null) {
                    f8j = new C32258F8j(cQLResultSet25);
                }
                return new MailboxNullable(f8j);
            case 74:
                CQLResultSet cQLResultSet26 = (CQLResultSet) MailboxCommunityMessagingPresenceJNI.dispatchCqlOOO(2, ((C30265EFs) this.A00).A01, sqliteHolder);
                if (cQLResultSet26 != null) {
                    f8j = new C32259F8k(cQLResultSet26);
                }
                return new MailboxNullable(f8j);
            case 75:
                return MailboxCommunityMessagingPresenceJNI.dispatchDasmOOO(1, ((EDN) this.A00).A01, sqliteHolder);
            case 76:
                ENI eni2 = (ENI) this.A00;
                return MailboxCommunityMessagingPresenceJNI.dispatchDasmOIJJO(2, eni2.A00, eni2.A02, eni2.A01, sqliteHolder);
            case 77:
                CQLResultSet cQLResultSet27 = (CQLResultSet) MailboxCommunityMessagingTrendingJNI.dispatchCqlOIO(0, ((EEI) this.A00).A00, sqliteHolder);
                if (cQLResultSet27 != null) {
                    f8j = new C32260F8l(cQLResultSet27);
                }
                return new MailboxNullable(f8j);
            case 78:
                return MailboxCommunityMessagingTrendingJNI.dispatchDasmOJO(1, ((C35681Gye) this.A00).A00, sqliteHolder);
            case 79:
                C35682Gyf c35682Gyf4 = (C35682Gyf) this.A00;
                Object[] objArr2 = (Object[]) MailboxContentReplyReminderJNI.dispatchCqlOJJO(0, c35682Gyf4.A00, c35682Gyf4.A01, sqliteHolder);
                String str = (String) objArr2[0];
                String str2 = (String) objArr2[1];
                Number number2 = (Number) objArr2[2];
                Number number3 = (Number) objArr2[4];
                G32 g32 = new G32();
                g32.A03 = str;
                g32.A02 = str2;
                g32.A01 = number2;
                g32.A00 = number3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g32;
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
            case 102:
            case 103:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case 105:
            case 106:
            case 107:
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
            case 109:
            case 110:
            case 112:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
            case 121:
            case 122:
            case 123:
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
            case 128:
            case 129:
            default:
                return A03(i, this, sqliteHolder);
            case 111:
                return MailboxMemoriesJNI.dispatchDasmOO(1, sqliteHolder);
            case 124:
                C30259EFm c30259EFm = (C30259EFm) this.A00;
                CQLResultSet cQLResultSet28 = (CQLResultSet) MailboxMessengerSafetyInterventionPlatformJNI.dispatchCqlOOOOO(1, c30259EFm.A02, c30259EFm.A03, c30259EFm.A04, sqliteHolder);
                if (cQLResultSet28 != null) {
                    f8j = new C140386hZ(cQLResultSet28);
                }
                return new MailboxNullable(f8j);
            case 126:
                C30259EFm c30259EFm2 = (C30259EFm) this.A00;
                return MailboxMessengerSafetyInterventionPlatformJNI.dispatchCqlOOOOO(6, c30259EFm2.A02, c30259EFm2.A03, c30259EFm2.A04, sqliteHolder);
            case 130:
                CQLResultSet cQLResultSet29 = (CQLResultSet) MailboxOrcaContactListJNI.dispatchCqlOO(2, sqliteHolder);
                if (cQLResultSet29 != null) {
                    f8j = new C103534sn(cQLResultSet29);
                }
                return new MailboxNullable(f8j);
            case 131:
                CQLResultSet cQLResultSet30 = (CQLResultSet) MailboxOrcaContactListJNI.dispatchCqlOOO(4, ((C62942t2) this.A00).A01, sqliteHolder);
                if (cQLResultSet30 != null) {
                    f8j = new C56D(cQLResultSet30);
                }
                return new MailboxNullable(f8j);
        }
    }
}
