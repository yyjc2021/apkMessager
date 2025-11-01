package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.rtccallevents.mca.MailboxRtcCallEventsJNI;
import com.facebook.search.mca.MailboxSearchJNI;
import com.facebook.searchaibots.mca.MailboxSearchAiBotsJNI;
import com.facebook.searchquery.mca.MailboxSearchQueryJNI;
import com.facebook.securemessage.mca.MailboxSecureMessageJNI;
import com.facebook.sharing.mca.MailboxSharingJNI;
import com.facebook.shim.mca.MailboxShimJNI;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.spectra.mca.MailboxSpectraJNI;
import com.facebook.status.mca.MailboxStatusJNI;
import com.facebook.stella.mca.MailboxStellaJNI;
import com.facebook.stellacutover.mca.MailboxStellaCutoverJNI;
import com.facebook.stellagroupthreads.mca.MailboxStellaGroupThreadsJNI;
import com.facebook.stickerpicker.mca.MailboxStickerPickerJNI;
import com.facebook.stories.mca.MailboxStoriesJNI;
import com.facebook.tam.mca.MailboxTamJNI;
import com.facebook.tamreportingshim.mca.MailboxTamReportingShimJNI;
import com.facebook.thread.mca.MailboxThreadJNI;
import com.facebook.threadlist.mca.MailboxThreadListJNI;
import com.facebook.threadsubscriptions.mca.MailboxThreadSubscriptionsJNI;
import com.facebook.unifiedbadgecount.mca.MailboxUnifiedBadgeCountJNI;
import com.facebook.urlblackhole.mca.MailboxUrlBlackholeJNI;
import com.facebook.userrestrict.mca.MailboxUserRestrictJNI;
import com.facebook.usersafetysettings.mca.MailboxUserSafetySettingsJNI;
import com.facebook.voicemessages.mca.MailboxVoiceMessagesJNI;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.ECb */
/* loaded from: classes7.dex */
public final class C30184ECb implements MailboxFeature.DbConnectionResolutionCallback {

    /* renamed from: $t */
    public final int f1604$t;
    public final Object A00;

    public C30184ECb(Object obj, int i) {
        this.f1604$t = i;
        this.A00 = obj;
    }

