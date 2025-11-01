package p000X;

import com.facebook.accountsyncedfields.mca.MailboxAccountSyncedFieldsJNI;
import com.facebook.actattachments.mca.MailboxActAttachmentsJNI;
import com.facebook.avatarquickreactions.mca.MailboxAvatarQuickReactionsJNI;
import com.facebook.avatarsinfo.mca.MailboxAvatarsInfoJNI;
import com.facebook.botthreadcontactsync.mca.MailboxBotThreadContactSyncJNI;
import com.facebook.colorfiltersettings.mca.MailboxColorFilterSettingsJNI;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.communitymessagingsearch.mca.MailboxCommunityMessagingSearchJNI;
import com.facebook.contacts.mca.MailboxContactsJNI;
import com.facebook.contactupload.mca.MailboxContactUploadJNI;
import com.facebook.cuckoo.mca.MailboxCuckooJNI;
import com.facebook.encryptedbackupsminos.mca.MailboxEncryptedBackupsMinosJNI;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.familycentersupervision.mca.MailboxFamilyCenterSupervisionJNI;
import com.facebook.filteredthreadsranges.mca.MailboxFilteredThreadsRangesJNI;
import com.facebook.forwardratelimit.mca.MailboxForwardRateLimitJNI;
import com.facebook.inthreadadcontextbanner.mca.MailboxInThreadAdContextBannerJNI;
import com.facebook.locationsharing.mca.MailboxLocationSharingJNI;
import com.facebook.magicalmessenger.mca.MailboxMagicalMessengerJNI;
import com.facebook.markinboxfolderseen.mca.MailboxMarkInboxFolderSeenJNI;
import com.facebook.markinboxseen.mca.MailboxMarkInboxSeenJNI;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.memories.mca.MailboxMemoriesJNI;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messagingprivacysettings.mca.MailboxMessagingPrivacySettingsJNI;
import com.facebook.messengershoppingcartstatus.mca.MailboxMessengerShoppingCartStatusJNI;
import com.facebook.msgpinnedmessages.mca.MailboxMSGPinnedMessagesJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.notificationsettings.mca.MailboxNotificationSettingsJNI;
import com.facebook.oddetectionpersistentstorecql.mca.MailboxODDetectionPersistentStoreCQLJNI;
import com.facebook.ondevicenudity.mca.MailboxOnDeviceNudityJNI;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.p099qp.mca.MailboxQPJNI;
import com.facebook.polls.mca.MailboxPollsJNI;
import com.facebook.proactivewarningsnoncore.mca.MailboxProactiveWarningsNonCoreJNI;
import com.facebook.profilesheet.mca.MailboxProfileSheetJNI;
import com.facebook.publicchats.mca.MailboxPublicChatsJNI;
import com.facebook.pushnotifications.mca.MailboxPushNotificationsJNI;
import com.facebook.sharedalbum.mca.MailboxSharedAlbumJNI;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.status.mca.MailboxStatusJNI;
import com.facebook.tam.mca.MailboxTamJNI;
import com.facebook.tammessagedebug.mca.MailboxTamMessageDebugJNI;
import com.facebook.threadbans.mca.MailboxThreadBansJNI;
import com.facebook.threadsubscriptions.mca.MailboxThreadSubscriptionsJNI;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.topbanners.mca.MailboxTopBannersJNI;
import com.facebook.translation.mca.MailboxTranslationJNI;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AlK */
/* loaded from: classes6.dex */
public final class C22420AlK implements MailboxFeature.DbConnectionResolutionCallback {

    /* renamed from: $t */
    public final int f899$t;
    public final Object A00;

