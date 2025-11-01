package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.ailookup.mca.MailboxAiLookupJNI;
import com.facebook.attachments.mca.MailboxAttachmentsJNI;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.avatarartifacto.mca.MailboxAvatarArtifactoJNI;
import com.facebook.bloksxma.mca.MailboxBloksXMAJNI;
import com.facebook.bmopbuyerviewfeaturecapabilities.mca.MailboxBMOPBuyerViewFeatureCapabilitiesJNI;
import com.facebook.businessinbox.mca.MailboxBusinessInboxJNI;
import com.facebook.businessrtcsettings.mca.MailboxBusinessRTCSettingsJNI;
import com.facebook.catchup.mca.MailboxCatchUpJNI;
import com.facebook.clientnotifications.mca.MailboxClientNotificationsJNI;
import com.facebook.colorfiltersettings.mca.MailboxColorFilterSettingsJNI;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.communitymessagingtrending.mca.MailboxCommunityMessagingTrendingJNI;
import com.facebook.composer.mca.MailboxComposerJNI;
import com.facebook.composermenu.mca.MailboxComposerMenuJNI;
import com.facebook.contactsharesettings.mca.MailboxContactShareSettingsJNI;
import com.facebook.copresence.mca.MailboxCopresenceJNI;
import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.cuckoo.mca.MailboxCuckooJNI;
import com.facebook.cutover.mca.MailboxCutoverJNI;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.featurelimits.mca.MailboxFeatureLimitsJNI;
import com.facebook.filteredthreadsranges.mca.MailboxFilteredThreadsRangesJNI;
import com.facebook.friendstab.mca.MailboxFriendsTabJNI;
import com.facebook.fts.mca.MailboxFTSJNI;
import com.facebook.gamesbotthread.mca.MailboxGamesBotThreadJNI;
import com.facebook.graph.mca.MailboxGraphJNI;
import com.facebook.grouplinks.mca.MailboxGroupLinksJNI;
import com.facebook.highlightstab.mca.MailboxHighlightsTabJNI;
import com.facebook.inbox.mca.MailboxInboxJNI;
import com.facebook.inthreadbanner.mca.MailboxInThreadBannerJNI;
import com.facebook.jewelnotification.mca.MailboxJewelNotificationJNI;
import com.facebook.locationsharing.mca.MailboxLocationSharingJNI;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ryf */
/* loaded from: classes11.dex */
public final class C56231Ryf implements MailboxFeature.DbConnectionResolutionCallback {

    /* renamed from: $t */
    public final int f3254$t;
    public final Object A00;

    @NeverInline
    public C56231Ryf(Object obj, int i) {
        this.f3254$t = i;
        this.A00 = obj;
    }

