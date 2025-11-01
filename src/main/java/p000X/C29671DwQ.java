package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenResetBackupFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenRestoreNuxFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbIntroFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbInvalidPinResetInterstitialFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbNewUserOnboardingOptOutSettingFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbNuxPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupMoreOptionFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupOptOutFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DwQ */
/* loaded from: classes6.dex */
public final class C29671DwQ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1501$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29671DwQ(Object obj, int i) {
        super(0);
        this.f1501$t = i;
        this.A00 = obj;
    }

    public static C29671DwQ A00(Object obj, int i) {
        return new C29671DwQ(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:247:0x023a  */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.2hE] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Object objA0t;
        String str;
        EbSetupRecoveryCodeFragment ebSetupRecoveryCodeFragment;
        String str2;
        String str3;
        DMU dmuA1d;
        String str4;
        EbSetupOptOutFragment ebSetupOptOutFragment;
        DMU dmuA1d2;
        String str5;
        C26150CUf c26150CUf;
        C27371Cte c27371Cte;
        String str6;
        HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment;
        C4D0 c4d0A10;
        int i;
        GoogleDriveViewData googleDriveViewData;
        String str7;
        C22G c22gA0G;
        C23J c23j;
        CK8 ck8;
        EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment;
        C27444CvD c27444CvD;
        EncryptedBackupsBaseFragment encryptedBackupsBaseFragment;
        EnumC26000CMu enumC26000CMu;
        Bundle bundleA1a;
        switch (this.f1501$t) {
            case 0:
                c27444CvD = ((C24214BcB) this.A00).A01;
                encryptedBackupsBaseFragment = c27444CvD.A00;
                encryptedBackupsBaseFragment.A1d().A09("SETUP_INTRO_SCREEN_SETTING_CLICK");
                enumC26000CMu = EnumC26000CMu.A0O;
                bundleA1a = Bundle.EMPTY;
                encryptedBackupsBaseFragment.A1u(enumC26000CMu.key, bundleA1a);
                return C0Es.A00;
            case 1:
                c27444CvD = ((C24215BcC) this.A00).A01;
                encryptedBackupsBaseFragment = c27444CvD.A00;
                encryptedBackupsBaseFragment.A1d().A09("SETUP_INTRO_SCREEN_SETTING_CLICK");
                enumC26000CMu = EnumC26000CMu.A0O;
                bundleA1a = Bundle.EMPTY;
                encryptedBackupsBaseFragment.A1u(enumC26000CMu.key, bundleA1a);
                return C0Es.A00;
            case 2:
                Cr1 cr1 = ((C24216BcD) this.A00).A01.A00.A00;
                if (cr1 != 0) {
                    AbstractC22357AkI.A0T(cr1.A00).A09("NEW_USER_FLOW_SETTINGS_TURN_OFF_CLICK");
                    c4d0A10 = AbstractC93754aD.A10();
                    i = 14;
                    ebEvergreenRestoreNuxFragment = cr1;
                    C22448Alo.A02(ebEvergreenRestoreNuxFragment, c4d0A10, i);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 3:
                C26849CkZ c26849CkZ = ((C24216BcD) this.A00).A01;
                C19p c19pA0L = AbstractC165627oS.A0L();
                EbNewUserOnboardingOptOutSettingFragment ebNewUserOnboardingOptOutSettingFragment = c26849CkZ.A00;
                FbUserSession fbUserSessionA05 = c19pA0L.A05(ebNewUserOnboardingOptOutSettingFragment);
                Cr1 cr12 = ebNewUserOnboardingOptOutSettingFragment.A00;
                if (cr12 != null) {
                    Context contextRequireContext = ebNewUserOnboardingOptOutSettingFragment.requireContext();
                    C24750yX.A0G(fbUserSessionA05, 0);
                    AbstractC22357AkI.A0T(cr12.A00).A09("NEW_USER_FLOW_SETTINGS_LEARN_MORE_TAP");
                    AbstractC22355AkG.A13(contextRequireContext, fbUserSessionA05, AbstractC22359AkK.A0W(), "https://www.facebook.com/help/messenger-app/440669631343608/?ref=learn_more");
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 4:
                C25128Bqv c25128Bqv = (C25128Bqv) this.A00;
                return Integer.valueOf(c25128Bqv.A02 * c25128Bqv.A01 * c25128Bqv.A03);
            case 5:
                objA0t = ((C25128Bqv) this.A00).A05;
                if (objA0t == 0) {
                    return AbstractC22352AkD.A0Q();
                }
                return objA0t;
            case 6:
                objA0t = AnonymousClass001.A0t();
                C25128Bqv c25128Bqv2 = (C25128Bqv) this.A00;
                int i2 = c25128Bqv2.A03;
                for (int i3 = 0; i3 < i2; i3++) {
                    int i4 = c25128Bqv2.A01;
                    for (int i5 = 0; i5 < i4; i5++) {
                        int i6 = c25128Bqv2.A02;
                        for (int i7 = 0; i7 < i6; i7++) {
                            String str8 = c25128Bqv2.A07;
                            int i8 = (i6 * i3 * i4) + (i6 * i5) + i7;
                            objA0t.add((str8 == null || i8 >= str8.length()) ? "" : String.valueOf(str8.charAt(i8)));
                        }
                    }
                }
                return objA0t;
            case 7:
                EbSetupOptOutFragment ebSetupOptOutFragment2 = ((C24497Bgk) this.A00).A01.A00;
                ebSetupOptOutFragment2.A1d().A09("SETUP_ADVANCED_SETUP_LOCAL_STORAGE_LEARN_MORE_CLICK");
                GTB gtb = ebSetupOptOutFragment2.A00;
                if (gtb != null) {
                    AbstractC22355AkG.A13(ebSetupOptOutFragment2.requireContext(), ebSetupOptOutFragment2.A1b(), gtb, "https://www.facebook.com/help/messenger-app/440669631343608/?ref=learn_more");
                    return C0Es.A00;
                }
                str = "messengerBrowserLauncher";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 8:
                EbSetupRecoveryCodeFragment ebSetupRecoveryCodeFragment2 = ((C24674Bjb) this.A00).A02.A00;
                EbSetupRecoveryCodeFragment.A09(ebSetupRecoveryCodeFragment2, "GENERATE_NEW_RECOVERY_CODE_COPY_CODE", "SETUP_ADVANCED_SETUP_40DIGIT_CODE_SETUP_COPY_CODE");
                EbSetupRecoveryCodeFragment.A07(ebSetupRecoveryCodeFragment2);
                return C0Es.A00;
            case 9:
                C27371Cte c27371Cte2 = ((C25217BsU) this.A00).A03.A00;
                c22gA0G = AbstractC22357AkI.A0G(c27371Cte2.A06);
                c23j = c27371Cte2.A02;
                ck8 = CK8.A02;
                c22gA0G.A01(c23j, ck8);
                return C0Es.A00;
            case 10:
                C27371Cte c27371Cte3 = ((C25217BsU) this.A00).A03.A00;
                c22gA0G = AbstractC22357AkI.A0G(c27371Cte3.A06);
                c23j = c27371Cte3.A02;
                ck8 = CK8.A03;
                c22gA0G.A01(c23j, ck8);
                return C0Es.A00;
            case 11:
                C27371Cte c27371Cte4 = ((C25217BsU) this.A00).A03.A00;
                c22gA0G = AbstractC22357AkI.A0G(c27371Cte4.A06);
                c23j = c27371Cte4.A02;
                ck8 = CK8.A04;
                c22gA0G.A01(c23j, ck8);
                return C0Es.A00;
            case 12:
                C27371Cte c27371Cte5 = ((C25217BsU) this.A00).A03.A00;
                c22gA0G = AbstractC22357AkI.A0G(c27371Cte5.A06);
                c23j = c27371Cte5.A02;
                ck8 = CK8.A06;
                c22gA0G.A01(c23j, ck8);
                return C0Es.A00;
            case 13:
                return new C26848CkY((EbEvergreenResetBackupFragment) this.A00);
            case 14:
                EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment2 = (EbEvergreenRestoreNuxFragment) this.A00;
                GoogleDriveViewData googleDriveViewData2 = ebEvergreenRestoreNuxFragment2.A02;
                if (googleDriveViewData2 != null) {
                    GoogleDriveViewData.A05(googleDriveViewData2, "GDRIVE_ERROR_DIALOG_CLICK_RETRY");
                    EbEvergreenRestoreNuxFragment.A08(ebEvergreenRestoreNuxFragment2, true);
                    return C0Es.A00;
                }
                str = "googleDriveViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 15:
                googleDriveViewData = ((EbEvergreenRestoreNuxFragment) this.A00).A02;
                if (googleDriveViewData != null) {
                    str7 = "GDRIVE_ERROR_DIALOG_CLICK_OK";
                    GoogleDriveViewData.A05(googleDriveViewData, str7);
                    return C0Es.A00;
                }
                str = "googleDriveViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 16:
                googleDriveViewData = ((EbEvergreenRestoreNuxFragment) this.A00).A02;
                if (googleDriveViewData != null) {
                    str7 = "GDRIVE_ERROR_DIALOG_CLICK_MORE_OPTION";
                    GoogleDriveViewData.A05(googleDriveViewData, str7);
                    return C0Es.A00;
                }
                str = "googleDriveViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 17:
            case 19:
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment2 = (EncryptedBackupsBaseFragment) this.A00;
                encryptedBackupsBaseFragment2.A1u(EnumC26000CMu.A0N.key, encryptedBackupsBaseFragment2.A1a());
                return C0Es.A00;
            case 18:
                EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment3 = (EbEvergreenRestoreNuxFragment) this.A00;
                GoogleDriveViewData googleDriveViewData3 = ebEvergreenRestoreNuxFragment3.A02;
                if (googleDriveViewData3 != null) {
                    AbstractC22356AkH.A0T(googleDriveViewData3.A0H).A08("RESTORE_WITH_GDRIVE_OPEN_ADD_ACCOUNT_SETTING");
                    Intent intentA08 = AnonymousClass001.A08("android.settings.ADD_ACCOUNT_SETTINGS");
                    Context context = ebEvergreenRestoreNuxFragment3.getContext();
                    if (context != null) {
                        C06I c06i = ebEvergreenRestoreNuxFragment3.A04;
                        if (c06i == null) {
                            str = "secureContextHelper";
                        } else {
                            c06i.A03().A0B(context, intentA08);
                        }
                    }
                    return C0Es.A00;
                }
                str = "googleDriveViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 20:
                encryptedBackupsBaseFragment = (EncryptedBackupsBaseFragment) this.A00;
                enumC26000CMu = EnumC26000CMu.A0l;
                bundleA1a = encryptedBackupsBaseFragment.A1a();
                encryptedBackupsBaseFragment.A1u(enumC26000CMu.key, bundleA1a);
                return C0Es.A00;
            case 21:
                EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment4 = (EbEvergreenRestoreNuxFragment) this.A00;
                GoogleDriveViewData googleDriveViewData4 = ebEvergreenRestoreNuxFragment4.A02;
                if (googleDriveViewData4 != null) {
                    GoogleDriveViewData.A06(googleDriveViewData4, "SETUP_WITH_GDRIVE_NO_GOOGLEPLAY_SERVICE_ERROR", "RESTORE_WITH_GDRIVE_NO_GOOGLEPLAY_SERVICE_ERROR");
                    C18960nH.A0F("EbEvergreenRestoreNuxFragment", "Google play service is not available");
                    c4d0A10 = ebEvergreenRestoreNuxFragment4.A06;
                    if (c4d0A10 != null) {
                        i = 7;
                        ebEvergreenRestoreNuxFragment = ebEvergreenRestoreNuxFragment4;
                        C22448Alo.A02(ebEvergreenRestoreNuxFragment, c4d0A10, i);
                        return C0Es.A00;
                    }
                    str = "viewBoundForegroundScope";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "googleDriveViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 22:
            case 23:
            case 25:
            case 26:
            default:
                ((HsmPinCodeSetupBaseFragment) this.A00).A1t();
                return C0Es.A00;
            case 24:
                hsmPinCodeSetupBaseFragment = (HsmPinCodeSetupBaseFragment) this.A00;
                hsmPinCodeSetupBaseFragment.A1r();
                hsmPinCodeSetupBaseFragment.A1v();
                hsmPinCodeSetupBaseFragment.A1x();
                return C0Es.A00;
            case 27:
                hsmPinCodeSetupBaseFragment = (HsmPinCodeSetupBaseFragment) this.A00;
                hsmPinCodeSetupBaseFragment.A1r();
                hsmPinCodeSetupBaseFragment.A1x();
                return C0Es.A00;
            case 28:
                C27371Cte c27371Cte6 = ((EbSetupMoreOptionFragment) this.A00).A04;
                if (c27371Cte6 != null) {
                    return new C26856Ckg(c27371Cte6);
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 29:
                return new DMZ((EbIntroFragment) this.A00);
            case 30:
                return new DMX((EbInvalidPinResetInterstitialFragment) this.A00);
            case 31:
                C27634Cz1 c27634Cz1 = ((EbInvalidPinResetInterstitialFragment) this.A00).A00;
                if (c27634Cz1 != null) {
                    c27634Cz1.A01("DELETE_BACKUP_TRY_LATER");
                    return C0Es.A00;
                }
                str = "settingPinSetupFlowLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 32:
                EbInvalidPinResetInterstitialFragment ebInvalidPinResetInterstitialFragment = (EbInvalidPinResetInterstitialFragment) this.A00;
                C27634Cz1 c27634Cz12 = ebInvalidPinResetInterstitialFragment.A00;
                if (c27634Cz12 != null) {
                    c27634Cz12.A01("DELETE_BACKUP_RETRY");
                    C26200CYh c26200CYh = ebInvalidPinResetInterstitialFragment.A01;
                    if (c26200CYh != null) {
                        c26200CYh.A00();
                        return C0Es.A00;
                    }
                    str = "viewData";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "settingPinSetupFlowLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new C26849CkZ((EbNewUserOnboardingOptOutSettingFragment) this.A00);
            case 34:
                String str9 = EnumC26000CMu.A0X.key;
                EbNuxPinSetupFragment ebNuxPinSetupFragment = (EbNuxPinSetupFragment) this.A00;
                if (ebNuxPinSetupFragment.A01 != null) {
                    AbstractC22358AkJ.A13(ebNuxPinSetupFragment.A1a(), ebNuxPinSetupFragment.A1b(), ebNuxPinSetupFragment, str9);
                    return C0Es.A00;
                }
                C24750yX.A0O("intentBuilder");
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C27371Cte c27371Cte7 = ((EbSetupMoreOptionFragment) this.A00).A04;
                if (c27371Cte7 != null) {
                    return new C26855Ckf(c27371Cte7);
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 36:
                EbSetupMoreOptionFragment ebSetupMoreOptionFragment = (EbSetupMoreOptionFragment) this.A00;
                C27371Cte c27371Cte8 = ebSetupMoreOptionFragment.A04;
                if (c27371Cte8 == null) {
                    AbstractC22352AkD.A11();
                    throw C0RU.createAndThrow();
                }
                C27371Cte.A00(c27371Cte8, "GDRIVE_ERROR_DIALOG_CLICK_RETRY");
                EbSetupMoreOptionFragment.A07(ebSetupMoreOptionFragment, true);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c27371Cte = ((EbSetupMoreOptionFragment) this.A00).A04;
                if (c27371Cte == null) {
                    AbstractC22352AkD.A11();
                    throw C0RU.createAndThrow();
                }
                str6 = "GDRIVE_ERROR_DIALOG_CLICK_OK";
                C27371Cte.A00(c27371Cte, str6);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c27371Cte = ((EbSetupMoreOptionFragment) this.A00).A04;
                if (c27371Cte == null) {
                    AbstractC22352AkD.A11();
                    throw C0RU.createAndThrow();
                }
                str6 = "GDRIVE_ERROR_DIALOG_CLICK_MORE_OPTION";
                C27371Cte.A00(c27371Cte, str6);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                EbSetupMoreOptionFragment ebSetupMoreOptionFragment2 = (EbSetupMoreOptionFragment) this.A00;
                GoogleDriveViewData googleDriveViewData5 = ebSetupMoreOptionFragment2.A02;
                if (googleDriveViewData5 != null) {
                    GoogleDriveViewData.A06(googleDriveViewData5, "SETUP_WITH_GDRIVE_NO_GOOGLEPLAY_SERVICE_ERROR", "RESTORE_WITH_GDRIVE_NO_GOOGLEPLAY_SERVICE_ERROR");
                    C18960nH.A0F("AdvancedFragment", "Google play service is not available");
                    c4d0A10 = ebSetupMoreOptionFragment2.A08;
                    if (c4d0A10 != null) {
                        i = 10;
                        ebEvergreenRestoreNuxFragment = ebSetupMoreOptionFragment2;
                        C22448Alo.A02(ebEvergreenRestoreNuxFragment, c4d0A10, i);
                        return C0Es.A00;
                    }
                    str = "viewBoundForegroundScope";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "googleDriveViewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new C26850Cka((EbSetupOptOutFragment) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ebSetupOptOutFragment = (EbSetupOptOutFragment) this.A00;
                dmuA1d2 = ebSetupOptOutFragment.A1d();
                str5 = "SETUP_ADVANCED_SETUP_LOCAL_STORAGE_CONFIRMATION_SUCCESS";
                dmuA1d2.A09(str5);
                c26150CUf = ebSetupOptOutFragment.A01;
                if (c26150CUf != null) {
                    AbstractC22357AkI.A0G(c26150CUf.A02).A01(c26150CUf.A00, C35.A00);
                    C27991DHn.A00(C22A.A00(AbstractC22358AkJ.A0M(c26150CUf.A01)), c26150CUf, 12);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                dmuA1d = ((BaseFragment) this.A00).A1d();
                str4 = "SETUP_ADVANCED_SETUP_LOCAL_STORAGE_CONFIRMATION_CANCEL";
                dmuA1d.A09(str4);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                dmuA1d = ((BaseFragment) this.A00).A1d();
                str4 = "SETUP_ADVANCED_SETUP_LOCAL_STORAGE_OPTOUT_TRY_LATER";
                dmuA1d.A09(str4);
                return C0Es.A00;
            case 44:
                ebSetupOptOutFragment = (EbSetupOptOutFragment) this.A00;
                dmuA1d2 = ebSetupOptOutFragment.A1d();
                str5 = "SETUP_ADVANCED_SETUP_LOCAL_STORAGE_OPTOUT_RETRY";
                dmuA1d2.A09(str5);
                c26150CUf = ebSetupOptOutFragment.A01;
                if (c26150CUf != null) {
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 45:
                C27609CyX c27609CyX = ((EbSetupRecoveryCodeFragment) this.A00).A01;
                if (c27609CyX != null) {
                    c27609CyX.A00();
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 46:
                return new C26851Ckb((EbSetupRecoveryCodeFragment) this.A00);
            case 47:
                ebSetupRecoveryCodeFragment = (EbSetupRecoveryCodeFragment) this.A00;
                str2 = "GENERATE_NEW_RECOVERY_CODE_ERROR_DIALOG_TRY_LATER";
                str3 = "SETUP_ADVANCED_SETUP_40DIGIT_CODE_ERROR_DIALOG_TRY_LATER";
                EbSetupRecoveryCodeFragment.A09(ebSetupRecoveryCodeFragment, str2, str3);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                EbSetupRecoveryCodeFragment ebSetupRecoveryCodeFragment3 = (EbSetupRecoveryCodeFragment) this.A00;
                EbSetupRecoveryCodeFragment.A09(ebSetupRecoveryCodeFragment3, "GENERATE_NEW_RECOVERY_CODE_SAVE_CONFIRM", "SETUP_ADVANCED_SETUP_40DIGIT_CODE_SAVE_CONFIRM");
                if (!ebSetupRecoveryCodeFragment3.A04) {
                    DMU dmuA1d3 = ebSetupRecoveryCodeFragment3.A1d();
                    ebSetupRecoveryCodeFragment3.A1b();
                    dmuA1d3.A06(CLG.A06);
                }
                C27609CyX c27609CyX2 = ebSetupRecoveryCodeFragment3.A01;
                if (c27609CyX2 != null) {
                    c27609CyX2.A01(ebSetupRecoveryCodeFragment3.A04);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 49:
                ebSetupRecoveryCodeFragment = (EbSetupRecoveryCodeFragment) this.A00;
                str2 = "GENERATE_NEW_RECOVERY_CODE_SAVE_CANCEL";
                str3 = "SETUP_ADVANCED_SETUP_40DIGIT_CODE_SAVE_CANCEL";
                EbSetupRecoveryCodeFragment.A09(ebSetupRecoveryCodeFragment, str2, str3);
                return C0Es.A00;
        }
    }
}
