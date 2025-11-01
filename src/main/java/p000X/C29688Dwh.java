package p000X;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.activity.HsmPinSetupOrResetActivity;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinResetEducationFragment;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.upsell.activity.StorageSettingsEbUpsellActivity;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.upsell.fragment.StorageSettingsEbUpsellFragment;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.actiondrawer.bottomsheet.VerifyKeysActionDrawerBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationAskQRCodeFragment;
import com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationScanFriendCodeFragment;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.scanqrcode.confirmation.NetworkVerificationRestoreSuccessConfirmationFragment;
import com.facebook.messaging.encryptedbackups.nux.activity.EncryptedBackupsTltvFlowActivity;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EncryptedBackupsNuxViewData;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dwh */
/* loaded from: classes6.dex */
public final class C29688Dwh extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1518$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29688Dwh(Object obj, int i) {
        super(0);
        this.f1518$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C29688Dwh(obj, i));
    }

    public static C29688Dwh A01(Object obj, int i) {
        return new C29688Dwh(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0045 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0040  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C22G c22gA0G;
        C23J c23j;
        CK8 ck8;
        HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment;
        String str;
        String str2;
        C273418w c273418w;
        DGP dgp;
        C57162hE c57162hE;
        EncryptedBackupsTltvFlowActivity encryptedBackupsTltvFlowActivity;
        switch (this.f1518$t) {
            case 0:
                PinResetEducationFragment pinResetEducationFragment = (PinResetEducationFragment) this.A00;
                boolean z = pinResetEducationFragment.A02;
                str = "logger";
                C27645CzG c27645CzG = pinResetEducationFragment.A00;
                if (z) {
                    if (c27645CzG != null) {
                        str2 = "HIGH_FRICTION_PIN_RESET_INTRO_NAVIGATE_BACK";
                        c27645CzG.A01(str2);
                        AbstractC22353AkE.A1A(pinResetEducationFragment);
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (c27645CzG != null) {
                    str2 = "LOW_FRICTION_PIN_RESET_INTRO_NAVIGATE_BACK";
                    c27645CzG.A01(str2);
                    AbstractC22353AkE.A1A(pinResetEducationFragment);
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
                return C0Es.A00;
            case 1:
                HsmPinSetupOrResetActivity hsmPinSetupOrResetActivity = (HsmPinSetupOrResetActivity) this.A00;
                c273418w = hsmPinSetupOrResetActivity.A02;
                encryptedBackupsTltvFlowActivity = hsmPinSetupOrResetActivity;
                return AbstractC29061Hl.A06(AbstractC22360AkL.A0J(encryptedBackupsTltvFlowActivity, c273418w), 115244);
            case 2:
            case 4:
                ((C2JG) this.A00).A03("");
                return null;
            case 3:
                c57162hE = ((C24728BkT) this.A00).A02;
                return c57162hE == null ? AbstractC22352AkD.A0Q() : c57162hE;
            case 5:
                c57162hE = ((C24810Bln) this.A00).A03;
                if (c57162hE == null) {
                }
                break;
            case 6:
                ((C2JG) this.A00).A04("");
                return null;
            case 7:
                c57162hE = ((C25204BsG) this.A00).A03;
                if (c57162hE == null) {
                }
                break;
            case 8:
            case 17:
                ((HsmPinCodeSetupBaseFragment) this.A00).A1r();
                return C0Es.A00;
            case 9:
            case 10:
            case 14:
            case 15:
                ((HsmPinCodeSetupBaseFragment) this.A00).A1t();
                return C0Es.A00;
            case 11:
                hsmPinCodeSetupBaseFragment = (HsmPinCodeSetupBaseFragment) this.A00;
                DMR dmr = hsmPinCodeSetupBaseFragment.A04;
                if (dmr != null) {
                    dmr.AV3("SETUP_PIN_CODE_SETUP_BACK_CLICK");
                    hsmPinCodeSetupBaseFragment.A1r();
                    hsmPinCodeSetupBaseFragment.A1x();
                    return C0Es.A00;
                }
                str = "restoreFlowLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 12:
                HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment2 = (HsmPinCodeSetupBaseFragment) this.A00;
                DMR dmr2 = hsmPinCodeSetupBaseFragment2.A04;
                if (dmr2 != null) {
                    dmr2.A01(hsmPinCodeSetupBaseFragment2.A1b(), "RESET_BACKUP_CANCEL_ALERT_CONFIRM_CLICK");
                    hsmPinCodeSetupBaseFragment2.A1v();
                    hsmPinCodeSetupBaseFragment2.A1y();
                    return C0Es.A00;
                }
                str = "restoreFlowLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 13:
                HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment3 = (HsmPinCodeSetupBaseFragment) this.A00;
                DMR dmr3 = hsmPinCodeSetupBaseFragment3.A04;
                if (dmr3 != null) {
                    hsmPinCodeSetupBaseFragment3.A1b();
                    dmr3.A08("RESET_BACKUP_CANCEL_ALERT_CANCEL_CLICK");
                    return C0Es.A00;
                }
                str = "restoreFlowLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 16:
                hsmPinCodeSetupBaseFragment = (HsmPinCodeSetupBaseFragment) this.A00;
                hsmPinCodeSetupBaseFragment.A1r();
                hsmPinCodeSetupBaseFragment.A1x();
                return C0Es.A00;
            case 18:
                AbstractC272018e.A05(147779);
                return new C27850D9t(((C27562Cxb) this.A00).A03);
            case 19:
                CJQ cjq = CJQ.A02;
                C23111AxN c23111AxN = new C23111AxN();
                c23111AxN.setValue(cjq);
                C27562Cxb c27562Cxb = (C27562Cxb) this.A00;
                DGL.A01(AbstractC22357AkI.A0U(c27562Cxb.A0E).A04, c23111AxN, C29966E3h.A00(c27562Cxb, 14), 59);
                return c23111AxN;
            case 20:
                AbstractC272018e.A05(147773);
                return new Cr3(((C27562Cxb) this.A00).A03);
            case 21:
            case 26:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return this.A00;
            case 22:
            case 27:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 36:
                return AbstractC22353AkE.A0t(this.A00);
            case 23:
            case 28:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 24:
                AbstractC272018e.A05(147757);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                Application applicationA07 = AbstractC22355AkG.A07(baseMigBottomSheetDialogFragment);
                CHG chg = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSession = baseMigBottomSheetDialogFragment.fbUserSession;
                C18P.A1I(applicationA07, fbUserSession);
                DGX dgx = new DGX();
                dgx.A00 = applicationA07;
                dgx.A01 = fbUserSession;
                dgp = dgx;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return dgp;
            case 25:
                StorageSettingsEbUpsellActivity storageSettingsEbUpsellActivity = (StorageSettingsEbUpsellActivity) this.A00;
                c273418w = storageSettingsEbUpsellActivity.A00;
                encryptedBackupsTltvFlowActivity = storageSettingsEbUpsellActivity;
                return AbstractC29061Hl.A06(AbstractC22360AkL.A0J(encryptedBackupsTltvFlowActivity, c273418w), 115244);
            case 29:
                AbstractC272018e.A05(147758);
                Application applicationA072 = AbstractC22355AkG.A07((Fragment) this.A00);
                C24750yX.A0G(applicationA072, 1);
                DGP dgp2 = new DGP();
                dgp2.A00 = applicationA072;
                dgp = dgp2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return dgp;
            case 30:
                return new C26839CkO((StorageSettingsEbUpsellFragment) this.A00);
            case 31:
                DMU dmu = (DMU) this.A00;
                AbstractC93744aC.A0O(dmu.A06).flowEndSuccess(dmu.A03);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Fragment fragment = (Fragment) this.A00;
                Application applicationA073 = AbstractC22355AkG.A07(fragment);
                FbUserSession fbUserSessionA0L = C18P.A0L(fragment);
                C25730CAu c25730CAu = new C25730CAu(AbstractC22357AkI.A0a(fbUserSessionA0L));
                C24750yX.A0F(applicationA073);
                C24750yX.A0I(applicationA073, fbUserSessionA0L);
                return AbstractC22362AkN.A08(C23107AxE.class, C18N.A10(), new C22549AnT(3, applicationA073, fbUserSessionA0L, c25730CAu));
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                VerifyKeysActionDrawerBottomSheetFragment verifyKeysActionDrawerBottomSheetFragment = ((C24496Bgj) this.A00).A02.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                C23107AxE c23107AxE = (C23107AxE) verifyKeysActionDrawerBottomSheetFragment.A03.getValue();
                D4Q.A00((D4Q) C273418w.A0D(c23107AxE.A03), "RETRY_TAPPED");
                c23107AxE.A01 = String.valueOf(AbstractC08010Dg.A01.A03());
                InterfaceC09350Kg interfaceC09350KgA0z = AbstractC22355AkG.A0z(c23107AxE.A06, C18N.A0g());
                String str3 = c23107AxE.A00;
                AbstractC42681u7.A02(null, null, new C22938AuA(str3 != null ? AbstractC18180ln.A0g(str3) : interfaceC09350KgA0z, c23107AxE, interfaceC09350KgA0z, 48), ViewModelKt.getViewModelScope(c23107AxE), 3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new C26841CkR((NetworkVerificationAskQRCodeFragment) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC22352AkD.A1M(EnumC26000CMu.A0W, (EncryptedBackupsBaseFragment) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new C26844CkU((NetworkVerificationScanFriendCodeFragment) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new C26846CkW((NetworkVerificationRestoreSuccessConfirmationFragment) this.A00);
            case 44:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 45:
                ((FbFragmentActivity) this.A00).finish();
                return C0Es.A00;
            case 46:
                EncryptedBackupsTltvFlowActivity encryptedBackupsTltvFlowActivity2 = (EncryptedBackupsTltvFlowActivity) this.A00;
                c273418w = encryptedBackupsTltvFlowActivity2.A02;
                encryptedBackupsTltvFlowActivity = encryptedBackupsTltvFlowActivity2;
                return AbstractC29061Hl.A06(AbstractC22360AkL.A0J(encryptedBackupsTltvFlowActivity, c273418w), 115244);
            case 47:
                EncryptedBackupsSetupFragment encryptedBackupsSetupFragment = ((C24211Bc8) this.A00).A01.A00;
                EncryptedBackupsNuxViewData encryptedBackupsNuxViewDataA1q = encryptedBackupsSetupFragment.A1q();
                AbstractC22355AkG.A13(encryptedBackupsSetupFragment.requireContext(), encryptedBackupsNuxViewDataA1q.A03, (GTB) C273418w.A0D(encryptedBackupsNuxViewDataA1q.A0A), "https://www.facebook.com/help/messenger-app/479091330683112?ref=learn_more");
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C27371Cte c27371Cte = ((C24359BeW) this.A00).A02.A00;
                c22gA0G = AbstractC22357AkI.A0G(c27371Cte.A06);
                c23j = c27371Cte.A02;
                ck8 = CK8.A04;
                c22gA0G.A01(c23j, ck8);
                return C0Es.A00;
            case 49:
                C27371Cte c27371Cte2 = ((C24359BeW) this.A00).A02.A00;
                c22gA0G = AbstractC22357AkI.A0G(c27371Cte2.A06);
                c23j = c27371Cte2.A02;
                ck8 = CK8.A05;
                c22gA0G.A01(c23j, ck8);
                return C0Es.A00;
        }
    }
}
