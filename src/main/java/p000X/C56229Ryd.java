package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.locationsharing.mca.MailboxLocationSharingJNI;
import com.facebook.magicalmessenger.mca.MailboxMagicalMessengerJNI;
import com.facebook.marketplacecta.mca.MailboxMarketplaceCTAJNI;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.mediareceiverfetch.mca.MailboxMediaReceiverFetchJNI;
import com.facebook.memories.mca.MailboxMemoriesJNI;
import com.facebook.messagelist.mca.MailboxMessageListJNI;
import com.facebook.messagerequest.mca.MailboxMessageRequestJNI;
import com.facebook.messagerequestssdk.mca.MailboxMessageRequestsSDKJNI;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messengersafebrowsing.mca.MailboxMessengerSafeBrowsingJNI;
import com.facebook.msys.cql.dataclasses.ReadOnlyMessageMetadataDataclassAdapter;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.newfriendbump.mca.MailboxNewFriendBumpJNI;
import com.facebook.oddetectionpersistentstorecql.mca.MailboxODDetectionPersistentStoreCQLJNI;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.p099qp.mca.MailboxQPJNI;
import com.facebook.payments.mca.MailboxPaymentsJNI;
import com.facebook.polls.mca.MailboxPollsJNI;
import com.facebook.presence.mca.MailboxPresenceJNI;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.professionalmode.mca.MailboxProfessionalModeJNI;
import com.facebook.profiledirectory.mca.MailboxProfileDirectoryJNI;
import com.facebook.publicchats.mca.MailboxPublicChatsJNI;
import com.facebook.pushnotifications.mca.MailboxPushNotificationsJNI;
import com.facebook.ranking.mca.MailboxRankingJNI;
import com.facebook.reachabilitysettings.mca.MailboxReachabilitySettingsJNI;
import com.facebook.reaction.mca.MailboxReactionJNI;
import com.facebook.recentmessages.mca.MailboxRecentMessagesJNI;
import com.facebook.rollcall.mca.MailboxRollCallJNI;
import com.facebook.rtccallevents.mca.MailboxRtcCallEventsJNI;
import com.facebook.search.mca.MailboxSearchJNI;
import com.facebook.sharedalbum.mca.MailboxSharedAlbumJNI;
import com.facebook.shim.mca.MailboxShimJNI;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.status.mca.MailboxStatusJNI;
import com.facebook.sticker.mca.MailboxStickerJNI;
import com.facebook.stories.mca.MailboxStoriesJNI;
import com.facebook.tam.mca.MailboxTamJNI;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ryd */
/* loaded from: classes11.dex */
public final class C56229Ryd implements MailboxFeature.DbConnectionResolutionCallback {

    /* renamed from: $t */
    public final int f3252$t;
    public final Object A00;

    @NeverInline
    public C56229Ryd(Object obj, int i) {
        this.f3252$t = i;
        this.A00 = obj;
    }