    public C22420AlK(Object obj, int i) {
        this.f899$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static long A00(Object obj) {
        return ((C28276DSw) ((C22420AlK) obj).A00).A00;
    }

    public static C22420AlK A01(Object obj, int i) {
        return new C22420AlK(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0414  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A02(int i, Object obj, Object obj2) {
        Object c25782CCu;
        C27256CrU c27256CrU;
        switch (i) {
            case 54:
                return MailboxLocationSharingJNI.dispatchDasmOJO(4, A00(obj), obj2);
            case 55:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxLocationSharingJNI.dispatchCqlOJO(5, A00(obj), obj2);
                c25782CCu = cQLResultSet != null ? new CCT(cQLResultSet) : null;
                return new MailboxNullable(c25782CCu);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C28288DTi c28288DTi = (C28288DTi) ((C22420AlK) obj).A00;
                Object[] objArr = (Object[]) MailboxMagicalMessengerJNI.dispatchCqlOIJJO(3, c28288DTi.A00, c28288DTi.A02, c28288DTi.A01, obj2);
                List list = (List) objArr[0];
                List list2 = (List) objArr[1];
                List list3 = (List) objArr[2];
                List list4 = (List) objArr[3];
                C27262Cra c27262Cra = new C27262Cra();
                c27262Cra.A00 = list;
                c27262Cra.A01 = list2;
                c27262Cra.A03 = list3;
                c27262Cra.A02 = list4;
                c27256CrU = c27262Cra;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27256CrU;
            case 57:
                return MailboxMarkInboxFolderSeenJNI.dispatchDasmOJO(0, 33L, obj2);
            case 58:
                return MailboxMarkInboxSeenJNI.dispatchDasmOJO(0, A00(obj), obj2);
            case 59:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxMemoriesJNI.dispatchCqlOOO(4, ((C28286DTg) ((C22420AlK) obj).A00).A02, obj2);
                if (cQLResultSet2 != null) {
                    c25782CCu = new CC1(cQLResultSet2);
                }
                return new MailboxNullable(c25782CCu);
            case 60:
                return MailboxMemoriesJNI.dispatchDasmOO(2, obj2);
            case 61:
                return MailboxMemoriesJNI.dispatchDasmOO(4, obj2);
            case 62:
                return MailboxMemoriesJNI.dispatchDasmOO(5, obj2);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return MailboxMemoriesJNI.dispatchDasmOOOZ(8, ((C28286DTg) ((C22420AlK) obj).A00).A02, obj2, true);
            case 64:
                C28287DTh c28287DTh = (C28287DTh) ((C22420AlK) obj).A00;
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxMemoriesJNI.dispatchCqlOJJO(1, c28287DTh.A01, c28287DTh.A00, obj2);
                if (cQLResultSet3 != null) {
                    c25782CCu = new CC0(cQLResultSet3);
                }
                return new MailboxNullable(c25782CCu);
            case 65:
                return MailboxMessagingPrivacySettingsJNI.dispatchDasmOOZ(2, obj2, ((C28277DSx) ((C22420AlK) obj).A00).A02);
            case 66:
                return MailboxMessagingPrivacySettingsJNI.dispatchDasmOOZ(3, obj2, ((C28277DSx) ((C22420AlK) obj).A00).A02);
            case 67:
                return MailboxMessagingPrivacySettingsJNI.dispatchCqlOIO(0, ((C28285DTf) ((C22420AlK) obj).A00).A00, obj2);
            case 68:
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxMessengerShoppingCartStatusJNI.dispatchCqlOJO(0, A00(obj), obj2);
                if (cQLResultSet4 != null) {
                    c25782CCu = new C25766CCe(cQLResultSet4);
                }
                return new MailboxNullable(c25782CCu);
            case 69:
                C28287DTh c28287DTh2 = (C28287DTh) ((C22420AlK) obj).A00;
                Object[] objArr2 = (Object[]) MailboxMSGPinnedMessagesJNI.dispatchCqlOJJO(0, c28287DTh2.A01, c28287DTh2.A00, obj2);
                String str = (String) objArr2[0];
                Number number = (Number) objArr2[1];
                C27177Cq8 c27177Cq8 = new C27177Cq8();
                c27177Cq8.A01 = str;
                c27177Cq8.A00 = number;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27177Cq8;
            case 70:
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxNotificationSettingsJNI.dispatchCqlOO(0, obj2);
                if (cQLResultSet5 != null) {
                    c25782CCu = new C32266F8r(cQLResultSet5);
                }
                return new MailboxNullable(c25782CCu);
            case 71:
                C28279DSz c28279DSz = (C28279DSz) ((C22420AlK) obj).A00;
                Object[] objArr3 = (Object[]) MailboxODDetectionPersistentStoreCQLJNI.dispatchCqlOJJOZ(1, c28279DSz.A01, c28279DSz.A00, obj2, c28279DSz.A04);
                List list5 = (List) objArr3[0];
                List list6 = (List) objArr3[1];
                Object obj3 = objArr3[2];
                C27252CrQ c27252CrQ = new C27252CrQ();
                c27252CrQ.A01 = list5;
                c27252CrQ.A02 = list6;
                c27252CrQ.A00 = obj3;
                c27256CrU = c27252CrQ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27256CrU;
            case 72:
                DT1 dt1 = (DT1) ((C22420AlK) obj).A00;
                return MailboxOnDeviceNudityJNI.dispatchCqlOIJOZ(0, dt1.A00, dt1.A01, obj2, true);
            case 73:
                DT3 dt3 = (DT3) ((C22420AlK) obj).A00;
                int i2 = dt3.A00;
                AbstractC1070851f.A03(i2);
                CQLResultSet cQLResultSet6 = (CQLResultSet) MailboxOrcaJNI.dispatchCqlOOO(10, dt3.A03, obj2);
                AbstractC1070851f.A02(i2);
                if (cQLResultSet6 != null) {
                    c25782CCu = new CCV(cQLResultSet6);
                }
                return new MailboxNullable(c25782CCu);
            case 74:
                DTI dti = (DTI) ((C22420AlK) obj).A00;
                return MailboxPollsJNI.dispatchDasmOJOOO(1, dti.A00, dti.A05, dti.A03, obj2);
            case 75:
                CQLResultSet cQLResultSet7 = (CQLResultSet) MailboxProactiveWarningsNonCoreJNI.dispatchCqlOJO(1, A00(obj), obj2);
                if (cQLResultSet7 != null) {
                    c25782CCu = new C32270F8v(cQLResultSet7);
                }
                return new MailboxNullable(c25782CCu);
            case 76:
                DTC dtc = (DTC) ((C22420AlK) obj).A00;
                return MailboxProfileSheetJNI.dispatchDasmOJJJO(0, dtc.A00, dtc.A01, dtc.A02, obj2);
            case 77:
                return MailboxPublicChatsJNI.dispatchDasmOJO(6, A00(obj), obj2);
            case 78:
                DTE dte = (DTE) ((C22420AlK) obj).A00;
                return MailboxPublicChatsJNI.dispatchDasmOJJOO(8, dte.A00, dte.A01, dte.A04, obj2);
            case 79:
                DT1 dt12 = (DT1) ((C22420AlK) obj).A00;
                CQLResultSet cQLResultSet8 = (CQLResultSet) MailboxPublicChatsJNI.dispatchCqlOIJO(1, dt12.A00, dt12.A01, obj2);
                if (cQLResultSet8 != null) {
                    c25782CCu = new C25777CCp(cQLResultSet8);
                }
                return new MailboxNullable(c25782CCu);
            case 80:
                DT1 dt13 = (DT1) ((C22420AlK) obj).A00;
                CQLResultSet cQLResultSet9 = (CQLResultSet) MailboxPublicChatsJNI.dispatchCqlOIJO(2, dt13.A00, dt13.A01, obj2);
                if (cQLResultSet9 != null) {
                    c25782CCu = new C25778CCq(cQLResultSet9);
                }
                return new MailboxNullable(c25782CCu);
            case 81:
                CQLResultSet cQLResultSet10 = (CQLResultSet) MailboxPublicChatsJNI.dispatchCqlOJO(3, A00(obj), obj2);
                if (cQLResultSet10 != null) {
                    c25782CCu = new C25779CCr(cQLResultSet10);
                }
                return new MailboxNullable(c25782CCu);
            case 82:
                return MailboxPublicChatsJNI.dispatchDasmOJO(0, A00(obj), obj2);
            case 83:
                DT1 dt14 = (DT1) ((C22420AlK) obj).A00;
                return MailboxPushNotificationsJNI.dispatchDasmOIJO(0, dt14.A00, dt14.A01, obj2);
            case 84:
                return MailboxPushNotificationsJNI.dispatchDasmOOZ(13, obj2, ((C28277DSx) ((C22420AlK) obj).A00).A02);
            case 85:
                DT5 dt5 = (DT5) ((C22420AlK) obj).A00;
                Object[] objArr4 = (Object[]) MailboxPushNotificationsJNI.dispatchCqlOJOO(2, dt5.A00, dt5.A03, obj2);
                String str2 = (String) objArr4[1];
                String str3 = (String) objArr4[3];
                Number number2 = (Number) objArr4[4];
                C27256CrU c27256CrU2 = new C27256CrU();
                c27256CrU2.A02 = str2;
                c27256CrU2.A01 = str3;
                c27256CrU2.A00 = number2;
                c27256CrU = c27256CrU2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27256CrU;
            case 86:
                C28288DTi c28288DTi2 = (C28288DTi) ((C22420AlK) obj).A00;
                return new MailboxNullable(MailboxQPJNI.dispatchCqlOIJJO(9, c28288DTi2.A00, c28288DTi2.A02, c28288DTi2.A01, obj2));
            case 87:
                CQLResultSet cQLResultSet11 = (CQLResultSet) MailboxQPJNI.dispatchCqlOOO(3, ((C28286DTg) ((C22420AlK) obj).A00).A02, obj2);
                if (cQLResultSet11 != null) {
                    c25782CCu = new CCX(cQLResultSet11);
                }
                return new MailboxNullable(c25782CCu);
            case 88:
                DTE dte2 = (DTE) ((C22420AlK) obj).A00;
                return MailboxSharedAlbumJNI.dispatchDasmOJJOO(5, dte2.A01, dte2.A00, dte2.A04, obj2);
            case 89:
                return MailboxStatusJNI.dispatchCqlOJO(13, A00(obj), obj2);
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                CQLResultSet cQLResultSet12 = (CQLResultSet) MailboxStatusJNI.dispatchCqlOJO(0, A00(obj), obj2);
                if (cQLResultSet12 != null) {
                    c25782CCu = new C25767CCf(cQLResultSet12);
                }
                return new MailboxNullable(c25782CCu);
            case 91:
                CQLResultSet cQLResultSet13 = (CQLResultSet) MailboxStatusJNI.dispatchCqlOIO(22, ((C28285DTf) ((C22420AlK) obj).A00).A00, obj2);
                if (cQLResultSet13 != null) {
                    c25782CCu = new C25768CCg(cQLResultSet13);
                }
                return new MailboxNullable(c25782CCu);
            case 92:
                C28288DTi c28288DTi3 = (C28288DTi) ((C22420AlK) obj).A00;
                int i3 = c28288DTi3.A00;
                AbstractC1070851f.A03(i3);
                CQLResultSet cQLResultSet14 = (CQLResultSet) MailboxTamJNI.dispatchCqlOJJO(99, c28288DTi3.A01, c28288DTi3.A02, obj2);
                AbstractC1070851f.A02(i3);
                if (cQLResultSet14 != null) {
                    c25782CCu = new C25771CCj(cQLResultSet14);
                }
                return new MailboxNullable(c25782CCu);
            case 93:
                int i4 = ((C28285DTf) ((C22420AlK) obj).A00).A00;
                AbstractC1070851f.A03(i4);
                CQLResultSet cQLResultSet15 = (CQLResultSet) MailboxTamJNI.dispatchCqlOIO(102, 3, obj2);
                AbstractC1070851f.A02(i4);
                if (cQLResultSet15 != null) {
                    c25782CCu = new C25770CCi(cQLResultSet15);
                }
                return new MailboxNullable(c25782CCu);
            case 94:
                int i5 = ((C28285DTf) ((C22420AlK) obj).A00).A00;
                AbstractC1070851f.A03(i5);
                CQLResultSet cQLResultSet16 = (CQLResultSet) MailboxTamJNI.dispatchCqlOO(10, obj2);
                AbstractC1070851f.A02(i5);
                if (cQLResultSet16 != null) {
                    c25782CCu = new C25769CCh(cQLResultSet16);
                }
                return new MailboxNullable(c25782CCu);
            case 95:
                C28288DTi c28288DTi4 = (C28288DTi) ((C22420AlK) obj).A00;
                int i6 = c28288DTi4.A00;
                AbstractC1070851f.A03(i6);
                Object objDispatchCqlOJJO = MailboxTamJNI.dispatchCqlOJJO(43, c28288DTi4.A01, c28288DTi4.A02, obj2);
                AbstractC1070851f.A02(i6);
                return new MailboxNullable(objDispatchCqlOJJO);
            case 96:
                C28288DTi c28288DTi5 = (C28288DTi) ((C22420AlK) obj).A00;
                int i7 = c28288DTi5.A00;
                AbstractC1070851f.A03(i7);
                Object objDispatchCqlOJJO2 = MailboxTamJNI.dispatchCqlOJJO(52, c28288DTi5.A02, c28288DTi5.A01, obj2);
                AbstractC1070851f.A02(i7);
                return objDispatchCqlOJJO2;
            case 97:
                DT1 dt15 = (DT1) ((C22420AlK) obj).A00;
                int i8 = dt15.A00;
                AbstractC1070851f.A03(i8);
                Object objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJO(71, dt15.A01, obj2);
                AbstractC1070851f.A02(i8);
                return objDispatchCqlOJO;
            case 98:
                C35649Gwy c35649Gwy = (C35649Gwy) ((C22420AlK) obj).A00;
                CQLResultSet cQLResultSet17 = (CQLResultSet) MailboxTamMessageDebugJNI.dispatchCqlOOOZ(0, c35649Gwy.A02, obj2, c35649Gwy.A03);
                if (cQLResultSet17 != null) {
                    c25782CCu = new C25780CCs(cQLResultSet17);
                }
                return new MailboxNullable(c25782CCu);
            case 99:
                return MailboxThreadBansJNI.dispatchDasmOJO(1, A00(obj), obj2);
            case 100:
                return MailboxThreadSubscriptionsJNI.dispatchDasmOJO(1, A00(obj), obj2);
            case 101:
                DT2 dt2 = (DT2) ((C22420AlK) obj).A00;
                return MailboxThreadSubscriptionsJNI.dispatchDasmOJOO(2, dt2.A00, dt2.A03, obj2);
            case 102:
                CQLResultSet cQLResultSet18 = (CQLResultSet) MailboxTopBannersJNI.dispatchCqlOO(5, obj2);
                if (cQLResultSet18 != null) {
                    c25782CCu = new C25773CCl(cQLResultSet18);
                }
                return new MailboxNullable(c25782CCu);
            case 103:
                CQLResultSet cQLResultSet19 = (CQLResultSet) MailboxTranslationJNI.dispatchCqlOJO(0, A00(obj), obj2);
                if (cQLResultSet19 != null) {
                    c25782CCu = new C25782CCu(cQLResultSet19);
                }
                return new MailboxNullable(c25782CCu);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:259:0x034f  */
    @Override // com.facebook.msys.mca.MailboxFeature.DbConnectionResolutionCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object cc9;
        int i = this.f899$t;
        switch (i) {
            case 0:
                return MailboxAccountSyncedFieldsJNI.dispatchDasmOO(0, sqliteHolder);
            case 1:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxActAttachmentsJNI.dispatchCqlOOO(1, ((C28286DTg) this.A00).A02, sqliteHolder);
                cc9 = cQLResultSet != null ? new CC9(cQLResultSet) : null;
                return new MailboxNullable(cc9);
            case 2:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxActAttachmentsJNI.dispatchCqlOJO(2, ((C28276DSw) this.A00).A00, sqliteHolder);
                if (cQLResultSet2 != null) {
                    cc9 = new CC8(cQLResultSet2);
                }
                return new MailboxNullable(cc9);
            case 3:
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxAvatarQuickReactionsJNI.dispatchCqlOO(1, sqliteHolder);
                if (cQLResultSet3 != null) {
                    cc9 = new CCA(cQLResultSet3);
                }
                return new MailboxNullable(cc9);
            case 4:
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxAvatarsInfoJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet4 != null) {
                    cc9 = new C140396ha(cQLResultSet4);
                }
                return new MailboxNullable(cc9);
            case 5:
                return MailboxAvatarsInfoJNI.dispatchDasmOO(0, sqliteHolder);
            case 6:
                return MailboxAvatarsInfoJNI.dispatchDasmOIO(1, ((C28285DTf) this.A00).A00, sqliteHolder);
            case 7:
                DT2 dt2 = (DT2) this.A00;
                return MailboxBotThreadContactSyncJNI.dispatchDasmOJOO(0, dt2.A00, dt2.A03, sqliteHolder);
            case 8:
                return MailboxColorFilterSettingsJNI.dispatchDasmOIO(0, ((C28285DTf) this.A00).A00, sqliteHolder);
            case 9:
                DT5 dt5 = (DT5) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOO(15, dt5.A00, dt5.A03, sqliteHolder);
            case 10:
                return MailboxCommunityJNI.dispatchDasmOJO(24, ((C28276DSw) this.A00).A00, sqliteHolder);
            case 11:
                DTD dtd = (DTD) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOOOO(50, dtd.A00, dtd.A04, dtd.A03, null, sqliteHolder);
            case 12:
                return MailboxCommunityJNI.dispatchDasmOJO(52, ((C28276DSw) this.A00).A00, sqliteHolder);
            case 13:
                return MailboxCommunityJNI.dispatchDasmOJO(57, ((C28276DSw) this.A00).A00, sqliteHolder);
            case 14:
                return MailboxCommunityJNI.dispatchDasmOJO(58, ((C28276DSw) this.A00).A00, sqliteHolder);
            case 15:
                return MailboxCommunityJNI.dispatchDasmOJO(65, ((C28276DSw) this.A00).A00, sqliteHolder);
            case 16:
                return MailboxCommunityJNI.dispatchDasmOJO(67, ((C28276DSw) this.A00).A00, sqliteHolder);
            case 17:
                DTC dtc = (DTC) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIJJJO(74, 0, dtc.A00, dtc.A02, dtc.A01, sqliteHolder);
            case 18:
                DTH dth = (DTH) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJJOO(90, dth.A00, dth.A01, dth.A03, sqliteHolder);
            case 19:
                DTE dte = (DTE) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJJOO(112, dte.A01, dte.A00, dte.A04, sqliteHolder);
            case 20:
                C28287DTh c28287DTh = (C28287DTh) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJJOOO(114, c28287DTh.A00, c28287DTh.A01, null, null, sqliteHolder);
            case 21:
                DT5 dt52 = (DT5) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOO(115, dt52.A00, dt52.A03, sqliteHolder);
            case 22:
                DT5 dt53 = (DT5) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOO(118, dt53.A00, dt53.A03, sqliteHolder);
            case 23:
                DT1 dt1 = (DT1) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIJO(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, dt1.A00, dt1.A01, sqliteHolder);
            case 24:
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJO(20, ((C28276DSw) this.A00).A00, sqliteHolder);
                if (cQLResultSet5 != null) {
                    cc9 = new CCC(cQLResultSet5);
                }
                return new MailboxNullable(cc9);
            case 25:
                CQLResultSet cQLResultSet6 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJO(30, ((C28276DSw) this.A00).A00, sqliteHolder);
                if (cQLResultSet6 != null) {
                    cc9 = new CCG(cQLResultSet6);
                }
                return new MailboxNullable(cc9);
            case 26:
                DT1 dt12 = (DT1) this.A00;
                CQLResultSet cQLResultSet7 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOIJO(35, dt12.A00, dt12.A01, sqliteHolder);
                if (cQLResultSet7 != null) {
                    cc9 = new CCI(cQLResultSet7);
                }
                return new MailboxNullable(cc9);
            case 27:
                return MailboxCommunityJNI.dispatchCqlOO(55, sqliteHolder);
            case 28:
                DT1 dt13 = (DT1) this.A00;
                return MailboxCommunityJNI.dispatchCqlOIJO(59, dt13.A00, dt13.A01, sqliteHolder);
            case 29:
                C28272DSs c28272DSs = (C28272DSs) this.A00;
                CQLResultSet cQLResultSet8 = (CQLResultSet) MailboxCommunityMessagingSearchJNI.dispatchCqlOIIOZZZZ(5, c28272DSs.A00, c28272DSs.A01, sqliteHolder, false, false, false, true);
                if (cQLResultSet8 != null) {
                    cc9 = new CCJ(cQLResultSet8);
                }
                return new MailboxNullable(cc9);
            case 30:
                DTD dtd2 = (DTD) this.A00;
                return MailboxContactsJNI.dispatchDasmOJOOO(0, dtd2.A00, dtd2.A04, dtd2.A03, sqliteHolder);
            case 31:
                CQLResultSet cQLResultSet9 = (CQLResultSet) MailboxContactUploadJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet9 != null) {
                    cc9 = new CCK(cQLResultSet9);
                }
                return new MailboxNullable(cc9);
            case 32:
                CQLResultSet cQLResultSet10 = (CQLResultSet) MailboxCuckooJNI.dispatchCqlOOZ(8, sqliteHolder, true);
                if (cQLResultSet10 != null) {
                    cc9 = new CCM(cQLResultSet10);
                }
                return new MailboxNullable(cc9);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                CQLResultSet cQLResultSet11 = (CQLResultSet) MailboxCuckooJNI.dispatchCqlOO(9, sqliteHolder);
                if (cQLResultSet11 != null) {
                    cc9 = new CCL(cQLResultSet11);
                }
                return new MailboxNullable(cc9);
            case 34:
                cc9 = MailboxCuckooJNI.dispatchCqlOJO(10, ((C28276DSw) this.A00).A00, sqliteHolder);
                return new MailboxNullable(cc9);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                CQLResultSet cQLResultSet12 = (CQLResultSet) MailboxCuckooJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet12 != null) {
                    cc9 = new CCN(cQLResultSet12);
                }
                return new MailboxNullable(cc9);
            case 36:
                return MailboxCuckooJNI.dispatchDasmOIO(10, ((DT3) this.A00).A00, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                CQLResultSet cQLResultSet13 = (CQLResultSet) MailboxCuckooJNI.dispatchCqlOO(2, sqliteHolder);
                if (cQLResultSet13 != null) {
                    cc9 = new CCP(cQLResultSet13);
                }
                return new MailboxNullable(cc9);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                CQLResultSet cQLResultSet14 = (CQLResultSet) MailboxCuckooJNI.dispatchCqlOO(3, sqliteHolder);
                if (cQLResultSet14 != null) {
                    cc9 = new CCO(cQLResultSet14);
                }
                return new MailboxNullable(cc9);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                cc9 = MailboxCuckooJNI.dispatchCqlOO(4, sqliteHolder);
                return new MailboxNullable(cc9);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return MailboxCuckooJNI.dispatchCqlOIO(7, 0, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                CQLResultSet cQLResultSet15 = (CQLResultSet) MailboxEncryptedBackupsMinosJNI.dispatchCqlOOO(0, ((C22570Anp) this.A00).A01, sqliteHolder);
                if (cQLResultSet15 != null) {
                    cc9 = new C25774CCm(cQLResultSet15);
                }
                return new MailboxNullable(cc9);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                CQLResultSet cQLResultSet16 = (CQLResultSet) MailboxEncryptedBackupsMinosJNI.dispatchCqlOJO(1, ((C28276DSw) this.A00).A00, sqliteHolder);
                if (cQLResultSet16 != null) {
                    cc9 = new C25775CCn(cQLResultSet16);
                }
                return new MailboxNullable(cc9);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                CQLResultSet cQLResultSet17 = (CQLResultSet) MailboxEncryptedBackupsMinosJNI.dispatchCqlOOO(2, ((C28286DTg) this.A00).A02, sqliteHolder);
                if (cQLResultSet17 != null) {
                    cc9 = new C25776CCo(cQLResultSet17);
                }
                return new MailboxNullable(cc9);
            case 44:
                C28278DSy c28278DSy = (C28278DSy) this.A00;
                cc9 = MailboxEncryptedBackupsMinosJNI.dispatchDasmOIIIOOOOO(0, 0, 77, 0, c28278DSy.A03, c28278DSy.A02, null, c28278DSy.A04, sqliteHolder);
                return new MailboxNullable(cc9);
            case 45:
                cc9 = MailboxFamilyCenterSupervisionJNI.dispatchCqlOO(0, sqliteHolder);
                return new MailboxNullable(cc9);
            case 46:
                CQLResultSet cQLResultSet18 = (CQLResultSet) MailboxFamilyCenterSupervisionJNI.dispatchCqlOO(1, sqliteHolder);
                if (cQLResultSet18 != null) {
                    cc9 = new C25759CBx(cQLResultSet18);
                }
                return new MailboxNullable(cc9);
            case 47:
                DTE dte2 = (DTE) this.A00;
                return MailboxFamilyCenterSupervisionJNI.dispatchDasmOJJOO(0, dte2.A01, dte2.A00, dte2.A04, sqliteHolder);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                DT1 dt14 = (DT1) this.A00;
                CQLResultSet cQLResultSet19 = (CQLResultSet) MailboxFilteredThreadsRangesJNI.dispatchCqlOIJO(0, dt14.A00, dt14.A01, sqliteHolder);
                if (cQLResultSet19 != null) {
                    cc9 = new C25760CBy(cQLResultSet19);
                }
                return new MailboxNullable(cc9);
            case 49:
                return MailboxFilteredThreadsRangesJNI.dispatchDasmOJO(0, ((C28276DSw) this.A00).A00, sqliteHolder);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                cc9 = MailboxForwardRateLimitJNI.dispatchCqlOIO(0, ((C28285DTf) this.A00).A00, sqliteHolder);
                return new MailboxNullable(cc9);
            case 51:
                return MailboxForwardRateLimitJNI.dispatchCqlOIO(1, ((C28285DTf) this.A00).A00, sqliteHolder);
            case 52:
                return MailboxInThreadAdContextBannerJNI.dispatchDasmOJO(1, ((C28276DSw) this.A00).A00, sqliteHolder);
            case 53:
                return MailboxLocationSharingJNI.dispatchDasmOJO(2, ((C28276DSw) this.A00).A00, sqliteHolder);
            default:
                return A02(i, this, sqliteHolder);
        }
    }
}