    public static C30184ECb A00(Object obj, int i) {
        return new C30184ECb(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(Object obj, C30184ECb c30184ECb, int i) {
        Object objDispatchCqlOIJOZ;
        switch (i) {
            case 61:
                GxC gxC = (GxC) c30184ECb.A00;
                objDispatchCqlOIJOZ = MailboxThreadJNI.dispatchCqlOIJOZ(3, gxC.A00, gxC.A01, obj, gxC.A04);
                return new MailboxNullable(objDispatchCqlOIJOZ);
            case 62:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxThreadJNI.dispatchCqlOO(4, obj);
                objDispatchCqlOIJOZ = cQLResultSet != null ? new F9P(cQLResultSet) : null;
                return new MailboxNullable(objDispatchCqlOIJOZ);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return MailboxThreadJNI.dispatchDasmOJO(0, ((C35681Gye) c30184ECb.A00).A00, obj);
            case 64:
            case 66:
            default:
                Gx2 gx2 = (Gx2) c30184ECb.A00;
                return MailboxVoiceMessagesJNI.dispatchCqlODJOO(2, gx2.A00, gx2.A01, gx2.A04, obj);
            case 65:
                C35682Gyf c35682Gyf = (C35682Gyf) c30184ECb.A00;
                objDispatchCqlOIJOZ = MailboxThreadSubscriptionsJNI.dispatchDasmOJJJJJO(0, 0L, c35682Gyf.A01, c35682Gyf.A00, 1L, 1L, obj);
                return new MailboxNullable(objDispatchCqlOIJOZ);
            case 67:
                objDispatchCqlOIJOZ = MailboxUrlBlackholeJNI.dispatchCqlOO(0, obj);
                return new MailboxNullable(objDispatchCqlOIJOZ);
            case 68:
                return MailboxUrlBlackholeJNI.dispatchCqlOO(3, obj);
            case 69:
                objDispatchCqlOIJOZ = MailboxUserRestrictJNI.dispatchCqlOJO(0, ((C35646Gwv) c30184ECb.A00).A00, obj);
                return new MailboxNullable(objDispatchCqlOIJOZ);
            case 70:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxUserSafetySettingsJNI.dispatchCqlOO(0, obj);
                if (cQLResultSet2 != null) {
                    objDispatchCqlOIJOZ = new C32278F9d(cQLResultSet2);
                }
                return new MailboxNullable(objDispatchCqlOIJOZ);
            case 71:
                EG9 eg9 = (EG9) c30184ECb.A00;
                objDispatchCqlOIJOZ = MailboxUserSafetySettingsJNI.dispatchCqlOIOO(3, eg9.A00, eg9.A02, obj);
                return new MailboxNullable(objDispatchCqlOIJOZ);
            case 72:
                return MailboxVoiceMessagesJNI.dispatchCqlOJO(0, ((EGZ) c30184ECb.A00).A00, obj);
            case 73:
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxVoiceMessagesJNI.dispatchCqlOOO(1, ((C35640Gwp) c30184ECb.A00).A02, obj);
                if (cQLResultSet3 != null) {
                    objDispatchCqlOIJOZ = new F9R(cQLResultSet3);
                }
                return new MailboxNullable(objDispatchCqlOIJOZ);
        }
    }

    public static Object A02(Object obj, Object obj2) {
        C35648Gwx c35648Gwx = (C35648Gwx) ((C30184ECb) obj).A00;
        int i = c35648Gwx.A00;
        AbstractC1070851f.A03(i);
        CQLResultSet cQLResultSet = (CQLResultSet) MailboxSearchQueryJNI.dispatchCqlOIIIOOZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZ(0, 800, -1, -1, c35648Gwx.A03, obj2, false, false, false, false, false, false, false, true, false, true, false, false, false, false, false, false, false, false, false, true, false, false, false, true, true, true, false, false, false, false);
        AbstractC1070851f.A02(i);
        return ECF.A0x(cQLResultSet == null ? null : new F9H(cQLResultSet));
    }

    public static Object A03(Object obj, Object obj2) {
        Object[] objArr = (Object[]) MailboxShimJNI.dispatchCqlOOO(37, ((EDN) ((C30184ECb) obj).A00).A02, obj2);
        List list = (List) objArr[0];
        List list2 = (List) objArr[1];
        List list3 = (List) objArr[2];
        List list4 = (List) objArr[3];
        List list5 = (List) objArr[4];
        List list6 = (List) objArr[5];
        C34095G4r c34095G4r = new C34095G4r();
        c34095G4r.A05 = list;
        c34095G4r.A00 = list2;
        c34095G4r.A01 = list3;
        c34095G4r.A02 = list4;
        c34095G4r.A03 = list5;
        c34095G4r.A04 = list6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c34095G4r;
    }

    /* JADX WARN: Removed duplicated region for block: B:299:0x050f  */
    @Override // com.facebook.msys.mca.MailboxFeature.DbConnectionResolutionCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object f93;
        int i;
        Object objDispatchCqlOO;
        int i2 = this.f1604$t;
        switch (i2) {
            case 0:
                ENV env = (ENV) this.A00;
                return MailboxRtcCallEventsJNI.dispatchCqlOOOOOO(6, env.A02, env.A04, env.A01, mailbox, sqliteHolder);
            case 1:
                GxJ gxJ = (GxJ) this.A00;
                int i3 = gxJ.A00;
                AbstractC1070851f.A03(i3);
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxSearchJNI.dispatchCqlOJOO(10, gxJ.A01, gxJ.A05, sqliteHolder);
                AbstractC1070851f.A02(i3);
                f93 = cQLResultSet != null ? new F93(cQLResultSet) : null;
                return new MailboxNullable(f93);
            case 2:
                C35645Gwu c35645Gwu = (C35645Gwu) this.A00;
                int i4 = c35645Gwu.A00;
                AbstractC1070851f.A03(i4);
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOJO(11, c35645Gwu.A01, sqliteHolder);
                AbstractC1070851f.A02(i4);
                if (cQLResultSet2 != null) {
                    f93 = new F94(cQLResultSet2);
                }
                return new MailboxNullable(f93);
            case 3:
                int i5 = ((EEI) this.A00).A00;
                AbstractC1070851f.A03(i5);
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOO(13, sqliteHolder);
                AbstractC1070851f.A02(i5);
                if (cQLResultSet3 != null) {
                    f93 = new F99(cQLResultSet3);
                }
                return new MailboxNullable(f93);
            case 4:
                EGC egc = (EGC) this.A00;
                int i6 = egc.A00;
                AbstractC1070851f.A03(i6);
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOOOO(16, egc.A05, egc.A04, sqliteHolder);
                AbstractC1070851f.A02(i6);
                if (cQLResultSet4 != null) {
                    f93 = new F95(cQLResultSet4);
                }
                return new MailboxNullable(f93);
            case 5:
                i = ((EG9) this.A00).A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOO = MailboxSearchJNI.dispatchCqlOO(0, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOO;
            case 6:
                int i7 = ((C30238EEl) this.A00).A01;
                AbstractC1070851f.A03(i7);
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOO(18, sqliteHolder);
                AbstractC1070851f.A02(i7);
                if (cQLResultSet5 != null) {
                    f93 = new F9A(cQLResultSet5);
                }
                return new MailboxNullable(f93);
            case 7:
                EGC egc2 = (EGC) this.A00;
                int i8 = egc2.A00;
                AbstractC1070851f.A03(i8);
                CQLResultSet cQLResultSet6 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOOOO(22, egc2.A05, egc2.A03, sqliteHolder);
                AbstractC1070851f.A02(i8);
                if (cQLResultSet6 != null) {
                    f93 = new F96(cQLResultSet6);
                }
                return new MailboxNullable(f93);
            case 8:
                C35685Gyi c35685Gyi = (C35685Gyi) this.A00;
                i = c35685Gyi.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOO = MailboxSearchJNI.dispatchCqlOIJJO(24, 50, c35685Gyi.A01, c35685Gyi.A02, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOO;
            case 9:
                C35685Gyi c35685Gyi2 = (C35685Gyi) this.A00;
                i = c35685Gyi2.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOO = MailboxSearchJNI.dispatchCqlOJJO(25, c35685Gyi2.A01, c35685Gyi2.A02, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOO;
            case 10:
                i = ((EEI) this.A00).A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOO = MailboxSearchJNI.dispatchCqlOO(1, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOO;
            case 11:
                C35648Gwx c35648Gwx = (C35648Gwx) this.A00;
                int i9 = c35648Gwx.A00;
                AbstractC1070851f.A03(i9);
                CQLResultSet cQLResultSet7 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOOO(28, c35648Gwx.A03, sqliteHolder);
                AbstractC1070851f.A02(i9);
                if (cQLResultSet7 != null) {
                    f93 = new F97(cQLResultSet7);
                }
                return new MailboxNullable(f93);
            case 12:
                C35684Gyh c35684Gyh = (C35684Gyh) this.A00;
                int i10 = c35684Gyh.A00;
                AbstractC1070851f.A03(i10);
                CQLResultSet cQLResultSet8 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOOOO(33, c35684Gyh.A04, c35684Gyh.A03, sqliteHolder);
                AbstractC1070851f.A02(i10);
                if (cQLResultSet8 != null) {
                    f93 = new F98(cQLResultSet8);
                }
                return new MailboxNullable(f93);
            case 13:
                C30238EEl c30238EEl = (C30238EEl) this.A00;
                int i11 = c30238EEl.A01;
                AbstractC1070851f.A03(i11);
                CQLResultSet cQLResultSet9 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOIO(61, c30238EEl.A00, sqliteHolder);
                AbstractC1070851f.A02(i11);
                if (cQLResultSet9 != null) {
                    f93 = new F9E(cQLResultSet9);
                }
                return new MailboxNullable(f93);
            case 14:
                i = ((EEI) this.A00).A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOO = MailboxSearchJNI.dispatchCqlOO(5, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOO;
            case 15:
                GxK gxK = (GxK) this.A00;
                int i12 = gxK.A00;
                AbstractC1070851f.A03(i12);
                CQLResultSet cQLResultSet10 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOOOOZZZ(66, gxK.A04, null, sqliteHolder, true, true, gxK.A05);
                AbstractC1070851f.A02(i12);
                if (cQLResultSet10 != null) {
                    f93 = new F9G(cQLResultSet10);
                }
                return new MailboxNullable(f93);
            case 16:
                Gx1 gx1 = (Gx1) this.A00;
                int i13 = gx1.A00;
                AbstractC1070851f.A03(i13);
                CQLResultSet cQLResultSet11 = (CQLResultSet) MailboxSearchJNI.dispatchCqlOOOZ(7, gx1.A03, sqliteHolder, gx1.A04);
                AbstractC1070851f.A02(i13);
                if (cQLResultSet11 != null) {
                    f93 = new F92(cQLResultSet11);
                }
                return new MailboxNullable(f93);
            case 17:
                CQLResultSet cQLResultSet12 = (CQLResultSet) MailboxSearchAiBotsJNI.dispatchCqlOIO(0, ((EEI) this.A00).A00, sqliteHolder);
                if (cQLResultSet12 != null) {
                    f93 = new F9W(cQLResultSet12);
                }
                return new MailboxNullable(f93);
            case 18:
                CQLResultSet cQLResultSet13 = (CQLResultSet) MailboxSearchAiBotsJNI.dispatchCqlOIO(1, ((EEI) this.A00).A00, sqliteHolder);
                if (cQLResultSet13 != null) {
                    f93 = new F9X(cQLResultSet13);
                }
                return new MailboxNullable(f93);
            case 19:
                C35684Gyh c35684Gyh2 = (C35684Gyh) this.A00;
                return MailboxSearchAiBotsJNI.dispatchDasmOIOO(0, c35684Gyh2.A00, c35684Gyh2.A04, sqliteHolder);
            case 20:
                return A02(this, sqliteHolder);
            case 21:
                C35646Gwv c35646Gwv = (C35646Gwv) this.A00;
                CQLResultSet cQLResultSet14 = (CQLResultSet) MailboxSecureMessageJNI.dispatchCqlOJOOO(1, c35646Gwv.A00, c35646Gwv.A02, null, sqliteHolder);
                if (cQLResultSet14 != null) {
                    f93 = new F9Y(cQLResultSet14);
                }
                return new MailboxNullable(f93);
            case 22:
                return MailboxSharingJNI.dispatchDasmOO(1, sqliteHolder);
            case 23:
                C35648Gwx c35648Gwx2 = (C35648Gwx) this.A00;
                return MailboxSharingJNI.dispatchDasmOIOO(2, c35648Gwx2.A00, c35648Gwx2.A03, sqliteHolder);
            case 24:
                return MailboxSharingJNI.dispatchDasmOIOO(3, 3, null, sqliteHolder);
            case 25:
                CQLResultSet cQLResultSet15 = (CQLResultSet) MailboxSharingJNI.dispatchCqlOIO(0, ((EG9) this.A00).A00, sqliteHolder);
                if (cQLResultSet15 != null) {
                    f93 = new F9I(cQLResultSet15);
                }
                return new MailboxNullable(f93);
            case 26:
                f93 = MailboxSharingJNI.dispatchCqlOO(1, sqliteHolder);
                return new MailboxNullable(f93);
            case 27:
                f93 = MailboxSharingJNI.dispatchCqlOJO(2, ((C35646Gwv) this.A00).A00, sqliteHolder);
                return new MailboxNullable(f93);
            case 28:
                CQLResultSet cQLResultSet16 = (CQLResultSet) MailboxSharingJNI.dispatchCqlOIIOO(3, ((EG9) this.A00).A00, 3, null, sqliteHolder);
                if (cQLResultSet16 != null) {
                    f93 = new F9J(cQLResultSet16);
                }
                return new MailboxNullable(f93);
            case 29:
                f93 = MailboxSharingJNI.dispatchCqlOO(4, sqliteHolder);
                return new MailboxNullable(f93);
            case 30:
                C35648Gwx c35648Gwx3 = (C35648Gwx) this.A00;
                return MailboxSharingJNI.dispatchDasmOIOO(0, c35648Gwx3.A00, c35648Gwx3.A03, sqliteHolder);
            case 31:
                GxH gxH = (GxH) this.A00;
                f93 = MailboxShimJNI.dispatchCqlOJOOO(0, gxH.A00, gxH.A03, gxH.A04, sqliteHolder);
                return new MailboxNullable(f93);
            case 32:
                Object[] objArr = (Object[]) MailboxShimJNI.dispatchCqlOJO(36, ((C35681Gye) this.A00).A00, sqliteHolder);
                Number number = (Number) objArr[0];
                Number number2 = (Number) objArr[1];
                Number number3 = (Number) objArr[2];
                Number number4 = (Number) objArr[3];
                Number number5 = (Number) objArr[4];
                G4K g4k = new G4K();
                g4k.A00 = number;
                g4k.A01 = number2;
                g4k.A02 = number3;
                g4k.A03 = number4;
                g4k.A04 = number5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return g4k;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return A03(this, sqliteHolder);
            case 34:
                Object[] objArr2 = (Object[]) MailboxShimJNI.dispatchCqlOIOOOOZZ(50, 0, ((EDN) this.A00).A02, null, mailbox, sqliteHolder, true, false);
                Number number6 = (Number) objArr2[0];
                Number number7 = (Number) objArr2[1];
                C34036G1e c34036G1e = new C34036G1e();
                c34036G1e.A01 = number6;
                c34036G1e.A00 = number7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c34036G1e;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C35685Gyi c35685Gyi3 = (C35685Gyi) this.A00;
                return MailboxShimJNI.dispatchCqlOIJJOO(62, c35685Gyi3.A00, c35685Gyi3.A01, c35685Gyi3.A02, c35685Gyi3.A04, sqliteHolder);
            case 36:
                f93 = MailboxShimJNI.dispatchCqlOJO(75, ((C35681Gye) this.A00).A00, sqliteHolder);
                return new MailboxNullable(f93);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                f93 = MailboxShimJNI.dispatchCqlOIOZ(77, 0, sqliteHolder, true);
                return new MailboxNullable(f93);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                f93 = MailboxShimJNI.dispatchCqlOJO(82, ((C35681Gye) this.A00).A00, sqliteHolder);
                return new MailboxNullable(f93);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Object[] objArr3 = (Object[]) MailboxShimJNI.dispatchCqlOJO(86, ((EGZ) this.A00).A00, sqliteHolder);
                Number number8 = (Number) objArr3[0];
                Number number9 = (Number) objArr3[1];
                C34037G1f c34037G1f = new C34037G1f();
                c34037G1f.A00 = number8;
                c34037G1f.A01 = number9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c34037G1f;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                f93 = MailboxSpectraJNI.dispatchCqlOO(0, sqliteHolder);
                return new MailboxNullable(f93);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return MailboxStatusJNI.dispatchDasmOJOO(6, ((C35646Gwv) this.A00).A00, null, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                CQLResultSet cQLResultSet17 = (CQLResultSet) MailboxStellaJNI.dispatchCqlOJO(2, ((C35681Gye) this.A00).A00, sqliteHolder);
                if (cQLResultSet17 != null) {
                    f93 = new F9U(cQLResultSet17);
                }
                return new MailboxNullable(f93);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                CQLResultSet cQLResultSet18 = (CQLResultSet) MailboxStellaCutoverJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet18 != null) {
                    f93 = new C32275F9a(cQLResultSet18);
                }
                return new MailboxNullable(f93);
            case 44:
                CQLResultSet cQLResultSet19 = (CQLResultSet) MailboxStellaCutoverJNI.dispatchCqlOO(1, sqliteHolder);
                if (cQLResultSet19 != null) {
                    f93 = new F9Z(cQLResultSet19);
                }
                return new MailboxNullable(f93);
            case 45:
                CQLResultSet cQLResultSet20 = (CQLResultSet) MailboxStellaGroupThreadsJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet20 != null) {
                    f93 = new C32276F9b(cQLResultSet20);
                }
                return new MailboxNullable(f93);
            case 46:
                C35683Gyg c35683Gyg = (C35683Gyg) this.A00;
                CQLResultSet cQLResultSet21 = (CQLResultSet) MailboxStickerPickerJNI.dispatchCqlOJJOOZZZZZZ(4, 888L, c35683Gyg.A00, c35683Gyg.A03, sqliteHolder, true, true, true, c35683Gyg.A04, false, true);
                if (cQLResultSet21 != null) {
                    f93 = new F9K(cQLResultSet21);
                }
                return new MailboxNullable(f93);
            case 47:
                return MailboxStoriesJNI.dispatchDasmOJO(3, ((EGZ) this.A00).A00, sqliteHolder);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C35682Gyf c35682Gyf = (C35682Gyf) this.A00;
                return MailboxStoriesJNI.dispatchDasmOJJO(4, c35682Gyf.A00, c35682Gyf.A01, sqliteHolder);
            case 49:
                C30265EFs c30265EFs = (C30265EFs) this.A00;
                return MailboxStoriesJNI.dispatchDasmOIOOO(5, 3, c30265EFs.A01, c30265EFs.A03, sqliteHolder);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return MailboxStoriesJNI.dispatchDasmOOZ(6, sqliteHolder, ((C35639Gwo) this.A00).A02);
            case 51:
                CQLResultSet cQLResultSet22 = (CQLResultSet) MailboxStoriesJNI.dispatchCqlOOO(2, ((C62942t2) this.A00).A02, sqliteHolder);
                if (cQLResultSet22 != null) {
                    f93 = new AnonymousClass400(cQLResultSet22);
                }
                return new MailboxNullable(f93);
            case 52:
                CQLResultSet cQLResultSet23 = (CQLResultSet) MailboxStoriesJNI.dispatchCqlOOO(3, ((C62942t2) this.A00).A02, sqliteHolder);
                if (cQLResultSet23 != null) {
                    f93 = new C86273zy(cQLResultSet23);
                }
                return new MailboxNullable(f93);
            case 53:
                CQLResultSet cQLResultSet24 = (CQLResultSet) MailboxStoriesJNI.dispatchCqlOOO(4, ((C62942t2) this.A00).A02, sqliteHolder);
                if (cQLResultSet24 != null) {
                    f93 = new C86283zz(cQLResultSet24);
                }
                return new MailboxNullable(f93);
            case 54:
                CQLResultSet cQLResultSet25 = (CQLResultSet) MailboxStoriesJNI.dispatchCqlOOO(5, ((C62942t2) this.A00).A02, sqliteHolder);
                if (cQLResultSet25 != null) {
                    f93 = new C86263zx(cQLResultSet25);
                }
                return new MailboxNullable(f93);
            case 55:
                CQLResultSet cQLResultSet26 = (CQLResultSet) MailboxStoriesJNI.dispatchCqlOJO(6, ((EGZ) this.A00).A00, sqliteHolder);
                if (cQLResultSet26 != null) {
                    f93 = new C6Fk(cQLResultSet26);
                }
                return new MailboxNullable(f93);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                CQLResultSet cQLResultSet27 = (CQLResultSet) MailboxStoriesJNI.dispatchCqlOIOO(7, ((EEI) this.A00).A00, null, sqliteHolder);
                if (cQLResultSet27 != null) {
                    f93 = new F9L(cQLResultSet27);
                }
                return new MailboxNullable(f93);
            case 57:
                C35648Gwx c35648Gwx4 = (C35648Gwx) this.A00;
                int i14 = c35648Gwx4.A00;
                AbstractC1070851f.A03(i14);
                CQLResultSet cQLResultSet28 = (CQLResultSet) MailboxTamJNI.dispatchCqlOOO(101, c35648Gwx4.A03, sqliteHolder);
                AbstractC1070851f.A02(i14);
                if (cQLResultSet28 != null) {
                    f93 = new F9N(cQLResultSet28);
                }
                return new MailboxNullable(f93);
            case 58:
                GxC gxC = (GxC) this.A00;
                i = gxC.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOO = MailboxTamJNI.dispatchCqlOJOZ(40, gxC.A01, sqliteHolder, gxC.A04);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOO;
            case 59:
                C35647Gww c35647Gww = (C35647Gww) this.A00;
                CQLResultSet cQLResultSet29 = (CQLResultSet) MailboxTamReportingShimJNI.dispatchCqlOJOO(0, c35647Gww.A00, c35647Gww.A03, sqliteHolder);
                if (cQLResultSet29 != null) {
                    f93 = new C32277F9c(cQLResultSet29);
                }
                return new MailboxNullable(f93);
            case 60:
                CQLResultSet cQLResultSet30 = (CQLResultSet) MailboxThreadJNI.dispatchCqlOJO(0, ((C35636Gwl) this.A00).A00, sqliteHolder);
                if (cQLResultSet30 != null) {
                    f93 = new F9O(cQLResultSet30);
                }
                return new MailboxNullable(f93);
            case 61:
            case 62:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 65:
            default:
                return A01(sqliteHolder, this, i2);
            case 64:
                f93 = MailboxThreadListJNI.dispatchCqlOO(0, sqliteHolder);
                return new MailboxNullable(f93);
            case 66:
                CQLResultSet cQLResultSet31 = (CQLResultSet) MailboxUnifiedBadgeCountJNI.dispatchCqlOIO(1, 20, sqliteHolder);
                if (cQLResultSet31 != null) {
                    f93 = new C117745gE(cQLResultSet31);
                }
                return new MailboxNullable(f93);
        }
    }
}
