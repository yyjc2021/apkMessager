package p000X;

import com.facebook.avatarartifacto.mca.MailboxAvatarArtifactoJNI;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.communitymessagingtrending.mca.MailboxCommunityMessagingTrendingJNI;
import com.facebook.cuckoo.mca.MailboxCuckooJNI;
import com.facebook.cutover.mca.MailboxCutoverJNI;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.events.mca.MailboxEventsJNI;
import com.facebook.gif.mca.MailboxGIFJNI;
import com.facebook.globaldeletesettings.mca.MailboxGlobalDeleteSettingsJNI;
import com.facebook.highlightstab.mca.MailboxHighlightsTabJNI;
import com.facebook.inthreadadcontextbanner.mca.MailboxInThreadAdContextBannerJNI;
import com.facebook.inthreadbanner.mca.MailboxInThreadBannerJNI;
import com.facebook.jewelnotification.mca.MailboxJewelNotificationJNI;
import com.facebook.memberrequests.mca.MailboxMemberRequestsJNI;
import com.facebook.messagerequest.mca.MailboxMessageRequestJNI;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messagingadsattributionv2.mca.MailboxMessagingAdsAttributionV2JNI;
import com.facebook.messengerleadintent.mca.MailboxMessengerLeadIntentJNI;
import com.facebook.messengerpsi.mca.MailboxMessengerPSIJNI;
import com.facebook.messengersafetyinterventionplatform.mca.MailboxMessengerSafetyInterventionPlatformJNI;
import com.facebook.minospushnotification.mca.MailboxMinosPushNotificationJNI;
import com.facebook.msgpinnedmessages.mca.MailboxMSGPinnedMessagesJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.ondevicenudity.mca.MailboxOnDeviceNudityJNI;
import com.facebook.orcaslim.mca.MailboxOrcaSlimJNI;
import com.facebook.p099qp.mca.MailboxQPJNI;
import com.facebook.parentthreadutil.mca.MailboxParentThreadUtilJNI;
import com.facebook.payments.mca.MailboxPaymentsJNI;
import com.facebook.professionalmode.mca.MailboxProfessionalModeJNI;
import com.facebook.publicchats.mca.MailboxPublicChatsJNI;
import com.facebook.reactionv2.mca.MailboxReactionV2JNI;
import com.facebook.search.mca.MailboxSearchJNI;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.sticker.mca.MailboxStickerJNI;
import com.facebook.stickerpicker.mca.MailboxStickerPickerJNI;
import com.facebook.tam.mca.MailboxTamJNI;
import com.facebook.threadactionsystem.mca.MailboxThreadActionSystemJNI;
import com.facebook.usercontrols.mca.MailboxUserControlsJNI;
import com.mapbox.mapboxsdk.C0424R;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L7S implements MailboxFeature.DbConnectionResolutionCallback {

    /* renamed from: $t */
    public final int f2634$t;
    public final Object A00;

    public L7S(Object obj, int i) {
        this.f2634$t = i;
        this.A00 = obj;
    }

    public static L7S A00(Object obj, int i) {
        return new L7S(obj, i);
    }

    public static Object A01(Object obj, L7S l7s, int i) {
        int i2;
        Object objDispatchCqlOO;
        int i3;
        Object objDispatchCqlOJO;
        Object obj2 = l7s.A00;
        switch (i) {
            case 71:
                i2 = ((EDH) obj2).A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOO = MailboxTamJNI.dispatchCqlOO(9, obj);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOO;
            case 72:
                NsG nsG = (NsG) obj2;
                i3 = nsG.A00;
                AbstractC1070851f.A03(i3);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJO(11, nsG.A01, obj);
                AbstractC1070851f.A02(i3);
                return new MailboxNullable(objDispatchCqlOJO);
            case 73:
                NsL nsL = (NsL) obj2;
                i3 = nsL.A02;
                AbstractC1070851f.A03(i3);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOIIJO(34, nsL.A00, nsL.A01, nsL.A03, obj);
                AbstractC1070851f.A02(i3);
                return new MailboxNullable(objDispatchCqlOJO);
            case 74:
                i2 = ((C44875L9p) obj2).A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOO = MailboxTamJNI.dispatchCqlOO(57, obj);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOO;
            case 75:
                NsG nsG2 = (NsG) obj2;
                i2 = nsG2.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOO = MailboxTamJNI.dispatchCqlOJO(68, nsG2.A01, obj);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOO;
            case 76:
                NsN nsN = (NsN) obj2;
                int i4 = nsN.A00;
                AbstractC1070851f.A03(i4);
                Object[] objArr = (Object[]) MailboxTamJNI.dispatchCqlOJOOOO(83, nsN.A01, nsN.A04, null, nsN.A05, obj);
                String str = (String) objArr[0];
                Boolean bool = (Boolean) objArr[1];
                AbstractC1070851f.A02(i4);
                C47984MrZ c47984MrZ = new C47984MrZ();
                c47984MrZ.A01 = str;
                c47984MrZ.A00 = bool;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c47984MrZ;
            case 77:
                Ns1 ns1 = (Ns1) obj2;
                i2 = ns1.A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOO = MailboxTamJNI.dispatchCqlOOZ(87, obj, ns1.A03);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOO;
            case 78:
                i2 = ((EDH) obj2).A00;
                AbstractC1070851f.A03(i2);
                objDispatchCqlOO = MailboxTamJNI.dispatchCqlOJO(88, 60000L, obj);
                AbstractC1070851f.A02(i2);
                return objDispatchCqlOO;
            case 79:
                return MailboxThreadActionSystemJNI.dispatchDasmOJO(0, ((LBQ) obj2).A00, obj);
            case 80:
                NsK nsK = (NsK) obj2;
                return MailboxThreadActionSystemJNI.dispatchDasmOJJJOO(1, nsK.A00, nsK.A02, nsK.A01, nsK.A05, obj);
            case 81:
                NsG nsG3 = (NsG) obj2;
                objDispatchCqlOJO = MailboxUserControlsJNI.dispatchCqlOIJO(0, nsG3.A00, nsG3.A01, obj);
                return new MailboxNullable(objDispatchCqlOJO);
            default:
                NsG nsG4 = (NsG) obj2;
                return MailboxUserControlsJNI.dispatchDasmOIJO(0, nsG4.A00, nsG4.A01, obj);
        }
    }

    public static Object A02(Object obj, Object obj2) {
        Ns8 ns8 = (Ns8) ((L7S) obj).A00;
        CQLResultSet cQLResultSet = (CQLResultSet) MailboxOrcaSlimJNI.dispatchCqlOIIOOOOOOZZZZZZZZZZZZZZZZZZZZZZZZZZ(0, 0, 20, ns8.A03, null, null, null, null, obj2, true, false, true, false, false, false, true, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
        CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxOrcaSlimJNI.dispatchCqlOOO(1, ns8.A01, obj2);
        C2JS c2js = cQLResultSet != null ? new C2JS(cQLResultSet) : null;
        C46282Lva c46282Lva = cQLResultSet2 != null ? new C46282Lva(cQLResultSet2) : null;
        C47939Mqq c47939Mqq = new C47939Mqq();
        c47939Mqq.A01 = c2js;
        c47939Mqq.A00 = c46282Lva;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c47939Mqq;
    }

    /* JADX WARN: Removed duplicated region for block: B:336:0x0519  */
    @Override // com.facebook.msys.mca.MailboxFeature.DbConnectionResolutionCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object objDispatchDasmOJO;
        int i = this.f2634$t;
        switch (i) {
            case 0:
                objDispatchDasmOJO = MailboxAvatarArtifactoJNI.dispatchDasmOJO(2, ((Ns6) this.A00).A00, sqliteHolder);
                return new MailboxNullable(objDispatchDasmOJO);
            case 1:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxAvatarArtifactoJNI.dispatchCqlOJO(0, ((LBQ) this.A00).A00, sqliteHolder);
                objDispatchDasmOJO = cQLResultSet != null ? new C46272LvO(cQLResultSet) : null;
                return new MailboxNullable(objDispatchDasmOJO);
            case 2:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxAvatarArtifactoJNI.dispatchCqlOOO(1, ((L7O) this.A00).A02, sqliteHolder);
                if (cQLResultSet2 != null) {
                    objDispatchDasmOJO = new C46269LvL(cQLResultSet2);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 3:
                Ns7 ns7 = (Ns7) this.A00;
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxAvatarArtifactoJNI.dispatchCqlOJOO(3, ns7.A00, ns7.A03, sqliteHolder);
                if (cQLResultSet3 != null) {
                    objDispatchDasmOJO = new C46270LvM(cQLResultSet3);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 4:
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxAvatarArtifactoJNI.dispatchCqlOJO(5, ((LBQ) this.A00).A00, sqliteHolder);
                if (cQLResultSet4 != null) {
                    objDispatchDasmOJO = new C46271LvN(cQLResultSet4);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 5:
                Ns7 ns72 = (Ns7) this.A00;
                return MailboxCommunityJNI.dispatchDasmOJOO(29, ns72.A00, ns72.A03, sqliteHolder);
            case 6:
                NsD nsD = (NsD) this.A00;
                return MailboxCommunityJNI.dispatchDasmOIJOO(113, nsD.A00, nsD.A01, nsD.A04, sqliteHolder);
            case 7:
                Ns8 ns8 = (Ns8) this.A00;
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxCommunityJNI.dispatchCqlOOOO(47, ns8.A02, ns8.A03, sqliteHolder);
                if (cQLResultSet5 != null) {
                    objDispatchDasmOJO = new C46274LvQ(cQLResultSet5);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 8:
                NsS nsS = (NsS) this.A00;
                CQLResultSet cQLResultSet6 = (CQLResultSet) MailboxCommunityMessagingTrendingJNI.dispatchCqlOIIIOZZ(1, nsS.A01, nsS.A02, nsS.A00, sqliteHolder, nsS.A05, nsS.A06);
                if (cQLResultSet6 != null) {
                    objDispatchDasmOJO = new C46275LvR(cQLResultSet6);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 9:
                return MailboxCuckooJNI.dispatchDasmOOO(0, ((Ns8) this.A00).A03, sqliteHolder);
            case 10:
                NsM nsM = (NsM) this.A00;
                return MailboxCuckooJNI.dispatchDasmOIOOO(5, nsM.A00, nsM.A05, nsM.A02, sqliteHolder);
            case 11:
                objDispatchDasmOJO = MailboxCutoverJNI.dispatchCqlOJO(6, ((LBQ) this.A00).A00, sqliteHolder);
                return new MailboxNullable(objDispatchDasmOJO);
            case 12:
                CQLResultSet cQLResultSet7 = (CQLResultSet) MailboxEventsJNI.dispatchCqlOJO(0, ((LBQ) this.A00).A00, sqliteHolder);
                if (cQLResultSet7 != null) {
                    objDispatchDasmOJO = new C46276LvS(cQLResultSet7);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 13:
                CQLResultSet cQLResultSet8 = (CQLResultSet) MailboxGIFJNI.dispatchCqlOOO(0, ((C49638Nry) this.A00).A02, sqliteHolder);
                if (cQLResultSet8 != null) {
                    objDispatchDasmOJO = new LvT(cQLResultSet8);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 14:
                CQLResultSet cQLResultSet9 = (CQLResultSet) MailboxGIFJNI.dispatchCqlOOO(3, ((L7O) this.A00).A02, sqliteHolder);
                if (cQLResultSet9 != null) {
                    objDispatchDasmOJO = new C46277LvU(cQLResultSet9);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 15:
                Ns4 ns4 = (Ns4) this.A00;
                objDispatchDasmOJO = MailboxGIFJNI.dispatchDasmOIOOO(1, 3, ns4.A03, ns4.A02, sqliteHolder);
                return new MailboxNullable(objDispatchDasmOJO);
            case 16:
                return MailboxGlobalDeleteSettingsJNI.dispatchCqlOO(0, sqliteHolder);
            case 17:
                return MailboxGlobalDeleteSettingsJNI.dispatchCqlOO(1, sqliteHolder);
            case 18:
                Ns7 ns73 = (Ns7) this.A00;
                CQLResultSet cQLResultSet10 = (CQLResultSet) MailboxHighlightsTabJNI.dispatchCqlOJOO(6, ns73.A00, ns73.A03, sqliteHolder);
                if (cQLResultSet10 != null) {
                    objDispatchDasmOJO = new C46278LvV(cQLResultSet10);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 19:
                return MailboxHighlightsTabJNI.dispatchCqlOOO(8, ((L7O) this.A00).A02, sqliteHolder);
            case 20:
                return MailboxInThreadAdContextBannerJNI.dispatchDasmOJO(0, ((LBQ) this.A00).A00, sqliteHolder);
            case 21:
                return MailboxInThreadAdContextBannerJNI.dispatchDasmOJO(3, ((LBQ) this.A00).A00, sqliteHolder);
            case 22:
                Ns5 ns5 = (Ns5) this.A00;
                return MailboxInThreadBannerJNI.dispatchDasmOJJOZ(2, ns5.A00, ns5.A01, sqliteHolder, false);
            case 23:
                return MailboxInThreadBannerJNI.dispatchDasmOJO(3, ((LA5) this.A00).A00, sqliteHolder);
            case 24:
                CQLResultSet cQLResultSet11 = (CQLResultSet) MailboxJewelNotificationJNI.dispatchCqlOO(5, sqliteHolder);
                if (cQLResultSet11 != null) {
                    objDispatchDasmOJO = new C46279LvW(cQLResultSet11);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 25:
                objDispatchDasmOJO = MailboxMemberRequestsJNI.dispatchCqlOOO(2, ((C49639Nrz) this.A00).A02, sqliteHolder);
                return new MailboxNullable(objDispatchDasmOJO);
            case 26:
                CQLResultSet cQLResultSet12 = (CQLResultSet) MailboxMemberRequestsJNI.dispatchCqlOOO(3, ((C44867L9g) this.A00).A02, sqliteHolder);
                if (cQLResultSet12 != null) {
                    objDispatchDasmOJO = new C140426hd(cQLResultSet12);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 27:
                return MailboxMessageRequestJNI.dispatchDasmOIO(1, ((EDH) this.A00).A00, sqliteHolder);
            case 28:
                CQLResultSet cQLResultSet13 = (CQLResultSet) MailboxMessagingAdsAttributionV2JNI.dispatchCqlOJO(0, ((LBQ) this.A00).A00, sqliteHolder);
                if (cQLResultSet13 != null) {
                    objDispatchDasmOJO = new LvZ(cQLResultSet13);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 29:
                CQLResultSet cQLResultSet14 = (CQLResultSet) MailboxMessengerLeadIntentJNI.dispatchCqlOJO(0, ((LBQ) this.A00).A00, sqliteHolder);
                if (cQLResultSet14 != null) {
                    objDispatchDasmOJO = new C46280LvX(cQLResultSet14);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 30:
                CQLResultSet cQLResultSet15 = (CQLResultSet) MailboxMessengerLeadIntentJNI.dispatchCqlOJO(1, ((LBQ) this.A00).A00, sqliteHolder);
                if (cQLResultSet15 != null) {
                    objDispatchDasmOJO = new C46281LvY(cQLResultSet15);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 31:
                CQLResultSet cQLResultSet16 = (CQLResultSet) MailboxMessengerPSIJNI.dispatchCqlOO(8, sqliteHolder);
                if (cQLResultSet16 != null) {
                    objDispatchDasmOJO = new C46284Lvc(cQLResultSet16);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 32:
                CQLResultSet cQLResultSet17 = (CQLResultSet) MailboxMessengerPSIJNI.dispatchCqlOO(11, sqliteHolder);
                if (cQLResultSet17 != null) {
                    objDispatchDasmOJO = new C46285Lvd(cQLResultSet17);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                objDispatchDasmOJO = MailboxMessengerPSIJNI.dispatchCqlOJO(1, ((LBQ) this.A00).A00, sqliteHolder);
                return new MailboxNullable(objDispatchDasmOJO);
            case 34:
                Ns5 ns52 = (Ns5) this.A00;
                objDispatchDasmOJO = MailboxMessengerPSIJNI.dispatchCqlOJJO(2, ns52.A01, ns52.A00, sqliteHolder);
                return new MailboxNullable(objDispatchDasmOJO);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                objDispatchDasmOJO = MailboxMessengerPSIJNI.dispatchCqlOJO(3, ((LBQ) this.A00).A00, sqliteHolder);
                return new MailboxNullable(objDispatchDasmOJO);
            case 36:
                Ns5 ns53 = (Ns5) this.A00;
                objDispatchDasmOJO = MailboxMessengerPSIJNI.dispatchCqlOJJO(4, ns53.A01, ns53.A00, sqliteHolder);
                return new MailboxNullable(objDispatchDasmOJO);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                objDispatchDasmOJO = MailboxMessengerPSIJNI.dispatchCqlOOO(6, ((L7O) this.A00).A02, sqliteHolder);
                return new MailboxNullable(objDispatchDasmOJO);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                NsF nsF = (NsF) this.A00;
                return MailboxMessengerSafetyInterventionPlatformJNI.dispatchCqlOOOOO(4, nsF.A04, nsF.A02, nsF.A03, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Ns6 ns6 = (Ns6) this.A00;
                objDispatchDasmOJO = MailboxMinosPushNotificationJNI.dispatchCqlOJOO(0, ns6.A00, ns6.A03, sqliteHolder);
                return new MailboxNullable(objDispatchDasmOJO);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                NsU nsU = (NsU) this.A00;
                return MailboxMSGPinnedMessagesJNI.dispatchDasmOIJJOO(1, nsU.A00, nsU.A02, nsU.A01, nsU.A06, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                NsN nsN = (NsN) this.A00;
                return MailboxOnDeviceNudityJNI.dispatchCqlOIJOOOZ(1, nsN.A00, nsN.A01, nsN.A05, nsN.A04, sqliteHolder, true);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A02(this, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return MailboxParentThreadUtilJNI.dispatchCqlOIOZ(0, ((EDH) this.A00).A00, sqliteHolder, true);
            case 44:
                CQLResultSet cQLResultSet18 = (CQLResultSet) MailboxPaymentsJNI.dispatchCqlOOO(0, ((L7O) this.A00).A02, sqliteHolder);
                if (cQLResultSet18 != null) {
                    objDispatchDasmOJO = new C46283Lvb(cQLResultSet18);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 45:
                CQLResultSet cQLResultSet19 = (CQLResultSet) MailboxProfessionalModeJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet19 != null) {
                    objDispatchDasmOJO = new C101764p7(cQLResultSet19);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 46:
                return MailboxPublicChatsJNI.dispatchDasmOJO(3, ((LBQ) this.A00).A00, sqliteHolder);
            case 47:
                NsU nsU2 = (NsU) this.A00;
                return MailboxQPJNI.dispatchCqlOIJJOO(8, nsU2.A00, nsU2.A02, nsU2.A01, nsU2.A06, sqliteHolder);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                NsL nsL = (NsL) this.A00;
                return MailboxQPJNI.dispatchDasmOIIIJO(0, nsL.A01, nsL.A02, nsL.A00, nsL.A03, sqliteHolder);
            case 49:
                CQLResultSet cQLResultSet20 = (CQLResultSet) MailboxQPJNI.dispatchCqlOOO(2, ((C49638Nry) this.A00).A02, sqliteHolder);
                if (cQLResultSet20 != null) {
                    objDispatchDasmOJO = new C46286Lve(cQLResultSet20);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                CQLResultSet cQLResultSet21 = (CQLResultSet) MailboxQPJNI.dispatchCqlOOO(5, ((L71) this.A00).A02, sqliteHolder);
                if (cQLResultSet21 != null) {
                    objDispatchDasmOJO = new C46287Lvf(cQLResultSet21);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 51:
                C59071Thk c59071Thk = (C59071Thk) this.A00;
                return MailboxReactionV2JNI.dispatchDasmOJOOOO(2, c59071Thk.A00, c59071Thk.A05, c59071Thk.A03, c59071Thk.A06, sqliteHolder);
            case 52:
                C49649Nsj c49649Nsj = (C49649Nsj) this.A00;
                return MailboxReactionV2JNI.dispatchDasmOIJJJJJOOOOOZ(3, c49649Nsj.A00, c49649Nsj.A01, c49649Nsj.A05, c49649Nsj.A03, c49649Nsj.A04, c49649Nsj.A02, c49649Nsj.A0A, null, c49649Nsj.A0B, c49649Nsj.A09, sqliteHolder, c49649Nsj.A0C);
            case 53:
                C49640Nsa c49640Nsa = (C49640Nsa) this.A00;
                return MailboxReactionV2JNI.dispatchDasmOIJJJJOOO(4, c49640Nsa.A00, c49640Nsa.A04, c49640Nsa.A03, c49640Nsa.A02, c49640Nsa.A01, c49640Nsa.A07, c49640Nsa.A08, sqliteHolder);
            case 54:
                CQLResultSet cQLResultSet22 = (CQLResultSet) MailboxReactionV2JNI.dispatchCqlOOO(0, ((L7O) this.A00).A02, sqliteHolder);
                if (cQLResultSet22 != null) {
                    objDispatchDasmOJO = new C46288Lvg(cQLResultSet22);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 55:
                Ns7 ns74 = (Ns7) this.A00;
                CQLResultSet cQLResultSet23 = (CQLResultSet) MailboxReactionV2JNI.dispatchCqlOJOO(1, ns74.A00, ns74.A03, sqliteHolder);
                if (cQLResultSet23 != null) {
                    objDispatchDasmOJO = new C46289Lvh(cQLResultSet23);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                Ns8 ns82 = (Ns8) this.A00;
                CQLResultSet cQLResultSet24 = (CQLResultSet) MailboxReactionV2JNI.dispatchCqlOOOO(3, ns82.A03, ns82.A02, sqliteHolder);
                if (cQLResultSet24 != null) {
                    objDispatchDasmOJO = new C46290Lvi(cQLResultSet24);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 57:
                CQLResultSet cQLResultSet25 = (CQLResultSet) MailboxReactionV2JNI.dispatchCqlOOO(4, ((L7O) this.A00).A02, sqliteHolder);
                if (cQLResultSet25 != null) {
                    objDispatchDasmOJO = new C46291Lvj(cQLResultSet25);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 58:
                return MailboxReactionV2JNI.dispatchDasmOO(0, sqliteHolder);
            case 59:
                NsL nsL2 = (NsL) this.A00;
                int i2 = nsL2.A02;
                AbstractC1070851f.A03(i2);
                CQLResultSet cQLResultSet26 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOIIJO(52, nsL2.A00, nsL2.A01, nsL2.A03, sqliteHolder);
                AbstractC1070851f.A02(i2);
                if (cQLResultSet26 != null) {
                    objDispatchDasmOJO = new C46292Lvk(cQLResultSet26);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 60:
                int i3 = ((EDH) this.A00).A00;
                AbstractC1070851f.A03(i3);
                Object objDispatchDasmOO = MailboxSearchJNI.dispatchDasmOO(3, sqliteHolder);
                AbstractC1070851f.A02(i3);
                return objDispatchDasmOO;
            case 61:
                return MailboxStickerJNI.dispatchDasmOJO(2, ((LA5) this.A00).A00, sqliteHolder);
            case 62:
                CQLResultSet cQLResultSet27 = (CQLResultSet) MailboxStickerJNI.dispatchCqlOJO(1, ((LBQ) this.A00).A00, sqliteHolder);
                if (cQLResultSet27 != null) {
                    objDispatchDasmOJO = new C46293Lvl(cQLResultSet27);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return MailboxStickerPickerJNI.dispatchDasmODIIJO(1, 2.0d, 192, 64, ((LBQ) this.A00).A00, sqliteHolder);
            case 64:
                return MailboxStickerPickerJNI.dispatchDasmOJO(2, ((LBQ) this.A00).A00, sqliteHolder);
            case 65:
                CQLResultSet cQLResultSet28 = (CQLResultSet) MailboxStickerPickerJNI.dispatchCqlOOO(0, ((L7O) this.A00).A02, sqliteHolder);
                if (cQLResultSet28 != null) {
                    objDispatchDasmOJO = new C46295Lvn(cQLResultSet28);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 66:
                CQLResultSet cQLResultSet29 = (CQLResultSet) MailboxStickerPickerJNI.dispatchCqlOJJO(1, ((LA5) this.A00).A00, 888L, sqliteHolder);
                if (cQLResultSet29 != null) {
                    objDispatchDasmOJO = new C46296Lvo(cQLResultSet29);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 67:
                CQLResultSet cQLResultSet30 = (CQLResultSet) MailboxStickerPickerJNI.dispatchCqlOOO(2, ((C49638Nry) this.A00).A02, sqliteHolder);
                if (cQLResultSet30 != null) {
                    objDispatchDasmOJO = new C46297Lvp(cQLResultSet30);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 68:
                Ns7 ns75 = (Ns7) this.A00;
                return MailboxStickerPickerJNI.dispatchCqlOJOOO(6, ns75.A00, ns75.A03, null, sqliteHolder);
            case 69:
                C44870L9j c44870L9j = (C44870L9j) this.A00;
                int i4 = c44870L9j.A00;
                AbstractC1070851f.A03(i4);
                CQLResultSet cQLResultSet31 = (CQLResultSet) MailboxTamJNI.dispatchCqlOOOO(100, c44870L9j.A03, null, sqliteHolder);
                AbstractC1070851f.A02(i4);
                if (cQLResultSet31 != null) {
                    objDispatchDasmOJO = new C46298Lvq(cQLResultSet31);
                }
                return new MailboxNullable(objDispatchDasmOJO);
            case 70:
                int i5 = ((C44875L9p) this.A00).A00;
                AbstractC1070851f.A03(i5);
                objDispatchDasmOJO = MailboxTamJNI.dispatchCqlOO(103, sqliteHolder);
                AbstractC1070851f.A02(i5);
                return new MailboxNullable(objDispatchDasmOJO);
            default:
                return A01(sqliteHolder, this, i);
        }
    }
}
