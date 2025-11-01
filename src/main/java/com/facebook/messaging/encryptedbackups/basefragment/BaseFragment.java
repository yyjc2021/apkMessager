package com.facebook.messaging.encryptedbackups.basefragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet.EbDefaultUpsellBottomSheetViewModel$Lce;
import com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet.EbUpsellBsIntroFragment;
import com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet.EbUpsellPinSetupFragment;
import com.facebook.messaging.encryptedbackups.defaulteb.nux.EbDefaultUpsellFragment;
import com.facebook.messaging.encryptedbackups.defaulteb.nux.EbDefaultUpsellPinHardBlockSetupFragment;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.EotrPinCodeSetupFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmDeleteAndResetPinFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.viewstate.ViewState;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.entrypoints.PinReminderEducationFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderConfirmFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderSetupFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinResetEducationFragment;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.upsell.fragment.StorageSettingsEbUpsellFragment;
import com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationAskQRCodeFragment;
import com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationScanFriendCodeFragment;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.displayqrcode.p044ui.NetworkVerificationDisplayQrCodeFragment;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.scanqrcode.confirmation.NetworkVerificationRestoreSuccessConfirmationFragment;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.scanqrcode.p045ui.NetworkVerificationEnterOtcFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenResetBackupFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenRestoreNuxFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbResetBackupAndCreatePinFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbNuxPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbPinSetupNuxMoreOptionFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbIntroFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbInvalidPinResetFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbInvalidPinResetInterstitialFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbNewUserOnboardingOptOutSettingFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbNuxPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSettingPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupMoreOptionFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupNuxMoreOptionFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupNuxRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupOptOutFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupSettingRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbTransientAutoRestoreFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsPinCreationFailureEbResetFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.GDriveIntroFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.NuxLoadingFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeWaitFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.passkey.p046ui.setup.EbPasskeySetupFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbConfirmRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbEmployeeRecoveryCodeMigrationFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbEmployeeRecoveryCodeMigrationPinSetupFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbProdRecoveryCodeMigrationFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbProdRecoveryCodeMigrationPinSetupFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbNetworkVerificationRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbPinCodeFreshlyCreatedRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreOptionsFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGdriveRestoreFailureFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinDisabledFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinResetYourPinFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinTryAgainFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtcFirstGreetingFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtherStepsToRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsResetYourRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadBackupResetFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadNoBackupsFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadResetBackupUsingPinFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.HighFrictionRestoreIntroFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment.Web2MobileOnboardingFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment.Web2MobileOnboardingPinSetupFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment.Web2MobileResetFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26031CPa;
import p000X.AbstractC26382CcY;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44809L6o;
import p000X.AbstractC62132rj;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass223;
import p000X.BSO;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1DO;
import p000X.C1GB;
import p000X.C21n;
import p000X.C21y;
import p000X.C22465Am5;
import p000X.C22L;
import p000X.C23030Avj;
import p000X.C23061AwO;
import p000X.C23076Awh;
import p000X.C23081Awm;
import p000X.C23096Ax2;
import p000X.C23961BSy;
import p000X.C23D;
import p000X.C24201Bby;
import p000X.C24202Bbz;
import p000X.C24203Bc0;
import p000X.C24204Bc1;
import p000X.C24207Bc4;
import p000X.C24209Bc6;
import p000X.C24210Bc7;
import p000X.C24211Bc8;
import p000X.C24212Bc9;
import p000X.C24213BcA;
import p000X.C24214BcB;
import p000X.C24215BcC;
import p000X.C24216BcD;
import p000X.C24217BcE;
import p000X.C24218BcF;
import p000X.C24219BcG;
import p000X.C24220BcH;
import p000X.C24221BcI;
import p000X.C24223BcK;
import p000X.C24224BcL;
import p000X.C24225BcM;
import p000X.C24227BcO;
import p000X.C24229BcQ;
import p000X.C24353BeQ;
import p000X.C24359BeW;
import p000X.C24360BeX;
import p000X.C24361BeY;
import p000X.C24363Bea;
import p000X.C24364Beb;
import p000X.C24365Bec;
import p000X.C24366Bed;
import p000X.C24495Bgi;
import p000X.C24497Bgk;
import p000X.C24498Bgl;
import p000X.C24599BiO;
import p000X.C24601BiQ;
import p000X.C24602BiR;
import p000X.C24603BiS;
import p000X.C24604BiT;
import p000X.C24674Bjb;
import p000X.C24728BkT;
import p000X.C24729BkU;
import p000X.C24750yX;
import p000X.C24784BlN;
import p000X.C24785BlO;
import p000X.C24786BlP;
import p000X.C24809Blm;
import p000X.C24810Bln;
import p000X.C24811Blo;
import p000X.C24812Blp;
import p000X.C24886Bn1;
import p000X.C24909BnO;
import p000X.C25166BrX;
import p000X.C25204BsG;
import p000X.C25215BsS;
import p000X.C25217BsU;
import p000X.C25674C3h;
import p000X.C26142CTt;
import p000X.C26150CUf;
import p000X.C26167CVp;
import p000X.C26200CYh;
import p000X.C26828CkD;
import p000X.C26833CkI;
import p000X.C26834CkJ;
import p000X.C26835CkK;
import p000X.C26839CkO;
import p000X.C26841CkR;
import p000X.C26844CkU;
import p000X.C26846CkW;
import p000X.C26848CkY;
import p000X.C26849CkZ;
import p000X.C26850Cka;
import p000X.C26851Ckb;
import p000X.C26855Ckf;
import p000X.C26856Ckg;
import p000X.C26864Cko;
import p000X.C26865Ckp;
import p000X.C26866Ckq;
import p000X.C26868Cks;
import p000X.C26869Ckt;
import p000X.C26870Cku;
import p000X.C26871Ckv;
import p000X.C26872Ckw;
import p000X.C26873Ckx;
import p000X.C26874Cky;
import p000X.C26875Ckz;
import p000X.C26876Cl0;
import p000X.C26877Cl1;
import p000X.C26878Cl2;
import p000X.C26879Cl3;
import p000X.C26887ClB;
import p000X.C26888ClC;
import p000X.C27134CpQ;
import p000X.C27135CpR;
import p000X.C272118f;
import p000X.C27279Crs;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27371Cte;
import p000X.C27444CvD;
import p000X.C27445CvE;
import p000X.C27562Cxb;
import p000X.C27609CyX;
import p000X.C27645CzG;
import p000X.C27850D9t;
import p000X.C27856DAm;
import p000X.C28119DMr;
import p000X.C28120DMs;
import p000X.C29677DwW;
import p000X.C29687Dwg;
import p000X.C29688Dwh;
import p000X.C29690Dwj;
import p000X.C2x;
import p000X.C34331dm;
import p000X.C35;
import p000X.C3s;
import p000X.C41681s6;
import p000X.C462021k;
import p000X.C469124m;
import p000X.C57162hE;
import p000X.C93784aG;
import p000X.C93814aK;
import p000X.CK8;
import p000X.CKL;
import p000X.CLB;
import p000X.CLS;
import p000X.CLT;
import p000X.CSU;
import p000X.CTM;
import p000X.CTu;
import p000X.CV2;
import p000X.CW3;
import p000X.CX3;
import p000X.CZK;
import p000X.Cr2;
import p000X.Cw5;
import p000X.DDF;
import p000X.DFH;
import p000X.DMU;
import p000X.E6X;
import p000X.E9P;
import p000X.E9Q;
import p000X.EnumC22467Am7;
import p000X.EnumC25999CMt;
import p000X.EnumC26000CMu;
import p000X.InterfaceC90164Io;
import p000X.NEZ;
import p000X.NL1;
import p000X.NMC;
import p000X.NP1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BaseFragment extends AbstractNavigableFragment {
    public FbUserSession A00;
    public DMU A01;
    public C21y A02;
    public C469124m A03;
    public AnonymousClass223 A04;
    public NMC A05;
    public C93784aG A06;
    public MigColorScheme A07;
    public LithoView A08;

    public static int A01(HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment) {
        return ((Number) hsmPinCodeSetupBaseFragment.A1p().A03.getValue()).intValue();
    }

    public static FbUserSession A02(BaseFragment baseFragment, int i) {
        AbstractC272018e.A05(i);
        return baseFragment.A1b();
    }

    public static Object A03(BaseFragment baseFragment, int i) {
        return AbstractC29061Hl.A06(baseFragment.A1b(), i);
    }

    public static void A04(BaseFragment baseFragment) {
        baseFragment.A1c().A10(new C24886Bn1(baseFragment.A1b(), baseFragment.A1f()));
    }

    public static /* synthetic */ boolean A05(BaseFragment baseFragment) {
        return !baseFragment.A1n() || baseFragment.mFragmentManager.A0T() > 0;
    }

    public static boolean A06(HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment) {
        return !C24750yX.areEqual(hsmPinCodeSetupBaseFragment.A1p().A04.getValue(), ViewState.NoError.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:423:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        String str;
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        C24750yX.A0G(migColorSchemeA0V, 0);
        this.A07 = migColorSchemeA0V;
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C24750yX.A0G(fbUserSessionA0L, 0);
        this.A00 = fbUserSessionA0L;
        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
        C24750yX.A0G(c93784aGA0l, 0);
        this.A06 = c93784aGA0l;
        C469124m c469124m = (C469124m) A03(this, 82162);
        C24750yX.A0G(c469124m, 0);
        this.A03 = c469124m;
        C21y c21y = (C21y) A03(this, 82163);
        C24750yX.A0G(c21y, 0);
        this.A02 = c21y;
        DMU dmu = (DMU) C272118f.A01(82187);
        C24750yX.A0G(dmu, 0);
        this.A01 = dmu;
        NMC nmc = (NMC) C272118f.A01(132367);
        C24750yX.A0G(nmc, 0);
        this.A05 = nmc;
        AnonymousClass223 anonymousClass223 = (AnonymousClass223) C272118f.A01(67219);
        C24750yX.A0G(anonymousClass223, 0);
        this.A04 = anonymousClass223;
        if (A1a().getBoolean("is_initial_eb_nux_screen") && A1n()) {
            NMC nmc2 = this.A05;
            if (nmc2 != null) {
                nmc2.A03("encrypted_backup");
                if (A1n()) {
                }
            }
        } else {
            if (A1n()) {
                return;
            }
            NMC nmc3 = this.A05;
            if (nmc3 != null) {
                if (this instanceof EndOfTheRoadResetBackupUsingPinFragment) {
                    str = "encrypted_backups_end_of_road_pin_only_reset";
                } else if (this instanceof EbOneTimeCodeWaitFragment) {
                    str = "encrypted_backups_one_time_code_wait";
                } else if (this instanceof EncryptedBackupsHsmPinCodeRestoreFragment) {
                    str = "encrypted_backups_hsm_pin_code_restore";
                } else if (this instanceof EbTransientAutoRestoreFragment) {
                    str = "encrypted_backups_restore_backup";
                } else if (this instanceof NuxLoadingFragment) {
                    str = "encrypted_backups_nux_loading";
                } else if (this instanceof EbRestoreOptionsFragment) {
                    str = "encrypted_backups_restore_options";
                } else if (this instanceof HighFrictionRestoreIntroFragment) {
                    str = "encrypted_backups_high_friction_restore_intro";
                } else if (this instanceof EndOfTheRoadNoBackupsFragment) {
                    str = "encrypted_backups_end_of_the_road_no_backups";
                } else if (this instanceof EncryptedBackupsOtcFirstGreetingFragment) {
                    str = "encrypted_backups_otc_first_greeting";
                } else if (this instanceof HsmPinCodeSetupFragment) {
                    HsmPinCodeSetupFragment hsmPinCodeSetupFragment = (HsmPinCodeSetupFragment) this;
                    if (hsmPinCodeSetupFragment instanceof HsmDeleteAndResetPinFragment) {
                        str = ((HsmDeleteAndResetPinFragment) hsmPinCodeSetupFragment) instanceof EotrPinCodeSetupFragment ? "encrypted_backups_end_of_road_pin_code_setup" : "encrypted_backups_rest_backup_and_create_new_hsm_pin_code_setup";
                    } else if (hsmPinCodeSetupFragment instanceof Web2MobileOnboardingPinSetupFragment) {
                        str = "encrypted_backups_web2mobile_onboarding_pin_setup";
                    } else if (hsmPinCodeSetupFragment instanceof EbSettingPinSetupFragment) {
                        str = "encrypted_backups_setting_pin_setup";
                    } else if (hsmPinCodeSetupFragment instanceof EbNuxPinSetupFragment) {
                        EbNuxPinSetupFragment ebNuxPinSetupFragment = (EbNuxPinSetupFragment) hsmPinCodeSetupFragment;
                        if (ebNuxPinSetupFragment instanceof EbInvalidPinResetFragment) {
                            str = "encrypted_backups_invalid_pin_reset";
                        } else if (ebNuxPinSetupFragment instanceof AutoEbNuxPinSetupFragment) {
                            str = "encrypted_backups_auto_eb_create_new_pin_code_setup";
                        } else if (!(ebNuxPinSetupFragment instanceof EbResetBackupAndCreatePinFragment)) {
                            str = "encrypted_backups_nux_pin_setup";
                        }
                    } else {
                        str = hsmPinCodeSetupFragment instanceof PinReminderSetupFragment ? "encrypted_backups_pin_reminder_setup" : hsmPinCodeSetupFragment instanceof EbDefaultUpsellPinHardBlockSetupFragment ? "encrypted_backups_default_upsell_pin_hard_block" : "encrypted_backups_hsm_pin_code_setup";
                    }
                } else if (this instanceof Web2MobileResetFragment) {
                    str = "encrypted_backups_web2mobile_reset";
                } else if (this instanceof Web2MobileOnboardingFragment) {
                    str = "encrypted_backups_web2mobile_onboarding";
                } else if (this instanceof EbPinCodeFreshlyCreatedRestoreFragment) {
                    str = "encrypted_backups_pin_code_freshly_created_restore";
                } else if (this instanceof EbPasskeySetupFragment) {
                    str = "encrypted_backups_passkey_setup";
                } else if (this instanceof EbOneTimeCodeRestoreFragment) {
                    str = "encrypted_backups_one_time_code_restore";
                } else if (this instanceof EbSetupOptOutFragment) {
                    str = "encrypted_backups_setup_opt_out";
                } else if (this instanceof EbSetupRecoveryCodeFragment) {
                    EbSetupRecoveryCodeFragment ebSetupRecoveryCodeFragment = (EbSetupRecoveryCodeFragment) this;
                    str = ebSetupRecoveryCodeFragment instanceof EbSetupSettingRecoveryCodeFragment ? "encrypted_backups_setup_setting_recover_code" : ebSetupRecoveryCodeFragment instanceof EbSetupNuxRecoveryCodeFragment ? "encrypted_backups_setup_nux_recover_code" : "encrypted_backups_setup_recovery_code";
                } else if (this instanceof EbSetupMoreOptionFragment) {
                    EbSetupMoreOptionFragment ebSetupMoreOptionFragment = (EbSetupMoreOptionFragment) this;
                    str = ((ebSetupMoreOptionFragment instanceof EbSetupNuxMoreOptionFragment) || (ebSetupMoreOptionFragment instanceof AutoEbPinSetupNuxMoreOptionFragment)) ? "encrypted_backups_setup_nux_more_option" : "encrypted_backups_setup_more_option";
                } else {
                    str = this instanceof NetworkVerificationEnterOtcFragment ? "encrypted_backups_network_verification_enter_otc" : this instanceof NetworkVerificationRestoreSuccessConfirmationFragment ? "encrypted_backups_network_verification_restore_success_confirm" : this instanceof NetworkVerificationDisplayQrCodeFragment ? "encrypted_backups_network_verification_display_qr_code" : this instanceof EndOfTheRoadBackupResetFragment ? "encrypted_backups_end_of_road_backup_reset" : this instanceof EncryptedBackupsResetYourRecoveryCodeFragment ? "encrypted_backups_reset_your_recovery_code" : this instanceof EncryptedBackupsOtherStepsToRestoreFragment ? "encrypted_backups_other_steps_to_restore" : this instanceof EncryptedBackupsHsmPinTryAgainFragment ? "encrypted_backups_hsm_pin_try_again" : this instanceof EncryptedBackupsHsmPinResetYourPinFragment ? "encrypted_backups_hsm_pin_reset_your_pin" : this instanceof EncryptedBackupsHsmPinDisabledFragment ? "encrypted_backups_hsm_pin_disabled" : this instanceof EncryptedBackupsGdriveRestoreFailureFragment ? "encrypted_backups_gdrive_restore_failure" : this instanceof EbRestoreRecoveryCodeFragment ? "encrypted_backups_restore_recovery_code" : this instanceof EbNetworkVerificationRestoreFragment ? "encrypted_backups_verification_restore" : this instanceof EbProdRecoveryCodeMigrationFragment ? "encrypted_backups_prod_recovery_code_migration" : this instanceof EbEmployeeRecoveryCodeMigrationFragment ? "encrypted_backups_employee_recovery_code_migration" : this instanceof EbConfirmRecoveryCodeFragment ? "encrypted_backups_confirm_recovery_code" : this instanceof GDriveIntroFragment ? "encrypted_backups_gdrive_intro" : this instanceof EncryptedBackupsSetupFragment ? "encrypted_backups_setup" : this instanceof EncryptedBackupsPinCreationFailureEbResetFragment ? "encrypted_backups_pin_creation_failure_reset" : this instanceof EbNewUserOnboardingOptOutSettingFragment ? "encrypted_backups_new_user_onboarding_opt_out" : this instanceof EbInvalidPinResetInterstitialFragment ? "encrypted_backups_invalid_pin_reset_interstitial" : this instanceof EbIntroFragment ? "encrypted_backups_intro" : this instanceof EbEvergreenRestoreNuxFragment ? "encrypted_backups_evergreen_restore_nux_intro" : this instanceof EbEvergreenResetBackupFragment ? "RESTORE_AND_CREATE_BACKUP_UPSELL_NUX_SCREEN_IMPRESSION" : this instanceof NetworkVerificationScanFriendCodeFragment ? "encrypted_backups_network_verification_scan_friend_code" : this instanceof NetworkVerificationAskQRCodeFragment ? "encrypted_backups_verification_ask_qr_code" : this instanceof StorageSettingsEbUpsellFragment ? "encrypted_backups_irb_storage_settings_upsell" : this instanceof PinResetEducationFragment ? "encrypted_backups_pin_reset_education" : this instanceof PinReminderConfirmFragment ? "encrypted_backups_pin_reminder_confirm" : this instanceof PinReminderEducationFragment ? "encrypted_backups_pin_reminder_education" : this instanceof EbDefaultUpsellFragment ? "encrypted_backups_default_upsell" : this instanceof EbProdRecoveryCodeMigrationPinSetupFragment ? "encrypted_backups_prod_recovery_code_migration_pin_setup" : this instanceof EbEmployeeRecoveryCodeMigrationPinSetupFragment ? "encrypted_backups_employee_recovery_code_migration_pin_setup" : this instanceof EbUpsellPinSetupFragment ? "encrypted_backups_upsell_pin_setup" : "encrypted_backups_upsell_bottom_sheet_intro";
                }
                nmc3.A05("encrypted_backup", str, null);
                return;
            }
        }
        C24750yX.A0O("neueNuxFunnelLogger");
        throw C0RU.createAndThrow();
    }

    public final Bundle A1a() {
        Bundle bundle;
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && (bundle = bundle2.getBundle("com.facebook.fragment.BUNDLE_EXTRAS")) != null) {
            return bundle;
        }
        Bundle bundle3 = Bundle.EMPTY;
        C24750yX.A0D(bundle3);
        return bundle3;
    }

    public final FbUserSession A1b() {
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            return fbUserSession;
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    public final LithoView A1c() {
        LithoView lithoView = this.A08;
        if (lithoView != null) {
            return lithoView;
        }
        C24750yX.A0O("_container");
        throw C0RU.createAndThrow();
    }

    public final DMU A1d() {
        DMU dmu = this.A01;
        if (dmu != null) {
            return dmu;
        }
        C24750yX.A0O("setupFlowLogger");
        throw C0RU.createAndThrow();
    }

    public final AnonymousClass223 A1e() {
        AnonymousClass223 anonymousClass223 = this.A04;
        if (anonymousClass223 != null) {
            return anonymousClass223;
        }
        C24750yX.A0O("gatingUtil");
        throw C0RU.createAndThrow();
    }

    public final MigColorScheme A1f() {
        MigColorScheme migColorScheme = this.A07;
        if (migColorScheme != null) {
            return migColorScheme;
        }
        AbstractC22352AkD.A15();
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:1148:0x0e1f, code lost:
    
        if (r0 != null) goto L1149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1149:0x0e21, code lost:
    
        r22 = 2132023603;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1150:0x0e24, code lost:
    
        if (r3 == false) goto L1153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1151:0x0e26, code lost:
    
        r22 = 2132023599;
        r23 = 2132023637;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1152:0x0e2c, code lost:
    
        r1 = r1;
        r13 = new p000X.C25204BsG(r14, r2.A0B, r0, r17, r18, 2132023602, r2.A1p().A06(), r21, r22, r23, r24, r25, true, false, !r2.A1e().A08(), false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1153:0x0e58, code lost:
    
        r23 = 2132023601;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1161:0x0e93, code lost:
    
        if (r0 != null) goto L1149;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1032:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:1036:0x0a54  */
    /* JADX WARN: Removed duplicated region for block: B:1134:0x0db0  */
    /* JADX WARN: Removed duplicated region for block: B:1198:0x0f63  */
    /* JADX WARN: Removed duplicated region for block: B:1200:0x0f69  */
    /* JADX WARN: Removed duplicated region for block: B:1222:0x1006  */
    /* JADX WARN: Removed duplicated region for block: B:1234:0x1069  */
    /* JADX WARN: Removed duplicated region for block: B:1251:0x1162  */
    /* JADX WARN: Removed duplicated region for block: B:1257:0x117d  */
    /* JADX WARN: Removed duplicated region for block: B:1265:0x1193  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:705:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:708:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:710:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:737:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:749:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:792:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:829:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:846:0x0431  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1g() {
        String str;
        HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment;
        boolean zA04;
        boolean zA06;
        boolean zA05;
        FbUserSession fbUserSessionA1b;
        Integer numA0t;
        int iA01;
        MigColorScheme migColorSchemeA1f;
        E6X e6x;
        LithoView lithoView;
        boolean z;
        String str2;
        C27645CzG c27645CzG;
        String str3;
        C462021k c462021k;
        NP1 np1A01;
        FragmentActivity activity;
        FbUserSession fbUserSessionA1b2;
        MigColorScheme migColorSchemeA1f2;
        C0K4 c0k4;
        C24202Bbz c24202Bbz;
        StorageSettingsEbUpsellFragment storageSettingsEbUpsellFragment;
        String str4;
        C24217BcE c24217BcE;
        String str5;
        LithoView lithoView2;
        boolean z2;
        C26142CTt c26142CTt;
        String str6;
        LithoView lithoView3;
        C24601BiQ c24601BiQ;
        boolean z3;
        CV2 cv2;
        String str7;
        boolean z4;
        boolean z5;
        CZK czk;
        boolean z6;
        String str8;
        C24810Bln c24810Bln;
        int i;
        int i2;
        boolean zA052;
        boolean zA23;
        boolean z7;
        int i3;
        C1GB c25204BsG;
        LithoView lithoView4;
        C24353BeQ c24353BeQ;
        LithoView lithoView5;
        boolean z8;
        if (this instanceof EbOneTimeCodeWaitFragment) {
            EbOneTimeCodeWaitFragment ebOneTimeCodeWaitFragment = (EbOneTimeCodeWaitFragment) this;
            LithoView lithoViewA1c = ebOneTimeCodeWaitFragment.A1c();
            FbUserSession fbUserSessionA1b3 = ebOneTimeCodeWaitFragment.A1b();
            MigColorScheme migColorSchemeA1f3 = ebOneTimeCodeWaitFragment.A1f();
            Cr2 cr2 = ebOneTimeCodeWaitFragment.A03;
            if (cr2 != null) {
                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = ebOneTimeCodeWaitFragment.A04;
                str8 = "viewModel";
                if (ebOneTimeCodeRestoreViewModel != null) {
                    List list = (List) ebOneTimeCodeRestoreViewModel.A0W.getValue();
                    boolean zA053 = A05(ebOneTimeCodeWaitFragment);
                    EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel2 = ebOneTimeCodeWaitFragment.A04;
                    if (ebOneTimeCodeRestoreViewModel2 != null) {
                        boolean zA1a = AbstractC22359AkK.A1a(ebOneTimeCodeRestoreViewModel2.A0S);
                        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel3 = ebOneTimeCodeWaitFragment.A04;
                        if (ebOneTimeCodeRestoreViewModel3 != null) {
                            boolean z9 = (ebOneTimeCodeRestoreViewModel3.A0Z && C22465Am5.A00(ebOneTimeCodeRestoreViewModel3.A0A).isHighFrictionRestore) ? ebOneTimeCodeRestoreViewModel3.A0X : !A05(ebOneTimeCodeWaitFragment);
                            EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel4 = ebOneTimeCodeWaitFragment.A04;
                            if (ebOneTimeCodeRestoreViewModel4 != null) {
                                boolean zA1a2 = AbstractC22359AkK.A1a(ebOneTimeCodeRestoreViewModel4.A0M);
                                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel5 = ebOneTimeCodeWaitFragment.A04;
                                if (ebOneTimeCodeRestoreViewModel5 != null) {
                                    Integer num = (Integer) ebOneTimeCodeRestoreViewModel5.A0T.getValue();
                                    EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel6 = ebOneTimeCodeWaitFragment.A04;
                                    if (ebOneTimeCodeRestoreViewModel6 != null) {
                                        if (AbstractC22359AkK.A1a(ebOneTimeCodeRestoreViewModel6.A0O) || AbstractC22359AkK.A1a(ebOneTimeCodeRestoreViewModel6.A0R) || AbstractC22359AkK.A1a(ebOneTimeCodeRestoreViewModel6.A0Q)) {
                                            z8 = true;
                                            C24785BlO c24785BlO = new C24785BlO();
                                            c24785BlO.A00 = fbUserSessionA1b3;
                                            c24785BlO.A02 = migColorSchemeA1f3;
                                            c24785BlO.A01 = cr2;
                                            c24785BlO.A04 = list;
                                            c24785BlO.A08 = zA1a;
                                            c24785BlO.A03 = num;
                                            c24785BlO.A05 = zA1a2;
                                            c24785BlO.A07 = zA053;
                                            c24785BlO.A09 = z9;
                                            c24785BlO.A06 = z8;
                                            lithoView5 = lithoViewA1c;
                                            c24353BeQ = c24785BlO;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            lithoView4 = lithoView5;
                                            c25204BsG = c24353BeQ;
                                        } else {
                                            z8 = false;
                                            if (AbstractC22357AkI.A0V(ebOneTimeCodeRestoreViewModel6.A07).A0B()) {
                                            }
                                            C24785BlO c24785BlO2 = new C24785BlO();
                                            c24785BlO2.A00 = fbUserSessionA1b3;
                                            c24785BlO2.A02 = migColorSchemeA1f3;
                                            c24785BlO2.A01 = cr2;
                                            c24785BlO2.A04 = list;
                                            c24785BlO2.A08 = zA1a;
                                            c24785BlO2.A03 = num;
                                            c24785BlO2.A05 = zA1a2;
                                            c24785BlO2.A07 = zA053;
                                            c24785BlO2.A09 = z9;
                                            c24785BlO2.A06 = z8;
                                            lithoView5 = lithoViewA1c;
                                            c24353BeQ = c24785BlO2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            lithoView4 = lithoView5;
                                            c25204BsG = c24353BeQ;
                                        }
                                        lithoView4.A11(c25204BsG);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                str8 = "componentListener";
            }
            C24750yX.A0O(str8);
        } else {
            if (this instanceof HsmPinCodeSetupFragment) {
                HsmPinCodeSetupFragment hsmPinCodeSetupFragment = (HsmPinCodeSetupFragment) this;
                boolean z10 = hsmPinCodeSetupFragment instanceof EbInvalidPinResetFragment;
                boolean zA042 = C27856DAm.A04(hsmPinCodeSetupFragment);
                boolean zA062 = A06(hsmPinCodeSetupFragment);
                boolean zA054 = C27856DAm.A05(hsmPinCodeSetupFragment);
                if (z10) {
                    if (zA054) {
                        hsmPinCodeSetupFragment.A1c().clearFocus();
                        hsmPinCodeSetupFragment.A1z();
                        hsmPinCodeSetupFragment.A1o().A02();
                    } else {
                        hsmPinCodeSetupFragment.A1o().A05(-1);
                    }
                    LithoView lithoViewA1c2 = hsmPinCodeSetupFragment.A1c();
                    FbUserSession fbUserSessionA1b4 = hsmPinCodeSetupFragment.A1b();
                    Integer numA0t2 = AbstractC22354AkF.A0t(zA042 ? 1 : 0);
                    int iA012 = A01(hsmPinCodeSetupFragment);
                    MigColorScheme migColorSchemeA1f4 = hsmPinCodeSetupFragment.A1f();
                    E6X e6x2 = ((HsmPinCodeSetupBaseFragment) hsmPinCodeSetupFragment).A02;
                    if (e6x2 != null) {
                        int i4 = 2132023603;
                        if (zA042) {
                            i4 = 2132023599;
                            i3 = 2132023637;
                        } else {
                            i3 = 2132023601;
                        }
                        lithoView4 = lithoViewA1c2;
                        c25204BsG = new C25204BsG(fbUserSessionA1b4, hsmPinCodeSetupFragment.A0B, e6x2, migColorSchemeA1f4, numA0t2, 2132023602, hsmPinCodeSetupFragment.A1p().A06(), iA012, i4, i3, zA062, zA054, true, false, false, false, false);
                        lithoView4.A11(c25204BsG);
                        return;
                    }
                    str = "pinListener";
                } else {
                    if (zA054) {
                        hsmPinCodeSetupFragment.A1c().clearFocus();
                        hsmPinCodeSetupFragment.A1z();
                        hsmPinCodeSetupFragment.A1o().A02();
                    } else {
                        hsmPinCodeSetupFragment.A1o().A05(-1);
                    }
                    LithoView lithoViewA1c3 = hsmPinCodeSetupFragment.A1c();
                    FbUserSession fbUserSessionA1b5 = hsmPinCodeSetupFragment.A1b();
                    Integer numA0t3 = AbstractC22354AkF.A0t(zA042 ? 1 : 0);
                    int iA013 = A01(hsmPinCodeSetupFragment);
                    MigColorScheme migColorSchemeA1f5 = hsmPinCodeSetupFragment.A1f();
                    E6X e6x3 = ((HsmPinCodeSetupBaseFragment) hsmPinCodeSetupFragment).A02;
                    if (e6x3 != null) {
                        boolean z11 = hsmPinCodeSetupFragment instanceof HsmDeleteAndResetPinFragment;
                        if (z11) {
                            HsmDeleteAndResetPinFragment hsmDeleteAndResetPinFragment = (HsmDeleteAndResetPinFragment) hsmPinCodeSetupFragment;
                            if (hsmDeleteAndResetPinFragment instanceof EotrPinCodeSetupFragment) {
                                if (hsmDeleteAndResetPinFragment.A1q() == EnumC25999CMt.A0g) {
                                    i = 2132023603;
                                } else if (hsmDeleteAndResetPinFragment.A22()) {
                                    i = 2132022253;
                                } else {
                                    i = 2132022252;
                                    if (zA042) {
                                        i = 2132022251;
                                    }
                                }
                                if (zA042) {
                                    i = 2132023599;
                                }
                            } else {
                                i = 2132022305;
                                if (zA042) {
                                    i = 2132022304;
                                }
                            }
                            int i5 = zA042 ? 2132023637 : 2132023601;
                            if (z11) {
                                if (hsmPinCodeSetupFragment instanceof AutoEbNuxPinSetupFragment) {
                                    i2 = 2132018839;
                                } else if (hsmPinCodeSetupFragment instanceof PinReminderSetupFragment) {
                                    i2 = 2132031700;
                                } else if (!hsmPinCodeSetupFragment.A24()) {
                                    i2 = 2132023602;
                                }
                                String strA06 = hsmPinCodeSetupFragment.A1p().A06();
                                C57162hE c57162hE = hsmPinCodeSetupFragment.A0B;
                                boolean z12 = !hsmPinCodeSetupFragment.A1e().A08();
                                boolean z13 = hsmPinCodeSetupFragment instanceof EotrPinCodeSetupFragment;
                                if (!z13) {
                                }
                                boolean zA232 = hsmPinCodeSetupFragment.A23();
                                if (!(hsmPinCodeSetupFragment instanceof EbNuxPinSetupFragment)) {
                                }
                            } else {
                                HsmDeleteAndResetPinFragment hsmDeleteAndResetPinFragment2 = (HsmDeleteAndResetPinFragment) hsmPinCodeSetupFragment;
                                if (!(hsmDeleteAndResetPinFragment2 instanceof EotrPinCodeSetupFragment)) {
                                    i2 = 2132022306;
                                } else if (!hsmDeleteAndResetPinFragment2.A22()) {
                                    i2 = 2132022254;
                                    if (hsmDeleteAndResetPinFragment2.A1q() == EnumC25999CMt.A0g) {
                                        i2 = 2132021487;
                                    }
                                }
                                String strA062 = hsmPinCodeSetupFragment.A1p().A06();
                                C57162hE c57162hE2 = hsmPinCodeSetupFragment.A0B;
                                boolean z122 = !hsmPinCodeSetupFragment.A1e().A08();
                                boolean z132 = hsmPinCodeSetupFragment instanceof EotrPinCodeSetupFragment;
                                boolean zA1O = !z132 ? AnonymousClass001.A1O(hsmPinCodeSetupFragment.A22() ? 1 : 0) : hsmPinCodeSetupFragment instanceof PinReminderSetupFragment ? !((PinReminderSetupFragment) hsmPinCodeSetupFragment).A03 : false;
                                boolean zA2322 = hsmPinCodeSetupFragment.A23();
                                if (!(hsmPinCodeSetupFragment instanceof EbNuxPinSetupFragment)) {
                                    EbNuxPinSetupFragment ebNuxPinSetupFragment = (EbNuxPinSetupFragment) hsmPinCodeSetupFragment;
                                    if (!(ebNuxPinSetupFragment instanceof AutoEbNuxPinSetupFragment) && !A05(ebNuxPinSetupFragment)) {
                                        zA23 = ebNuxPinSetupFragment.A23();
                                        zA052 = false;
                                        if (!zA23) {
                                        }
                                        if ((hsmPinCodeSetupFragment instanceof AutoEbNuxPinSetupFragment) || !((AutoEbNuxPinSetupFragment) hsmPinCodeSetupFragment).A00) {
                                            z7 = false;
                                            lithoView4 = lithoViewA1c3;
                                            c25204BsG = new C25204BsG(fbUserSessionA1b5, c57162hE2, e6x3, migColorSchemeA1f5, numA0t3, Integer.valueOf(i2), strA062, iA013, i, i5, zA062, zA054, zA052, zA2322, z122, zA1O, z7);
                                        } else {
                                            z7 = true;
                                            if (zA042) {
                                            }
                                            lithoView4 = lithoViewA1c3;
                                            c25204BsG = new C25204BsG(fbUserSessionA1b5, c57162hE2, e6x3, migColorSchemeA1f5, numA0t3, Integer.valueOf(i2), strA062, iA013, i, i5, zA062, zA054, zA052, zA2322, z122, zA1O, z7);
                                        }
                                    }
                                    zA052 = true;
                                    if (hsmPinCodeSetupFragment instanceof AutoEbNuxPinSetupFragment) {
                                        z7 = false;
                                        lithoView4 = lithoViewA1c3;
                                        c25204BsG = new C25204BsG(fbUserSessionA1b5, c57162hE2, e6x3, migColorSchemeA1f5, numA0t3, Integer.valueOf(i2), strA062, iA013, i, i5, zA062, zA054, zA052, zA2322, z122, zA1O, z7);
                                    }
                                } else if (z132) {
                                    if (!C27856DAm.A04(hsmPinCodeSetupFragment)) {
                                        zA052 = false;
                                        if (hsmPinCodeSetupFragment.A22()) {
                                            zA052 = true;
                                        }
                                        if (hsmPinCodeSetupFragment instanceof AutoEbNuxPinSetupFragment) {
                                        }
                                    }
                                } else if (hsmPinCodeSetupFragment instanceof EbDefaultUpsellPinHardBlockSetupFragment) {
                                    zA052 = false;
                                    if (!A05(hsmPinCodeSetupFragment)) {
                                        zA23 = hsmPinCodeSetupFragment.A23();
                                        if (!zA23) {
                                        }
                                        if (hsmPinCodeSetupFragment instanceof AutoEbNuxPinSetupFragment) {
                                        }
                                    }
                                    zA052 = true;
                                    if (hsmPinCodeSetupFragment instanceof AutoEbNuxPinSetupFragment) {
                                    }
                                } else {
                                    zA052 = A05(hsmPinCodeSetupFragment);
                                    if (hsmPinCodeSetupFragment instanceof AutoEbNuxPinSetupFragment) {
                                    }
                                }
                            }
                        } else {
                            if (hsmPinCodeSetupFragment instanceof AutoEbNuxPinSetupFragment) {
                                i = 2132018840;
                                if (zA042) {
                                    i = 2132018835;
                                }
                            } else if (!zA042) {
                                i = 2132023603;
                            }
                            if (zA042) {
                            }
                            if (z11) {
                            }
                        }
                        lithoView4.A11(c25204BsG);
                        return;
                    }
                    str = "pinListener";
                }
            } else if (this instanceof HsmPinCodeRestoreFragment) {
                HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment = (HsmPinCodeRestoreFragment) this;
                boolean zAreEqual = C24750yX.areEqual(hsmPinCodeRestoreFragment.A1o().A05.getValue(), ViewState.Loading.A00);
                LithoView lithoViewA1c4 = hsmPinCodeRestoreFragment.A1c();
                if (hsmPinCodeRestoreFragment instanceof EbPinCodeFreshlyCreatedRestoreFragment) {
                    FbUserSession fbUserSessionA1b6 = hsmPinCodeRestoreFragment.A1b();
                    MigColorScheme migColorSchemeA1f6 = hsmPinCodeRestoreFragment.A1f();
                    C26835CkK c26835CkK = hsmPinCodeRestoreFragment.A01;
                    if (c26835CkK != null) {
                        String strA01 = hsmPinCodeRestoreFragment.A1o().A01();
                        C57162hE c57162hE3 = hsmPinCodeRestoreFragment.A0C;
                        int iA014 = AnonymousClass001.A01(hsmPinCodeRestoreFragment.A1o().A04.getValue());
                        C24728BkT c24728BkT = new C24728BkT();
                        c24728BkT.A01 = fbUserSessionA1b6;
                        c24728BkT.A04 = migColorSchemeA1f6;
                        c24728BkT.A03 = c26835CkK;
                        c24728BkT.A06 = zAreEqual;
                        c24728BkT.A07 = true;
                        c24728BkT.A05 = strA01;
                        c24728BkT.A02 = c57162hE3;
                        c24728BkT.A00 = iA014;
                        c24810Bln = c24728BkT;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoViewA1c4.A11(c24810Bln);
                        str = "viewOrientationLockHelper";
                        C93814aK c93814aK = hsmPinCodeRestoreFragment.A00;
                        if (zAreEqual) {
                            if (c93814aK != null) {
                                c93814aK.A05(-1);
                                return;
                            }
                        } else if (c93814aK != null) {
                            c93814aK.A02();
                            return;
                        }
                    }
                    str8 = "componentListener";
                    C24750yX.A0O(str8);
                } else {
                    FbUserSession fbUserSessionA0L = C18P.A0L(hsmPinCodeRestoreFragment);
                    MigColorScheme migColorSchemeA1f7 = hsmPinCodeRestoreFragment.A1f();
                    C26835CkK c26835CkK2 = hsmPinCodeRestoreFragment.A01;
                    if (c26835CkK2 != null) {
                        boolean zA055 = A05(hsmPinCodeRestoreFragment);
                        String strA012 = hsmPinCodeRestoreFragment.A1o().A01();
                        int iA015 = AnonymousClass001.A01(hsmPinCodeRestoreFragment.A1o().A04.getValue());
                        C57162hE c57162hE4 = hsmPinCodeRestoreFragment.A0C;
                        if (hsmPinCodeRestoreFragment instanceof EncryptedBackupsHsmPinCodeRestoreFragment) {
                            EncryptedBackupsHsmPinCodeRestoreFragment encryptedBackupsHsmPinCodeRestoreFragment = (EncryptedBackupsHsmPinCodeRestoreFragment) hsmPinCodeRestoreFragment;
                            C22465Am5 c22465Am5 = encryptedBackupsHsmPinCodeRestoreFragment.A01;
                            if (c22465Am5 == null) {
                                str8 = "restoreTouchPointProvider";
                            } else {
                                EnumC22467Am7 enumC22467Am7A01 = c22465Am5.A01(C21n.A03);
                                if (encryptedBackupsHsmPinCodeRestoreFragment.A1n() && enumC22467Am7A01.isHighFrictionRestore) {
                                    z6 = encryptedBackupsHsmPinCodeRestoreFragment.A1o().A0N;
                                } else if (encryptedBackupsHsmPinCodeRestoreFragment.mFragmentManager.A0T() <= 0) {
                                    boolean z14 = encryptedBackupsHsmPinCodeRestoreFragment.A1n() ? false : true;
                                    z6 = !z14;
                                }
                            }
                        } else {
                            z6 = true;
                        }
                        C27562Cxb c27562CxbA1o = hsmPinCodeRestoreFragment.A1o();
                        AbstractC26031CPa abstractC26031CPaA03 = ((C27850D9t) c27562CxbA1o.A0K.getValue()).A03(CLB.A05, hsmPinCodeRestoreFragment.A09);
                        c27562CxbA1o.A0H = abstractC26031CPaA03;
                        C24750yX.A0G(fbUserSessionA0L, 1);
                        C24810Bln c24810Bln2 = new C24810Bln();
                        c24810Bln2.A02 = fbUserSessionA0L;
                        c24810Bln2.A06 = migColorSchemeA1f7;
                        c24810Bln2.A04 = c26835CkK2;
                        c24810Bln2.A00 = 2132023639;
                        c24810Bln2.A08 = zAreEqual;
                        c24810Bln2.A0A = zA055;
                        c24810Bln2.A07 = strA012;
                        c24810Bln2.A03 = c57162hE4;
                        c24810Bln2.A01 = iA015;
                        c24810Bln2.A09 = z6;
                        c24810Bln2.A05 = abstractC26031CPaA03;
                        c24810Bln = c24810Bln2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoViewA1c4.A11(c24810Bln);
                        str = "viewOrientationLockHelper";
                        C93814aK c93814aK2 = hsmPinCodeRestoreFragment.A00;
                        if (zAreEqual) {
                        }
                    }
                    C24750yX.A0O(str8);
                }
            } else {
                if (!(this instanceof EbRestoreOptionsFragment)) {
                    if (this instanceof EndOfTheRoadNoBackupsFragment) {
                        EndOfTheRoadNoBackupsFragment endOfTheRoadNoBackupsFragment = (EndOfTheRoadNoBackupsFragment) this;
                        LithoView lithoViewA1c5 = endOfTheRoadNoBackupsFragment.A1c();
                        FbUserSession fbUserSessionA1b7 = endOfTheRoadNoBackupsFragment.A1b();
                        MigColorScheme migColorSchemeA1f8 = endOfTheRoadNoBackupsFragment.A1f();
                        C26878Cl2 c26878Cl2 = (C26878Cl2) endOfTheRoadNoBackupsFragment.A01.getValue();
                        C26167CVp c26167CVp = endOfTheRoadNoBackupsFragment.A00;
                        if (c26167CVp == null) {
                            AbstractC22352AkD.A11();
                        } else {
                            boolean zAreEqual2 = C24750yX.areEqual(c26167CVp.A02.getValue(), C3s.A00);
                            C24750yX.A0G(c26878Cl2, 3);
                            C24365Bec c24365Bec = new C24365Bec();
                            c24365Bec.A00 = fbUserSessionA1b7;
                            c24365Bec.A02 = migColorSchemeA1f8;
                            c24365Bec.A01 = c26878Cl2;
                            c24365Bec.A03 = zAreEqual2;
                            lithoView5 = lithoViewA1c5;
                            c24353BeQ = c24365Bec;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView4 = lithoView5;
                            c25204BsG = c24353BeQ;
                        }
                    } else if (this instanceof HighFrictionRestoreIntroFragment) {
                        HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment = (HighFrictionRestoreIntroFragment) this;
                        LithoView lithoViewA1c6 = highFrictionRestoreIntroFragment.A1c();
                        FbUserSession fbUserSessionA1b8 = highFrictionRestoreIntroFragment.A1b();
                        MigColorScheme migColorSchemeA1f9 = highFrictionRestoreIntroFragment.A1f();
                        C28120DMs c28120DMs = new C28120DMs(highFrictionRestoreIntroFragment);
                        GoogleDriveViewData googleDriveViewData = highFrictionRestoreIntroFragment.A02;
                        if (googleDriveViewData != null) {
                            boolean zA0L = googleDriveViewData.A0L();
                            EnumC22467Am7 enumC22467Am7 = highFrictionRestoreIntroFragment.A03;
                            if (enumC22467Am7 == null) {
                                str7 = "restoreTouchPoint";
                                C24750yX.A0O(str7);
                            } else if (enumC22467Am7.canShowSkip) {
                                z4 = true;
                                Integer numA08 = HighFrictionRestoreIntroFragment.A08(highFrictionRestoreIntroFragment);
                                C24750yX.A0G(numA08, 6);
                                C25166BrX c25166BrX = new C25166BrX();
                                c25166BrX.A00 = fbUserSessionA1b8;
                                c25166BrX.A02 = migColorSchemeA1f9;
                                c25166BrX.A01 = c28120DMs;
                                c25166BrX.A04 = zA0L;
                                c25166BrX.A05 = z4;
                                c25166BrX.A03 = numA08;
                                lithoView5 = lithoViewA1c6;
                                c24353BeQ = c25166BrX;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView4 = lithoView5;
                                c25204BsG = c24353BeQ;
                            } else {
                                GoogleDriveViewData googleDriveViewData2 = highFrictionRestoreIntroFragment.A02;
                                if (googleDriveViewData2 != null) {
                                    z4 = false;
                                    if (googleDriveViewData2.A03) {
                                    }
                                    Integer numA082 = HighFrictionRestoreIntroFragment.A08(highFrictionRestoreIntroFragment);
                                    C24750yX.A0G(numA082, 6);
                                    C25166BrX c25166BrX2 = new C25166BrX();
                                    c25166BrX2.A00 = fbUserSessionA1b8;
                                    c25166BrX2.A02 = migColorSchemeA1f9;
                                    c25166BrX2.A01 = c28120DMs;
                                    c25166BrX2.A04 = zA0L;
                                    c25166BrX2.A05 = z4;
                                    c25166BrX2.A03 = numA082;
                                    lithoView5 = lithoViewA1c6;
                                    c24353BeQ = c25166BrX2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lithoView4 = lithoView5;
                                    c25204BsG = c24353BeQ;
                                }
                                str7 = "googleDriveViewData";
                                C24750yX.A0O(str7);
                            }
                        } else {
                            str7 = "googleDriveViewData";
                            C24750yX.A0O(str7);
                        }
                    } else if (this instanceof EndOfTheRoadResetBackupUsingPinFragment) {
                        EndOfTheRoadResetBackupUsingPinFragment endOfTheRoadResetBackupUsingPinFragment = (EndOfTheRoadResetBackupUsingPinFragment) this;
                        LithoView lithoViewA1c7 = endOfTheRoadResetBackupUsingPinFragment.A1c();
                        FbUserSession fbUserSessionA1b9 = endOfTheRoadResetBackupUsingPinFragment.A1b();
                        MigColorScheme migColorSchemeA1f10 = endOfTheRoadResetBackupUsingPinFragment.A1f();
                        C26879Cl3 c26879Cl3 = (C26879Cl3) endOfTheRoadResetBackupUsingPinFragment.A01.getValue();
                        C23076Awh c23076Awh = endOfTheRoadResetBackupUsingPinFragment.A00;
                        if (c23076Awh == null) {
                            AbstractC22352AkD.A14();
                        } else {
                            Set setA01 = AbstractC22357AkI.A0U(c23076Awh.A00).A01();
                            boolean zContains = setA01 != null ? setA01.contains(CLS.A08) : false;
                            C24750yX.A0G(c26879Cl3, 3);
                            C24366Bed c24366Bed = new C24366Bed();
                            c24366Bed.A00 = fbUserSessionA1b9;
                            c24366Bed.A02 = migColorSchemeA1f10;
                            c24366Bed.A01 = c26879Cl3;
                            c24366Bed.A03 = zContains;
                            lithoView5 = lithoViewA1c7;
                            c24353BeQ = c24366Bed;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView4 = lithoView5;
                            c25204BsG = c24353BeQ;
                        }
                    } else {
                        if (this instanceof EncryptedBackupsOtcFirstGreetingFragment) {
                            EncryptedBackupsOtcFirstGreetingFragment encryptedBackupsOtcFirstGreetingFragment = (EncryptedBackupsOtcFirstGreetingFragment) this;
                            if (encryptedBackupsOtcFirstGreetingFragment.mFragmentManager.A0T() <= 0) {
                                z3 = false;
                                if (!encryptedBackupsOtcFirstGreetingFragment.A1n()) {
                                }
                                LithoView lithoViewA1c8 = encryptedBackupsOtcFirstGreetingFragment.A1c();
                                FbUserSession fbUserSessionA1b10 = encryptedBackupsOtcFirstGreetingFragment.A1b();
                                MigColorScheme migColorSchemeA1f11 = encryptedBackupsOtcFirstGreetingFragment.A1f();
                                C26874Cky c26874Cky = (C26874Cky) encryptedBackupsOtcFirstGreetingFragment.A01.getValue();
                                cv2 = encryptedBackupsOtcFirstGreetingFragment.A00;
                                str7 = "viewData";
                                if (cv2 != null) {
                                    boolean z15 = ((EnumC22467Am7) cv2.A05.getValue()).isHighFrictionRestore ? ((EnumC22467Am7) cv2.A05.getValue()).canShowSkip : !z3;
                                    CV2 cv22 = encryptedBackupsOtcFirstGreetingFragment.A00;
                                    if (cv22 != null) {
                                        boolean zA1W = C18O.A1W(cv22.A05.getValue(), EnumC22467Am7.A07);
                                        C24750yX.A0G(c26874Cky, 3);
                                        C24603BiS c24603BiS = new C24603BiS();
                                        c24603BiS.A00 = fbUserSessionA1b10;
                                        c24603BiS.A02 = migColorSchemeA1f11;
                                        c24603BiS.A01 = c26874Cky;
                                        c24603BiS.A03 = z3;
                                        c24603BiS.A05 = z15;
                                        c24603BiS.A04 = zA1W;
                                        lithoView5 = lithoViewA1c8;
                                        c24353BeQ = c24603BiS;
                                    }
                                }
                                C24750yX.A0O(str7);
                            }
                            z3 = true;
                            LithoView lithoViewA1c82 = encryptedBackupsOtcFirstGreetingFragment.A1c();
                            FbUserSession fbUserSessionA1b102 = encryptedBackupsOtcFirstGreetingFragment.A1b();
                            MigColorScheme migColorSchemeA1f112 = encryptedBackupsOtcFirstGreetingFragment.A1f();
                            C26874Cky c26874Cky2 = (C26874Cky) encryptedBackupsOtcFirstGreetingFragment.A01.getValue();
                            cv2 = encryptedBackupsOtcFirstGreetingFragment.A00;
                            str7 = "viewData";
                            if (cv2 != null) {
                            }
                            C24750yX.A0O(str7);
                        } else {
                            if (this instanceof EbTransientAutoRestoreFragment) {
                                Context context = getContext();
                                if (context != null) {
                                    new C41681s6(context);
                                    A04(this);
                                    return;
                                }
                                return;
                            }
                            if (this instanceof NuxLoadingFragment) {
                                Context context2 = getContext();
                                if (context2 != null) {
                                    new C41681s6(context2);
                                    A04(this);
                                    return;
                                }
                                return;
                            }
                            if (this instanceof Web2MobileResetFragment) {
                                Web2MobileResetFragment web2MobileResetFragment = (Web2MobileResetFragment) this;
                                LithoView lithoViewA1c9 = web2MobileResetFragment.A1c();
                                FbUserSession fbUserSessionA1b11 = web2MobileResetFragment.A1b();
                                MigColorScheme migColorSchemeA1f12 = web2MobileResetFragment.A1f();
                                C26888ClC c26888ClC = (C26888ClC) web2MobileResetFragment.A02.getValue();
                                C24750yX.A0G(c26888ClC, 3);
                                C24229BcQ c24229BcQ = new C24229BcQ();
                                c24229BcQ.A00 = fbUserSessionA1b11;
                                c24229BcQ.A02 = migColorSchemeA1f12;
                                c24229BcQ.A01 = c26888ClC;
                                lithoView5 = lithoViewA1c9;
                                c24353BeQ = c24229BcQ;
                            } else if (this instanceof Web2MobileOnboardingFragment) {
                                Web2MobileOnboardingFragment web2MobileOnboardingFragment = (Web2MobileOnboardingFragment) this;
                                LithoView lithoViewA1c10 = web2MobileOnboardingFragment.A1c();
                                FbUserSession fbUserSessionA1b12 = web2MobileOnboardingFragment.A1b();
                                MigColorScheme migColorSchemeA1f13 = web2MobileOnboardingFragment.A1f();
                                C26887ClB c26887ClB = (C26887ClB) web2MobileOnboardingFragment.A00.getValue();
                                C24750yX.A0G(c26887ClB, 3);
                                C24227BcO c24227BcO = new C24227BcO();
                                c24227BcO.A00 = fbUserSessionA1b12;
                                c24227BcO.A02 = migColorSchemeA1f13;
                                c24227BcO.A01 = c26887ClB;
                                lithoView5 = lithoViewA1c10;
                                c24353BeQ = c24227BcO;
                            } else {
                                if (this instanceof EbPasskeySetupFragment) {
                                    A04(this);
                                    return;
                                }
                                if (this instanceof EbOneTimeCodeRestoreFragment) {
                                    EbOneTimeCodeRestoreFragment ebOneTimeCodeRestoreFragment = (EbOneTimeCodeRestoreFragment) this;
                                    FbUserSession fbUserSessionA0L2 = C18P.A0L(ebOneTimeCodeRestoreFragment);
                                    LithoView lithoViewA1c11 = ebOneTimeCodeRestoreFragment.A1c();
                                    MigColorScheme migColorSchemeA1f14 = ebOneTimeCodeRestoreFragment.A1f();
                                    C27134CpQ c27134CpQ = ebOneTimeCodeRestoreFragment.A03;
                                    if (c27134CpQ != null) {
                                        C57162hE c57162hE5 = ebOneTimeCodeRestoreFragment.A07;
                                        boolean zA056 = A05(ebOneTimeCodeRestoreFragment);
                                        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel7 = ebOneTimeCodeRestoreFragment.A04;
                                        str6 = "viewModel";
                                        if (ebOneTimeCodeRestoreViewModel7 != null) {
                                            com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.ViewState viewState = (com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.ViewState) ebOneTimeCodeRestoreViewModel7.A0L.getValue();
                                            EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel8 = ebOneTimeCodeRestoreFragment.A04;
                                            if (ebOneTimeCodeRestoreViewModel8 != null) {
                                                int iA016 = AnonymousClass001.A01(ebOneTimeCodeRestoreViewModel8.A0H.getValue());
                                                boolean zA1V = C18N.A1V(AbstractC62132rj.A03(), ebOneTimeCodeRestoreFragment.A1e().A06(), 36315726608869374L);
                                                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel9 = ebOneTimeCodeRestoreFragment.A04;
                                                if (ebOneTimeCodeRestoreViewModel9 != null) {
                                                    boolean z16 = (ebOneTimeCodeRestoreViewModel9.A0Z && C22465Am5.A00(ebOneTimeCodeRestoreViewModel9.A0A).isHighFrictionRestore) ? ebOneTimeCodeRestoreViewModel9.A0X : !A05(ebOneTimeCodeRestoreFragment);
                                                    boolean z17 = ebOneTimeCodeRestoreFragment.A06;
                                                    boolean zA0H = ebOneTimeCodeRestoreFragment.A1e().A0H();
                                                    C18O.A1M(fbUserSessionA0L2, 1, viewState);
                                                    C24811Blo c24811Blo = new C24811Blo();
                                                    c24811Blo.A01 = fbUserSessionA0L2;
                                                    c24811Blo.A05 = migColorSchemeA1f14;
                                                    c24811Blo.A03 = c27134CpQ;
                                                    c24811Blo.A04 = viewState;
                                                    c24811Blo.A02 = c57162hE5;
                                                    c24811Blo.A00 = iA016;
                                                    c24811Blo.A08 = zA1V;
                                                    c24811Blo.A07 = zA056;
                                                    c24811Blo.A0A = z16;
                                                    c24811Blo.A06 = z17;
                                                    c24811Blo.A09 = zA0H;
                                                    lithoView5 = lithoViewA1c11;
                                                    c24353BeQ = c24811Blo;
                                                }
                                            }
                                        }
                                    } else {
                                        str6 = "componentListener";
                                    }
                                    C24750yX.A0O(str6);
                                } else if (this instanceof EbSetupRecoveryCodeFragment) {
                                    EbSetupRecoveryCodeFragment ebSetupRecoveryCodeFragment = (EbSetupRecoveryCodeFragment) this;
                                    C27609CyX c27609CyX = ebSetupRecoveryCodeFragment.A01;
                                    str6 = "viewData";
                                    if (c27609CyX != null) {
                                        AbstractC26382CcY.A00(ebSetupRecoveryCodeFragment, c27609CyX.A01);
                                        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(ebSetupRecoveryCodeFragment);
                                        LithoView lithoViewA1c12 = ebSetupRecoveryCodeFragment.A1c();
                                        FbUserSession fbUserSessionA1b13 = ebSetupRecoveryCodeFragment.A1b();
                                        MigColorScheme migColorSchemeA1f15 = ebSetupRecoveryCodeFragment.A1f();
                                        C26851Ckb c26851Ckb = (C26851Ckb) ebSetupRecoveryCodeFragment.A05.getValue();
                                        C27609CyX c27609CyX2 = ebSetupRecoveryCodeFragment.A01;
                                        if (c27609CyX2 != null) {
                                            String str9 = c27609CyX2.A00;
                                            boolean z18 = c27609CyX2.A01;
                                            ShapeDrawable shapeDrawableA0D = AbstractC22357AkI.A0D(C41681s6.A00(c41681s6A0I), 8.0f, ebSetupRecoveryCodeFragment.A1f().Ab7());
                                            boolean zA0F = ebSetupRecoveryCodeFragment.A1e().A0F();
                                            AbstractC22360AkL.A1O(c26851Ckb, str9);
                                            C24674Bjb c24674Bjb = new C24674Bjb();
                                            c24674Bjb.A01 = fbUserSessionA1b13;
                                            c24674Bjb.A03 = migColorSchemeA1f15;
                                            c24674Bjb.A02 = c26851Ckb;
                                            c24674Bjb.A04 = str9;
                                            c24674Bjb.A05 = z18;
                                            c24674Bjb.A00 = shapeDrawableA0D;
                                            c24674Bjb.A06 = zA0F;
                                            lithoView5 = lithoViewA1c12;
                                            c24353BeQ = c24674Bjb;
                                        }
                                    }
                                    C24750yX.A0O(str6);
                                } else if (this instanceof EbSetupOptOutFragment) {
                                    EbSetupOptOutFragment ebSetupOptOutFragment = (EbSetupOptOutFragment) this;
                                    LithoView lithoViewA1c13 = ebSetupOptOutFragment.A1c();
                                    FbUserSession fbUserSessionA1b14 = ebSetupOptOutFragment.A1b();
                                    MigColorScheme migColorSchemeA1f16 = ebSetupOptOutFragment.A1f();
                                    C26850Cka c26850Cka = (C26850Cka) ebSetupOptOutFragment.A04.getValue();
                                    C26150CUf c26150CUf = ebSetupOptOutFragment.A01;
                                    if (c26150CUf == null) {
                                        str6 = "viewData";
                                    } else {
                                        boolean zAreEqual3 = C24750yX.areEqual(c26150CUf.A00.getValue(), C35.A00);
                                        C22L c22l = ebSetupOptOutFragment.A03;
                                        if (c22l == null) {
                                            str6 = "messageExpirationConfig";
                                        } else {
                                            boolean zA03 = c22l.A03(false);
                                            C24750yX.A0G(c26850Cka, 3);
                                            C24497Bgk c24497Bgk = new C24497Bgk();
                                            c24497Bgk.A00 = fbUserSessionA1b14;
                                            c24497Bgk.A02 = migColorSchemeA1f16;
                                            c24497Bgk.A01 = c26850Cka;
                                            c24497Bgk.A04 = zAreEqual3;
                                            c24497Bgk.A03 = zA03;
                                            lithoView5 = lithoViewA1c13;
                                            c24353BeQ = c24497Bgk;
                                        }
                                    }
                                    C24750yX.A0O(str6);
                                } else if (this instanceof EbSetupMoreOptionFragment) {
                                    EbSetupMoreOptionFragment ebSetupMoreOptionFragment = (EbSetupMoreOptionFragment) this;
                                    GoogleDriveViewData googleDriveViewData3 = ebSetupMoreOptionFragment.A02;
                                    if (googleDriveViewData3 != null) {
                                        AbstractC26382CcY.A00(ebSetupMoreOptionFragment, googleDriveViewData3.A0L());
                                        LithoView lithoViewA1c14 = ebSetupMoreOptionFragment.A1c();
                                        if (ebSetupMoreOptionFragment instanceof AutoEbPinSetupNuxMoreOptionFragment) {
                                            AutoEbPinSetupNuxMoreOptionFragment autoEbPinSetupNuxMoreOptionFragment = (AutoEbPinSetupNuxMoreOptionFragment) ebSetupMoreOptionFragment;
                                            FbUserSession fbUserSessionA1b15 = autoEbPinSetupNuxMoreOptionFragment.A1b();
                                            MigColorScheme migColorSchemeA1f17 = autoEbPinSetupNuxMoreOptionFragment.A1f();
                                            C26856Ckg c26856Ckg = (C26856Ckg) autoEbPinSetupNuxMoreOptionFragment.A01.getValue();
                                            C27371Cte c27371Cte = ((EbSetupMoreOptionFragment) autoEbPinSetupNuxMoreOptionFragment).A04;
                                            if (c27371Cte != null) {
                                                CK8 ck8 = (CK8) c27371Cte.A02.getValue();
                                                C18O.A1N(c26856Ckg, 3, ck8);
                                                C24359BeW c24359BeW = new C24359BeW();
                                                c24359BeW.A00 = fbUserSessionA1b15;
                                                c24359BeW.A03 = migColorSchemeA1f17;
                                                c24359BeW.A02 = c26856Ckg;
                                                c24359BeW.A01 = ck8;
                                                lithoView5 = lithoViewA1c14;
                                                c24353BeQ = c24359BeW;
                                            } else {
                                                AbstractC22352AkD.A11();
                                            }
                                        } else {
                                            FbUserSession fbUserSessionA1b16 = ebSetupMoreOptionFragment.A1b();
                                            MigColorScheme migColorSchemeA1f18 = ebSetupMoreOptionFragment.A1f();
                                            C26855Ckf c26855Ckf = (C26855Ckf) ebSetupMoreOptionFragment.A0A.getValue();
                                            CK8 ck82 = ebSetupMoreOptionFragment.A03;
                                            GoogleDriveViewData googleDriveViewData4 = ebSetupMoreOptionFragment.A02;
                                            if (googleDriveViewData4 != null) {
                                                boolean zA0L2 = googleDriveViewData4.A0L();
                                                C27371Cte c27371Cte2 = ebSetupMoreOptionFragment.A04;
                                                if (c27371Cte2 != null) {
                                                    CK8 ck83 = (CK8) c27371Cte2.A02.getValue();
                                                    C27371Cte c27371Cte3 = ebSetupMoreOptionFragment.A04;
                                                    if (c27371Cte3 != null) {
                                                        ebSetupMoreOptionFragment.A1b();
                                                        HashSet hashSetA0x = AnonymousClass001.A0x();
                                                        hashSetA0x.add(CK8.A04);
                                                        InterfaceC90164Io interfaceC90164IoA0b = AbstractC22361AkM.A0b(c27371Cte3.A03);
                                                        C1DO c1doA03 = AbstractC62132rj.A03();
                                                        if (!C18N.A1V(c1doA03, interfaceC90164IoA0b, 36315726611556369L)) {
                                                            hashSetA0x.add(CK8.A03);
                                                        }
                                                        if (c27371Cte3.A0B || !C18N.A1V(c1doA03, AbstractC22361AkM.A0b(c27371Cte3.A03), 2342158735823218691L)) {
                                                            hashSetA0x.add(CK8.A02);
                                                        }
                                                        if (!c27371Cte3.A0B) {
                                                            AnonymousClass223 anonymousClass223A0V = AbstractC22357AkI.A0V(c27371Cte3.A03);
                                                            FbUserSession fbUserSession = c27371Cte3.A01;
                                                            C24750yX.A0G(fbUserSession, 0);
                                                            if (((C34331dm) C273418w.A0D(anonymousClass223A0V.A00)).A03(fbUserSession, 75)) {
                                                                hashSetA0x.add(CK8.A06);
                                                            }
                                                        }
                                                        AbstractC22360AkL.A1O(c26855Ckf, ck82);
                                                        C24750yX.A0G(ck83, 6);
                                                        C25217BsU c25217BsU = new C25217BsU();
                                                        c25217BsU.A00 = fbUserSessionA1b16;
                                                        c25217BsU.A04 = migColorSchemeA1f18;
                                                        c25217BsU.A03 = c26855Ckf;
                                                        c25217BsU.A01 = ck82;
                                                        c25217BsU.A06 = zA0L2;
                                                        c25217BsU.A02 = ck83;
                                                        c25217BsU.A05 = hashSetA0x;
                                                        lithoView5 = lithoViewA1c14;
                                                        c24353BeQ = c25217BsU;
                                                    } else {
                                                        AbstractC22352AkD.A11();
                                                    }
                                                } else {
                                                    AbstractC22352AkD.A11();
                                                }
                                            }
                                        }
                                    }
                                    str = "googleDriveViewData";
                                } else if (this instanceof NetworkVerificationRestoreSuccessConfirmationFragment) {
                                    NetworkVerificationRestoreSuccessConfirmationFragment networkVerificationRestoreSuccessConfirmationFragment = (NetworkVerificationRestoreSuccessConfirmationFragment) this;
                                    LithoView lithoViewA1c15 = networkVerificationRestoreSuccessConfirmationFragment.A1c();
                                    FbUserSession fbUserSessionA1b17 = networkVerificationRestoreSuccessConfirmationFragment.A1b();
                                    MigColorScheme migColorSchemeA1f19 = networkVerificationRestoreSuccessConfirmationFragment.A1f();
                                    C26846CkW c26846CkW = (C26846CkW) networkVerificationRestoreSuccessConfirmationFragment.A00.getValue();
                                    C24750yX.A0G(c26846CkW, 3);
                                    C24207Bc4 c24207Bc4 = new C24207Bc4();
                                    c24207Bc4.A00 = fbUserSessionA1b17;
                                    c24207Bc4.A02 = migColorSchemeA1f19;
                                    c24207Bc4.A01 = c26846CkW;
                                    lithoView5 = lithoViewA1c15;
                                    c24353BeQ = c24207Bc4;
                                } else if (this instanceof EndOfTheRoadBackupResetFragment) {
                                    EndOfTheRoadBackupResetFragment endOfTheRoadBackupResetFragment = (EndOfTheRoadBackupResetFragment) this;
                                    LithoView lithoViewA1c16 = endOfTheRoadBackupResetFragment.A1c();
                                    FbUserSession fbUserSessionA1b18 = endOfTheRoadBackupResetFragment.A1b();
                                    MigColorScheme migColorSchemeA1f20 = endOfTheRoadBackupResetFragment.A1f();
                                    C26877Cl1 c26877Cl1 = (C26877Cl1) endOfTheRoadBackupResetFragment.A02.getValue();
                                    C24750yX.A0G(c26877Cl1, 3);
                                    C24225BcM c24225BcM = new C24225BcM();
                                    c24225BcM.A00 = fbUserSessionA1b18;
                                    c24225BcM.A02 = migColorSchemeA1f20;
                                    c24225BcM.A01 = c26877Cl1;
                                    lithoView5 = lithoViewA1c16;
                                    c24353BeQ = c24225BcM;
                                } else if (this instanceof EncryptedBackupsResetYourRecoveryCodeFragment) {
                                    EncryptedBackupsResetYourRecoveryCodeFragment encryptedBackupsResetYourRecoveryCodeFragment = (EncryptedBackupsResetYourRecoveryCodeFragment) this;
                                    FbUserSession fbUserSessionA0L3 = C18P.A0L(encryptedBackupsResetYourRecoveryCodeFragment);
                                    LithoView lithoViewA1c17 = encryptedBackupsResetYourRecoveryCodeFragment.A1c();
                                    MigColorScheme migColorSchemeA1f21 = encryptedBackupsResetYourRecoveryCodeFragment.A1f();
                                    C26876Cl0 c26876Cl0 = encryptedBackupsResetYourRecoveryCodeFragment.A01;
                                    if (c26876Cl0 != null) {
                                        C23030Avj c23030AvjA07 = EncryptedBackupsBaseFragment.A07(encryptedBackupsResetYourRecoveryCodeFragment, "https://www.facebook.com/help/messenger-app/3357856081116516?ref=learn_more", C29677DwW.A00(encryptedBackupsResetYourRecoveryCodeFragment, fbUserSessionA0L3, 44));
                                        C24750yX.A0G(fbUserSessionA0L3, 1);
                                        C24364Beb c24364Beb = new C24364Beb();
                                        c24364Beb.A01 = fbUserSessionA0L3;
                                        c24364Beb.A03 = migColorSchemeA1f21;
                                        c24364Beb.A02 = c26876Cl0;
                                        c24364Beb.A00 = c23030AvjA07;
                                        c24601BiQ = c24364Beb;
                                        lithoView3 = lithoViewA1c17;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        lithoView3.A10(c24601BiQ);
                                        return;
                                    }
                                    str = "resetRecoveryCodeListener";
                                } else if (this instanceof EncryptedBackupsOtherStepsToRestoreFragment) {
                                    EncryptedBackupsOtherStepsToRestoreFragment encryptedBackupsOtherStepsToRestoreFragment = (EncryptedBackupsOtherStepsToRestoreFragment) this;
                                    LithoView lithoViewA1c18 = encryptedBackupsOtherStepsToRestoreFragment.A1c();
                                    FbUserSession fbUserSessionA1b19 = encryptedBackupsOtherStepsToRestoreFragment.A1b();
                                    MigColorScheme migColorSchemeA1f22 = encryptedBackupsOtherStepsToRestoreFragment.A1f();
                                    C26875Ckz c26875Ckz = encryptedBackupsOtherStepsToRestoreFragment.A01;
                                    if (c26875Ckz != null) {
                                        C23030Avj c23030AvjA072 = EncryptedBackupsBaseFragment.A07(encryptedBackupsOtherStepsToRestoreFragment, "https://www.facebook.com/help/messenger-app/431055522328649?ref=learn_more", C29690Dwj.A01(encryptedBackupsOtherStepsToRestoreFragment, 15));
                                        boolean zA057 = A05(encryptedBackupsOtherStepsToRestoreFragment);
                                        boolean zA1n = encryptedBackupsOtherStepsToRestoreFragment.A1a().getBoolean("is_from_deep_link") ? true : encryptedBackupsOtherStepsToRestoreFragment.A1n();
                                        C24750yX.A0G(c23030AvjA072, 4);
                                        C24604BiT c24604BiT = new C24604BiT();
                                        c24604BiT.A01 = fbUserSessionA1b19;
                                        c24604BiT.A03 = migColorSchemeA1f22;
                                        c24604BiT.A02 = c26875Ckz;
                                        c24604BiT.A00 = c23030AvjA072;
                                        c24604BiT.A05 = zA057;
                                        c24604BiT.A04 = zA1n;
                                        c24601BiQ = c24604BiT;
                                        lithoView3 = lithoViewA1c18;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        lithoView3.A10(c24601BiQ);
                                        return;
                                    }
                                    str = "otherStepsToRestoreListener";
                                } else {
                                    if (this instanceof EncryptedBackupsHsmPinTryAgainFragment) {
                                        EncryptedBackupsHsmPinTryAgainFragment encryptedBackupsHsmPinTryAgainFragment = (EncryptedBackupsHsmPinTryAgainFragment) this;
                                        LithoView lithoViewA1c19 = encryptedBackupsHsmPinTryAgainFragment.A1c();
                                        if (C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(encryptedBackupsHsmPinTryAgainFragment.A03), 36315726622042202L)) {
                                            MigColorScheme migColorSchemeA1f23 = encryptedBackupsHsmPinTryAgainFragment.A1f();
                                            C26873Ckx c26873Ckx = encryptedBackupsHsmPinTryAgainFragment.A02;
                                            if (c26873Ckx != null) {
                                                CTM ctm = encryptedBackupsHsmPinTryAgainFragment.A00;
                                                if (ctm == null) {
                                                    str6 = "hsmPinTryAgainViewData";
                                                } else {
                                                    boolean z19 = C18O.A1Y(((C469124m) AbstractC29061Hl.A06(ctm.A00, 82162)).A00(), true) && AbstractC22357AkI.A0V(ctm.A01).A0C();
                                                    int i6 = encryptedBackupsHsmPinTryAgainFragment.A1a().getInt("attempts_left");
                                                    long j = encryptedBackupsHsmPinTryAgainFragment.A1a().getLong("backoff_interval_millis");
                                                    C24602BiR c24602BiR = new C24602BiR();
                                                    c24602BiR.A04 = migColorSchemeA1f23;
                                                    c24602BiR.A03 = c26873Ckx;
                                                    c24602BiR.A05 = z19;
                                                    c24602BiR.A00 = i6;
                                                    c24602BiR.A01 = j;
                                                    c24602BiR.A02 = C273518x.A00(32777);
                                                    c24601BiQ = c24602BiR;
                                                    lithoView3 = lithoViewA1c19;
                                                }
                                            } else {
                                                str6 = "pinLockedComponentListener";
                                            }
                                            C24750yX.A0O(str6);
                                        } else {
                                            FbUserSession fbUserSessionA1b20 = encryptedBackupsHsmPinTryAgainFragment.A1b();
                                            MigColorScheme migColorSchemeA1f24 = encryptedBackupsHsmPinTryAgainFragment.A1f();
                                            Cw5 cw5 = encryptedBackupsHsmPinTryAgainFragment.A01;
                                            if (cw5 != null) {
                                                int i7 = encryptedBackupsHsmPinTryAgainFragment.A1a().getInt("attempts_left");
                                                long j2 = encryptedBackupsHsmPinTryAgainFragment.A1a().getLong("backoff_interval_millis");
                                                String strA0x = AbstractC22354AkF.A0x(encryptedBackupsHsmPinTryAgainFragment, 2132023627);
                                                DFH dfhA01 = DFH.A01(encryptedBackupsHsmPinTryAgainFragment, 3);
                                                C24786BlP c24786BlP = new C24786BlP();
                                                c24786BlP.A03 = fbUserSessionA1b20;
                                                c24786BlP.A06 = migColorSchemeA1f24;
                                                c24786BlP.A05 = cw5;
                                                c24786BlP.A00 = i7;
                                                c24786BlP.A01 = j2;
                                                c24786BlP.A08 = true;
                                                c24786BlP.A09 = true;
                                                c24786BlP.A07 = strA0x;
                                                c24786BlP.A02 = dfhA01;
                                                c24786BlP.A04 = C273518x.A00(32777);
                                                c24601BiQ = c24786BlP;
                                                lithoView3 = lithoViewA1c19;
                                            }
                                            str6 = "componentListener";
                                            C24750yX.A0O(str6);
                                        }
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        lithoView3.A10(c24601BiQ);
                                        return;
                                    }
                                    if (this instanceof EncryptedBackupsHsmPinResetYourPinFragment) {
                                        EncryptedBackupsHsmPinResetYourPinFragment encryptedBackupsHsmPinResetYourPinFragment = (EncryptedBackupsHsmPinResetYourPinFragment) this;
                                        FbUserSession fbUserSessionA0L4 = C18P.A0L(encryptedBackupsHsmPinResetYourPinFragment);
                                        LithoView lithoViewA1c20 = encryptedBackupsHsmPinResetYourPinFragment.A1c();
                                        MigColorScheme migColorSchemeA1f25 = encryptedBackupsHsmPinResetYourPinFragment.A1f();
                                        C26872Ckw c26872Ckw = encryptedBackupsHsmPinResetYourPinFragment.A01;
                                        if (c26872Ckw != null) {
                                            C23030Avj c23030AvjA073 = EncryptedBackupsBaseFragment.A07(encryptedBackupsHsmPinResetYourPinFragment, "https://www.facebook.com/help/messenger-app/479091330683112?ref=learn_more", C29690Dwj.A01(encryptedBackupsHsmPinResetYourPinFragment, 13));
                                            C24750yX.A0G(fbUserSessionA0L4, 1);
                                            C24363Bea c24363Bea = new C24363Bea();
                                            c24363Bea.A01 = fbUserSessionA0L4;
                                            c24363Bea.A03 = migColorSchemeA1f25;
                                            c24363Bea.A02 = c26872Ckw;
                                            c24363Bea.A00 = c23030AvjA073;
                                            c24601BiQ = c24363Bea;
                                            lithoView3 = lithoViewA1c20;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            lithoView3.A10(c24601BiQ);
                                            return;
                                        }
                                        str = "resetPinListener";
                                    } else if (this instanceof EncryptedBackupsHsmPinDisabledFragment) {
                                        EncryptedBackupsHsmPinDisabledFragment encryptedBackupsHsmPinDisabledFragment = (EncryptedBackupsHsmPinDisabledFragment) this;
                                        LithoView lithoViewA1c21 = encryptedBackupsHsmPinDisabledFragment.A1c();
                                        if (C18N.A1V(AbstractC62132rj.A03(), encryptedBackupsHsmPinDisabledFragment.A1e().A06(), 36315726622042202L)) {
                                            MigColorScheme migColorSchemeA1f26 = encryptedBackupsHsmPinDisabledFragment.A1f();
                                            C26870Cku c26870Cku = encryptedBackupsHsmPinDisabledFragment.A02;
                                            if (c26870Cku != null) {
                                                C27279Crs c27279Crs = encryptedBackupsHsmPinDisabledFragment.A01;
                                                if (c27279Crs == null) {
                                                    str6 = "hsmPinDisabledViewData";
                                                } else {
                                                    boolean z20 = C18O.A1Y(((C469124m) AbstractC29061Hl.A06(c27279Crs.A00, 82162)).A00(), true) && AbstractC22357AkI.A0V(c27279Crs.A01).A0C();
                                                    C24224BcL c24224BcL = new C24224BcL();
                                                    c24224BcL.A01 = migColorSchemeA1f26;
                                                    c24224BcL.A00 = c26870Cku;
                                                    c24224BcL.A02 = z20;
                                                    lithoView5 = lithoViewA1c21;
                                                    c24353BeQ = c24224BcL;
                                                }
                                            } else {
                                                str6 = "eotrComponentListener";
                                            }
                                            C24750yX.A0O(str6);
                                        } else {
                                            FbUserSession fbUserSessionA1b21 = encryptedBackupsHsmPinDisabledFragment.A1b();
                                            MigColorScheme migColorSchemeA1f27 = encryptedBackupsHsmPinDisabledFragment.A1f();
                                            C26871Ckv c26871Ckv = encryptedBackupsHsmPinDisabledFragment.A03;
                                            if (c26871Ckv != null) {
                                                C24909BnO c24909BnO = new C24909BnO();
                                                c24909BnO.A00 = fbUserSessionA1b21;
                                                c24909BnO.A02 = migColorSchemeA1f27;
                                                c24909BnO.A01 = c26871Ckv;
                                                lithoView5 = lithoViewA1c21;
                                                c24353BeQ = c24909BnO;
                                            }
                                            str6 = "componentListener";
                                            C24750yX.A0O(str6);
                                        }
                                    } else if (this instanceof EncryptedBackupsGdriveRestoreFailureFragment) {
                                        EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment = (EncryptedBackupsGdriveRestoreFailureFragment) this;
                                        LithoView lithoViewA1c22 = encryptedBackupsGdriveRestoreFailureFragment.A1c();
                                        MigColorScheme migColorSchemeA1f28 = encryptedBackupsGdriveRestoreFailureFragment.A1f();
                                        C26869Ckt c26869Ckt = (C26869Ckt) encryptedBackupsGdriveRestoreFailureFragment.A07.getValue();
                                        CTu cTu = encryptedBackupsGdriveRestoreFailureFragment.A03;
                                        if (cTu != null) {
                                            boolean z21 = C18O.A1Y(AbstractC22357AkI.A0U(cTu.A02).A00(), true) && AbstractC22357AkI.A0V(cTu.A01).A0C();
                                            CTu cTu2 = encryptedBackupsGdriveRestoreFailureFragment.A03;
                                            if (cTu2 != null) {
                                                CSU csu = AbstractC22357AkI.A0U(cTu2.A02).A00;
                                                String str10 = csu != null ? csu.A00 : null;
                                                CTu cTu3 = encryptedBackupsGdriveRestoreFailureFragment.A03;
                                                if (cTu3 != null) {
                                                    boolean z22 = cTu3.A03;
                                                    C24750yX.A0G(c26869Ckt, 2);
                                                    C24498Bgl c24498Bgl = new C24498Bgl();
                                                    c24498Bgl.A01 = migColorSchemeA1f28;
                                                    c24498Bgl.A00 = c26869Ckt;
                                                    c24498Bgl.A03 = z21;
                                                    c24498Bgl.A02 = str10;
                                                    c24498Bgl.A04 = z22;
                                                    lithoView5 = lithoViewA1c22;
                                                    c24353BeQ = c24498Bgl;
                                                }
                                            }
                                        }
                                        C24750yX.A0O("viewData");
                                    } else if (this instanceof EbRestoreRecoveryCodeFragment) {
                                        EbRestoreRecoveryCodeFragment ebRestoreRecoveryCodeFragment = (EbRestoreRecoveryCodeFragment) this;
                                        LithoView lithoViewA1c23 = ebRestoreRecoveryCodeFragment.A1c();
                                        C41681s6 c41681s6 = ebRestoreRecoveryCodeFragment.A00;
                                        if (c41681s6 == null) {
                                            str4 = "componentContext";
                                        } else {
                                            ShapeDrawable shapeDrawableA0D2 = AbstractC22357AkI.A0D(C41681s6.A00(c41681s6), 8.0f, ebRestoreRecoveryCodeFragment.A1f().Ab7());
                                            FbUserSession fbUserSessionA0L5 = C18P.A0L(ebRestoreRecoveryCodeFragment);
                                            MigColorScheme migColorSchemeA1f29 = ebRestoreRecoveryCodeFragment.A1f();
                                            C27135CpR c27135CpR = ebRestoreRecoveryCodeFragment.A03;
                                            if (c27135CpR != null) {
                                                boolean zA1U = AbstractC22359AkK.A1U(ebRestoreRecoveryCodeFragment.A1q().A04);
                                                boolean zA1U2 = AbstractC22359AkK.A1U(ebRestoreRecoveryCodeFragment.A1q().A05);
                                                C26142CTt c26142CTt2 = ebRestoreRecoveryCodeFragment.A04;
                                                str4 = "viewData";
                                                if (c26142CTt2 != null) {
                                                    C469124m c469124m = ((BaseFragment) ebRestoreRecoveryCodeFragment).A03;
                                                    if (c469124m != null) {
                                                        boolean zA1Y = C18O.A1Y(c469124m.A00(), true);
                                                        C22465Am5 c22465Am52 = (C22465Am5) C273418w.A0D(c26142CTt2.A03);
                                                        C21n c21n = C21n.A03;
                                                        if (c22465Am52.A01(c21n).isHighFrictionRestore && zA1Y) {
                                                            z2 = true;
                                                            if (!AbstractC22357AkI.A0V(c26142CTt2.A01).A0C()) {
                                                            }
                                                            boolean zA058 = A05(ebRestoreRecoveryCodeFragment);
                                                            C57162hE c57162hE6 = ebRestoreRecoveryCodeFragment.A05;
                                                            AbstractC26031CPa abstractC26031CPaA032 = ((C27850D9t) ebRestoreRecoveryCodeFragment.A06.getValue()).A03(CLB.A02, AbstractC22361AkM.A1W(ebRestoreRecoveryCodeFragment));
                                                            c26142CTt = ebRestoreRecoveryCodeFragment.A04;
                                                            if (c26142CTt != null) {
                                                                if (ebRestoreRecoveryCodeFragment.mFragmentManager.A0T() <= 0) {
                                                                    boolean z23 = ebRestoreRecoveryCodeFragment.A1n() ? false : true;
                                                                    boolean zA1U3 = AbstractC22359AkK.A1U(ebRestoreRecoveryCodeFragment.A1q().A04);
                                                                    if (!((C22465Am5) C273418w.A0D(c26142CTt.A03)).A01(c21n).isHighFrictionRestore) {
                                                                        zA1U3 = !z23;
                                                                    }
                                                                    AbstractC165617oR.A1U(fbUserSessionA0L5, 1, c57162hE6);
                                                                    C24812Blp c24812Blp = new C24812Blp();
                                                                    c24812Blp.A01 = fbUserSessionA0L5;
                                                                    c24812Blp.A05 = migColorSchemeA1f29;
                                                                    c24812Blp.A03 = c27135CpR;
                                                                    c24812Blp.A0A = z2;
                                                                    c24812Blp.A06 = zA1U;
                                                                    c24812Blp.A08 = zA1U2;
                                                                    c24812Blp.A07 = zA058;
                                                                    c24812Blp.A02 = c57162hE6;
                                                                    c24812Blp.A00 = shapeDrawableA0D2;
                                                                    c24812Blp.A09 = zA1U3;
                                                                    c24812Blp.A04 = abstractC26031CPaA032;
                                                                    lithoView5 = lithoViewA1c23;
                                                                    c24353BeQ = c24812Blp;
                                                                }
                                                            }
                                                        }
                                                        z2 = false;
                                                        boolean zA0582 = A05(ebRestoreRecoveryCodeFragment);
                                                        C57162hE c57162hE62 = ebRestoreRecoveryCodeFragment.A05;
                                                        AbstractC26031CPa abstractC26031CPaA0322 = ((C27850D9t) ebRestoreRecoveryCodeFragment.A06.getValue()).A03(CLB.A02, AbstractC22361AkM.A1W(ebRestoreRecoveryCodeFragment));
                                                        c26142CTt = ebRestoreRecoveryCodeFragment.A04;
                                                        if (c26142CTt != null) {
                                                        }
                                                    } else {
                                                        str4 = "vdStatusRepo";
                                                    }
                                                }
                                            } else {
                                                str4 = "enterRecoveryCodeNuxListener";
                                            }
                                        }
                                        C24750yX.A0O(str4);
                                    } else {
                                        if (!(this instanceof EbNetworkVerificationRestoreFragment)) {
                                            if (this instanceof EbProdRecoveryCodeMigrationFragment) {
                                                EbProdRecoveryCodeMigrationFragment ebProdRecoveryCodeMigrationFragment = (EbProdRecoveryCodeMigrationFragment) this;
                                                LithoView lithoViewA1c24 = ebProdRecoveryCodeMigrationFragment.A1c();
                                                FbUserSession fbUserSessionA1b22 = ebProdRecoveryCodeMigrationFragment.A1b();
                                                MigColorScheme migColorSchemeA1f30 = ebProdRecoveryCodeMigrationFragment.A1f();
                                                C26866Ckq c26866Ckq = (C26866Ckq) ebProdRecoveryCodeMigrationFragment.A05.getValue();
                                                boolean zA08 = EbProdRecoveryCodeMigrationFragment.A08(ebProdRecoveryCodeMigrationFragment);
                                                C24750yX.A0G(c26866Ckq, 3);
                                                C24361BeY c24361BeY = new C24361BeY();
                                                c24361BeY.A00 = fbUserSessionA1b22;
                                                c24361BeY.A02 = migColorSchemeA1f30;
                                                c24361BeY.A01 = c26866Ckq;
                                                c24361BeY.A03 = zA08;
                                                c24601BiQ = c24361BeY;
                                                lithoView3 = lithoViewA1c24;
                                            } else {
                                                if (this instanceof EbEmployeeRecoveryCodeMigrationFragment) {
                                                    EbEmployeeRecoveryCodeMigrationFragment ebEmployeeRecoveryCodeMigrationFragment = (EbEmployeeRecoveryCodeMigrationFragment) this;
                                                    LithoView lithoViewA1c25 = ebEmployeeRecoveryCodeMigrationFragment.A1c();
                                                    FbUserSession fbUserSessionA0L6 = C18P.A0L(ebEmployeeRecoveryCodeMigrationFragment);
                                                    MigColorScheme migColorSchemeA1f31 = ebEmployeeRecoveryCodeMigrationFragment.A1f();
                                                    CX3 cx3 = ebEmployeeRecoveryCodeMigrationFragment.A00;
                                                    if (cx3 == null) {
                                                        str4 = "viewData";
                                                    } else {
                                                        boolean zAreEqual4 = C24750yX.areEqual(cx3.A00.getValue(), C25674C3h.A00);
                                                        boolean zA082 = EbEmployeeRecoveryCodeMigrationFragment.A08(ebEmployeeRecoveryCodeMigrationFragment);
                                                        C26865Ckp c26865Ckp = new C26865Ckp(ebEmployeeRecoveryCodeMigrationFragment);
                                                        C23D c23d = ebEmployeeRecoveryCodeMigrationFragment.A01;
                                                        if (c23d == null) {
                                                            str4 = "endgameGatingUtil";
                                                        } else {
                                                            boolean zA1X = C18N.A1X(AbstractC93744aC.A0L(c23d.A00), 36324024481633395L);
                                                            C24750yX.A0G(fbUserSessionA0L6, 1);
                                                            C24601BiQ c24601BiQ2 = new C24601BiQ();
                                                            c24601BiQ2.A00 = fbUserSessionA0L6;
                                                            c24601BiQ2.A02 = migColorSchemeA1f31;
                                                            c24601BiQ2.A03 = zAreEqual4;
                                                            c24601BiQ2.A04 = zA082;
                                                            c24601BiQ2.A01 = c26865Ckp;
                                                            c24601BiQ2.A05 = zA1X;
                                                            c24601BiQ = c24601BiQ2;
                                                            lithoView3 = lithoViewA1c25;
                                                        }
                                                    }
                                                } else if (this instanceof EbConfirmRecoveryCodeFragment) {
                                                    EbConfirmRecoveryCodeFragment ebConfirmRecoveryCodeFragment = (EbConfirmRecoveryCodeFragment) this;
                                                    LithoView lithoViewA1c26 = ebConfirmRecoveryCodeFragment.A1c();
                                                    C41681s6 c41681s62 = ebConfirmRecoveryCodeFragment.A00;
                                                    if (c41681s62 == null) {
                                                        str = "componentContext";
                                                    } else {
                                                        ShapeDrawable shapeDrawableA0D3 = AbstractC22357AkI.A0D(C41681s6.A00(c41681s62), 8.0f, ebConfirmRecoveryCodeFragment.A1f().Ab7());
                                                        FbUserSession fbUserSessionA1b23 = ebConfirmRecoveryCodeFragment.A1b();
                                                        MigColorScheme migColorSchemeA1f32 = ebConfirmRecoveryCodeFragment.A1f();
                                                        C26864Cko c26864Cko = (C26864Cko) ebConfirmRecoveryCodeFragment.A04.getValue();
                                                        boolean zA059 = A05(ebConfirmRecoveryCodeFragment);
                                                        boolean zA1U4 = AbstractC22359AkK.A1U(ebConfirmRecoveryCodeFragment.A1q().A04);
                                                        boolean zA1U5 = AbstractC22359AkK.A1U(ebConfirmRecoveryCodeFragment.A1q().A05);
                                                        C57162hE c57162hE7 = ebConfirmRecoveryCodeFragment.A03;
                                                        AbstractC165617oR.A1U(c26864Cko, 3, c57162hE7);
                                                        C24729BkU c24729BkU = new C24729BkU();
                                                        c24729BkU.A01 = fbUserSessionA1b23;
                                                        c24729BkU.A04 = migColorSchemeA1f32;
                                                        c24729BkU.A03 = c26864Cko;
                                                        c24729BkU.A00 = shapeDrawableA0D3;
                                                        c24729BkU.A06 = zA059;
                                                        c24729BkU.A05 = zA1U4;
                                                        c24729BkU.A07 = zA1U5;
                                                        c24729BkU.A02 = c57162hE7;
                                                        lithoView5 = lithoViewA1c26;
                                                        c24353BeQ = c24729BkU;
                                                    }
                                                } else {
                                                    if (this instanceof GDriveIntroFragment) {
                                                        GDriveIntroFragment gDriveIntroFragment = (GDriveIntroFragment) this;
                                                        LithoView lithoViewA1c27 = gDriveIntroFragment.A1c();
                                                        fbUserSessionA1b2 = gDriveIntroFragment.A1b();
                                                        migColorSchemeA1f2 = gDriveIntroFragment.A1f();
                                                        c0k4 = gDriveIntroFragment.A02;
                                                        lithoView2 = lithoViewA1c27;
                                                    } else {
                                                        if (!(this instanceof EncryptedBackupsSetupFragment)) {
                                                            if (this instanceof EncryptedBackupsPinCreationFailureEbResetFragment) {
                                                                EncryptedBackupsPinCreationFailureEbResetFragment encryptedBackupsPinCreationFailureEbResetFragment = (EncryptedBackupsPinCreationFailureEbResetFragment) this;
                                                                FbUserSession fbUserSessionA1b24 = encryptedBackupsPinCreationFailureEbResetFragment.A1b();
                                                                MigColorScheme migColorSchemeA1f33 = encryptedBackupsPinCreationFailureEbResetFragment.A1f();
                                                                E9P e9p = (E9P) encryptedBackupsPinCreationFailureEbResetFragment.A00.getValue();
                                                                C24750yX.A0G(e9p, 3);
                                                                C24218BcF c24218BcF = new C24218BcF();
                                                                c24218BcF.A00 = fbUserSessionA1b24;
                                                                c24218BcF.A02 = migColorSchemeA1f33;
                                                                c24218BcF.A01 = e9p;
                                                                storageSettingsEbUpsellFragment = encryptedBackupsPinCreationFailureEbResetFragment;
                                                                c24202Bbz = c24218BcF;
                                                            } else if (this instanceof EbNewUserOnboardingOptOutSettingFragment) {
                                                                EbNewUserOnboardingOptOutSettingFragment ebNewUserOnboardingOptOutSettingFragment = (EbNewUserOnboardingOptOutSettingFragment) this;
                                                                LithoView lithoViewA1c28 = ebNewUserOnboardingOptOutSettingFragment.A1c();
                                                                FbUserSession fbUserSessionA0L7 = C18P.A0L(ebNewUserOnboardingOptOutSettingFragment);
                                                                MigColorScheme migColorSchemeA1f34 = ebNewUserOnboardingOptOutSettingFragment.A1f();
                                                                C26849CkZ c26849CkZ = (C26849CkZ) ebNewUserOnboardingOptOutSettingFragment.A01.getValue();
                                                                C18P.A1J(fbUserSessionA0L7, c26849CkZ);
                                                                C24216BcD c24216BcD = new C24216BcD();
                                                                c24216BcD.A00 = fbUserSessionA0L7;
                                                                c24216BcD.A02 = migColorSchemeA1f34;
                                                                c24216BcD.A01 = c26849CkZ;
                                                                lithoView5 = lithoViewA1c28;
                                                                c24353BeQ = c24216BcD;
                                                            } else if (this instanceof EbInvalidPinResetInterstitialFragment) {
                                                                EbInvalidPinResetInterstitialFragment ebInvalidPinResetInterstitialFragment = (EbInvalidPinResetInterstitialFragment) this;
                                                                FbUserSession fbUserSessionA1b25 = ebInvalidPinResetInterstitialFragment.A1b();
                                                                MigColorScheme migColorSchemeA1f35 = ebInvalidPinResetInterstitialFragment.A1f();
                                                                E9P e9p2 = (E9P) ebInvalidPinResetInterstitialFragment.A03.getValue();
                                                                C26200CYh c26200CYh = ebInvalidPinResetInterstitialFragment.A01;
                                                                str = "viewData";
                                                                if (c26200CYh != null) {
                                                                    boolean z24 = !c26200CYh.A01();
                                                                    C26200CYh c26200CYh2 = ebInvalidPinResetInterstitialFragment.A01;
                                                                    if (c26200CYh2 != null) {
                                                                        boolean z25 = ((C21n) AbstractC22358AkJ.A0x(AbstractC22361AkM.A0v(c26200CYh2.A03))) == C21n.A04;
                                                                        C26200CYh c26200CYh3 = ebInvalidPinResetInterstitialFragment.A01;
                                                                        if (c26200CYh3 != null) {
                                                                            boolean zAreEqual5 = C24750yX.areEqual(c26200CYh3.A02.getValue(), C2x.A00);
                                                                            C24750yX.A0G(e9p2, 3);
                                                                            C24599BiO c24599BiO = new C24599BiO();
                                                                            c24599BiO.A00 = fbUserSessionA1b25;
                                                                            c24599BiO.A02 = migColorSchemeA1f35;
                                                                            c24599BiO.A01 = e9p2;
                                                                            c24599BiO.A05 = z24;
                                                                            c24599BiO.A04 = z25;
                                                                            c24599BiO.A03 = zAreEqual5;
                                                                            storageSettingsEbUpsellFragment = ebInvalidPinResetInterstitialFragment;
                                                                            c24202Bbz = c24599BiO;
                                                                        }
                                                                    }
                                                                }
                                                            } else if (this instanceof EbIntroFragment) {
                                                                EbIntroFragment ebIntroFragment = (EbIntroFragment) this;
                                                                LithoView lithoViewA1c29 = ebIntroFragment.A1c();
                                                                fbUserSessionA1b2 = ebIntroFragment.A1b();
                                                                migColorSchemeA1f2 = ebIntroFragment.A1f();
                                                                c0k4 = ebIntroFragment.A02;
                                                                lithoView2 = lithoViewA1c29;
                                                            } else if (this instanceof EbEvergreenRestoreNuxFragment) {
                                                                EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment = (EbEvergreenRestoreNuxFragment) this;
                                                                LithoView lithoViewA1c30 = ebEvergreenRestoreNuxFragment.A1c();
                                                                boolean zA09 = EbEvergreenRestoreNuxFragment.A09(ebEvergreenRestoreNuxFragment);
                                                                FbUserSession fbUserSessionA1b26 = ebEvergreenRestoreNuxFragment.A1b();
                                                                MigColorScheme migColorSchemeA1f36 = ebEvergreenRestoreNuxFragment.A1f();
                                                                C28119DMr c28119DMr = new C28119DMr(ebEvergreenRestoreNuxFragment);
                                                                if (zA09) {
                                                                    GoogleDriveViewData googleDriveViewData5 = ebEvergreenRestoreNuxFragment.A02;
                                                                    if (googleDriveViewData5 != null) {
                                                                        boolean zA0L3 = googleDriveViewData5.A0L();
                                                                        C24360BeX c24360BeX = new C24360BeX();
                                                                        c24360BeX.A00 = fbUserSessionA1b26;
                                                                        c24360BeX.A02 = migColorSchemeA1f36;
                                                                        c24360BeX.A01 = c28119DMr;
                                                                        c24360BeX.A03 = zA0L3;
                                                                        lithoView5 = lithoViewA1c30;
                                                                        c24353BeQ = c24360BeX;
                                                                    }
                                                                    str = "googleDriveViewData";
                                                                } else {
                                                                    C24220BcH c24220BcH = new C24220BcH();
                                                                    c24220BcH.A00 = fbUserSessionA1b26;
                                                                    c24220BcH.A02 = migColorSchemeA1f36;
                                                                    c24220BcH.A01 = c28119DMr;
                                                                    lithoView5 = lithoViewA1c30;
                                                                    c24353BeQ = c24220BcH;
                                                                }
                                                            } else if (this instanceof EbEvergreenResetBackupFragment) {
                                                                EbEvergreenResetBackupFragment ebEvergreenResetBackupFragment = (EbEvergreenResetBackupFragment) this;
                                                                LithoView lithoViewA1c31 = ebEvergreenResetBackupFragment.A1c();
                                                                FbUserSession fbUserSessionA0L8 = C18P.A0L(ebEvergreenResetBackupFragment);
                                                                MigColorScheme migColorSchemeA1f37 = ebEvergreenResetBackupFragment.A1f();
                                                                C26848CkY c26848CkY = (C26848CkY) ebEvergreenResetBackupFragment.A02.getValue();
                                                                C18P.A1J(fbUserSessionA0L8, c26848CkY);
                                                                C24221BcI c24221BcI = new C24221BcI();
                                                                c24221BcI.A00 = fbUserSessionA0L8;
                                                                c24221BcI.A02 = migColorSchemeA1f37;
                                                                c24221BcI.A01 = c26848CkY;
                                                                lithoView5 = lithoViewA1c31;
                                                                c24353BeQ = c24221BcI;
                                                            } else if (this instanceof NetworkVerificationScanFriendCodeFragment) {
                                                                NetworkVerificationScanFriendCodeFragment networkVerificationScanFriendCodeFragment = (NetworkVerificationScanFriendCodeFragment) this;
                                                                LithoView lithoViewA1c32 = networkVerificationScanFriendCodeFragment.A1c();
                                                                FbUserSession fbUserSessionA1b27 = networkVerificationScanFriendCodeFragment.A1b();
                                                                MigColorScheme migColorSchemeA1f38 = networkVerificationScanFriendCodeFragment.A1f();
                                                                C26844CkU c26844CkU = (C26844CkU) networkVerificationScanFriendCodeFragment.A01.getValue();
                                                                C24750yX.A0G(c26844CkU, 3);
                                                                C24204Bc1 c24204Bc1 = new C24204Bc1();
                                                                c24204Bc1.A00 = fbUserSessionA1b27;
                                                                c24204Bc1.A02 = migColorSchemeA1f38;
                                                                c24204Bc1.A01 = c26844CkU;
                                                                lithoView5 = lithoViewA1c32;
                                                                c24353BeQ = c24204Bc1;
                                                            } else if (this instanceof NetworkVerificationAskQRCodeFragment) {
                                                                NetworkVerificationAskQRCodeFragment networkVerificationAskQRCodeFragment = (NetworkVerificationAskQRCodeFragment) this;
                                                                LithoView lithoViewA1c33 = networkVerificationAskQRCodeFragment.A1c();
                                                                FbUserSession fbUserSessionA1b28 = networkVerificationAskQRCodeFragment.A1b();
                                                                MigColorScheme migColorSchemeA1f39 = networkVerificationAskQRCodeFragment.A1f();
                                                                C26841CkR c26841CkR = (C26841CkR) networkVerificationAskQRCodeFragment.A01.getValue();
                                                                C24750yX.A0G(c26841CkR, 3);
                                                                C24203Bc0 c24203Bc0 = new C24203Bc0();
                                                                c24203Bc0.A00 = fbUserSessionA1b28;
                                                                c24203Bc0.A02 = migColorSchemeA1f39;
                                                                c24203Bc0.A01 = c26841CkR;
                                                                lithoView5 = lithoViewA1c33;
                                                                c24353BeQ = c24203Bc0;
                                                            } else if (this instanceof StorageSettingsEbUpsellFragment) {
                                                                StorageSettingsEbUpsellFragment storageSettingsEbUpsellFragment2 = (StorageSettingsEbUpsellFragment) this;
                                                                FbUserSession fbUserSessionA1b29 = storageSettingsEbUpsellFragment2.A1b();
                                                                MigColorScheme migColorSchemeA1f40 = storageSettingsEbUpsellFragment2.A1f();
                                                                C26839CkO c26839CkO = (C26839CkO) storageSettingsEbUpsellFragment2.A02.getValue();
                                                                C24750yX.A0G(c26839CkO, 3);
                                                                C24202Bbz c24202Bbz2 = new C24202Bbz();
                                                                c24202Bbz2.A00 = fbUserSessionA1b29;
                                                                c24202Bbz2.A02 = migColorSchemeA1f40;
                                                                c24202Bbz2.A01 = c26839CkO;
                                                                storageSettingsEbUpsellFragment = storageSettingsEbUpsellFragment2;
                                                                c24202Bbz = c24202Bbz2;
                                                            } else if (this instanceof PinResetEducationFragment) {
                                                                PinResetEducationFragment pinResetEducationFragment = (PinResetEducationFragment) this;
                                                                LithoView lithoViewA1c34 = pinResetEducationFragment.A1c();
                                                                FbUserSession fbUserSessionA1b30 = pinResetEducationFragment.A1b();
                                                                MigColorScheme migColorSchemeA1f41 = pinResetEducationFragment.A1f();
                                                                boolean zAreEqual6 = C24750yX.areEqual(pinResetEducationFragment.A01, "fullscreen");
                                                                C29687Dwg c29687DwgA01 = C29687Dwg.A01(pinResetEducationFragment, 49);
                                                                C29688Dwh c29688DwhA01 = C29688Dwh.A01(pinResetEducationFragment, 0);
                                                                C24495Bgi c24495Bgi = new C24495Bgi();
                                                                c24495Bgi.A00 = fbUserSessionA1b30;
                                                                c24495Bgi.A01 = migColorSchemeA1f41;
                                                                c24495Bgi.A04 = zAreEqual6;
                                                                c24495Bgi.A03 = c29687DwgA01;
                                                                c24495Bgi.A02 = c29688DwhA01;
                                                                lithoView5 = lithoViewA1c34;
                                                                c24353BeQ = c24495Bgi;
                                                            } else if (this instanceof PinReminderConfirmFragment) {
                                                                PinReminderConfirmFragment pinReminderConfirmFragment = (PinReminderConfirmFragment) this;
                                                                C23096Ax2 c23096Ax2 = pinReminderConfirmFragment.A01;
                                                                if (c23096Ax2 == null) {
                                                                    str2 = "viewModel";
                                                                } else {
                                                                    BSO bso = (BSO) c23096Ax2.A08.getValue();
                                                                    if (bso.A02) {
                                                                        boolean z26 = pinReminderConfirmFragment.A04;
                                                                        str2 = "logger";
                                                                        C27645CzG c27645CzG2 = pinReminderConfirmFragment.A02;
                                                                        if (z26) {
                                                                            if (c27645CzG2 != null) {
                                                                                c27645CzG2.A01("HIGH_FRICTION_PIN_REMINDER_SUCCESS");
                                                                                c27645CzG = pinReminderConfirmFragment.A02;
                                                                                if (c27645CzG != null) {
                                                                                    str3 = "HIGH";
                                                                                    c27645CzG.A04(str3, "PIN_REMEMBERED");
                                                                                    c462021k = pinReminderConfirmFragment.A00;
                                                                                    if (c462021k != null) {
                                                                                        str2 = "pinReminderV2Provider";
                                                                                    } else {
                                                                                        if (pinReminderConfirmFragment.A04) {
                                                                                            np1A01 = C462021k.A01(c462021k);
                                                                                        } else {
                                                                                            int iA06 = C462021k.A01(c462021k).A06();
                                                                                            np1A01 = C462021k.A01(c462021k);
                                                                                            if (iA06 != 2) {
                                                                                                np1A01.A09();
                                                                                            }
                                                                                            AbstractC165607oQ.A1D(pinReminderConfirmFragment.requireContext(), 2132030516, 0);
                                                                                            activity = pinReminderConfirmFragment.getActivity();
                                                                                            if (activity != null) {
                                                                                                activity.setResult(-1);
                                                                                            }
                                                                                            AbstractC22359AkK.A1C(pinReminderConfirmFragment);
                                                                                        }
                                                                                        np1A01.A0D(0);
                                                                                        AbstractC165607oQ.A1D(pinReminderConfirmFragment.requireContext(), 2132030516, 0);
                                                                                        activity = pinReminderConfirmFragment.getActivity();
                                                                                        if (activity != null) {
                                                                                        }
                                                                                        AbstractC22359AkK.A1C(pinReminderConfirmFragment);
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else if (c27645CzG2 != null) {
                                                                            c27645CzG2.A01("LOW_FRICTION_PIN_REMINDER_SUCCESS");
                                                                            c27645CzG = pinReminderConfirmFragment.A02;
                                                                            if (c27645CzG != null) {
                                                                                str3 = "LOW";
                                                                                c27645CzG.A04(str3, "PIN_REMEMBERED");
                                                                                c462021k = pinReminderConfirmFragment.A00;
                                                                                if (c462021k != null) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    String str11 = bso.A00;
                                                                    if (str11 == null || str11.length() == 0) {
                                                                        z = false;
                                                                        LithoView lithoViewA1c35 = pinReminderConfirmFragment.A1c();
                                                                        FbUserSession fbUserSessionA1b31 = pinReminderConfirmFragment.A1b();
                                                                        MigColorScheme migColorSchemeA1f42 = pinReminderConfirmFragment.A1f();
                                                                        boolean z27 = bso.A01;
                                                                        C26834CkJ c26834CkJ = (C26834CkJ) pinReminderConfirmFragment.A05.getValue();
                                                                        boolean z28 = pinReminderConfirmFragment.A04;
                                                                        C29687Dwg c29687DwgA012 = C29687Dwg.A01(pinReminderConfirmFragment, 48);
                                                                        C24750yX.A0G(c26834CkJ, 8);
                                                                        C24809Blm c24809Blm = new C24809Blm();
                                                                        c24809Blm.A03 = fbUserSessionA1b31;
                                                                        c24809Blm.A05 = migColorSchemeA1f42;
                                                                        c24809Blm.A08 = z27;
                                                                        c24809Blm.A06 = str11;
                                                                        c24809Blm.A04 = c26834CkJ;
                                                                        c24809Blm.A02 = 2132030518;
                                                                        c24809Blm.A00 = 2132030517;
                                                                        c24809Blm.A01 = 2132022821;
                                                                        c24809Blm.A09 = z28;
                                                                        c24809Blm.A0A = z;
                                                                        c24809Blm.A07 = c29687DwgA012;
                                                                        lithoView5 = lithoViewA1c35;
                                                                        c24353BeQ = c24809Blm;
                                                                    } else {
                                                                        z = true;
                                                                        if (!pinReminderConfirmFragment.A04) {
                                                                        }
                                                                        LithoView lithoViewA1c352 = pinReminderConfirmFragment.A1c();
                                                                        FbUserSession fbUserSessionA1b312 = pinReminderConfirmFragment.A1b();
                                                                        MigColorScheme migColorSchemeA1f422 = pinReminderConfirmFragment.A1f();
                                                                        boolean z272 = bso.A01;
                                                                        C26834CkJ c26834CkJ2 = (C26834CkJ) pinReminderConfirmFragment.A05.getValue();
                                                                        boolean z282 = pinReminderConfirmFragment.A04;
                                                                        C29687Dwg c29687DwgA0122 = C29687Dwg.A01(pinReminderConfirmFragment, 48);
                                                                        C24750yX.A0G(c26834CkJ2, 8);
                                                                        C24809Blm c24809Blm2 = new C24809Blm();
                                                                        c24809Blm2.A03 = fbUserSessionA1b312;
                                                                        c24809Blm2.A05 = migColorSchemeA1f422;
                                                                        c24809Blm2.A08 = z272;
                                                                        c24809Blm2.A06 = str11;
                                                                        c24809Blm2.A04 = c26834CkJ2;
                                                                        c24809Blm2.A02 = 2132030518;
                                                                        c24809Blm2.A00 = 2132030517;
                                                                        c24809Blm2.A01 = 2132022821;
                                                                        c24809Blm2.A09 = z282;
                                                                        c24809Blm2.A0A = z;
                                                                        c24809Blm2.A07 = c29687DwgA0122;
                                                                        lithoView5 = lithoViewA1c352;
                                                                        c24353BeQ = c24809Blm2;
                                                                    }
                                                                }
                                                                C24750yX.A0O(str2);
                                                            } else if (this instanceof PinReminderEducationFragment) {
                                                                PinReminderEducationFragment pinReminderEducationFragment = (PinReminderEducationFragment) this;
                                                                LithoView lithoViewA1c36 = pinReminderEducationFragment.A1c();
                                                                FbUserSession fbUserSessionA1b32 = pinReminderEducationFragment.A1b();
                                                                MigColorScheme migColorSchemeA1f43 = pinReminderEducationFragment.A1f();
                                                                C26833CkI c26833CkI = (C26833CkI) pinReminderEducationFragment.A03.getValue();
                                                                C24750yX.A0G(c26833CkI, 3);
                                                                C24201Bby c24201Bby = new C24201Bby();
                                                                c24201Bby.A00 = fbUserSessionA1b32;
                                                                c24201Bby.A02 = migColorSchemeA1f43;
                                                                c24201Bby.A01 = c26833CkI;
                                                                lithoView5 = lithoViewA1c36;
                                                                c24353BeQ = c24201Bby;
                                                            } else if (this instanceof EbProdRecoveryCodeMigrationPinSetupFragment) {
                                                                hsmPinCodeSetupBaseFragment = (HsmPinCodeSetupBaseFragment) this;
                                                                zA04 = C27856DAm.A04(hsmPinCodeSetupBaseFragment);
                                                                zA06 = A06(hsmPinCodeSetupBaseFragment);
                                                                zA05 = C27856DAm.A05(hsmPinCodeSetupBaseFragment);
                                                                C93814aK c93814aKA1o = hsmPinCodeSetupBaseFragment.A1o();
                                                                if (zA05) {
                                                                    c93814aKA1o.A02();
                                                                } else {
                                                                    c93814aKA1o.A05(-1);
                                                                }
                                                                LithoView lithoViewA1c37 = hsmPinCodeSetupBaseFragment.A1c();
                                                                fbUserSessionA1b = hsmPinCodeSetupBaseFragment.A1b();
                                                                numA0t = AbstractC22354AkF.A0t(zA04 ? 1 : 0);
                                                                iA01 = A01(hsmPinCodeSetupBaseFragment);
                                                                migColorSchemeA1f = hsmPinCodeSetupBaseFragment.A1f();
                                                                e6x = hsmPinCodeSetupBaseFragment.A02;
                                                                lithoView = lithoViewA1c37;
                                                            } else {
                                                                if (this instanceof EbEmployeeRecoveryCodeMigrationPinSetupFragment) {
                                                                    hsmPinCodeSetupBaseFragment = (HsmPinCodeSetupBaseFragment) this;
                                                                    zA04 = C27856DAm.A04(hsmPinCodeSetupBaseFragment);
                                                                    zA06 = A06(hsmPinCodeSetupBaseFragment);
                                                                    zA05 = C27856DAm.A05(hsmPinCodeSetupBaseFragment);
                                                                    C93814aK c93814aKA1o2 = hsmPinCodeSetupBaseFragment.A1o();
                                                                    if (zA05) {
                                                                        c93814aKA1o2.A02();
                                                                    } else {
                                                                        c93814aKA1o2.A05(-1);
                                                                    }
                                                                    LithoView lithoViewA1c38 = hsmPinCodeSetupBaseFragment.A1c();
                                                                    fbUserSessionA1b = hsmPinCodeSetupBaseFragment.A1b();
                                                                    numA0t = AbstractC22354AkF.A0t(zA04 ? 1 : 0);
                                                                    iA01 = A01(hsmPinCodeSetupBaseFragment);
                                                                    migColorSchemeA1f = hsmPinCodeSetupBaseFragment.A1f();
                                                                    e6x = hsmPinCodeSetupBaseFragment.A02;
                                                                    lithoView = lithoViewA1c38;
                                                                } else if (this instanceof EbUpsellPinSetupFragment) {
                                                                    HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment2 = (HsmPinCodeSetupBaseFragment) this;
                                                                    boolean zA043 = C27856DAm.A04(hsmPinCodeSetupBaseFragment2);
                                                                    boolean zA063 = A06(hsmPinCodeSetupBaseFragment2);
                                                                    boolean zA0510 = C27856DAm.A05(hsmPinCodeSetupBaseFragment2);
                                                                    C93814aK c93814aKA1o3 = hsmPinCodeSetupBaseFragment2.A1o();
                                                                    if (zA0510) {
                                                                        c93814aKA1o3.A02();
                                                                    } else {
                                                                        c93814aKA1o3.A05(-1);
                                                                    }
                                                                    FbUserSession fbUserSessionA0L9 = C18P.A0L(hsmPinCodeSetupBaseFragment2);
                                                                    LithoView lithoViewA1c39 = hsmPinCodeSetupBaseFragment2.A1c();
                                                                    Integer numA0t4 = AbstractC22354AkF.A0t(zA043 ? 1 : 0);
                                                                    MigColorScheme migColorSchemeA1f44 = hsmPinCodeSetupBaseFragment2.A1f();
                                                                    E6X e6x4 = hsmPinCodeSetupBaseFragment2.A02;
                                                                    if (e6x4 != null) {
                                                                        int iA017 = A01(hsmPinCodeSetupBaseFragment2);
                                                                        int i8 = zA043 ? 2132021491 : 2132021494;
                                                                        String strA063 = hsmPinCodeSetupBaseFragment2.A1p().A06();
                                                                        AbstractC22360AkL.A1N(fbUserSessionA0L9, numA0t4);
                                                                        C24784BlN c24784BlN = new C24784BlN();
                                                                        c24784BlN.A02 = fbUserSessionA0L9;
                                                                        c24784BlN.A04 = migColorSchemeA1f44;
                                                                        c24784BlN.A03 = e6x4;
                                                                        c24784BlN.A05 = numA0t4;
                                                                        c24784BlN.A01 = i8;
                                                                        c24784BlN.A00 = iA017;
                                                                        c24784BlN.A07 = zA063;
                                                                        c24784BlN.A06 = strA063;
                                                                        c24784BlN.A08 = zA0510;
                                                                        c24784BlN.A09 = zA043;
                                                                        lithoView5 = lithoViewA1c39;
                                                                        c24353BeQ = c24784BlN;
                                                                    }
                                                                } else {
                                                                    if (!(this instanceof EbUpsellBsIntroFragment)) {
                                                                        return;
                                                                    }
                                                                    EbUpsellBsIntroFragment ebUpsellBsIntroFragment = (EbUpsellBsIntroFragment) this;
                                                                    LithoView lithoViewA1c40 = ebUpsellBsIntroFragment.A1c();
                                                                    FbUserSession fbUserSessionA1b33 = ebUpsellBsIntroFragment.A1b();
                                                                    MigColorScheme migColorSchemeA1f45 = ebUpsellBsIntroFragment.A1f();
                                                                    C26828CkD c26828CkD = ebUpsellBsIntroFragment.A01;
                                                                    if (c26828CkD == null) {
                                                                        str = "componentListener";
                                                                    } else {
                                                                        C23081Awm c23081Awm = ebUpsellBsIntroFragment.A00;
                                                                        if (c23081Awm == null) {
                                                                            str = "viewModel";
                                                                        } else {
                                                                            EbDefaultUpsellBottomSheetViewModel$Lce ebDefaultUpsellBottomSheetViewModel$Lce = (EbDefaultUpsellBottomSheetViewModel$Lce) c23081Awm.A0B.getValue();
                                                                            C24750yX.A0G(ebDefaultUpsellBottomSheetViewModel$Lce, 4);
                                                                            C24353BeQ c24353BeQ2 = new C24353BeQ();
                                                                            c24353BeQ2.A00 = fbUserSessionA1b33;
                                                                            c24353BeQ2.A03 = migColorSchemeA1f45;
                                                                            c24353BeQ2.A02 = c26828CkD;
                                                                            c24353BeQ2.A01 = ebDefaultUpsellBottomSheetViewModel$Lce;
                                                                            lithoView5 = lithoViewA1c40;
                                                                            c24353BeQ = c24353BeQ2;
                                                                        }
                                                                    }
                                                                }
                                                                str = "pinListener";
                                                            }
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            storageSettingsEbUpsellFragment.A1c().A11(c24202Bbz);
                                                            return;
                                                        }
                                                        EncryptedBackupsSetupFragment encryptedBackupsSetupFragment = (EncryptedBackupsSetupFragment) this;
                                                        FbUserSession fbUserSessionA0L10 = C18P.A0L(encryptedBackupsSetupFragment);
                                                        if (encryptedBackupsSetupFragment.A00 == null) {
                                                            str4 = "componentProvider";
                                                        } else {
                                                            CLT clt = encryptedBackupsSetupFragment.A03;
                                                            str4 = "touchPoint";
                                                            if (clt != null) {
                                                                MigColorScheme migColorSchemeA1f46 = encryptedBackupsSetupFragment.A1f();
                                                                C27444CvD c27444CvD = (C27444CvD) encryptedBackupsSetupFragment.A07.getValue();
                                                                A05(encryptedBackupsSetupFragment);
                                                                if (encryptedBackupsSetupFragment.A03 != null) {
                                                                    C18O.A1L(fbUserSessionA0L10, 0, c27444CvD);
                                                                    switch (clt.ordinal()) {
                                                                        case 0:
                                                                            C24217BcE c24217BcE2 = new C24217BcE();
                                                                            c24217BcE2.A00 = fbUserSessionA0L10;
                                                                            c24217BcE2.A02 = migColorSchemeA1f46;
                                                                            c24217BcE2.A01 = c27444CvD;
                                                                            c24217BcE = c24217BcE2;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            encryptedBackupsSetupFragment.A1c().A11(c24217BcE);
                                                                            return;
                                                                        case 1:
                                                                            C24212Bc9 c24212Bc9 = new C24212Bc9();
                                                                            c24212Bc9.A00 = fbUserSessionA0L10;
                                                                            c24212Bc9.A02 = migColorSchemeA1f46;
                                                                            c24212Bc9.A01 = c27444CvD;
                                                                            c24217BcE = c24212Bc9;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            encryptedBackupsSetupFragment.A1c().A11(c24217BcE);
                                                                            return;
                                                                        case 2:
                                                                        case 3:
                                                                        case 8:
                                                                            str5 = "GDrive touch point should not reach to this setup fragment";
                                                                            C18960nH.A0E("SetupBackupComponentProvider", str5);
                                                                            if (((EncryptedBackupsBaseFragment) encryptedBackupsSetupFragment).A04 == null) {
                                                                                str4 = "squeak";
                                                                                break;
                                                                            } else {
                                                                                AbstractC22352AkD.A1M(EnumC26000CMu.A06, encryptedBackupsSetupFragment);
                                                                                return;
                                                                            }
                                                                        case 4:
                                                                        case 5:
                                                                            str5 = "PinCreationFailure touch point has its own fragment";
                                                                            C18960nH.A0E("SetupBackupComponentProvider", str5);
                                                                            if (((EncryptedBackupsBaseFragment) encryptedBackupsSetupFragment).A04 == null) {
                                                                            }
                                                                            break;
                                                                        case 6:
                                                                        case 7:
                                                                        case 16:
                                                                            str5 = "the touch point should not be able see nux";
                                                                            C18960nH.A0E("SetupBackupComponentProvider", str5);
                                                                            if (((EncryptedBackupsBaseFragment) encryptedBackupsSetupFragment).A04 == null) {
                                                                            }
                                                                            break;
                                                                        case 9:
                                                                            C24219BcG c24219BcG = new C24219BcG();
                                                                            c24219BcG.A00 = fbUserSessionA0L10;
                                                                            c24219BcG.A02 = migColorSchemeA1f46;
                                                                            c24219BcG.A01 = c27444CvD;
                                                                            c24217BcE = c24219BcG;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            encryptedBackupsSetupFragment.A1c().A11(c24217BcE);
                                                                            return;
                                                                        case 10:
                                                                            C24215BcC c24215BcC = new C24215BcC();
                                                                            c24215BcC.A00 = fbUserSessionA0L10;
                                                                            c24215BcC.A02 = migColorSchemeA1f46;
                                                                            c24215BcC.A01 = c27444CvD;
                                                                            c24217BcE = c24215BcC;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            encryptedBackupsSetupFragment.A1c().A11(c24217BcE);
                                                                            return;
                                                                        case 11:
                                                                            C24214BcB c24214BcB = new C24214BcB();
                                                                            c24214BcB.A00 = fbUserSessionA0L10;
                                                                            c24214BcB.A02 = migColorSchemeA1f46;
                                                                            c24214BcB.A01 = c27444CvD;
                                                                            c24217BcE = c24214BcB;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            encryptedBackupsSetupFragment.A1c().A11(c24217BcE);
                                                                            return;
                                                                        case 12:
                                                                        case 13:
                                                                            C24211Bc8 c24211Bc8 = new C24211Bc8();
                                                                            c24211Bc8.A00 = fbUserSessionA0L10;
                                                                            c24211Bc8.A02 = migColorSchemeA1f46;
                                                                            c24211Bc8.A01 = c27444CvD;
                                                                            c24217BcE = c24211Bc8;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            encryptedBackupsSetupFragment.A1c().A11(c24217BcE);
                                                                            return;
                                                                        case 14:
                                                                            C24209Bc6 c24209Bc6 = new C24209Bc6();
                                                                            c24209Bc6.A00 = fbUserSessionA0L10;
                                                                            c24209Bc6.A02 = migColorSchemeA1f46;
                                                                            c24209Bc6.A01 = c27444CvD;
                                                                            c24217BcE = c24209Bc6;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            encryptedBackupsSetupFragment.A1c().A11(c24217BcE);
                                                                            return;
                                                                        case 15:
                                                                            C24210Bc7 c24210Bc7 = new C24210Bc7();
                                                                            c24210Bc7.A00 = fbUserSessionA0L10;
                                                                            c24210Bc7.A02 = migColorSchemeA1f46;
                                                                            c24210Bc7.A01 = c27444CvD;
                                                                            c24217BcE = c24210Bc7;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            encryptedBackupsSetupFragment.A1c().A11(c24217BcE);
                                                                            return;
                                                                        default:
                                                                            throw C18N.A16();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    E9Q e9q = (E9Q) c0k4.getValue();
                                                    C24750yX.A0G(e9q, 3);
                                                    C24213BcA c24213BcA = new C24213BcA();
                                                    c24213BcA.A00 = fbUserSessionA1b2;
                                                    c24213BcA.A02 = migColorSchemeA1f2;
                                                    c24213BcA.A01 = e9q;
                                                    lithoView5 = lithoView2;
                                                    c24353BeQ = c24213BcA;
                                                }
                                                C24750yX.A0O(str4);
                                            }
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            lithoView3.A10(c24601BiQ);
                                            return;
                                        }
                                        EbNetworkVerificationRestoreFragment ebNetworkVerificationRestoreFragment = (EbNetworkVerificationRestoreFragment) this;
                                        LithoView lithoViewA1c41 = ebNetworkVerificationRestoreFragment.A1c();
                                        FbUserSession fbUserSessionA1b34 = ebNetworkVerificationRestoreFragment.A1b();
                                        MigColorScheme migColorSchemeA1f47 = ebNetworkVerificationRestoreFragment.A1f();
                                        C26868Cks c26868Cks = (C26868Cks) ebNetworkVerificationRestoreFragment.A00.getValue();
                                        C24750yX.A0G(c26868Cks, 3);
                                        C24223BcK c24223BcK = new C24223BcK();
                                        c24223BcK.A00 = fbUserSessionA1b34;
                                        c24223BcK.A02 = migColorSchemeA1f47;
                                        c24223BcK.A01 = c26868Cks;
                                        lithoView5 = lithoViewA1c41;
                                        c24353BeQ = c24223BcK;
                                    }
                                }
                            }
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView4 = lithoView5;
                        c25204BsG = c24353BeQ;
                    }
                    lithoView4.A11(c25204BsG);
                    return;
                }
                EbRestoreOptionsFragment ebRestoreOptionsFragment = (EbRestoreOptionsFragment) this;
                LithoView lithoViewA1c42 = ebRestoreOptionsFragment.A1c();
                FbUserSession fbUserSessionA1b35 = ebRestoreOptionsFragment.A1b();
                MigColorScheme migColorSchemeA1f48 = ebRestoreOptionsFragment.A1f();
                C27445CvE c27445CvE = ebRestoreOptionsFragment.A08;
                if (!ebRestoreOptionsFragment.A1e().A0E()) {
                    CW3 cw3 = ebRestoreOptionsFragment.A01;
                    if (cw3 == null) {
                        str7 = "passkeyRestoreViewData";
                        C24750yX.A0O(str7);
                    } else {
                        z5 = true;
                        if (!((C23961BSy) cw3.A0A.getValue()).A00) {
                        }
                        czk = ebRestoreOptionsFragment.A02;
                        str7 = "viewData";
                        if (czk != null) {
                            CKL ckl = (CKL) czk.A01.getValue();
                            CZK czk2 = ebRestoreOptionsFragment.A02;
                            if (czk2 != null) {
                                Set setA012 = czk2.A01();
                                C18O.A1N(c27445CvE, 3, ckl);
                                C25215BsS c25215BsS = new C25215BsS();
                                c25215BsS.A00 = fbUserSessionA1b35;
                                c25215BsS.A03 = migColorSchemeA1f48;
                                c25215BsS.A01 = c27445CvE;
                                c25215BsS.A05 = z5;
                                c25215BsS.A02 = ckl;
                                c25215BsS.A04 = setA012;
                                lithoView5 = lithoViewA1c42;
                                c24353BeQ = c25215BsS;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView4 = lithoView5;
                                c25204BsG = c24353BeQ;
                                lithoView4.A11(c25204BsG);
                                return;
                            }
                        }
                        C24750yX.A0O(str7);
                    }
                }
                z5 = false;
                czk = ebRestoreOptionsFragment.A02;
                str7 = "viewData";
                if (czk != null) {
                }
                C24750yX.A0O(str7);
            }
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    public final void A1h() {
        if (this.A06 != null) {
            return;
        }
        C24750yX.A0O("migAlertDialogBuilderFactory");
        throw C0RU.createAndThrow();
    }

    public final void A1i() {
        if (A1n()) {
            NMC nmc = this.A05;
            if (nmc != null) {
                nmc.A02("encrypted_backup");
            } else {
                C24750yX.A0O("neueNuxFunnelLogger");
                throw C0RU.createAndThrow();
            }
        }
    }

    public final void A1j() {
        C0X0 c0x0 = this.mFragmentManager;
        if (c0x0.A0T() > 0) {
            c0x0.A0v();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A1k(AbstractNavigableFragment abstractNavigableFragment, String str) {
        NL1 nl1;
        AutoEbPinSetupNuxMoreOptionFragment autoEbPinSetupNuxMoreOptionFragment;
        if (this instanceof EbSetupNuxMoreOptionFragment) {
            EbSetupNuxMoreOptionFragment ebSetupNuxMoreOptionFragment = (EbSetupNuxMoreOptionFragment) this;
            nl1 = ebSetupNuxMoreOptionFragment.A00;
            autoEbPinSetupNuxMoreOptionFragment = ebSetupNuxMoreOptionFragment;
        } else {
            if (!(this instanceof AutoEbPinSetupNuxMoreOptionFragment)) {
                C0A7 c0a7A0H = AbstractC22353AkE.A0H(this);
                c0a7A0H.A0S(abstractNavigableFragment, str, R.id._name_removed__res_0x7f0b07af);
                c0a7A0H.A0X(str);
                c0a7A0H.A06();
                return;
            }
            AutoEbPinSetupNuxMoreOptionFragment autoEbPinSetupNuxMoreOptionFragment2 = (AutoEbPinSetupNuxMoreOptionFragment) this;
            nl1 = autoEbPinSetupNuxMoreOptionFragment2.A00;
            autoEbPinSetupNuxMoreOptionFragment = autoEbPinSetupNuxMoreOptionFragment2;
        }
        if (nl1 == null) {
            C24750yX.A0O("intentBuilder");
            throw C0RU.createAndThrow();
        }
        Class<?> cls = abstractNavigableFragment.getClass();
        C24750yX.A0G(cls, 0);
        NEZ nez = new NEZ(cls);
        nez.A00.putExtra(AbstractC44809L6o.A00(MinidumpReader.MODULE_FULL_SIZE), true);
        Intent intent = nez.A00;
        C24750yX.A0C(intent);
        autoEbPinSetupNuxMoreOptionFragment.A1Y(intent);
    }

    public final void A1l(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function0 function0, Function0 function02) {
        A1h();
        C23061AwO c23061AwOA0c = AbstractC22360AkL.A0c(this);
        c23061AwOA0c.A0P(charSequence);
        c23061AwOA0c.A0J(charSequence2);
        DDF.A01(c23061AwOA0c, charSequence3, function0, 57);
        DDF.A00(c23061AwOA0c, charSequence4, function02, 58);
        AbstractC22355AkG.A17(c23061AwOA0c);
    }

    public final void A1m(Function0 function0, Function0 function02, int i, int i2, int i3, int i4) {
        A1h();
        C23061AwO c23061AwOA0c = AbstractC22360AkL.A0c(this);
        c23061AwOA0c.A0M(i);
        c23061AwOA0c.A05(i2);
        DDF.A04(c23061AwOA0c, function0, 55, i3);
        DDF.A02(c23061AwOA0c, function02, 56, i4);
    }

    public final boolean A1n() {
        return A1a().getBoolean("is_nux_flow");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(893753754);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e01cf, viewGroup, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.litho.LithoView");
        LithoView lithoView = (LithoView) viewInflate;
        this.A08 = lithoView;
        if (lithoView != null) {
            C18P.A11(lithoView, A1f());
            LithoView lithoView2 = this.A08;
            if (lithoView2 != null) {
                C0DX.A08(1452947132, iA02);
                return lithoView2;
            }
        }
        C24750yX.A0O("_container");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A1g();
    }
}