    public static C56231Ryf A00(Object obj, int i) {
        return new C56231Ryf(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:357:0x0730  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(int i, Object obj, Object obj2, Object obj3) {
        Object sjy;
        switch (i) {
            case 74:
                C59068Thh c59068Thh = (C59068Thh) ((C56231Ryf) obj).A00;
                return MailboxCommunityJNI.dispatchDasmOJJOO(88, c59068Thh.A00, c59068Thh.A01, c59068Thh.A06, obj3);
            case 75:
                return MailboxCommunityJNI.dispatchDasmOJO(89, ((C56245Ryu) ((C56231Ryf) obj).A00).A00, obj3);
            case 76:
                C59053ThS c59053ThS = (C59053ThS) ((C56231Ryf) obj).A00;
                return MailboxCommunityJNI.dispatchDasmOIJOO(92, c59053ThS.A00, c59053ThS.A01, c59053ThS.A05, obj3);
            case 77:
                C59062Thb c59062Thb = (C59062Thb) ((C56231Ryf) obj).A00;
                return MailboxCommunityJNI.dispatchDasmOIJOOOO(97, c59062Thb.A00, c59062Thb.A01, c59062Thb.A07, c59062Thb.A05, c59062Thb.A06, obj3);
            case 78:
                C59053ThS c59053ThS2 = (C59053ThS) ((C56231Ryf) obj).A00;
                return MailboxCommunityJNI.dispatchDasmOIJOO(103, c59053ThS2.A00, c59053ThS2.A01, c59053ThS2.A05, obj3);
            case 79:
                C59078Thr c59078Thr = (C59078Thr) ((C56231Ryf) obj).A00;
                return MailboxCommunityJNI.dispatchDasmOJJOOOOO(116, c59078Thr.A00, c59078Thr.A01, c59078Thr.A08, c59078Thr.A06, c59078Thr.A05, c59078Thr.A07, obj3);
            case 80:
                return MailboxCommunityJNI.dispatchDasmOJO(121, ((C59118TiV) ((C56231Ryf) obj).A00).A00, obj3);
            case 81:
                Th4 th4 = (Th4) ((C56231Ryf) obj).A00;
                return MailboxCommunityJNI.dispatchDasmOIJO(122, th4.A00, th4.A01, obj3);
            case 82:
                C59017Tgo c59017Tgo = (C59017Tgo) ((C56231Ryf) obj).A00;
                return MailboxCommunityJNI.dispatchDasmOIJJOO(123, c59017Tgo.A00, c59017Tgo.A01, c59017Tgo.A02, c59017Tgo.A05, obj3);
            case 83:
                return MailboxCommunityJNI.dispatchDasmOJOZ(129, ((C59113TiQ) ((C56231Ryf) obj).A00).A00, obj3, false);
            case 84:
                C59040ThF c59040ThF = (C59040ThF) ((C56231Ryf) obj).A00;
                return MailboxCommunityJNI.dispatchDasmOJOOOO(132, c59040ThF.A00, c59040ThF.A04, c59040ThF.A05, c59040ThF.A06, obj3);
            case 85:
                C59011Tgi c59011Tgi = (C59011Tgi) ((C56231Ryf) obj).A00;
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJJO(27, c59011Tgi.A00, c59011Tgi.A01, obj3);
                sjy = cQLResultSet != null ? new SJJ(cQLResultSet) : null;
                return ECF.A0x(sjy);
            case 86:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJO(34, ((C56245Ryu) ((C56231Ryf) obj).A00).A00, obj3);
                if (cQLResultSet2 != null) {
                    sjy = new SJK(cQLResultSet2);
                }
                return ECF.A0x(sjy);
            case 87:
                C59098TiB c59098TiB = (C59098TiB) ((C56231Ryf) obj).A00;
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOIIJJOOOOOZZZZ(37, c59098TiB.A01, c59098TiB.A00, c59098TiB.A02, 0L, c59098TiB.A08, c59098TiB.A09, c59098TiB.A06, c59098TiB.A07, obj3, c59098TiB.A0B, c59098TiB.A0A, c59098TiB.A0D, c59098TiB.A0C);
                if (cQLResultSet3 != null) {
                    sjy = new C32253F8e(cQLResultSet3);
                }
                return ECF.A0x(sjy);
            case 88:
                C59018Tgp c59018Tgp = (C59018Tgp) ((C56231Ryf) obj).A00;
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOIJOZ(38, c59018Tgp.A00, c59018Tgp.A01, obj3, c59018Tgp.A05);
                if (cQLResultSet4 != null) {
                    sjy = new SJL(cQLResultSet4);
                }
                return ECF.A0x(sjy);
            case 89:
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOJO(43, ((C56245Ryu) ((C56231Ryf) obj).A00).A00, obj3);
                if (cQLResultSet5 != null) {
                    sjy = new SJN(cQLResultSet5);
                }
                return ECF.A0x(sjy);
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                C59027Tgy c59027Tgy = (C59027Tgy) ((C56231Ryf) obj).A00;
                return MailboxCommunityJNI.dispatchCqlOJJO(53, c59027Tgy.A00, c59027Tgy.A01, obj3);
            case 91:
                return MailboxCommunityJNI.dispatchDasmOJOOO(0, ((C59113TiQ) ((C56231Ryf) obj).A00).A00, null, null, obj3);
            case 92:
                C56267RzJ c56267RzJ = (C56267RzJ) ((C56231Ryf) obj).A00;
                return MailboxCommunityJNI.dispatchDasmOIJO(1, c56267RzJ.A00, c56267RzJ.A01, obj3);
            case 93:
                C59019Tgq c59019Tgq = (C59019Tgq) ((C56231Ryf) obj).A00;
                return MailboxCommunityJNI.dispatchDasmOIIJO(2, c59019Tgq.A01, c59019Tgq.A00, c59019Tgq.A02, obj3);
            case 94:
                C59068Thh c59068Thh2 = (C59068Thh) ((C56231Ryf) obj).A00;
                return MailboxCommunityJNI.dispatchDasmOJJOO(3, c59068Thh2.A00, c59068Thh2.A01, c59068Thh2.A06, obj3);
            case 95:
                C59088Ti1 c59088Ti1 = (C59088Ti1) ((C56231Ryf) obj).A00;
                return MailboxCommunityJNI.dispatchDasmOIJJJOZZZZ(7, c59088Ti1.A00, c59088Ti1.A03, c59088Ti1.A02, c59088Ti1.A01, obj3, c59088Ti1.A0A, c59088Ti1.A07, c59088Ti1.A09, c59088Ti1.A08);
            case 96:
                C59054ThT c59054ThT = (C59054ThT) ((C56231Ryf) obj).A00;
                return MailboxCommunityMessagingTrendingJNI.dispatchDasmOIIJJO(0, c59054ThT.A01, c59054ThT.A00, c59054ThT.A02, c59054ThT.A03, obj3);
            case 97:
                C59042ThH c59042ThH = (C59042ThH) ((C56231Ryf) obj).A00;
                return MailboxComposerJNI.dispatchCqlOIJOOOOOZ(0, 0, c59042ThH.A00, c59042ThH.A06, c59042ThH.A04, c59042ThH.A05, c59042ThH.A03, obj3, false);
            case 98:
            case 99:
            case 101:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
            case 122:
            case 124:
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
            case 126:
            case 129:
            default:
                return null;
            case 100:
                CQLResultSet cQLResultSet6 = (CQLResultSet) MailboxContactShareSettingsJNI.dispatchCqlOJO(0, ((C56245Ryu) ((C56231Ryf) obj).A00).A00, obj3);
                if (cQLResultSet6 != null) {
                    sjy = new SJ5(cQLResultSet6);
                }
                return ECF.A0x(sjy);
            case 102:
                return MailboxContactShareSettingsJNI.dispatchDasmOIO(1, ((C59032Th5) ((C56231Ryf) obj).A00).A00, obj3);
            case 103:
                return MailboxContactShareSettingsJNI.dispatchDasmOOZ(2, obj3, ((GxA) ((C56231Ryf) obj).A00).A04);
            case 105:
                C59013Tgk c59013Tgk = (C59013Tgk) ((C56231Ryf) obj).A00;
                return MailboxCoreJNI.dispatchDasmOIJOOO(1, 1, c59013Tgk.A00, c59013Tgk.A03, null, obj3);
            case 106:
                C56267RzJ c56267RzJ2 = (C56267RzJ) ((C56231Ryf) obj).A00;
                Object[] objArr = (Object[]) MailboxCoreJNI.dispatchDasmOIIJOOOOOOOOOOOZ(3, c56267RzJ2.A00, 1, c56267RzJ2.A01, null, null, null, null, c56267RzJ2.A03, null, null, null, null, null, obj3, false);
                Number number = (Number) objArr[0];
                Number number2 = (Number) objArr[1];
                C58357TBj c58357TBj = new C58357TBj();
                c58357TBj.A00 = number;
                c58357TBj.A01 = number2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c58357TBj;
            case 107:
                Th0 th0 = (Th0) ((C56231Ryf) obj).A00;
                return MailboxCoreJNI.dispatchDasmOIJOOO(1, 1, th0.A00, th0.A04, th0.A03, obj3);
            case 109:
                return MailboxCuckooJNI.dispatchDasmOO(1, obj3);
            case 110:
                return MailboxCuckooJNI.dispatchDasmOO(3, obj3);
            case 111:
                return MailboxCuckooJNI.dispatchDasmOO(4, obj3);
            case 112:
                C59063Thc c59063Thc = (C59063Thc) ((C56231Ryf) obj).A00;
                return MailboxCuckooJNI.dispatchDasmOIIOOOZ(7, c59063Thc.A01, c59063Thc.A00, c59063Thc.A06, c59063Thc.A05, obj3, c59063Thc.A07);
            case 113:
                return MailboxCuckooJNI.dispatchDasmOO(8, obj3);
            case 114:
                return MailboxCuckooJNI.dispatchDasmOOO(9, ((C59012Tgj) ((C56231Ryf) obj).A00).A01, obj3);
            case 115:
                sjy = MailboxCuckooJNI.dispatchCqlOO(5, obj3);
                return ECF.A0x(sjy);
            case 116:
                C59012Tgj c59012Tgj = (C59012Tgj) ((C56231Ryf) obj).A00;
                sjy = MailboxCuckooJNI.dispatchCqlOOOOO(6, c59012Tgj.A03, c59012Tgj.A01, obj2, obj3);
                return ECF.A0x(sjy);
            case 117:
                sjy = MailboxCutoverJNI.dispatchCqlOOO(8, ((S0Y) ((C56231Ryf) obj).A00).A02, obj3);
                return ECF.A0x(sjy);
            case 118:
                sjy = MailboxCutoverJNI.dispatchCqlOO(9, obj3);
                return ECF.A0x(sjy);
            case 119:
                C59034Th7 c59034Th7 = (C59034Th7) ((C56231Ryf) obj).A00;
                return MailboxCutoverJNI.dispatchCqlOJOOZ(10, c59034Th7.A00, c59034Th7.A03, obj3, c59034Th7.A04);
            case 121:
                sjy = MailboxCutoverJNI.dispatchCqlOJO(1, ((Rz1) ((C56231Ryf) obj).A00).A00, obj3);
                return ECF.A0x(sjy);
            case 123:
                sjy = MailboxCutoverJNI.dispatchCqlOJO(3, ((C59118TiV) ((C56231Ryf) obj).A00).A00, obj3);
                return ECF.A0x(sjy);
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                C59084Thx c59084Thx = (C59084Thx) ((C56231Ryf) obj).A00;
                return MailboxFilteredThreadsRangesJNI.dispatchDasmOIJOOOOOOOOOOZZ(1, c59084Thx.A00, c59084Thx.A01, c59084Thx.A07, c59084Thx.A05, c59084Thx.A04, c59084Thx.A06, c59084Thx.A09, c59084Thx.A08, null, null, null, obj3, true, false);
            case 128:
                C59020Tgr c59020Tgr = (C59020Tgr) ((C56231Ryf) obj).A00;
                return MailboxFilteredThreadsRangesJNI.dispatchDasmOIJOOO(2, c59020Tgr.A00, c59020Tgr.A01, c59020Tgr.A05, c59020Tgr.A04, obj3);
            case 130:
                C59044ThJ c59044ThJ = (C59044ThJ) ((C56231Ryf) obj).A00;
                CQLResultSet cQLResultSet7 = (CQLResultSet) MailboxFTSJNI.dispatchCqlOIJOOOOOOZZZ(2, 10, c59044ThJ.A00, "AdvancedCrypto", c59044ThJ.A04, c59044ThJ.A03, null, null, obj3, c59044ThJ.A06, false, c59044ThJ.A05);
                if (cQLResultSet7 != null) {
                    sjy = new SJT(cQLResultSet7);
                }
                return ECF.A0x(sjy);
            case 131:
                C59002TgZ c59002TgZ = (C59002TgZ) ((C56231Ryf) obj).A00;
                CQLResultSet cQLResultSet8 = (CQLResultSet) MailboxFTSJNI.dispatchCqlOIJOOOZ(3, c59002TgZ.A00, c59002TgZ.A01, "AdvancedCrypto", c59002TgZ.A04, obj3, false);
                if (cQLResultSet8 != null) {
                    sjy = new SJU(cQLResultSet8);
                }
                return ECF.A0x(sjy);
            case 132:
                C59007Tge c59007Tge = (C59007Tge) ((C56231Ryf) obj).A00;
                return MailboxGamesBotThreadJNI.dispatchDasmOJJO(0, c59007Tge.A00, c59007Tge.A01, obj3);
            case 133:
                C59119TiW c59119TiW = (C59119TiW) ((C56231Ryf) obj).A00;
                return MailboxGamesBotThreadJNI.dispatchDasmOIJO(1, c59119TiW.A00, c59119TiW.A01, obj3);
            case 134:
                Th4 th42 = (Th4) ((C56231Ryf) obj).A00;
                return MailboxGraphJNI.dispatchDasmOIJO(0, th42.A00, th42.A01, obj3);
            case 135:
                Th4 th43 = (Th4) ((C56231Ryf) obj).A00;
                return MailboxGraphJNI.dispatchDasmOIJO(1, th43.A00, th43.A01, obj3);
            case 136:
                Th4 th44 = (Th4) ((C56231Ryf) obj).A00;
                return MailboxGraphJNI.dispatchDasmOIJO(2, th44.A00, th44.A01, obj3);
            case 137:
                Th4 th45 = (Th4) ((C56231Ryf) obj).A00;
                return MailboxGraphJNI.dispatchDasmOIJO(3, th45.A00, th45.A01, obj3);
            case 138:
                Th4 th46 = (Th4) ((C56231Ryf) obj).A00;
                return MailboxGroupLinksJNI.dispatchDasmOIJO(5, th46.A00, th46.A01, obj3);
            case 139:
                C59104TiH c59104TiH = (C59104TiH) ((C56231Ryf) obj).A00;
                return MailboxHighlightsTabJNI.dispatchCqlOJJOOOOOOOOOOOOOOOOOOOOOOOOOOOOO(7, c59104TiH.A01, c59104TiH.A00, c59104TiH.A0G, c59104TiH.A09, c59104TiH.A0F, c59104TiH.A0H, c59104TiH.A0A, c59104TiH.A0B, c59104TiH.A0D, c59104TiH.A0C, c59104TiH.A06, c59104TiH.A05, null, null, null, null, null, null, c59104TiH.A0E, null, null, null, null, null, null, c59104TiH.A04, c59104TiH.A08, c59104TiH.A07, null, null, obj3);
            case 140:
                C59064Thd c59064Thd = (C59064Thd) ((C56231Ryf) obj).A00;
                return MailboxHighlightsTabJNI.dispatchCqlOJJOOOOO(0, c59064Thd.A01, c59064Thd.A00, c59064Thd.A06, c59064Thd.A04, c59064Thd.A05, c59064Thd.A07, obj3);
            case 141:
                return MailboxHighlightsTabJNI.dispatchDasmOOO(0, ((C59033Th6) ((C56231Ryf) obj).A00).A03, obj3);
            case 142:
                C59003Tga c59003Tga = (C59003Tga) ((C56231Ryf) obj).A00;
                sjy = MailboxInboxJNI.dispatchCqlOIIIO(1, c59003Tga.A02, c59003Tga.A01, c59003Tga.A00, obj3);
                return ECF.A0x(sjy);
            case 143:
                Th4 th47 = (Th4) ((C56231Ryf) obj).A00;
                sjy = MailboxInboxJNI.dispatchCqlOIJOO(2, th47.A00, th47.A01, th47.A04, obj3);
                return ECF.A0x(sjy);
            case 144:
                C59069Thi c59069Thi = (C59069Thi) ((C56231Ryf) obj).A00;
                sjy = MailboxInboxJNI.dispatchCqlOJOOOOO(3, c59069Thi.A00, c59069Thi.A06, c59069Thi.A03, c59069Thi.A02, c59069Thi.A05, obj3);
                return ECF.A0x(sjy);
            case 145:
                Object[] objArr2 = (Object[]) MailboxInThreadBannerJNI.dispatchDasmOJJO(4, ((Rz1) ((C56231Ryf) obj).A00).A00, 18L, obj3);
                return new C174018An((Boolean) objArr2[3], (Number) objArr2[0], (Number) objArr2[1]);
            case 146:
                CQLResultSet cQLResultSet9 = (CQLResultSet) MailboxInThreadBannerJNI.dispatchCqlOJO(0, ((S1P) ((C56231Ryf) obj).A00).A00, obj3);
                if (cQLResultSet9 != null) {
                    sjy = new SJV(cQLResultSet9);
                }
                return ECF.A0x(sjy);
            case 147:
                C59113TiQ c59113TiQ = (C59113TiQ) ((C56231Ryf) obj).A00;
                return MailboxInThreadBannerJNI.dispatchCqlOJOO(1, c59113TiQ.A00, c59113TiQ.A02, obj3);
            case 148:
                return MailboxInThreadBannerJNI.dispatchCqlOJO(2, ((Rz1) ((C56231Ryf) obj).A00).A00, obj3);
            case 149:
                CQLResultSet cQLResultSet10 = (CQLResultSet) MailboxInThreadBannerJNI.dispatchCqlOJJO(3, ((C59113TiQ) ((C56231Ryf) obj).A00).A00, 0L, obj3);
                if (cQLResultSet10 != null) {
                    sjy = new SJW(cQLResultSet10);
                }
                return ECF.A0x(sjy);
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return MailboxInThreadBannerJNI.dispatchCqlOJJOO(4, ((Rz1) ((C56231Ryf) obj).A00).A00, 18L, null, obj3);
            case 151:
                return MailboxInThreadBannerJNI.dispatchCqlOJJO(5, ((Rz1) ((C56231Ryf) obj).A00).A00, 18L, obj3);
            case 152:
                return MailboxInThreadBannerJNI.dispatchDasmOJO(0, ((Rz1) ((C56231Ryf) obj).A00).A00, obj3);
            case 153:
                return MailboxInThreadBannerJNI.dispatchDasmOJO(1, ((Rz1) ((C56231Ryf) obj).A00).A00, obj3);
            case 154:
                sjy = MailboxJewelNotificationJNI.dispatchCqlOOO(8, ((S0Y) ((C56231Ryf) obj).A00).A02, obj3);
                return ECF.A0x(sjy);
            case 155:
                sjy = MailboxJewelNotificationJNI.dispatchCqlOOO(9, ((S0Y) ((C56231Ryf) obj).A00).A02, obj3);
                return ECF.A0x(sjy);
            case 156:
                C59011Tgi c59011Tgi2 = (C59011Tgi) ((C56231Ryf) obj).A00;
                CQLResultSet cQLResultSet11 = (CQLResultSet) MailboxJewelNotificationJNI.dispatchCqlOJJO(10, c59011Tgi2.A01, c59011Tgi2.A00, obj3);
                if (cQLResultSet11 != null) {
                    sjy = new CCS(cQLResultSet11);
                }
                return ECF.A0x(sjy);
            case 157:
                C59045ThK c59045ThK = (C59045ThK) ((C56231Ryf) obj).A00;
                return MailboxJewelNotificationJNI.dispatchCqlOIJJOOZ(11, c59045ThK.A00, c59045ThK.A01, c59045ThK.A02, c59045ThK.A05, obj3, c59045ThK.A06);
            case 158:
                C59119TiW c59119TiW2 = (C59119TiW) ((C56231Ryf) obj).A00;
                CQLResultSet cQLResultSet12 = (CQLResultSet) MailboxJewelNotificationJNI.dispatchCqlOIJO(0, c59119TiW2.A00, c59119TiW2.A01, obj3);
                if (cQLResultSet12 != null) {
                    sjy = new SJX(cQLResultSet12);
                }
                return ECF.A0x(sjy);
            case 159:
                return MailboxJewelNotificationJNI.dispatchCqlOJO(2, ((C59118TiV) ((C56231Ryf) obj).A00).A00, obj3);
            case 160:
                C59011Tgi c59011Tgi3 = (C59011Tgi) ((C56231Ryf) obj).A00;
                sjy = MailboxJewelNotificationJNI.dispatchCqlOJJO(3, c59011Tgi3.A01, c59011Tgi3.A00, obj3);
                return ECF.A0x(sjy);
            case 161:
                return MailboxJewelNotificationJNI.dispatchCqlOJO(6, ((C59118TiV) ((C56231Ryf) obj).A00).A00, obj3);
            case 162:
                return MailboxJewelNotificationJNI.dispatchCqlOOO(7, ((C56253Rz5) ((C56231Ryf) obj).A00).A02, obj3);
            case 163:
                C59065The c59065The = (C59065The) ((C56231Ryf) obj).A00;
                return MailboxLocationSharingJNI.dispatchCqlOJJJJJOO(8, c59065The.A00, c59065The.A02, c59065The.A03, c59065The.A04, c59065The.A01, c59065The.A07, obj3);
            case 164:
                C59069Thi c59069Thi2 = (C59069Thi) ((C56231Ryf) obj).A00;
                return MailboxLocationSharingJNI.dispatchDasmOJOOOOO(0, c59069Thi2.A00, c59069Thi2.A04, c59069Thi2.A05, c59069Thi2.A06, c59069Thi2.A03, obj3);
            case 165:
                C59004Tgb c59004Tgb = (C59004Tgb) ((C56231Ryf) obj).A00;
                sjy = MailboxLocationSharingJNI.dispatchDasmODDOO(1, c59004Tgb.A00, c59004Tgb.A01, c59004Tgb.A04, obj3);
                return ECF.A0x(sjy);
            case 166:
                C59066Thf c59066Thf = (C59066Thf) ((C56231Ryf) obj).A00;
                sjy = MailboxLocationSharingJNI.dispatchDasmODDJJJJO(3, c59066Thf.A00, c59066Thf.A01, c59066Thf.A05, c59066Thf.A03, c59066Thf.A04, c59066Thf.A02, obj3);
                return ECF.A0x(sjy);
            case 167:
                C59021Tgs c59021Tgs = (C59021Tgs) ((C56231Ryf) obj).A00;
                return MailboxLocationSharingJNI.dispatchDasmODDJJO(5, c59021Tgs.A00, c59021Tgs.A01, c59021Tgs.A03, c59021Tgs.A02, obj3);
            case 168:
                CQLResultSet cQLResultSet13 = (CQLResultSet) MailboxLocationSharingJNI.dispatchCqlOJOZ(1, 0L, obj3, true);
                if (cQLResultSet13 != null) {
                    sjy = new C119565kM(cQLResultSet13);
                }
                return ECF.A0x(sjy);
            case 169:
                C59007Tge c59007Tge2 = (C59007Tge) ((C56231Ryf) obj).A00;
                CQLResultSet cQLResultSet14 = (CQLResultSet) MailboxLocationSharingJNI.dispatchCqlOJJO(2, c59007Tge2.A01, c59007Tge2.A00, obj3);
                if (cQLResultSet14 != null) {
                    sjy = new SJY(cQLResultSet14);
                }
                return ECF.A0x(sjy);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:403:0x067f  */
    @Override // com.facebook.msys.mca.MailboxFeature.DbConnectionResolutionCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object sj2;
        int i = this.f3254$t;
        switch (i) {
            case 0:
                return ECF.A0x(MailboxAdvancedCryptoTransportJNI.dispatchCqlOJO(9, ((Rz1) this.A00).A00, sqliteHolder));
            case 1:
                return new MailboxNullable(MailboxAdvancedCryptoTransportJNI.dispatchCqlOJO(10, ((Rz1) this.A00).A00, sqliteHolder));
            case 2:
                C59119TiW c59119TiW = (C59119TiW) this.A00;
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxAdvancedCryptoTransportJNI.dispatchCqlOIIJO(11, 3, c59119TiW.A00, c59119TiW.A01, sqliteHolder);
                sj2 = cQLResultSet != null ? new SJ2(cQLResultSet) : null;
                return new MailboxNullable(sj2);
            case 3:
                S1L s1l = (S1L) this.A00;
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxAdvancedCryptoTransportJNI.dispatchCqlOIIJO(12, 3, s1l.A00, s1l.A01, sqliteHolder);
                if (cQLResultSet2 != null) {
                    sj2 = new SJ3(cQLResultSet2);
                }
                return new MailboxNullable(sj2);
            case 4:
                return ECF.A0x(MailboxAdvancedCryptoTransportJNI.dispatchCqlOIJO(13, 3, ((C56245Ryu) this.A00).A00, sqliteHolder));
            case 5:
                return ECF.A0x(MailboxAdvancedCryptoTransportJNI.dispatchCqlOIJO(14, 3, ((C59118TiV) this.A00).A00, sqliteHolder));
            case 6:
                C59113TiQ c59113TiQ = (C59113TiQ) this.A00;
                return MailboxAdvancedCryptoTransportJNI.dispatchCqlOIJOO(15, 3, c59113TiQ.A00, c59113TiQ.A02, sqliteHolder);
            case 7:
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxAdvancedCryptoTransportJNI.dispatchCqlOJO(0, ((Rz1) this.A00).A00, sqliteHolder);
                if (cQLResultSet3 != null) {
                    sj2 = new SJ1(cQLResultSet3);
                }
                return new MailboxNullable(sj2);
            case 8:
                Object[] objArr = (Object[]) MailboxAdvancedCryptoTransportJNI.dispatchCqlOO(1, sqliteHolder);
                Boolean bool = (Boolean) objArr[0];
                Number number = (Number) objArr[1];
                C58352TBe c58352TBe = new C58352TBe();
                c58352TBe.A00 = bool;
                c58352TBe.A01 = number;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c58352TBe;
            case 9:
                return ECF.A0x(MailboxAdvancedCryptoTransportJNI.dispatchCqlOJO(7, ((C59118TiV) this.A00).A00, sqliteHolder));
            case 10:
                return ECF.A0x(MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchCqlOO(1, sqliteHolder));
            case 11:
                C59061Tha c59061Tha = (C59061Tha) this.A00;
                return MailboxAiLookupJNI.dispatchDasmOJJOOOOO(0, c59061Tha.A01, c59061Tha.A00, c59061Tha.A06, c59061Tha.A05, c59061Tha.A04, c59061Tha.A07, sqliteHolder);
            case 12:
                C59010Tgh c59010Tgh = (C59010Tgh) this.A00;
                return MailboxAttachmentsJNI.dispatchCqlOJOO(0, c59010Tgh.A00, c59010Tgh.A03, sqliteHolder);
            case 13:
                C59015Tgm c59015Tgm = (C59015Tgm) this.A00;
                return MailboxAttachmentsJNI.dispatchCqlOIJOOO(1, c59015Tgm.A00, c59015Tgm.A01, c59015Tgm.A05, c59015Tgm.A04, sqliteHolder);
            case 14:
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxAttachmentsJNI.dispatchCqlOIO(2, ((C59009Tgg) this.A00).A00, sqliteHolder);
                if (cQLResultSet4 != null) {
                    sj2 = new SJ9(cQLResultSet4);
                }
                return new MailboxNullable(sj2);
            case 15:
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxAttachmentsJNI.dispatchCqlOOO(6, ((S0X) this.A00).A02, sqliteHolder);
                if (cQLResultSet5 != null) {
                    sj2 = new SJA(cQLResultSet5);
                }
                return new MailboxNullable(sj2);
            case 16:
                CQLResultSet cQLResultSet6 = (CQLResultSet) MailboxAttachmentsJNI.dispatchCqlOJO(7, ((C59118TiV) this.A00).A00, sqliteHolder);
                if (cQLResultSet6 != null) {
                    sj2 = new C140406hb(cQLResultSet6);
                }
                return new MailboxNullable(sj2);
            case 17:
                C59114TiR c59114TiR = (C59114TiR) this.A00;
                CQLResultSet cQLResultSet7 = (CQLResultSet) MailboxAvatarArtifactoJNI.dispatchCqlOOOO(6, c59114TiR.A03, c59114TiR.A02, sqliteHolder);
                if (cQLResultSet7 != null) {
                    sj2 = new SJ4(cQLResultSet7);
                }
                return new MailboxNullable(sj2);
            case 18:
                C59016Tgn c59016Tgn = (C59016Tgn) this.A00;
                CQLResultSet cQLResultSet8 = (CQLResultSet) MailboxAvatarArtifactoJNI.dispatchCqlOIIOOOO(7, c59016Tgn.A00, 0, c59016Tgn.A03, c59016Tgn.A04, c59016Tgn.A05, sqliteHolder);
                if (cQLResultSet8 != null) {
                    sj2 = new C25756CBu(cQLResultSet8);
                }
                return new MailboxNullable(sj2);
            case 19:
                C59056ThV c59056ThV = (C59056ThV) this.A00;
                return ECF.A0x(MailboxAvatarArtifactoJNI.dispatchDasmOOOOO(0, c59056ThV.A05, c59056ThV.A03, c59056ThV.A04, sqliteHolder));
            case 20:
                C56323S0r c56323S0r = (C56323S0r) this.A00;
                return new MailboxNullable(MailboxAvatarArtifactoJNI.dispatchDasmOOOO(1, c56323S0r.A04, c56323S0r.A03, sqliteHolder));
            case 21:
                Th8 th8 = (Th8) this.A00;
                return ECF.A0x(MailboxAvatarArtifactoJNI.dispatchDasmOOOOO(3, C18M.A00(1627), th8.A04, th8.A03, sqliteHolder));
            case 22:
                C59013Tgk c59013Tgk = (C59013Tgk) this.A00;
                return MailboxBloksXMAJNI.dispatchDasmOJOO(0, c59013Tgk.A00, c59013Tgk.A03, sqliteHolder);
            case 23:
                CQLResultSet cQLResultSet9 = (CQLResultSet) MailboxBMOPBuyerViewFeatureCapabilitiesJNI.dispatchCqlOJO(0, ((Rz1) this.A00).A00, sqliteHolder);
                if (cQLResultSet9 != null) {
                    sj2 = new C25758CBw(cQLResultSet9);
                }
                return new MailboxNullable(sj2);
            case 24:
                return MailboxBMOPBuyerViewFeatureCapabilitiesJNI.dispatchDasmOJO(0, ((S1P) this.A00).A00, sqliteHolder);
            case 25:
                Th8 th82 = (Th8) this.A00;
                return MailboxBusinessInboxJNI.dispatchDasmOOOOO(0, th82.A04, th82.A03, th82.A02, sqliteHolder);
            case 26:
                S0K s0k = (S0K) this.A00;
                return MailboxBusinessInboxJNI.dispatchDasmOJOOOO(1, s0k.A00, s0k.A05, s0k.A04, s0k.A03, sqliteHolder);
            case 27:
                return MailboxBusinessInboxJNI.dispatchDasmOIJO(5, 0, ((C59118TiV) this.A00).A00, sqliteHolder);
            case 28:
                return MailboxBusinessInboxJNI.dispatchDasmOJO(8, ((C59118TiV) this.A00).A00, sqliteHolder);
            case 29:
                return MailboxBusinessInboxJNI.dispatchDasmOO(9, sqliteHolder);
            case 30:
                CQLResultSet cQLResultSet10 = (CQLResultSet) MailboxBusinessInboxJNI.dispatchCqlOJO(2, ((C59113TiQ) this.A00).A00, sqliteHolder);
                if (cQLResultSet10 != null) {
                    sj2 = new SJB(cQLResultSet10);
                }
                return new MailboxNullable(sj2);
            case 31:
                CQLResultSet cQLResultSet11 = (CQLResultSet) MailboxBusinessInboxJNI.dispatchCqlOO(6, sqliteHolder);
                if (cQLResultSet11 != null) {
                    sj2 = new SJC(cQLResultSet11);
                }
                return new MailboxNullable(sj2);
            case 32:
                C59011Tgi c59011Tgi = (C59011Tgi) this.A00;
                return MailboxBusinessRTCSettingsJNI.dispatchDasmOJJO(2, c59011Tgi.A00, c59011Tgi.A01, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C59115TiS c59115TiS = (C59115TiS) this.A00;
                CQLResultSet cQLResultSet12 = (CQLResultSet) MailboxCatchUpJNI.dispatchCqlOJJO(0, c59115TiS.A01, c59115TiS.A00, sqliteHolder);
                if (cQLResultSet12 != null) {
                    sj2 = new SJD(cQLResultSet12);
                }
                return new MailboxNullable(sj2);
            case 34:
                C59115TiS c59115TiS2 = (C59115TiS) this.A00;
                CQLResultSet cQLResultSet13 = (CQLResultSet) MailboxCatchUpJNI.dispatchCqlOIJJO(1, 100, c59115TiS2.A01, c59115TiS2.A00, sqliteHolder);
                if (cQLResultSet13 != null) {
                    sj2 = new SK7(cQLResultSet13);
                }
                return new MailboxNullable(sj2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C59115TiS c59115TiS3 = (C59115TiS) this.A00;
                CQLResultSet cQLResultSet14 = (CQLResultSet) MailboxCatchUpJNI.dispatchCqlOIJJO(2, 100, c59115TiS3.A01, c59115TiS3.A00, sqliteHolder);
                if (cQLResultSet14 != null) {
                    sj2 = new SK9(cQLResultSet14);
                }
                return new MailboxNullable(sj2);
            case 36:
                C59115TiS c59115TiS4 = (C59115TiS) this.A00;
                CQLResultSet cQLResultSet15 = (CQLResultSet) MailboxCatchUpJNI.dispatchCqlOJJO(3, c59115TiS4.A01, c59115TiS4.A00, sqliteHolder);
                if (cQLResultSet15 != null) {
                    sj2 = new SJE(cQLResultSet15);
                }
                return new MailboxNullable(sj2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C59115TiS c59115TiS5 = (C59115TiS) this.A00;
                CQLResultSet cQLResultSet16 = (CQLResultSet) MailboxCatchUpJNI.dispatchCqlOIJJO(4, 100, c59115TiS5.A01, c59115TiS5.A00, sqliteHolder);
                if (cQLResultSet16 != null) {
                    sj2 = new SK8(cQLResultSet16);
                }
                return new MailboxNullable(sj2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C59115TiS c59115TiS6 = (C59115TiS) this.A00;
                CQLResultSet cQLResultSet17 = (CQLResultSet) MailboxCatchUpJNI.dispatchCqlOIJJO(5, 100, c59115TiS6.A01, c59115TiS6.A00, sqliteHolder);
                if (cQLResultSet17 != null) {
                    sj2 = new SKA(cQLResultSet17);
                }
                return new MailboxNullable(sj2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C58994TgR c58994TgR = (C58994TgR) this.A00;
                CQLResultSet cQLResultSet18 = (CQLResultSet) MailboxClientNotificationsJNI.dispatchCqlOJOO(1, c58994TgR.A00, c58994TgR.A03, sqliteHolder);
                if (cQLResultSet18 != null) {
                    sj2 = new SJF(cQLResultSet18);
                }
                return new MailboxNullable(sj2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return ECF.A0x(MailboxClientNotificationsJNI.dispatchCqlOJO(3, 172800L, sqliteHolder));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C56241Ryq c56241Ryq = (C56241Ryq) this.A00;
                CQLResultSet cQLResultSet19 = (CQLResultSet) MailboxClientNotificationsJNI.dispatchCqlOOOOOZ(4, "main-app", c56241Ryq.A03, c56241Ryq.A01, sqliteHolder, false);
                if (cQLResultSet19 != null) {
                    sj2 = new C49T(cQLResultSet19);
                }
                return new MailboxNullable(sj2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                CQLResultSet cQLResultSet20 = (CQLResultSet) MailboxColorFilterSettingsJNI.dispatchCqlOJO(0, ((Rz1) this.A00).A00, sqliteHolder);
                if (cQLResultSet20 != null) {
                    sj2 = new C96964gS(cQLResultSet20);
                }
                return new MailboxNullable(sj2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C59116TiT c59116TiT = (C59116TiT) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJJO(8, c59116TiT.A00, c59116TiT.A01, sqliteHolder);
            case 44:
                C59116TiT c59116TiT2 = (C59116TiT) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIJJO(9, 1, c59116TiT2.A00, c59116TiT2.A01, sqliteHolder);
            case 45:
                C59053ThS c59053ThS = (C59053ThS) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIJOO(10, c59053ThS.A00, c59053ThS.A01, c59053ThS.A05, sqliteHolder);
            case 46:
                C59085Thy c59085Thy = (C59085Thy) this.A00;
                return ECF.A0x(MailboxCommunityJNI.dispatchDasmOJOOOOOOOOOOOOOOZ(16, c59085Thy.A00, c59085Thy.A07, "", c59085Thy.A04, c59085Thy.A05, c59085Thy.A08, c59085Thy.A0A, null, c59085Thy.A06, c59085Thy.A09, c59085Thy.A03, null, null, null, sqliteHolder, false));
            case 47:
                C59086Thz c59086Thz = (C59086Thz) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOOOOOOOOOO(17, c59086Thz.A00, c59086Thz.A09, c59086Thz.A06, c59086Thz.A07, c59086Thz.A0A, c59086Thz.A03, c59086Thz.A05, c59086Thz.A08, null, c59086Thz.A04, sqliteHolder);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C59095Ti8 c59095Ti8 = (C59095Ti8) this.A00;
                return ECF.A0x(MailboxCommunityJNI.dispatchDasmOOOOOOOOOOOOOO(20, c59095Ti8.A08, c59095Ti8.A07, null, c59095Ti8.A06, c59095Ti8.A0B, c59095Ti8.A0A, c59095Ti8.A09, c59095Ti8.A03, c59095Ti8.A05, c59095Ti8.A04, c59095Ti8.A0C, c59095Ti8.A02, sqliteHolder));
            case 49:
                return MailboxCommunityJNI.dispatchDasmOJO(21, ((C56245Ryu) this.A00).A00, sqliteHolder);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return MailboxCommunityJNI.dispatchDasmOJO(22, ((C56245Ryu) this.A00).A00, sqliteHolder);
            case 51:
                return MailboxCommunityJNI.dispatchDasmOJO(23, ((C56245Ryu) this.A00).A00, sqliteHolder);
            case 52:
                C59027Tgy c59027Tgy = (C59027Tgy) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJJO(27, c59027Tgy.A00, c59027Tgy.A01, sqliteHolder);
            case 53:
                return MailboxCommunityJNI.dispatchDasmOJO(31, ((S1Q) this.A00).A00, sqliteHolder);
            case 54:
                return MailboxCommunityJNI.dispatchDasmOJO(32, ((C59113TiQ) this.A00).A00, sqliteHolder);
            case 55:
                return MailboxCommunityJNI.dispatchDasmOJO(33, ((C59118TiV) this.A00).A00, sqliteHolder);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                S1L s1l2 = (S1L) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIJOO(36, s1l2.A00, s1l2.A01, null, sqliteHolder);
            case 57:
                C58999TgW c58999TgW = (C58999TgW) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJJJO(38, c58999TgW.A00, c58999TgW.A02, c58999TgW.A01, sqliteHolder);
            case 58:
                C59039ThE c59039ThE = (C59039ThE) this.A00;
                return ECF.A0x(MailboxCommunityJNI.dispatchDasmOIJJOOO(39, c59039ThE.A00, c59039ThE.A01, c59039ThE.A02, c59039ThE.A06, null, sqliteHolder));
            case 59:
                C59000TgX c59000TgX = (C59000TgX) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJJOO(43, c59000TgX.A01, c59000TgX.A00, c59000TgX.A04, sqliteHolder);
            case 60:
                C59097TiA c59097TiA = (C59097TiA) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIJJOOOOOOOOOOZ(47, c59097TiA.A00, c59097TiA.A01, 0L, c59097TiA.A0B, c59097TiA.A05, c59097TiA.A09, c59097TiA.A08, c59097TiA.A07, c59097TiA.A0A, c59097TiA.A0C, c59097TiA.A06, null, sqliteHolder, c59097TiA.A0D);
            case 61:
                return MailboxCommunityJNI.dispatchDasmOJO(48, ((C59113TiQ) this.A00).A00, sqliteHolder);
            case 62:
                C59116TiT c59116TiT3 = (C59116TiT) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJJO(54, c59116TiT3.A00, c59116TiT3.A01, sqliteHolder);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return MailboxCommunityJNI.dispatchDasmOJO(60, ((C59113TiQ) this.A00).A00, sqliteHolder);
            case 64:
                C59034Th7 c59034Th7 = (C59034Th7) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOOZ(63, c59034Th7.A00, c59034Th7.A03, sqliteHolder, c59034Th7.A04);
            case 65:
                C59087Ti0 c59087Ti0 = (C59087Ti0) this.A00;
                return MailboxCommunityJNI.dispatchDasmOOOOOOOOO(64, c59087Ti0.A05, c59087Ti0.A07, c59087Ti0.A06, c59087Ti0.A08, c59087Ti0.A04, c59087Ti0.A0A, c59087Ti0.A09, sqliteHolder);
            case 66:
                C58995TgS c58995TgS = (C58995TgS) this.A00;
                return ECF.A0x(MailboxCommunityJNI.dispatchDasmOJJO(66, c58995TgS.A00, c58995TgS.A01, sqliteHolder));
            case 67:
                return MailboxCommunityJNI.dispatchDasmOJO(73, ((C56245Ryu) this.A00).A00, sqliteHolder);
            case 68:
                C59077Thq c59077Thq = (C59077Thq) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIJJOOOOO(76, c59077Thq.A00, c59077Thq.A01, c59077Thq.A02, c59077Thq.A06, c59077Thq.A05, c59077Thq.A07, c59077Thq.A08, sqliteHolder);
            case 69:
                C59001TgY c59001TgY = (C59001TgY) this.A00;
                return MailboxCommunityJNI.dispatchDasmOOOOO(78, c59001TgY.A03, c59001TgY.A04, c59001TgY.A02, sqliteHolder);
            case 70:
                C59054ThT c59054ThT = (C59054ThT) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIIJJO(82, c59054ThT.A01, c59054ThT.A00, c59054ThT.A02, c59054ThT.A03, sqliteHolder);
            case 71:
                S1Q s1q = (S1Q) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOO(83, s1q.A00, s1q.A03, sqliteHolder);
            case 72:
                C59055ThU c59055ThU = (C59055ThU) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIJOOO(84, c59055ThU.A00, c59055ThU.A01, null, c59055ThU.A05, sqliteHolder);
            case 73:
                return MailboxCommunityJNI.dispatchDasmOJOOO(87, ((C59113TiQ) this.A00).A00, null, null, sqliteHolder);
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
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
            case 100:
            case 102:
            case 103:
            case 105:
            case 106:
            case 107:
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
            case 119:
            case 121:
            case 123:
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
            case 128:
            default:
                return A01(i, this, mailbox, sqliteHolder);
            case 98:
                CQLResultSet cQLResultSet21 = (CQLResultSet) MailboxComposerMenuJNI.dispatchCqlOJO(0, ((C56245Ryu) this.A00).A00, sqliteHolder);
                if (cQLResultSet21 != null) {
                    sj2 = new C77833jU(cQLResultSet21);
                }
                return new MailboxNullable(sj2);
            case 99:
                CQLResultSet cQLResultSet22 = (CQLResultSet) MailboxComposerMenuJNI.dispatchCqlOJO(1, ((C56245Ryu) this.A00).A00, sqliteHolder);
                if (cQLResultSet22 != null) {
                    sj2 = new C77033hs(cQLResultSet22);
                }
                return new MailboxNullable(sj2);
            case 101:
                return MailboxContactShareSettingsJNI.dispatchDasmOO(0, sqliteHolder);
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                S1U s1u = (S1U) this.A00;
                return MailboxCopresenceJNI.dispatchDasmOIIJO(0, s1u.A01, s1u.A00, s1u.A02, sqliteHolder);
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                S1Q s1q2 = (S1Q) this.A00;
                return MailboxCoreJNI.dispatchDasmOIJOOO(4, 1, s1q2.A00, s1q2.A02, null, sqliteHolder);
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                return new MailboxNullable(MailboxCutoverJNI.dispatchCqlOJOOZ(11, ((Rz1) this.A00).A00, null, sqliteHolder, false));
            case 122:
                return new MailboxNullable(MailboxCutoverJNI.dispatchCqlOJO(2, ((Rz1) this.A00).A00, sqliteHolder));
            case 124:
                return new MailboxNullable(MailboxCutoverJNI.dispatchCqlOJO(7, ((Rz1) this.A00).A00, sqliteHolder));
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                CQLResultSet cQLResultSet23 = (CQLResultSet) MailboxFeatureLimitsJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet23 != null) {
                    sj2 = new C123675s0(cQLResultSet23);
                }
                return new MailboxNullable(sj2);
            case 126:
                CQLResultSet cQLResultSet24 = (CQLResultSet) MailboxFeatureLimitsJNI.dispatchCqlOO(1, sqliteHolder);
                if (cQLResultSet24 != null) {
                    sj2 = new SJS(cQLResultSet24);
                }
                return new MailboxNullable(sj2);
            case 129:
                C56241Ryq c56241Ryq2 = (C56241Ryq) this.A00;
                CQLResultSet cQLResultSet25 = (CQLResultSet) MailboxFriendsTabJNI.dispatchCqlOIOOO(0, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, c56241Ryq2.A02, c56241Ryq2.A01, sqliteHolder);
                if (cQLResultSet25 != null) {
                    sj2 = new C54902cY(cQLResultSet25);
                }
                return new MailboxNullable(sj2);
        }
    }
}