    public static C56229Ryd A00(Object obj, int i) {
        return new C56229Ryd(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:284:0x06b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(int i, Object obj, Object obj2, Object obj3) {
        int i2;
        Object objDispatchCqlOJOOZ;
        Object objDispatchCqlOO;
        TC3 tc3;
        switch (i) {
            case 75:
                C59067Thg c59067Thg = (C59067Thg) ((C56229Ryd) obj).A00;
                CQLResultSet cQLResultSet = (CQLResultSet) ((Object[]) MailboxPushNotificationsJNI.dispatchCqlOIJOOOOOOOOOOOOOOOOOOOOOOOO(1, 67, c59067Thg.A00, c59067Thg.A06, null, null, null, null, null, null, c59067Thg.A04, null, null, null, c59067Thg.A03, null, null, c59067Thg.A05, c59067Thg.A07, null, null, null, null, null, null, null, obj3))[0];
                C56599SJn c56599SJn = cQLResultSet != null ? new C56599SJn(cQLResultSet) : null;
                TBB tbb = new TBB();
                tbb.A00 = c56599SJn;
                tc3 = tbb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return tc3;
            case 76:
                C59114TiR c59114TiR = (C59114TiR) ((C56229Ryd) obj).A00;
                objDispatchCqlOO = MailboxPushNotificationsJNI.dispatchCqlOOOO(3, c59114TiR.A03, c59114TiR.A02, obj3);
                return ECF.A0x(objDispatchCqlOO);
            case 77:
            case 79:
            case 85:
            case 86:
            case 88:
            case 119:
            case 126:
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
            case 134:
            case 159:
            default:
                return null;
            case 78:
                objDispatchCqlOO = MailboxPushNotificationsJNI.dispatchCqlOJO(7, ((Rz1) ((C56229Ryd) obj).A00).A00, obj3);
                return ECF.A0x(objDispatchCqlOO);
            case 80:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxQPJNI.dispatchCqlOJO(13, ((C56245Ryu) ((C56229Ryd) obj).A00).A00, obj3);
                objDispatchCqlOO = cQLResultSet2 != null ? new C56600SJo(cQLResultSet2) : null;
                return ECF.A0x(objDispatchCqlOO);
            case 81:
                C59114TiR c59114TiR2 = (C59114TiR) ((C56229Ryd) obj).A00;
                return MailboxQPJNI.dispatchCqlOIOOO(4, 1, c59114TiR2.A03, c59114TiR2.A02, obj3);
            case 82:
                GxB gxB = (GxB) ((C56229Ryd) obj).A00;
                return MailboxRankingJNI.dispatchDasmOIOOOOOOOO(0, gxB.A00, null, null, null, null, null, gxB.A04, gxB.A03, obj3);
            case 83:
                C59119TiW c59119TiW = (C59119TiW) ((C56229Ryd) obj).A00;
                return MailboxReachabilitySettingsJNI.dispatchDasmOIJOO(2, c59119TiW.A00, c59119TiW.A01, null, obj3);
            case 84:
                C59070Thj c59070Thj = (C59070Thj) ((C56229Ryd) obj).A00;
                return MailboxReactionJNI.dispatchDasmOJJJOOOO(0, c59070Thj.A02, c59070Thj.A01, c59070Thj.A00, c59070Thj.A05, c59070Thj.A06, null, obj3);
            case 87:
                C59117TiU c59117TiU = (C59117TiU) ((C56229Ryd) obj).A00;
                Object[] objArr = (Object[]) MailboxRollCallJNI.dispatchDasmOJOOOO(3, c59117TiU.A00, c59117TiU.A04, c59117TiU.A03, null, obj3);
                Number number = (Number) objArr[0];
                Number number2 = (Number) objArr[1];
                C58372TBy c58372TBy = new C58372TBy();
                c58372TBy.A00 = number;
                c58372TBy.A01 = number2;
                tc3 = c58372TBy;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return tc3;
            case 89:
                return MailboxRtcCallEventsJNI.dispatchCqlOOOO(7, ((C56235Ryj) ((C56229Ryd) obj).A00).A01, obj2, obj3);
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                C59032Th5 c59032Th5 = (C59032Th5) ((C56229Ryd) obj).A00;
                i2 = c59032Th5.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxSearchJNI.dispatchDasmOOO(11, c59032Th5.A04, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 91:
                C59008Tgf c59008Tgf = (C59008Tgf) ((C56229Ryd) obj).A00;
                i2 = c59008Tgf.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxSearchJNI.dispatchCqlOJO(9, c59008Tgf.A01, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 92:
                C59031Th3 c59031Th3 = (C59031Th3) ((C56229Ryd) obj).A00;
                int i3 = c59031Th3.A01;
                AbstractC1070851f.A03(i3);
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOJO(12, c59031Th3.A02, obj3);
                AbstractC1070851f.A02(i3);
                if (cQLResultSet3 != null) {
                    objDispatchCqlOO = new C56602SJq(cQLResultSet3);
                }
                return ECF.A0x(objDispatchCqlOO);
            case 93:
                C56322S0q c56322S0q = (C56322S0q) ((C56229Ryd) obj).A00;
                int i4 = c56322S0q.A00;
                AbstractC1070851f.A03(i4);
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOOOZ(15, c56322S0q.A02, obj3, false);
                AbstractC1070851f.A02(i4);
                if (cQLResultSet4 != null) {
                    objDispatchCqlOO = new C56603SJr(cQLResultSet4);
                }
                return ECF.A0x(objDispatchCqlOO);
            case 94:
                C59057ThW c59057ThW = (C59057ThW) ((C56229Ryd) obj).A00;
                int i5 = c59057ThW.A00;
                AbstractC1070851f.A03(i5);
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOOOOO(21, c59057ThW.A05, c59057ThW.A04, c59057ThW.A06, obj3);
                AbstractC1070851f.A02(i5);
                if (cQLResultSet5 != null) {
                    objDispatchCqlOO = new C56604SJs(cQLResultSet5);
                }
                return ECF.A0x(objDispatchCqlOO);
            case 95:
                Th9 th9 = (Th9) ((C56229Ryd) obj).A00;
                int i6 = th9.A00;
                AbstractC1070851f.A03(i6);
                CQLResultSet cQLResultSet6 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOIOOO(29, th9.A01, th9.A05, th9.A04, obj3);
                AbstractC1070851f.A02(i6);
                if (cQLResultSet6 != null) {
                    objDispatchCqlOO = new C56605SJt(cQLResultSet6);
                }
                return ECF.A0x(objDispatchCqlOO);
            case 96:
                C59058ThX c59058ThX = (C59058ThX) ((C56229Ryd) obj).A00;
                int i7 = c59058ThX.A00;
                AbstractC1070851f.A03(i7);
                CQLResultSet cQLResultSet7 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOIOOO(32, c59058ThX.A01, c59058ThX.A06, c59058ThX.A05, obj3);
                AbstractC1070851f.A02(i7);
                if (cQLResultSet7 != null) {
                    objDispatchCqlOO = new C56606SJu(cQLResultSet7);
                }
                return ECF.A0x(objDispatchCqlOO);
            case 97:
                C59081Thu c59081Thu = (C59081Thu) ((C56229Ryd) obj).A00;
                int i8 = c59081Thu.A00;
                AbstractC1070851f.A03(i8);
                CQLResultSet cQLResultSet8 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOOOOZZZZZ(38, c59081Thu.A04, c59081Thu.A03, obj3, c59081Thu.A07, c59081Thu.A08, c59081Thu.A06, true, c59081Thu.A05);
                AbstractC1070851f.A02(i8);
                if (cQLResultSet8 != null) {
                    objDispatchCqlOO = new F9B(cQLResultSet8);
                }
                return ECF.A0x(objDispatchCqlOO);
            case 98:
                C59096Ti9 c59096Ti9 = (C59096Ti9) ((C56229Ryd) obj).A00;
                int i9 = c59096Ti9.A00;
                AbstractC1070851f.A03(i9);
                CQLResultSet cQLResultSet9 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOOOOZZZZZZZZZZZZZZZ(39, c59096Ti9.A04, c59096Ti9.A03, obj3, c59096Ti9.A09, c59096Ti9.A07, c59096Ti9.A08, true, c59096Ti9.A0C, c59096Ti9.A0A, c59096Ti9.A0B, true, false, false, c59096Ti9.A06, false, c59096Ti9.A05, false, false);
                AbstractC1070851f.A02(i9);
                if (cQLResultSet9 != null) {
                    objDispatchCqlOO = new F9C(cQLResultSet9);
                }
                return ECF.A0x(objDispatchCqlOO);
            case 99:
                return A02(obj3, obj);
            case 100:
                S1U s1u = (S1U) ((C56229Ryd) obj).A00;
                i2 = s1u.A01;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxSearchJNI.dispatchCqlOIJO(84, s1u.A00, s1u.A02, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 101:
                C59029Th1 c59029Th1 = (C59029Th1) ((C56229Ryd) obj).A00;
                int i10 = c59029Th1.A00;
                AbstractC1070851f.A03(i10);
                CQLResultSet cQLResultSet10 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOOO(85, c59029Th1.A04, obj3);
                AbstractC1070851f.A02(i10);
                if (cQLResultSet10 != null) {
                    objDispatchCqlOO = new C56607SJv(cQLResultSet10);
                }
                return ECF.A0x(objDispatchCqlOO);
            case 102:
                C59028Tgz c59028Tgz = (C59028Tgz) ((C56229Ryd) obj).A00;
                i2 = c59028Tgz.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxSearchJNI.dispatchDasmOIO(4, c59028Tgz.A01, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 103:
                C59072Thl c59072Thl = (C59072Thl) ((C56229Ryd) obj).A00;
                i2 = c59072Thl.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxSearchJNI.dispatchDasmOIOOOO(5, c59072Thl.A01, c59072Thl.A07, c59072Thl.A05, c59072Thl.A06, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                CQLResultSet cQLResultSet11 = (CQLResultSet) MailboxSharedAlbumJNI.dispatchCqlOJO(0, ((C59118TiV) ((C56229Ryd) obj).A00).A00, obj3);
                if (cQLResultSet11 != null) {
                    objDispatchCqlOO = new C56608SJw(cQLResultSet11);
                }
                return ECF.A0x(objDispatchCqlOO);
            case 105:
                C59011Tgi c59011Tgi = (C59011Tgi) ((C56229Ryd) obj).A00;
                return MailboxSharedAlbumJNI.dispatchDasmOJJO(0, c59011Tgi.A01, c59011Tgi.A00, obj3);
            case 106:
                C59116TiT c59116TiT = (C59116TiT) ((C56229Ryd) obj).A00;
                return MailboxSharedAlbumJNI.dispatchDasmOJJOO(1, c59116TiT.A01, c59116TiT.A00, c59116TiT.A03, obj3);
            case 107:
                return MailboxSharedAlbumJNI.dispatchDasmOJO(2, ((Rz1) ((C56229Ryd) obj).A00).A00, obj3);
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                C59013Tgk c59013Tgk = (C59013Tgk) ((C56229Ryd) obj).A00;
                return MailboxSharedAlbumJNI.dispatchDasmOJOO(3, c59013Tgk.A00, c59013Tgk.A03, obj3);
            case 109:
                C59013Tgk c59013Tgk2 = (C59013Tgk) ((C56229Ryd) obj).A00;
                return MailboxSharedAlbumJNI.dispatchDasmOJOO(4, c59013Tgk2.A00, c59013Tgk2.A03, obj3);
            case 110:
                C59116TiT c59116TiT2 = (C59116TiT) ((C56229Ryd) obj).A00;
                objDispatchCqlOO = MailboxSharedAlbumJNI.dispatchDasmOJJOOO(6, c59116TiT2.A00, c59116TiT2.A01, "", c59116TiT2.A03, obj3);
                return ECF.A0x(objDispatchCqlOO);
            case 111:
                C59117TiU c59117TiU2 = (C59117TiU) ((C56229Ryd) obj).A00;
                Object[] objArr2 = (Object[]) MailboxSharedAlbumJNI.dispatchDasmOJOOO(7, c59117TiU2.A00, c59117TiU2.A04, c59117TiU2.A02, obj3);
                Number number3 = (Number) objArr2[0];
                Map map = (Map) objArr2[1];
                C58373TBz c58373TBz = new C58373TBz();
                c58373TBz.A00 = number3;
                c58373TBz.A01 = map;
                tc3 = c58373TBz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return tc3;
            case 112:
                objDispatchCqlOO = MailboxShimJNI.dispatchCqlOJO(2, ((Rz1) ((C56229Ryd) obj).A00).A00, obj3);
                return ECF.A0x(objDispatchCqlOO);
            case 113:
                C59030Th2 c59030Th2 = (C59030Th2) ((C56229Ryd) obj).A00;
                return MailboxShimJNI.dispatchCqlOJOOO(61, c59030Th2.A00, c59030Th2.A04, c59030Th2.A03, obj3);
            case 114:
                Th4 th4 = (Th4) ((C56229Ryd) obj).A00;
                return MailboxShimJNI.dispatchCqlOIJJOO(63, th4.A00, th4.A01, 5L, th4.A03, obj3);
            case 115:
                GxA gxA = (GxA) ((C56229Ryd) obj).A00;
                return MailboxShimJNI.dispatchCqlOOOOZ(66, gxA.A01, gxA.A03, obj3, gxA.A04);
            case 116:
                C59032Th5 c59032Th52 = (C59032Th5) ((C56229Ryd) obj).A00;
                return MailboxShimJNI.dispatchCqlOIOOO(68, c59032Th52.A00, c59032Th52.A02, c59032Th52.A04, obj3);
            case 117:
                C59035ThA c59035ThA = (C59035ThA) ((C56229Ryd) obj).A00;
                Object[] objArr3 = (Object[]) MailboxShimJNI.dispatchCqlOOOOZZZ(76, c59035ThA.A03, c59035ThA.A02, obj3, c59035ThA.A04, false, c59035ThA.A05);
                return new C5Q2((String) objArr3[1], (Number) objArr3[0]);
            case 118:
                CQLResultSet cQLResultSet12 = (CQLResultSet) MailboxShimJNI.dispatchCqlOJO(79, ((Rz1) ((C56229Ryd) obj).A00).A00, obj3);
                if (cQLResultSet12 != null) {
                    objDispatchCqlOO = new C56609SJx(cQLResultSet12);
                }
                return ECF.A0x(objDispatchCqlOO);
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                objDispatchCqlOO = MailboxShimJNI.dispatchCqlOJO(84, ((Rz1) ((C56229Ryd) obj).A00).A00, obj3);
                return ECF.A0x(objDispatchCqlOO);
            case 121:
                objDispatchCqlOO = MailboxShimJNI.dispatchCqlOJO(88, ((Rz1) ((C56229Ryd) obj).A00).A00, obj3);
                return ECF.A0x(objDispatchCqlOO);
            case 122:
                objDispatchCqlOO = MailboxShimJNI.dispatchCqlOJO(89, ((Rz1) ((C56229Ryd) obj).A00).A00, obj3);
                return ECF.A0x(objDispatchCqlOO);
            case 123:
                return MailboxStatusJNI.dispatchCqlOJO(14, ((C56245Ryu) ((C56229Ryd) obj).A00).A00, obj3);
            case 124:
                CQLResultSet cQLResultSet13 = (CQLResultSet) MailboxStatusJNI.dispatchCqlOJO(16, ((S1Q) ((C56229Ryd) obj).A00).A00, obj3);
                if (cQLResultSet13 != null) {
                    objDispatchCqlOO = new C56610SJy(cQLResultSet13);
                }
                return ECF.A0x(objDispatchCqlOO);
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                CQLResultSet cQLResultSet14 = (CQLResultSet) MailboxStatusJNI.dispatchCqlOJO(20, ((C56245Ryu) ((C56229Ryd) obj).A00).A00, obj3);
                if (cQLResultSet14 != null) {
                    objDispatchCqlOO = new C56611SJz(cQLResultSet14);
                }
                return ECF.A0x(objDispatchCqlOO);
            case 128:
                C59070Thj c59070Thj2 = (C59070Thj) ((C56229Ryd) obj).A00;
                return MailboxStatusJNI.dispatchCqlOJJJOOO(25, c59070Thj2.A02, c59070Thj2.A01, c59070Thj2.A00, c59070Thj2.A06, c59070Thj2.A05, obj3);
            case 129:
                return MailboxStatusJNI.dispatchDasmOJO(1, ((C59113TiQ) ((C56229Ryd) obj).A00).A00, obj3);
            case 130:
                return MailboxStatusJNI.dispatchDasmOOOO(2, ((C56241Ryq) ((C56229Ryd) obj).A00).A03, null, obj3);
            case 131:
                C59109TiM c59109TiM = (C59109TiM) ((C56229Ryd) obj).A00;
                return MailboxStatusJNI.dispatchDasmOIIJOOOOOOOOOOOOOOOOOOOOOOOOZZ(3, c59109TiM.A01, c59109TiM.A00, c59109TiM.A02, null, c59109TiM.A0N, c59109TiM.A0K, c59109TiM.A08, c59109TiM.A0F, c59109TiM.A0A, c59109TiM.A0M, c59109TiM.A0L, c59109TiM.A0E, c59109TiM.A0J, null, c59109TiM.A0H, c59109TiM.A09, c59109TiM.A0P, c59109TiM.A0C, c59109TiM.A0Q, c59109TiM.A0O, c59109TiM.A0D, null, c59109TiM.A0G, c59109TiM.A07, c59109TiM.A0B, c59109TiM.A0I, obj3, c59109TiM.A0R, false);
            case 132:
                C56251Rz2 c56251Rz2 = (C56251Rz2) ((C56229Ryd) obj).A00;
                return MailboxStatusJNI.dispatchDasmOIJOO(4, c56251Rz2.A00, c56251Rz2.A01, c56251Rz2.A04, obj3);
            case 133:
                C59032Th5 c59032Th53 = (C59032Th5) ((C56229Ryd) obj).A00;
                return MailboxStatusJNI.dispatchDasmOIOO(5, c59032Th53.A00, c59032Th53.A04, obj3);
            case 135:
                C59010Tgh c59010Tgh = (C59010Tgh) ((C56229Ryd) obj).A00;
                CQLResultSet cQLResultSet15 = (CQLResultSet) MailboxStickerJNI.dispatchCqlOJOOZZ(6, c59010Tgh.A00, c59010Tgh.A03, obj3, false, false);
                if (cQLResultSet15 != null) {
                    objDispatchCqlOO = new C46294Lvm(cQLResultSet15);
                }
                return ECF.A0x(objDispatchCqlOO);
            case 136:
                C58998TgV c58998TgV = (C58998TgV) ((C56229Ryd) obj).A00;
                CQLResultSet cQLResultSet16 = (CQLResultSet) MailboxStickerJNI.dispatchCqlOOOZ(7, c58998TgV.A02, obj3, c58998TgV.A03);
                if (cQLResultSet16 != null) {
                    objDispatchCqlOO = new SK0(cQLResultSet16);
                }
                return ECF.A0x(objDispatchCqlOO);
            case 137:
                C59036ThB c59036ThB = (C59036ThB) ((C56229Ryd) obj).A00;
                return MailboxStickerJNI.dispatchDasmODIIJOOO(0, c59036ThB.A00, MapboxConstants.ANIMATION_DURATION, 200, c59036ThB.A01, c59036ThB.A05, c59036ThB.A04, obj3);
            case 138:
                C59100TiD c59100TiD = (C59100TiD) ((C56229Ryd) obj).A00;
                return MailboxStickerJNI.dispatchDasmODIIIOOOOOOOOZZZ(3, c59100TiD.A00, 200, MapboxConstants.ANIMATION_DURATION, c59100TiD.A01, c59100TiD.A09, c59100TiD.A07, c59100TiD.A05, c59100TiD.A04, c59100TiD.A06, c59100TiD.A08, c59100TiD.A0A, obj3, c59100TiD.A0C, c59100TiD.A0B, c59100TiD.A0D);
            case 139:
                C59103TiG c59103TiG = (C59103TiG) ((C56229Ryd) obj).A00;
                return MailboxStoriesJNI.dispatchDasmOIIJJJOOOOOOOOOOOOOOOOOOO(2, 1, 1, c59103TiG.A02, c59103TiG.A01, c59103TiG.A00, c59103TiG.A0G, null, null, null, null, null, c59103TiG.A0A, c59103TiG.A0F, c59103TiG.A0B, c59103TiG.A05, c59103TiG.A0C, c59103TiG.A0D, c59103TiG.A07, c59103TiG.A06, c59103TiG.A0E, c59103TiG.A09, c59103TiG.A08, null, obj3);
            case 140:
                C59073Thm c59073Thm = (C59073Thm) ((C56229Ryd) obj).A00;
                i2 = c59073Thm.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJJOOOOO(8, c59073Thm.A02, c59073Thm.A01, c59073Thm.A06, c59073Thm.A05, c59073Thm.A07, null, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 141:
                C59014Tgl c59014Tgl = (C59014Tgl) ((C56229Ryd) obj).A00;
                int i11 = c59014Tgl.A00;
                AbstractC1070851f.A03(i11);
                CQLResultSet cQLResultSet17 = (CQLResultSet) MailboxTamJNI.dispatchCqlOJJO(98, c59014Tgl.A02, c59014Tgl.A01, obj3);
                AbstractC1070851f.A02(i11);
                if (cQLResultSet17 != null) {
                    objDispatchCqlOO = new SK4(cQLResultSet17);
                }
                return ECF.A0x(objDispatchCqlOO);
            case 142:
                C59119TiW c59119TiW2 = (C59119TiW) ((C56229Ryd) obj).A00;
                int i12 = c59119TiW2.A00;
                AbstractC1070851f.A03(i12);
                objDispatchCqlOO = MailboxTamJNI.dispatchCqlOJO(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, c59119TiW2.A01, obj3);
                AbstractC1070851f.A02(i12);
                return ECF.A0x(objDispatchCqlOO);
            case 143:
                S1L s1l = (S1L) ((C56229Ryd) obj).A00;
                i2 = s1l.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJOO(12, s1l.A01, null, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 144:
                S1L s1l2 = (S1L) ((C56229Ryd) obj).A00;
                int i13 = s1l2.A00;
                AbstractC1070851f.A03(i13);
                objDispatchCqlOO = MailboxTamJNI.dispatchCqlOJO(13, s1l2.A01, obj3);
                AbstractC1070851f.A02(i13);
                return ECF.A0x(objDispatchCqlOO);
            case 145:
                S1L s1l3 = (S1L) ((C56229Ryd) obj).A00;
                i2 = s1l3.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJO(15, s1l3.A01, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 146:
                S0L s0l = (S0L) ((C56229Ryd) obj).A00;
                i2 = s0l.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJJO(16, s0l.A01, s0l.A02, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 147:
                S0L s0l2 = (S0L) ((C56229Ryd) obj).A00;
                i2 = s0l2.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJJO(17, s0l2.A01, s0l2.A02, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 148:
                C59026Tgx c59026Tgx = (C59026Tgx) ((C56229Ryd) obj).A00;
                i2 = c59026Tgx.A01;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOIJO(0, c59026Tgx.A00, c59026Tgx.A02, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 149:
                C59008Tgf c59008Tgf2 = (C59008Tgf) ((C56229Ryd) obj).A00;
                i2 = c59008Tgf2.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJO(18, c59008Tgf2.A01, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                C59093Ti6 c59093Ti6 = (C59093Ti6) ((C56229Ryd) obj).A00;
                int i14 = c59093Ti6.A00;
                AbstractC1070851f.A03(i14);
                objDispatchCqlOO = MailboxTamJNI.dispatchCqlOIJJOOOOOOOOO(19, c59093Ti6.A01, c59093Ti6.A03, c59093Ti6.A02, c59093Ti6.A07, c59093Ti6.A0A, null, c59093Ti6.A08, c59093Ti6.A09, null, ReadOnlyMessageMetadataDataclassAdapter.INSTANCE.toNullableRawObject(c59093Ti6.A04), null, obj3);
                AbstractC1070851f.A02(i14);
                return ECF.A0x(objDispatchCqlOO);
            case 151:
                return A04(obj3, obj);
            case 152:
                return A03(obj3, obj);
            case 153:
                C59082Thv c59082Thv = (C59082Thv) ((C56229Ryd) obj).A00;
                int i15 = c59082Thv.A00;
                AbstractC1070851f.A03(i15);
                objDispatchCqlOO = MailboxTamJNI.dispatchCqlOIJJOOOOO(22, c59082Thv.A01, c59082Thv.A03, c59082Thv.A02, c59082Thv.A07, c59082Thv.A08, ReadOnlyMessageMetadataDataclassAdapter.INSTANCE.toRawObject(c59082Thv.A04), null, obj3);
                AbstractC1070851f.A02(i15);
                return ECF.A0x(objDispatchCqlOO);
            case 154:
                Th4 th42 = (Th4) ((C56229Ryd) obj).A00;
                i2 = th42.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJOO(23, th42.A01, th42.A04, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 155:
                Th4 th43 = (Th4) ((C56229Ryd) obj).A00;
                i2 = th43.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJOO(24, th43.A01, th43.A04, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 156:
                C59031Th3 c59031Th32 = (C59031Th3) ((C56229Ryd) obj).A00;
                i2 = c59031Th32.A01;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOIJO(25, c59031Th32.A00, c59031Th32.A02, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 157:
                C59119TiW c59119TiW3 = (C59119TiW) ((C56229Ryd) obj).A00;
                i2 = c59119TiW3.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJO(26, c59119TiW3.A01, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 158:
                C59055ThU c59055ThU = (C59055ThU) ((C56229Ryd) obj).A00;
                int i16 = c59055ThU.A00;
                AbstractC1070851f.A03(i16);
                Object[] objArr4 = (Object[]) MailboxTamJNI.dispatchCqlOJOOO(27, c59055ThU.A01, c59055ThU.A05, c59055ThU.A04, obj3);
                Number number4 = (Number) objArr4[0];
                Number number5 = (Number) objArr4[1];
                AbstractC1070851f.A02(i16);
                TC3 tc32 = new TC3();
                tc32.A01 = number4;
                tc32.A00 = number5;
                tc3 = tc32;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return tc3;
            case 160:
                C59074Thn c59074Thn = (C59074Thn) ((C56229Ryd) obj).A00;
                i2 = c59074Thn.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJJOOOO(28, c59074Thn.A02, c59074Thn.A01, c59074Thn.A05, c59074Thn.A06, c59074Thn.A07, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 161:
                C59119TiW c59119TiW4 = (C59119TiW) ((C56229Ryd) obj).A00;
                i2 = c59119TiW4.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJOO(29, c59119TiW4.A01, null, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 162:
                C59052ThR c59052ThR = (C59052ThR) ((C56229Ryd) obj).A00;
                i2 = c59052ThR.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOIJOOOOO(30, 0, c59052ThR.A01, c59052ThR.A05, null, null, c59052ThR.A04, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 163:
                int i17 = ((C59009Tgg) ((C56229Ryd) obj).A00).A00;
                AbstractC1070851f.A03(i17);
                objDispatchCqlOO = MailboxTamJNI.dispatchCqlOO(31, obj3);
                AbstractC1070851f.A02(i17);
                return ECF.A0x(objDispatchCqlOO);
            case 164:
                C56251Rz2 c56251Rz22 = (C56251Rz2) ((C56229Ryd) obj).A00;
                i2 = c56251Rz22.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJOOO(32, c56251Rz22.A01, c56251Rz22.A04, null, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 165:
                C56251Rz2 c56251Rz23 = (C56251Rz2) ((C56229Ryd) obj).A00;
                i2 = c56251Rz23.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJOO(33, c56251Rz23.A01, c56251Rz23.A04, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 166:
                C59031Th3 c59031Th33 = (C59031Th3) ((C56229Ryd) obj).A00;
                i2 = c59031Th33.A01;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOIJO(36, c59031Th33.A00, c59031Th33.A02, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 167:
                C59026Tgx c59026Tgx2 = (C59026Tgx) ((C56229Ryd) obj).A00;
                i2 = c59026Tgx2.A01;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOIJO(2, c59026Tgx2.A00, c59026Tgx2.A02, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 168:
                C56267RzJ c56267RzJ = (C56267RzJ) ((C56229Ryd) obj).A00;
                i2 = c56267RzJ.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJOO(39, c56267RzJ.A01, c56267RzJ.A03, obj3);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
            case 169:
                C59037ThC c59037ThC = (C59037ThC) ((C56229Ryd) obj).A00;
                i2 = c59037ThC.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOJOOZ = MailboxTamJNI.dispatchCqlOJOOZ(41, c59037ThC.A01, c59037ThC.A04, obj3, c59037ThC.A05);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOJOOZ;
        }
    }

    public static Object A02(Object obj, Object obj2) {
        C59110TiN c59110TiN = (C59110TiN) ((C56229Ryd) obj2).A00;
        int i = c59110TiN.A02;
        AbstractC1070851f.A03(i);
        CQLResultSet cQLResultSet = (CQLResultSet) MailboxSearchJNI.dispatchCqlODIJJOOOOOOOZZZZZZZZZZZZZZZZZZZZZZZZZ(40, c59110TiN.A00, c59110TiN.A01, 100L, 0L, c59110TiN.A07, c59110TiN.A06, null, c59110TiN.A09, c59110TiN.A05, c59110TiN.A08, obj, c59110TiN.A0O, c59110TiN.A0N, true, c59110TiN.A0T, c59110TiN.A0P, c59110TiN.A0R, true, c59110TiN.A0U, c59110TiN.A0M, c59110TiN.A0Q, c59110TiN.A0E, c59110TiN.A0H, false, c59110TiN.A0L, c59110TiN.A0B, c59110TiN.A0J, c59110TiN.A0C, c59110TiN.A0D, false, c59110TiN.A0K, c59110TiN.A0I, c59110TiN.A0G, c59110TiN.A0S, c59110TiN.A0A, c59110TiN.A0F);
        AbstractC1070851f.A02(i);
        return ECF.A0x(cQLResultSet == null ? null : new F9D(cQLResultSet));
    }

    public static Object A03(Object obj, Object obj2) {
        C59107TiK c59107TiK = (C59107TiK) ((C56229Ryd) obj2).A00;
        int i = c59107TiK.A03;
        AbstractC1070851f.A03(i);
        Object[] objArr = (Object[]) MailboxTamJNI.dispatchCqlOIIIIJJOOOOOOOOOOOOOOOOOOOOOO(21, c59107TiK.A00, c59107TiK.A04, c59107TiK.A01, c59107TiK.A02, c59107TiK.A06, c59107TiK.A05, c59107TiK.A0I, c59107TiK.A0H, c59107TiK.A0B, c59107TiK.A0F, c59107TiK.A0E, c59107TiK.A0K, c59107TiK.A0A, c59107TiK.A0J, null, null, null, null, null, null, c59107TiK.A0D, c59107TiK.A0G, c59107TiK.A0L, null, ReadOnlyMessageMetadataDataclassAdapter.INSTANCE.toNullableRawObject(c59107TiK.A07), null, c59107TiK.A0C, obj);
        Number number = (Number) objArr[0];
        Number number2 = (Number) objArr[1];
        AbstractC1070851f.A02(i);
        TC1 tc1 = new TC1();
        tc1.A01 = number;
        tc1.A00 = number2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tc1;
    }

    public static Object A04(Object obj, Object obj2) {
        C59101TiE c59101TiE = (C59101TiE) ((C56229Ryd) obj2).A00;
        int i = c59101TiE.A01;
        AbstractC1070851f.A03(i);
        Object[] objArr = (Object[]) MailboxTamJNI.dispatchCqlOIIJJOOOOOOOOOOOOOOO(20, c59101TiE.A00, c59101TiE.A02, c59101TiE.A04, c59101TiE.A03, c59101TiE.A09, "fb_sticker", c59101TiE.A0E, c59101TiE.A0D, c59101TiE.A0C, c59101TiE.A0A, c59101TiE.A08, null, null, c59101TiE.A0B, null, ReadOnlyMessageMetadataDataclassAdapter.INSTANCE.toNullableRawObject(c59101TiE.A05), null, null, obj);
        Number number = (Number) objArr[0];
        Number number2 = (Number) objArr[1];
        AbstractC1070851f.A02(i);
        TC2 tc2 = new TC2();
        tc2.A01 = number;
        tc2.A00 = number2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tc2;
    }

    public static Object A05(Object obj, Object obj2) {
        Object[] objArr = (Object[]) MailboxMessengerSafeBrowsingJNI.dispatchCqlOOO(20, ((S0Y) ((C56229Ryd) obj).A00).A02, obj2);
        Object obj3 = objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        byte[] bArr = (byte[]) objArr[3];
        Number number = (Number) objArr[4];
        Number number2 = (Number) objArr[5];
        Number number3 = (Number) objArr[6];
        List list = (List) objArr[7];
        Object obj4 = objArr[8];
        C58406TDl c58406TDl = new C58406TDl();
        c58406TDl.A04 = obj3;
        c58406TDl.A05 = str;
        c58406TDl.A06 = str2;
        c58406TDl.A08 = bArr;
        c58406TDl.A01 = number;
        c58406TDl.A00 = number2;
        c58406TDl.A02 = number3;
        c58406TDl.A07 = list;
        c58406TDl.A03 = obj4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58406TDl;
    }

    public static Object A06(Object obj, Object obj2) {
        Object[] objArr = (Object[]) MailboxODDetectionPersistentStoreCQLJNI.dispatchCqlOJO(9, ((Rz1) ((C56229Ryd) obj).A00).A00, obj2);
        Number number = (Number) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        String str = (String) objArr[2];
        String str2 = (String) objArr[3];
        String str3 = (String) objArr[4];
        String str4 = (String) objArr[5];
        TDZ tdz = new TDZ();
        tdz.A01 = number;
        tdz.A00 = bool;
        tdz.A03 = str;
        tdz.A05 = str2;
        tdz.A04 = str3;
        tdz.A02 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tdz;
    }

    /* JADX WARN: Removed duplicated region for block: B:399:0x0673  */
    @Override // com.facebook.msys.mca.MailboxFeature.DbConnectionResolutionCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object c142336lF;
        int i = this.f3252$t;
        switch (i) {
            case 0:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxLocationSharingJNI.dispatchCqlOJO(3, ((Rz1) this.A00).A00, sqliteHolder);
                c142336lF = cQLResultSet != null ? new C142336lF(cQLResultSet) : null;
                return new MailboxNullable(c142336lF);
            case 1:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxLocationSharingJNI.dispatchCqlOJO(4, ((Rz1) this.A00).A00, sqliteHolder);
                if (cQLResultSet2 != null) {
                    c142336lF = new C142346lG(cQLResultSet2);
                }
                return new MailboxNullable(c142336lF);
            case 2:
                C59011Tgi c59011Tgi = (C59011Tgi) this.A00;
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxLocationSharingJNI.dispatchCqlOJJO(6, c59011Tgi.A00, c59011Tgi.A01, sqliteHolder);
                if (cQLResultSet3 != null) {
                    c142336lF = new SJZ(cQLResultSet3);
                }
                return new MailboxNullable(c142336lF);
            case 3:
                return MailboxLocationSharingJNI.dispatchCqlOJO(7, ((Rz1) this.A00).A00, sqliteHolder);
            case 4:
                C59030Th2 c59030Th2 = (C59030Th2) this.A00;
                return MailboxMagicalMessengerJNI.dispatchCqlOJOOO(9, c59030Th2.A00, c59030Th2.A03, c59030Th2.A04, sqliteHolder);
            case 5:
                C59030Th2 c59030Th22 = (C59030Th2) this.A00;
                return MailboxMagicalMessengerJNI.dispatchCqlOJOOO(10, c59030Th22.A00, c59030Th22.A03, c59030Th22.A04, sqliteHolder);
            case 6:
                c142336lF = MailboxMagicalMessengerJNI.dispatchCqlOOO(1, ((S0Y) this.A00).A02, sqliteHolder);
                return new MailboxNullable(c142336lF);
            case 7:
                C59046ThL c59046ThL = (C59046ThL) this.A00;
                return MailboxMarketplaceCTAJNI.dispatchDasmOJJOOOO(0, c59046ThL.A01, c59046ThL.A00, c59046ThL.A06, c59046ThL.A05, c59046ThL.A04, sqliteHolder);
            case 8:
                C59005Tgc c59005Tgc = (C59005Tgc) this.A00;
                return MailboxMarketplaceCTAJNI.dispatchDasmOJJOO(1, c59005Tgc.A01, c59005Tgc.A00, c59005Tgc.A04, sqliteHolder);
            case 9:
                C59117TiU c59117TiU = (C59117TiU) this.A00;
                return MailboxMarketplaceCTAJNI.dispatchDasmOJOOO(3, c59117TiU.A00, c59117TiU.A04, c59117TiU.A02, sqliteHolder);
            case 10:
                C59090Ti3 c59090Ti3 = (C59090Ti3) this.A00;
                return MailboxMediaReceiverFetchJNI.dispatchCqlOIIJOOOOOOOOO(8, c59090Ti3.A01, c59090Ti3.A00, c59090Ti3.A02, c59090Ti3.A0A, c59090Ti3.A07, c59090Ti3.A08, null, c59090Ti3.A06, null, c59090Ti3.A09, c59090Ti3.A05, sqliteHolder);
            case 11:
                C59030Th2 c59030Th23 = (C59030Th2) this.A00;
                return MailboxMediaReceiverFetchJNI.dispatchDasmOJOO(0, c59030Th23.A00, c59030Th23.A04, sqliteHolder);
            case 12:
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxMediaReceiverFetchJNI.dispatchCqlOOO(0, ((S0X) this.A00).A02, sqliteHolder);
                if (cQLResultSet4 != null) {
                    c142336lF = new SJ6(cQLResultSet4);
                }
                return new MailboxNullable(c142336lF);
            case 13:
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxMediaReceiverFetchJNI.dispatchCqlOOO(1, ((S0Y) this.A00).A02, sqliteHolder);
                if (cQLResultSet5 != null) {
                    c142336lF = new SJ7(cQLResultSet5);
                }
                return new MailboxNullable(c142336lF);
            case 14:
                GxB gxB = (GxB) this.A00;
                return MailboxMediaReceiverFetchJNI.dispatchCqlOIOOOO(2, gxB.A00, gxB.A04, gxB.A03, "Retry", sqliteHolder);
            case 15:
                GxB gxB2 = (GxB) this.A00;
                return MailboxMediaReceiverFetchJNI.dispatchCqlOIOOOO(3, gxB2.A00, gxB2.A04, gxB2.A03, "Retry", sqliteHolder);
            case 16:
                return MailboxMediaReceiverFetchJNI.dispatchCqlOOO(4, ((S0X) this.A00).A02, sqliteHolder);
            case 17:
                C59013Tgk c59013Tgk = (C59013Tgk) this.A00;
                CQLResultSet cQLResultSet6 = (CQLResultSet) MailboxMediaReceiverFetchJNI.dispatchCqlOJOOO(5, c59013Tgk.A00, c59013Tgk.A03, "Retry", sqliteHolder);
                if (cQLResultSet6 != null) {
                    c142336lF = new SJ8(cQLResultSet6);
                }
                return new MailboxNullable(c142336lF);
            case 18:
                return MailboxMediaReceiverFetchJNI.dispatchCqlOOO(6, ((S0X) this.A00).A02, sqliteHolder);
            case 19:
                return MailboxMediaReceiverFetchJNI.dispatchCqlOOO(7, ((S0Y) this.A00).A02, sqliteHolder);
            case 20:
                C59022Tgt c59022Tgt = (C59022Tgt) this.A00;
                return MailboxMemoriesJNI.dispatchDasmOJOOOO(6, c59022Tgt.A00, c59022Tgt.A05, c59022Tgt.A04, c59022Tgt.A03, sqliteHolder);
            case 21:
                C59091Ti4 c59091Ti4 = (C59091Ti4) this.A00;
                return MailboxMemoriesJNI.dispatchDasmOIJOOOOOOOO(9, c59091Ti4.A00, c59091Ti4.A01, c59091Ti4.A09, c59091Ti4.A06, c59091Ti4.A07, c59091Ti4.A0A, c59091Ti4.A05, c59091Ti4.A04, c59091Ti4.A08, sqliteHolder);
            case 22:
                C56322S0q c56322S0q = (C56322S0q) this.A00;
                CQLResultSet cQLResultSet7 = (CQLResultSet) MailboxMessageListJNI.dispatchCqlOIOOO(8, c56322S0q.A00, c56322S0q.A04, c56322S0q.A02, sqliteHolder);
                if (cQLResultSet7 != null) {
                    c142336lF = new C56586SJa(cQLResultSet7);
                }
                return new MailboxNullable(c142336lF);
            case 23:
                Th4 th4 = (Th4) this.A00;
                CQLResultSet cQLResultSet8 = (CQLResultSet) MailboxMessageListJNI.dispatchCqlOIJOO(9, th4.A00, th4.A01, th4.A04, sqliteHolder);
                if (cQLResultSet8 != null) {
                    c142336lF = new CCU(cQLResultSet8);
                }
                return new MailboxNullable(c142336lF);
            case 24:
                C59023Tgu c59023Tgu = (C59023Tgu) this.A00;
                return MailboxMessageListJNI.dispatchCqlOJOOO(2, c59023Tgu.A00, c59023Tgu.A04, c59023Tgu.A05, sqliteHolder);
            case 25:
                C59024Tgv c59024Tgv = (C59024Tgv) this.A00;
                return MailboxMessageListJNI.dispatchCqlOOOOO(5, c59024Tgv.A03, c59024Tgv.A04, c59024Tgv.A05, sqliteHolder);
            case 26:
                C59025Tgw c59025Tgw = (C59025Tgw) this.A00;
                CQLResultSet cQLResultSet9 = (CQLResultSet) MailboxMessageListJNI.dispatchCqlOIIIJJO(7, c59025Tgw.A00, c59025Tgw.A01, -1, c59025Tgw.A03, c59025Tgw.A02, sqliteHolder);
                if (cQLResultSet9 != null) {
                    c142336lF = new SK6(cQLResultSet9);
                }
                return new MailboxNullable(c142336lF);
            case 27:
                return MailboxMessageRequestJNI.dispatchDasmOJOO(0, ((S1P) this.A00).A00, null, sqliteHolder);
            case 28:
                return MailboxMessageRequestJNI.dispatchDasmOOZ(3, sqliteHolder, ((C56270RzM) this.A00).A02);
            case 29:
                return MailboxMessageRequestsSDKJNI.dispatchCqlOOOZ(0, ((S0Y) this.A00).A02, sqliteHolder, true);
            case 30:
                return MailboxMessageRequestsSDKJNI.dispatchCqlOO(2, sqliteHolder);
            case 31:
                C59119TiW c59119TiW = (C59119TiW) this.A00;
                return MailboxMessageRequestsSDKJNI.dispatchCqlOIJO(3, c59119TiW.A00, c59119TiW.A01, sqliteHolder);
            case 32:
                return MailboxMessengerSafeBrowsingJNI.dispatchCqlOOO(9, ((Rz0) this.A00).A02, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Object[] objArr = (Object[]) MailboxMessengerSafeBrowsingJNI.dispatchCqlOO(12, sqliteHolder);
                Number number = (Number) objArr[0];
                Number number2 = (Number) objArr[1];
                C58369TBv c58369TBv = new C58369TBv();
                c58369TBv.A00 = number;
                c58369TBv.A01 = number2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c58369TBv;
            case 34:
                C56267RzJ c56267RzJ = (C56267RzJ) this.A00;
                return MailboxMessengerSafeBrowsingJNI.dispatchCqlOIJOO(14, c56267RzJ.A00, c56267RzJ.A01, c56267RzJ.A04, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return A05(this, sqliteHolder);
            case 36:
                return MailboxMessengerSafeBrowsingJNI.dispatchCqlOOO(6, ((Rz0) this.A00).A02, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return MailboxNewFriendBumpJNI.dispatchDasmOJO(0, ((C56245Ryu) this.A00).A00, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C59079Ths c59079Ths = (C59079Ths) this.A00;
                return MailboxODDetectionPersistentStoreCQLJNI.dispatchCqlOJOOOOOOO(8, c59079Ths.A00, c59079Ths.A04, c59079Ths.A03, c59079Ths.A06, c59079Ths.A08, c59079Ths.A07, c59079Ths.A05, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return A06(this, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return MailboxODDetectionPersistentStoreCQLJNI.dispatchCqlOJOZ(11, ((Rz1) this.A00).A00, sqliteHolder, true);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c142336lF = MailboxODDetectionPersistentStoreCQLJNI.dispatchCqlOJO(13, ((Rz1) this.A00).A00, sqliteHolder);
                return new MailboxNullable(c142336lF);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return MailboxODDetectionPersistentStoreCQLJNI.dispatchCqlOO(14, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                int i2 = ((C58997TgU) this.A00).A00;
                AbstractC1070851f.A03(i2);
                CQLResultSet cQLResultSet10 = (CQLResultSet) MailboxOrcaJNI.dispatchCqlOIO(8, 32, sqliteHolder);
                AbstractC1070851f.A02(i2);
                if (cQLResultSet10 != null) {
                    c142336lF = new C56593SJh(cQLResultSet10);
                }
                return new MailboxNullable(c142336lF);
            case 44:
                C56322S0q c56322S0q2 = (C56322S0q) this.A00;
                int i3 = c56322S0q2.A00;
                AbstractC1070851f.A03(i3);
                CQLResultSet cQLResultSet11 = (CQLResultSet) MailboxOrcaJNI.dispatchCqlOOOO(9, c56322S0q2.A04, c56322S0q2.A03, sqliteHolder);
                AbstractC1070851f.A02(i3);
                if (cQLResultSet11 != null) {
                    c142336lF = new C32268F8t(cQLResultSet11);
                }
                return new MailboxNullable(c142336lF);
            case 45:
                C59028Tgz c59028Tgz = (C59028Tgz) this.A00;
                int i4 = c59028Tgz.A01;
                AbstractC1070851f.A03(i4);
                CQLResultSet cQLResultSet12 = (CQLResultSet) MailboxOrcaJNI.dispatchCqlOIOOZ(12, c59028Tgz.A00, c59028Tgz.A04, sqliteHolder, false);
                AbstractC1070851f.A02(i4);
                if (cQLResultSet12 != null) {
                    c142336lF = new C56594SJi(cQLResultSet12);
                }
                return new MailboxNullable(c142336lF);
            case 46:
                C59119TiW c59119TiW2 = (C59119TiW) this.A00;
                int i5 = c59119TiW2.A00;
                AbstractC1070851f.A03(i5);
                CQLResultSet cQLResultSet13 = (CQLResultSet) MailboxOrcaJNI.dispatchCqlOJO(13, c59119TiW2.A01, sqliteHolder);
                AbstractC1070851f.A02(i5);
                if (cQLResultSet13 != null) {
                    c142336lF = new C56595SJj(cQLResultSet13);
                }
                return new MailboxNullable(c142336lF);
            case 47:
                C56318S0m c56318S0m = (C56318S0m) this.A00;
                int i6 = c56318S0m.A01;
                AbstractC1070851f.A03(i6);
                CQLResultSet cQLResultSet14 = (CQLResultSet) MailboxOrcaJNI.dispatchCqlOIO(14, c56318S0m.A00, sqliteHolder);
                AbstractC1070851f.A02(i6);
                if (cQLResultSet14 != null) {
                    c142336lF = new C56596SJk(cQLResultSet14);
                }
                return new MailboxNullable(c142336lF);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C59119TiW c59119TiW3 = (C59119TiW) this.A00;
                int i7 = c59119TiW3.A00;
                AbstractC1070851f.A03(i7);
                CQLResultSet cQLResultSet15 = (CQLResultSet) MailboxOrcaJNI.dispatchCqlOJO(0, c59119TiW3.A01, sqliteHolder);
                AbstractC1070851f.A02(i7);
                if (cQLResultSet15 != null) {
                    c142336lF = new C56587SJb(cQLResultSet15);
                }
                return new MailboxNullable(c142336lF);
            case 49:
                C59029Th1 c59029Th1 = (C59029Th1) this.A00;
                int i8 = c59029Th1.A00;
                AbstractC1070851f.A03(i8);
                CQLResultSet cQLResultSet16 = (CQLResultSet) MailboxOrcaJNI.dispatchCqlOOOO(1, c59029Th1.A02, c59029Th1.A04, sqliteHolder);
                AbstractC1070851f.A02(i8);
                if (cQLResultSet16 != null) {
                    c142336lF = new C56588SJc(cQLResultSet16);
                }
                return new MailboxNullable(c142336lF);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                int i9 = ((C58997TgU) this.A00).A00;
                AbstractC1070851f.A03(i9);
                CQLResultSet cQLResultSet17 = (CQLResultSet) MailboxOrcaJNI.dispatchCqlOIO(2, 32, sqliteHolder);
                AbstractC1070851f.A02(i9);
                if (cQLResultSet17 != null) {
                    c142336lF = new C56589SJd(cQLResultSet17);
                }
                return new MailboxNullable(c142336lF);
            case 51:
                C56322S0q c56322S0q3 = (C56322S0q) this.A00;
                int i10 = c56322S0q3.A00;
                AbstractC1070851f.A03(i10);
                c142336lF = MailboxOrcaJNI.dispatchCqlOOOOZ(4, c56322S0q3.A03, c56322S0q3.A02, sqliteHolder, true);
                AbstractC1070851f.A02(i10);
                return new MailboxNullable(c142336lF);
            case 52:
                C56315S0j c56315S0j = (C56315S0j) this.A00;
                int i11 = c56315S0j.A00;
                AbstractC1070851f.A03(i11);
                CQLResultSet cQLResultSet18 = (CQLResultSet) MailboxOrcaJNI.dispatchCqlOOOO(5, c56315S0j.A03, null, sqliteHolder);
                AbstractC1070851f.A02(i11);
                if (cQLResultSet18 != null) {
                    c142336lF = new C56590SJe(cQLResultSet18);
                }
                return new MailboxNullable(c142336lF);
            case 53:
                C59032Th5 c59032Th5 = (C59032Th5) this.A00;
                int i12 = c59032Th5.A00;
                AbstractC1070851f.A03(i12);
                CQLResultSet cQLResultSet19 = (CQLResultSet) MailboxOrcaJNI.dispatchCqlOOOO(6, c59032Th5.A04, c59032Th5.A02, sqliteHolder);
                AbstractC1070851f.A02(i12);
                if (cQLResultSet19 != null) {
                    c142336lF = new C56591SJf(cQLResultSet19);
                }
                return new MailboxNullable(c142336lF);
            case 54:
                C59026Tgx c59026Tgx = (C59026Tgx) this.A00;
                int i13 = c59026Tgx.A01;
                AbstractC1070851f.A03(i13);
                CQLResultSet cQLResultSet20 = (CQLResultSet) MailboxOrcaJNI.dispatchCqlOIJO(7, c59026Tgx.A00, c59026Tgx.A02, sqliteHolder);
                AbstractC1070851f.A02(i13);
                if (cQLResultSet20 != null) {
                    c142336lF = new C56592SJg(cQLResultSet20);
                }
                return new MailboxNullable(c142336lF);
            case 55:
                C59092Ti5 c59092Ti5 = (C59092Ti5) this.A00;
                return MailboxPaymentsJNI.dispatchDasmOJJJJOOOOOO(0, c59092Ti5.A03, c59092Ti5.A00, c59092Ti5.A01, c59092Ti5.A02, c59092Ti5.A06, c59092Ti5.A07, c59092Ti5.A09, c59092Ti5.A0A, c59092Ti5.A08, sqliteHolder);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C59068Thh c59068Thh = (C59068Thh) this.A00;
                return MailboxPollsJNI.dispatchDasmOJJOOO(2, c59068Thh.A01, c59068Thh.A00, c59068Thh.A03, c59068Thh.A05, sqliteHolder);
            case 57:
                C59011Tgi c59011Tgi2 = (C59011Tgi) this.A00;
                CQLResultSet cQLResultSet21 = (CQLResultSet) MailboxPollsJNI.dispatchCqlOJJO(1, c59011Tgi2.A00, c59011Tgi2.A01, sqliteHolder);
                if (cQLResultSet21 != null) {
                    c142336lF = new C56598SJm(cQLResultSet21);
                }
                return new MailboxNullable(c142336lF);
            case 58:
                C59006Tgd c59006Tgd = (C59006Tgd) this.A00;
                return MailboxPresenceJNI.dispatchDasmOOOZ(1, c59006Tgd.A03, sqliteHolder, c59006Tgd.A04);
            case 59:
                C59029Th1 c59029Th12 = (C59029Th1) this.A00;
                return MailboxPresenceJNI.dispatchDasmOIOO(2, c59029Th12.A00, c59029Th12.A04, sqliteHolder);
            case 60:
                CQLResultSet cQLResultSet22 = (CQLResultSet) MailboxPresenceJNI.dispatchCqlOOZ(3, sqliteHolder, ((C56272RzO) this.A00).A03);
                if (cQLResultSet22 != null) {
                    c142336lF = new C56F(cQLResultSet22);
                }
                return new MailboxNullable(c142336lF);
            case 61:
                return MailboxPresenceJNI.dispatchDasmOOO(0, ((C56241Ryq) this.A00).A01, sqliteHolder);
            case 62:
                return MailboxProfessionalModeJNI.dispatchDasmOOZ(0, sqliteHolder, ((C56242Ryr) this.A00).A02);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                C59080Tht c59080Tht = (C59080Tht) this.A00;
                return MailboxProfileDirectoryJNI.dispatchDasmOJOOOOOOO(0, c59080Tht.A00, c59080Tht.A05, c59080Tht.A08, c59080Tht.A07, c59080Tht.A04, c59080Tht.A03, c59080Tht.A06, sqliteHolder);
            case 64:
                C59013Tgk c59013Tgk2 = (C59013Tgk) this.A00;
                return MailboxPublicChatsJNI.dispatchDasmOJOO(4, c59013Tgk2.A00, c59013Tgk2.A03, sqliteHolder);
            case 65:
                C59117TiU c59117TiU2 = (C59117TiU) this.A00;
                return MailboxPublicChatsJNI.dispatchDasmOJOOO(5, c59117TiU2.A00, c59117TiU2.A04, null, sqliteHolder);
            case 66:
                C59050ThP c59050ThP = (C59050ThP) this.A00;
                return MailboxPublicChatsJNI.dispatchDasmOJJOOO(9, c59050ThP.A00, c59050ThP.A01, c59050ThP.A06, c59050ThP.A05, sqliteHolder);
            case 67:
                C59117TiU c59117TiU3 = (C59117TiU) this.A00;
                return MailboxPublicChatsJNI.dispatchDasmOJOO(10, c59117TiU3.A00, c59117TiU3.A04, sqliteHolder);
            case 68:
                C35653Gxc c35653Gxc = (C35653Gxc) this.A00;
                return MailboxPublicChatsJNI.dispatchDasmOIOOOO(12, c35653Gxc.A00, c35653Gxc.A02, c35653Gxc.A06, c35653Gxc.A05, sqliteHolder);
            case 69:
                return MailboxPublicChatsJNI.dispatchDasmOJOO(1, ((C59113TiQ) this.A00).A00, "THREAD_VIEW_VIEW_AS_MEMBER_BUTTON", sqliteHolder);
            case 70:
                C56317S0l c56317S0l = (C56317S0l) this.A00;
                return MailboxPublicChatsJNI.dispatchDasmOIJOOO(2, c56317S0l.A00, c56317S0l.A01, c56317S0l.A04, "", sqliteHolder);
            case 71:
                return MailboxPushNotificationsJNI.dispatchDasmOOZ(4, sqliteHolder, ((C56270RzM) this.A00).A02);
            case 72:
                C59051ThQ c59051ThQ = (C59051ThQ) this.A00;
                c142336lF = MailboxPushNotificationsJNI.dispatchCqlOJOOOOOO(0, c59051ThQ.A00, c59051ThQ.A04, c59051ThQ.A05, null, c59051ThQ.A03, c59051ThQ.A06, sqliteHolder);
                return new MailboxNullable(c142336lF);
            case 73:
                return MailboxPushNotificationsJNI.dispatchDasmOJO(11, ((C56245Ryu) this.A00).A00, sqliteHolder);
            case 74:
                return MailboxPushNotificationsJNI.dispatchDasmOOZ(14, sqliteHolder, ((C56242Ryr) this.A00).A02);
            case 75:
            case 76:
            case 78:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 87:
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
            case 111:
            case 112:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
            case 121:
            case 122:
            case 123:
            case 124:
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 135:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case 144:
            case 145:
            case 146:
            case 147:
            case 148:
            case 149:
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            default:
                return A01(i, this, mailbox, sqliteHolder);
            case 77:
                return MailboxPushNotificationsJNI.dispatchCqlOJO(6, ((Rz1) this.A00).A00, sqliteHolder);
            case 79:
                C56318S0m c56318S0m2 = (C56318S0m) this.A00;
                return MailboxQPJNI.dispatchCqlOIIO(11, c56318S0m2.A00, c56318S0m2.A01, sqliteHolder);
            case 85:
                CQLResultSet cQLResultSet23 = (CQLResultSet) MailboxRecentMessagesJNI.dispatchCqlOOO(0, ((C56235Ryj) this.A00).A02, sqliteHolder);
                if (cQLResultSet23 != null) {
                    c142336lF = new C56712gP(cQLResultSet23);
                }
                return new MailboxNullable(c142336lF);
            case 86:
                CQLResultSet cQLResultSet24 = (CQLResultSet) MailboxRecentMessagesJNI.dispatchCqlOOO(1, ((C56235Ryj) this.A00).A02, sqliteHolder);
                if (cQLResultSet24 != null) {
                    c142336lF = new C56702gO(cQLResultSet24);
                }
                return new MailboxNullable(c142336lF);
            case 88:
                CQLResultSet cQLResultSet25 = (CQLResultSet) MailboxRtcCallEventsJNI.dispatchCqlOO(8, sqliteHolder);
                if (cQLResultSet25 != null) {
                    c142336lF = new C56601SJp(cQLResultSet25);
                }
                return new MailboxNullable(c142336lF);
            case 119:
                c142336lF = MailboxShimJNI.dispatchCqlOJO(83, ((Rz1) this.A00).A00, sqliteHolder);
                return new MailboxNullable(c142336lF);
            case 126:
                CQLResultSet cQLResultSet26 = (CQLResultSet) MailboxStatusJNI.dispatchCqlOO(23, sqliteHolder);
                if (cQLResultSet26 != null) {
                    c142336lF = new C55072dB(cQLResultSet26);
                }
                return new MailboxNullable(c142336lF);
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                CQLResultSet cQLResultSet27 = (CQLResultSet) MailboxStatusJNI.dispatchCqlOO(24, sqliteHolder);
                if (cQLResultSet27 != null) {
                    c142336lF = new C77093i1(cQLResultSet27);
                }
                return new MailboxNullable(c142336lF);
            case 134:
                CQLResultSet cQLResultSet28 = (CQLResultSet) MailboxStatusJNI.dispatchCqlOO(3, sqliteHolder);
                if (cQLResultSet28 != null) {
                    c142336lF = new C56622g9(cQLResultSet28);
                }
                return new MailboxNullable(c142336lF);
            case 159:
                S1L s1l = (S1L) this.A00;
                int i14 = s1l.A00;
                AbstractC1070851f.A03(i14);
                Object objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJO(1, s1l.A01, sqliteHolder);
                AbstractC1070851f.A02(i14);
                return objDispatchCqlOJO;
        }
    }
}
