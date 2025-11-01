package p000X;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.encryptedbackups.autobackup.restore.AutoBackupRestoreManager;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbTransientAutoRestoreFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsPinCreationFailureEbResetFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.GDriveIntroFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.NuxLoadingFragment;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EbTransientAutoRestoreViewModel;
import com.facebook.messaging.encryptedbackups.nux.viewdata.NuxLoadingViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.EbOneTimeCodeGenerateFlowViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.ViewState;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.plugins.inboxrestorebanner.InboxRestoreBanner;
import com.facebook.messaging.encryptedbackups.plugins.inboxrestoringbanner.InboxRestoringBanner;
import com.facebook.messaging.encryptedbackups.plugins.pinremindersinboxbanner.EbPinReminderInboxBanner;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbConfirmRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbEmployeeRecoveryCodeMigrationFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbProdRecoveryCodeMigrationFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinTryAgainFragment;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Als */
/* loaded from: classes6.dex */
public final class C22452Als extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f924$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22452Als(Object obj, int i) {
        super(0);
        this.f924$t = i;
        this.A00 = obj;
    }

    public static C22452Als A00(Object obj, int i) {
        return new C22452Als(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        C27445CvE c27445CvE;
        CKL ckl;
        EnumC26000CMu enumC26000CMu;
        EncryptedBackupsBaseFragment encryptedBackupsBaseFragment;
        Bundle bundleA1a;
        EncryptedBackupsBaseFragment encryptedBackupsBaseFragment2;
        C27324Csg c27324Csg;
        Object obj;
        Object obj2;
        switch (this.f924$t) {
            case 0:
            case 23:
                return this.A00;
            case 1:
            case 24:
                return AbstractC22353AkE.A0t(this.A00);
            case 2:
            case 25:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 3:
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment3 = (EncryptedBackupsBaseFragment) this.A00;
                Application applicationA07 = AbstractC22355AkG.A07(encryptedBackupsBaseFragment3);
                C24750yX.A0C(applicationA07);
                FbUserSession fbUserSessionA1b = encryptedBackupsBaseFragment3.A1b();
                EnumC25999CMt enumC25999CMtA1p = encryptedBackupsBaseFragment3.A1p();
                C24750yX.A0G(enumC25999CMtA1p, 3);
                C27955DGd c27955DGd = new C27955DGd();
                c27955DGd.A00 = applicationA07;
                c27955DGd.A01 = fbUserSessionA1b;
                c27955DGd.A02 = enumC25999CMtA1p;
                obj2 = c27955DGd;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj = obj2;
                return obj;
            case 4:
                EbTransientAutoRestoreFragment ebTransientAutoRestoreFragment = (EbTransientAutoRestoreFragment) this.A00;
                EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel = ebTransientAutoRestoreFragment.A00;
                if (ebTransientAutoRestoreViewModel == null) {
                    str = "viewModel";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09).A05(C0RG.A0C);
                AbstractC22356AkH.A0T(ebTransientAutoRestoreViewModel.A09).A08("RESTORE_NUX_TIMEOUT");
                D8b d8b = (D8b) C273418w.A0D(ebTransientAutoRestoreViewModel.A03);
                d8b.A0C = true;
                D9G d9g = (D9G) C273418w.A0D(d8b.A06);
                Long l = d9g.A00;
                if (l != null) {
                    AbstractC93744aC.A0O(d9g.A01).flowAnnotateWithCrucialData(l.longValue(), "TIMEDOUT", 1);
                }
                DMQ dmq = (DMQ) C273418w.A0D(d8b.A05);
                Long l2 = dmq.A00;
                if (l2 != null) {
                    AbstractC22360AkL.A1C(dmq.A01, "RESTORE_BACKUP_BLOCK_STORE_TIMEOUT", l2.longValue());
                }
                DMQ dmq2 = (DMQ) C273418w.A0D(d8b.A05);
                Long l3 = dmq2.A00;
                if (l3 != null) {
                    AbstractC93744aC.A0O(dmq2.A01).flowAnnotateWithCrucialData(l3.longValue(), "HAS_TIMEOUT", 1);
                }
                AutoBackupRestoreManager autoBackupRestoreManager = (AutoBackupRestoreManager) C273418w.A0D(ebTransientAutoRestoreViewModel.A02);
                autoBackupRestoreManager.A0B = true;
                DMP dmp = autoBackupRestoreManager.A05;
                UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(dmp.A02);
                long j = dmp.A01;
                userFlowLoggerA0O.flowMarkPoint(j, "RESTORE_NUX_TIMEOUT");
                if (dmp.A00) {
                    AbstractC93744aC.A0O(dmp.A02).flowAnnotateWithCrucialData(j, "HAS_TIMEOUT", 1);
                }
                enumC26000CMu = EnumC26000CMu.A0W;
                bundleA1a = ebTransientAutoRestoreFragment.A1a();
                encryptedBackupsBaseFragment2 = ebTransientAutoRestoreFragment;
                encryptedBackupsBaseFragment2.A1t(bundleA1a, enumC26000CMu);
                return C0Es.A00;
            case 5:
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment4 = (EncryptedBackupsBaseFragment) this.A00;
                encryptedBackupsBaseFragment4.A1o().A01(encryptedBackupsBaseFragment4.A1b(), "RESTORE_BACKUP_SKIP_CONFIRM");
                enumC26000CMu = EnumC26000CMu.A07;
                encryptedBackupsBaseFragment = encryptedBackupsBaseFragment4;
                bundleA1a = Bundle.EMPTY;
                encryptedBackupsBaseFragment2 = encryptedBackupsBaseFragment;
                encryptedBackupsBaseFragment2.A1t(bundleA1a, enumC26000CMu);
                return C0Es.A00;
            case 6:
                AbstractC22353AkE.A0a((EncryptedBackupsBaseFragment) this.A00).A08("RESTORE_BACKUP_SKIP_CANCEL");
                return C0Es.A00;
            case 7:
                return new DMY((EncryptedBackupsPinCreationFailureEbResetFragment) this.A00);
            case 8:
                return new C27444CvD((EncryptedBackupsSetupFragment) this.A00);
            case 9:
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment5 = (EncryptedBackupsBaseFragment) this.A00;
                encryptedBackupsBaseFragment5.A1d().A07("SETUP_CANCEL_CONFIRMATION_DIALOG_CONTINUE_WITHOUT_PIN_TAP");
                enumC26000CMu = EnumC26000CMu.A06;
                encryptedBackupsBaseFragment = encryptedBackupsBaseFragment5;
                bundleA1a = Bundle.EMPTY;
                encryptedBackupsBaseFragment2 = encryptedBackupsBaseFragment;
                encryptedBackupsBaseFragment2.A1t(bundleA1a, enumC26000CMu);
                return C0Es.A00;
            case 10:
                ((BaseFragment) this.A00).A1d().A09("SETUP_CANCEL_CONFIRMATION_DIALOG_CREATE_PIN_TAP");
                return C0Es.A00;
            case 11:
                return new C28104DMa((GDriveIntroFragment) this.A00);
            case 12:
                NuxLoadingViewData nuxLoadingViewData = ((NuxLoadingFragment) this.A00).A00;
                if (nuxLoadingViewData != null) {
                    C27845D9m.A00(NuxLoadingViewData.A01(nuxLoadingViewData), nuxLoadingViewData, "TIMEOUT").A04("STATUS_TIME_OUT");
                    ((D9G) C273418w.A0D(nuxLoadingViewData.A07)).A06("FETCH_BACKUP_TIMEDOUT");
                    ((C468624h) C273418w.A0D(nuxLoadingViewData.A06)).A02();
                    NuxLoadingViewData.A06(CKW.A0I, nuxLoadingViewData);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 13:
                EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel2 = (EbTransientAutoRestoreViewModel) this.A00;
                Object obj3 = ebTransientAutoRestoreViewModel2.A0E;
                Object obj4 = EnumC25999CMt.A0L;
                if (obj3 != obj4) {
                    return obj3;
                }
                obj = obj4;
                if (!EbTransientAutoRestoreViewModel.A00(ebTransientAutoRestoreViewModel2).canShowSkip) {
                    return EnumC25999CMt.A0B;
                }
                return obj;
            case 14:
                return C22465Am5.A00(((EbTransientAutoRestoreViewModel) this.A00).A0A);
            case 15:
                C273418w.A0G(((EbOneTimeCodeGenerateFlowViewData) this.A00).A05);
                return new C26399Ccq();
            case 16:
                EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData = (EbOneTimeCodeGenerateFlowViewData) this.A00;
                AbstractC22357AkI.A0G(ebOneTimeCodeGenerateFlowViewData.A07).A01(ebOneTimeCodeGenerateFlowViewData.A02, AnonymousClass001.A0K());
                return C0Es.A00;
            case 17:
                ((C2JG) this.A00).A03("");
                return null;
            case 18:
                C57162hE c57162hE = ((C24811Blo) this.A00).A02;
                return c57162hE == null ? AbstractC22352AkD.A0Q() : c57162hE;
            case 19:
                return Boolean.valueOf(AbstractC23750vr.A07(ViewState.Success.A00, ViewState.Loading.A00).contains(((C24811Blo) this.A00).A04));
            case 20:
            case 21:
                return AbstractC22359AkK.A0G(this.A00);
            case 22:
                AbstractC22356AkH.A1U(((EbOneTimeCodeRestoreViewModel) this.A00).A0L, new ViewState.Error(C0RG.A0Y));
                return C0Es.A00;
            case 26:
                AbstractC272018e.A05(147771);
                BaseFragment baseFragment = (BaseFragment) this.A00;
                Application applicationA072 = AbstractC22355AkG.A07(baseFragment);
                FbUserSession fbUserSessionA1b2 = baseFragment.A1b();
                C24750yX.A0G(applicationA072, 1);
                C23075Awg c23075Awg = new C23075Awg();
                c23075Awg.savedStateRegistry = baseFragment.getSavedStateRegistry();
                c23075Awg.lifecycle = baseFragment.getLifecycle();
                c23075Awg.A00 = applicationA072;
                c23075Awg.A01 = fbUserSessionA1b2;
                obj2 = c23075Awg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj = obj2;
                return obj;
            case 27:
                C27369Ctb c27369Ctb = (C27369Ctb) this.A00;
                Map map = C27369Ctb.A0B;
                C273418w.A0G(c27369Ctb.A05);
                return new C26399Ccq();
            case 28:
                C27369Ctb c27369Ctb2 = (C27369Ctb) this.A00;
                Map map2 = C27369Ctb.A0B;
                AbstractC22357AkI.A0G(c27369Ctb2.A06).A01(c27369Ctb2.A02, AnonymousClass001.A0K());
                return C0Es.A00;
            case 29:
                C27369Ctb c27369Ctb3 = (C27369Ctb) this.A00;
                Map map3 = C27369Ctb.A0B;
                return Long.valueOf(AbstractC93744aC.A0O(c27369Ctb3.A07).generateNewFlowId(231346496));
            case 30:
                final InboxRestoreBanner inboxRestoreBanner = (InboxRestoreBanner) this.A00;
                return new InterfaceC21951AdA() { // from class: X.3RS
                    @Override // p000X.InterfaceC21951AdA
                    public void CQA() {
                        InboxRestoreBanner inboxRestoreBanner2 = inboxRestoreBanner;
                        C273418w.A0G(inboxRestoreBanner2.A03);
                        FbUserSession fbUserSession = inboxRestoreBanner2.A02;
                        Context context = inboxRestoreBanner2.A00;
                        C24750yX.A0I(fbUserSession, context);
                        D0U.A00(context, "fb-messenger-secure://encrypted_backup/restore?source=COMPREHENSION_INBOX_BANNER");
                    }
                };
            case 31:
                final InboxRestoreBanner inboxRestoreBanner2 = (InboxRestoreBanner) this.A00;
                return new E7Z() { // from class: X.3RU
                    @Override // p000X.E7Z
                    public void CQA() {
                        InboxRestoreBanner inboxRestoreBanner3 = inboxRestoreBanner2;
                        C273418w.A0G(inboxRestoreBanner3.A03);
                        FbUserSession fbUserSession = inboxRestoreBanner3.A02;
                        Context context = inboxRestoreBanner3.A00;
                        C24750yX.A0I(fbUserSession, context);
                        D0U.A00(context, "fb-messenger-secure://encrypted_backup/restore?source=INBOX_BANNER");
                    }
                };
            case 32:
                AbstractC272018e.A05(67927);
                InboxRestoreBanner inboxRestoreBanner3 = (InboxRestoreBanner) this.A00;
                return new C471925q(inboxRestoreBanner3.A02, inboxRestoreBanner3.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC272018e.A05(147774);
                InboxRestoringBanner inboxRestoringBanner = (InboxRestoringBanner) this.A00;
                FbUserSession fbUserSession = inboxRestoringBanner.A02;
                Context context = inboxRestoringBanner.A00;
                C18P.A1I(fbUserSession, context);
                CVN cvn = new CVN();
                cvn.A00 = fbUserSession;
                cvn.A02 = AbstractC22354AkF.A0E();
                cvn.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66145);
                cvn.A05 = AbstractC29061Hl.A02(fbUserSession, 65698);
                cvn.A03 = AbstractC22354AkF.A0F();
                cvn.A06 = new C22497Amb(cvn, 9);
                cvn.A01 = AbstractC22352AkD.A0D(C18N.A0g());
                c27324Csg = cvn;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27324Csg;
            case 34:
                AbstractC272018e.A05(147775);
                throw AnonymousClass001.A0R("fbUserSession");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new C26396Ccn();
            case 36:
                AbstractC272018e.A05(147776);
                EbPinReminderInboxBanner ebPinReminderInboxBanner = (EbPinReminderInboxBanner) this.A00;
                FbUserSession fbUserSession2 = ebPinReminderInboxBanner.A02;
                Context context2 = ebPinReminderInboxBanner.A00;
                C18P.A1I(fbUserSession2, context2);
                C27324Csg c27324Csg2 = new C27324Csg();
                c27324Csg2.A00 = fbUserSession2;
                c27324Csg2.A03 = AbstractC29061Hl.A00(context2, fbUserSession2, 66145);
                c27324Csg2.A04 = AbstractC29061Hl.A02(fbUserSession2, 65698);
                c27324Csg2.A02 = AbstractC22354AkF.A0F();
                c27324Csg2.A05 = new C22497Amb(c27324Csg2, 10);
                c27324Csg2.A01 = AbstractC22352AkD.A0D(C18N.A0g());
                c27324Csg = c27324Csg2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27324Csg;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new C26862Ckm((EbPinReminderInboxBanner) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new C26864Cko((EbConfirmRecoveryCodeFragment) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                EbEmployeeRecoveryCodeMigrationFragment ebEmployeeRecoveryCodeMigrationFragment = (EbEmployeeRecoveryCodeMigrationFragment) this.A00;
                AbstractC22357AkI.A0T(ebEmployeeRecoveryCodeMigrationFragment.A04).A08("DELETE_BACKUP_FAILURE_DIALOG_CANCEL_TAP");
                AbstractC22354AkF.A1S(EnumC26000CMu.A0X, ebEmployeeRecoveryCodeMigrationFragment);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                EbEmployeeRecoveryCodeMigrationFragment ebEmployeeRecoveryCodeMigrationFragment2 = (EbEmployeeRecoveryCodeMigrationFragment) this.A00;
                AbstractC22357AkI.A0T(ebEmployeeRecoveryCodeMigrationFragment2.A04).A09("DELETE_BACKUP_FAILURE_DIALOG_RETRY_TAP");
                CX3 cx3 = ebEmployeeRecoveryCodeMigrationFragment2.A00;
                if (cx3 != null) {
                    cx3.A00();
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new C26866Ckq((EbProdRecoveryCodeMigrationFragment) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c27445CvE = ((C25215BsS) this.A00).A01;
                ckl = CKL.A09;
                c27445CvE.A00(ckl);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c27445CvE = ((C25215BsS) this.A00).A01;
                ckl = CKL.A02;
                c27445CvE.A00(ckl);
                return C0Es.A00;
            case 44:
                c27445CvE = ((C25215BsS) this.A00).A01;
                ckl = CKL.A03;
                c27445CvE.A00(ckl);
                return C0Es.A00;
            case 45:
                c27445CvE = ((C25215BsS) this.A00).A01;
                ckl = CKL.A04;
                c27445CvE.A00(ckl);
                return C0Es.A00;
            case 46:
                c27445CvE = ((C25215BsS) this.A00).A01;
                ckl = CKL.A05;
                c27445CvE.A00(ckl);
                return C0Es.A00;
            case 47:
                c27445CvE = ((C25215BsS) this.A00).A01;
                ckl = CKL.A06;
                c27445CvE.A00(ckl);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c27445CvE = ((C25215BsS) this.A00).A01;
                ckl = CKL.A07;
                c27445CvE.A00(ckl);
                return C0Es.A00;
            case 49:
                Cw5 cw5 = ((C24786BlP) this.A00).A05;
                EncryptedBackupsHsmPinTryAgainFragment encryptedBackupsHsmPinTryAgainFragment = cw5.A01;
                GTB gtb = ((EncryptedBackupsBaseFragment) encryptedBackupsHsmPinTryAgainFragment).A00;
                if (gtb != null) {
                    AbstractC22355AkG.A13(encryptedBackupsHsmPinTryAgainFragment.getContext(), cw5.A00, gtb, "https://www.facebook.com/help/messenger-app/479091330683112?ref=learn_more");
                    return C0Es.A00;
                }
                str = "mMessengerBrowserLauncher";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }
}
