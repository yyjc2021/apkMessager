package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EncryptedBackupsNuxViewData;
import com.facebook.messaging.encryptedbackups.passkey.p046ui.activity.EbPasskeySetupActivity;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbNetworkVerificationRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGdriveRestoreFailureFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinResetYourPinFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtcFirstGreetingFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtherStepsToRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadBackupResetFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadNoBackupsFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadResetBackupUsingPinFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.HighFrictionRestoreIntroFragment;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dwj */
/* loaded from: classes6.dex */
public final class C29690Dwj extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1520$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29690Dwj(Object obj, int i) {
        super(0);
        this.f1520$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C29690Dwj(obj, i));
    }

    public static C29690Dwj A01(Object obj, int i) {
        return new C29690Dwj(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x036a  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C4D0 c4d0;
        int i;
        String str;
        DMR dmrA0T;
        String str2;
        String str3;
        DMR dmrA0T2;
        FbUserSession fbUserSessionA1b;
        String str4;
        GoogleDriveViewData googleDriveViewData;
        EnumC26000CMu enumC26000CMu;
        EncryptedBackupsBaseFragment encryptedBackupsBaseFragment;
        EncryptedBackupsBaseFragment encryptedBackupsBaseFragment2;
        EncryptedBackupsBaseFragment encryptedBackupsBaseFragment3;
        EnumC26000CMu enumC26000CMu2;
        String str5;
        EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment;
        C25714C6l c25714C6l;
        int i2;
        int i3;
        int i4;
        int i5;
        C29686Dwf c29686DwfA01;
        Function0 function0A01;
        switch (this.f1520$t) {
            case 0:
                return new C26868Cks((EbNetworkVerificationRestoreFragment) this.A00);
            case 1:
                EbRestoreRecoveryCodeFragment ebRestoreRecoveryCodeFragment = (EbRestoreRecoveryCodeFragment) this.A00;
                C26142CTt c26142CTt = ebRestoreRecoveryCodeFragment.A04;
                if (c26142CTt != null) {
                    AbstractC22356AkH.A0T(c26142CTt.A02).A08("RESTORE_WITH_RC_RETRY_RESTORE_BACKUP");
                    EncryptedBackupsNuxViewData.A00(ebRestoreRecoveryCodeFragment.A1q(), true);
                    return C0Es.A00;
                }
                str3 = "viewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 2:
                EbRestoreRecoveryCodeFragment ebRestoreRecoveryCodeFragment2 = (EbRestoreRecoveryCodeFragment) this.A00;
                C26142CTt c26142CTt2 = ebRestoreRecoveryCodeFragment2.A04;
                if (c26142CTt2 != null) {
                    AbstractC22356AkH.A0T(c26142CTt2.A02).A02(c26142CTt2.A00, "RESTORE_WITH_RC_TRY_LATER_RESTORE_BACKUP");
                    boolean zA1n = ebRestoreRecoveryCodeFragment2.A1n();
                    EnumC26000CMu enumC26000CMu3 = EnumC26000CMu.A07;
                    if (zA1n) {
                        AbstractC22354AkF.A1S(enumC26000CMu3, ebRestoreRecoveryCodeFragment2);
                    } else {
                        Bundle bundle = Bundle.EMPTY;
                        C24750yX.A0G(bundle, 1);
                        ebRestoreRecoveryCodeFragment2.A1r();
                        ebRestoreRecoveryCodeFragment2.A1Y(NL1.A01(enumC26000CMu3.key, bundle));
                    }
                    return C0Es.A00;
                }
                str3 = "viewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 3:
                EbRestoreRecoveryCodeFragment ebRestoreRecoveryCodeFragment3 = (EbRestoreRecoveryCodeFragment) this.A00;
                C26142CTt c26142CTt3 = ebRestoreRecoveryCodeFragment3.A04;
                if (c26142CTt3 != null) {
                    dmrA0T2 = AbstractC22356AkH.A0T(c26142CTt3.A02);
                    fbUserSessionA1b = c26142CTt3.A00;
                    str4 = "RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_YES";
                    encryptedBackupsBaseFragment2 = ebRestoreRecoveryCodeFragment3;
                    dmrA0T2.A01(fbUserSessionA1b, str4);
                    enumC26000CMu = EnumC26000CMu.A07;
                    encryptedBackupsBaseFragment = encryptedBackupsBaseFragment2;
                    AbstractC22352AkD.A1M(enumC26000CMu, encryptedBackupsBaseFragment);
                    return C0Es.A00;
                }
                str3 = "viewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 4:
                C26142CTt c26142CTt4 = ((EbRestoreRecoveryCodeFragment) this.A00).A04;
                if (c26142CTt4 != null) {
                    dmrA0T = AbstractC22356AkH.A0T(c26142CTt4.A02);
                    str2 = "RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_CANCEL";
                    dmrA0T.A08(str2);
                    return C0Es.A00;
                }
                str3 = "viewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 5:
                AbstractC272018e.A05(147779);
                return new C27850D9t(((BaseFragment) this.A00).A1b());
            case 6:
                EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment2 = (EncryptedBackupsGdriveRestoreFailureFragment) this.A00;
                GoogleDriveViewData googleDriveViewData2 = encryptedBackupsGdriveRestoreFailureFragment2.A02;
                if (googleDriveViewData2 != null) {
                    GoogleDriveViewData.A05(googleDriveViewData2, "GDRIVE_ERROR_DIALOG_CLICK_RETRY");
                    EncryptedBackupsGdriveRestoreFailureFragment.A08(encryptedBackupsGdriveRestoreFailureFragment2, true);
                    return C0Es.A00;
                }
                str3 = "googleDriveViewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 7:
                googleDriveViewData = ((EncryptedBackupsGdriveRestoreFailureFragment) this.A00).A02;
                if (googleDriveViewData != null) {
                    str5 = "GDRIVE_ERROR_DIALOG_CLICK_OK";
                    GoogleDriveViewData.A05(googleDriveViewData, str5);
                    return C0Es.A00;
                }
                str3 = "googleDriveViewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 8:
                googleDriveViewData = ((EncryptedBackupsGdriveRestoreFailureFragment) this.A00).A02;
                if (googleDriveViewData != null) {
                    str5 = "GDRIVE_ERROR_DIALOG_CLICK_MORE_OPTION";
                    GoogleDriveViewData.A05(googleDriveViewData, str5);
                    return C0Es.A00;
                }
                str3 = "googleDriveViewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 9:
                return new C26869Ckt((EncryptedBackupsGdriveRestoreFailureFragment) this.A00);
            case 10:
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment4 = (EncryptedBackupsBaseFragment) this.A00;
                dmrA0T2 = encryptedBackupsBaseFragment4.A1o();
                fbUserSessionA1b = encryptedBackupsBaseFragment4.A1b();
                str4 = "RESTORE_TROUBLESHOOTING_3P_CONFIRMATION_ALERT_CONFIRM_CLICK";
                encryptedBackupsBaseFragment2 = encryptedBackupsBaseFragment4;
                dmrA0T2.A01(fbUserSessionA1b, str4);
                enumC26000CMu = EnumC26000CMu.A07;
                encryptedBackupsBaseFragment = encryptedBackupsBaseFragment2;
                AbstractC22352AkD.A1M(enumC26000CMu, encryptedBackupsBaseFragment);
                return C0Es.A00;
            case 11:
                dmrA0T = AbstractC22353AkE.A0a((EncryptedBackupsBaseFragment) this.A00);
                str2 = "RESTORE_TROUBLESHOOTING_3P_CONFIRMATION_ALERT_CANCEL_CLICK";
                dmrA0T.A08(str2);
                return C0Es.A00;
            case 12:
                EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment3 = (EncryptedBackupsGdriveRestoreFailureFragment) this.A00;
                GoogleDriveViewData googleDriveViewData3 = encryptedBackupsGdriveRestoreFailureFragment3.A02;
                if (googleDriveViewData3 == null) {
                    str = "googleDriveViewData";
                } else {
                    GoogleDriveViewData.A06(googleDriveViewData3, "SETUP_WITH_GDRIVE_NO_GOOGLEPLAY_SERVICE_ERROR", "RESTORE_WITH_GDRIVE_NO_GOOGLEPLAY_SERVICE_ERROR");
                    C18960nH.A0F("EncryptedBackupsGdriveRestoreFailureFragment", "Google play service is not available");
                    c4d0 = encryptedBackupsGdriveRestoreFailureFragment3.A06;
                    if (c4d0 != null) {
                        i = 39;
                        encryptedBackupsGdriveRestoreFailureFragment = encryptedBackupsGdriveRestoreFailureFragment3;
                        C22448Alo.A02(encryptedBackupsGdriveRestoreFailureFragment, c4d0, i);
                        return C0Es.A00;
                    }
                    str = "viewBoundForegroundScope";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 13:
                CSX csx = ((EncryptedBackupsHsmPinResetYourPinFragment) this.A00).A00;
                if (csx == null) {
                    str3 = "pinResetYourPinViewData";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                dmrA0T = AbstractC22356AkH.A0T(csx.A01);
                str2 = "RESTORE_BACKUP_LEARN_MORE_HYPERLINK_CLICK";
                dmrA0T.A08(str2);
                return C0Es.A00;
            case 14:
                return new C26874Cky((EncryptedBackupsOtcFirstGreetingFragment) this.A00);
            case 15:
                CSW csw = ((EncryptedBackupsOtherStepsToRestoreFragment) this.A00).A00;
                if (csw == null) {
                    str3 = "otherStepsToRestoreViewData";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                dmrA0T = AbstractC22356AkH.A0T(csw.A01);
                str2 = "RESTORE_BACKUP_OTHER_STEPS_TO_RESTORE_LEARN_MORE_HYPERLINK";
                dmrA0T.A08(str2);
                return C0Es.A00;
            case 16:
                return new C26877Cl1((EndOfTheRoadBackupResetFragment) this.A00);
            case 17:
                EndOfTheRoadNoBackupsFragment endOfTheRoadNoBackupsFragment = (EndOfTheRoadNoBackupsFragment) this.A00;
                C26167CVp c26167CVp = endOfTheRoadNoBackupsFragment.A00;
                if (c26167CVp != null) {
                    AbstractC22356AkH.A0T(c26167CVp.A07).A01(c26167CVp.A01, "RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_YES");
                    enumC26000CMu = EnumC26000CMu.A0V;
                    encryptedBackupsBaseFragment = endOfTheRoadNoBackupsFragment;
                    AbstractC22352AkD.A1M(enumC26000CMu, encryptedBackupsBaseFragment);
                    return C0Es.A00;
                }
                str3 = "viewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 18:
                C26167CVp c26167CVp2 = ((EndOfTheRoadNoBackupsFragment) this.A00).A00;
                if (c26167CVp2 != null) {
                    dmrA0T = AbstractC22356AkH.A0T(c26167CVp2.A07);
                    str2 = "RESTORE_SKIP_CONFIRMATION_ALERT_ACTION_CANCEL";
                    dmrA0T.A08(str2);
                    return C0Es.A00;
                }
                str3 = "viewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 19:
                return new C26878Cl2((EndOfTheRoadNoBackupsFragment) this.A00);
            case 20:
                EndOfTheRoadNoBackupsFragment endOfTheRoadNoBackupsFragment2 = (EndOfTheRoadNoBackupsFragment) this.A00;
                C26167CVp c26167CVp3 = endOfTheRoadNoBackupsFragment2.A00;
                str = "viewData";
                if (c26167CVp3 != null) {
                    AbstractC22356AkH.A0T(c26167CVp3.A07).A08("RESTORE_END_OF_ROAD_RESET_CHAT_HISTORY_ERROR_DIALOG_ACTION_RETRY");
                    C26167CVp c26167CVp4 = endOfTheRoadNoBackupsFragment2.A00;
                    if (c26167CVp4 != null) {
                        AbstractC22357AkI.A0G(c26167CVp4.A05).A01(c26167CVp4.A02, C3s.A00);
                        C27991DHn.A00(C22A.A00(AbstractC22358AkJ.A0M(c26167CVp4.A04)), c26167CVp4, 19);
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 21:
                C26167CVp c26167CVp5 = ((EndOfTheRoadNoBackupsFragment) this.A00).A00;
                if (c26167CVp5 != null) {
                    dmrA0T = AbstractC22356AkH.A0T(c26167CVp5.A07);
                    str2 = "RESTORE_END_OF_ROAD_RESET_CHAT_HISTORY_ERROR_DIALOG_ACTION_CANCEL";
                    dmrA0T.A08(str2);
                    return C0Es.A00;
                }
                str3 = "viewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 22:
                return new C26879Cl3((EndOfTheRoadResetBackupUsingPinFragment) this.A00);
            case 23:
                return this.A00;
            case 24:
                return AbstractC22353AkE.A0t(this.A00);
            case 25:
                return AbstractC22360AkL.A0I(this.A00);
            case 26:
                encryptedBackupsBaseFragment3 = (EncryptedBackupsBaseFragment) this.A00;
                encryptedBackupsBaseFragment3.A1o().A01(encryptedBackupsBaseFragment3.A1b(), "RESTORE_AND_CREATE_BACKUP_UPSELL_CANCEL_UPSELL_CONFIRMATION_ALERT_CONFIRM_CLICK");
                enumC26000CMu2 = EnumC26000CMu.A0V;
                encryptedBackupsBaseFragment3.A1t(encryptedBackupsBaseFragment3.A1a(), enumC26000CMu2);
                return C0Es.A00;
            case 27:
                dmrA0T = AbstractC22353AkE.A0a((EncryptedBackupsBaseFragment) this.A00);
                str2 = "RESTORE_AND_CREATE_BACKUP_UPSELL_CANCEL_UPSELL_CONFIRMATION_ALERT_CANCEL_CLICK";
                dmrA0T.A08(str2);
                return C0Es.A00;
            case 28:
                encryptedBackupsBaseFragment3 = (EncryptedBackupsBaseFragment) this.A00;
                AbstractC22353AkE.A0a(encryptedBackupsBaseFragment3).A08("RESTORE_AND_CREATE_BACKUP_UPSELL_CREATE_BACKUP_CONFIRMATION_ALERT_CONFIRM_CLICK");
                enumC26000CMu2 = EnumC26000CMu.A0q;
                encryptedBackupsBaseFragment3.A1t(encryptedBackupsBaseFragment3.A1a(), enumC26000CMu2);
                return C0Es.A00;
            case 29:
                dmrA0T = AbstractC22353AkE.A0a((EncryptedBackupsBaseFragment) this.A00);
                str2 = "RESTORE_AND_CREATE_BACKUP_UPSELL_CREATE_BACKUP_CONFIRMATION_ALERT_CANCEL_CLICK";
                dmrA0T.A08(str2);
                return C0Es.A00;
            case 30:
                HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment = (HighFrictionRestoreIntroFragment) this.A00;
                GoogleDriveViewData googleDriveViewData4 = highFrictionRestoreIntroFragment.A02;
                if (googleDriveViewData4 != null) {
                    GoogleDriveViewData.A05(googleDriveViewData4, "GDRIVE_ERROR_DIALOG_CLICK_RETRY");
                    HighFrictionRestoreIntroFragment.A09(highFrictionRestoreIntroFragment, true);
                    return C0Es.A00;
                }
                str3 = "googleDriveViewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 31:
                googleDriveViewData = ((HighFrictionRestoreIntroFragment) this.A00).A02;
                if (googleDriveViewData != null) {
                }
                str3 = "googleDriveViewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 32:
                googleDriveViewData = ((HighFrictionRestoreIntroFragment) this.A00).A02;
                if (googleDriveViewData != null) {
                }
                str3 = "googleDriveViewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment5 = (EncryptedBackupsBaseFragment) this.A00;
                encryptedBackupsBaseFragment5.A1u(EnumC26000CMu.A0N.key, encryptedBackupsBaseFragment5.A1a());
                return C0Es.A00;
            case 34:
                HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment2 = (HighFrictionRestoreIntroFragment) this.A00;
                GoogleDriveViewData googleDriveViewData5 = highFrictionRestoreIntroFragment2.A02;
                if (googleDriveViewData5 != null) {
                    AbstractC22356AkH.A0T(googleDriveViewData5.A0H).A08("RESTORE_WITH_GDRIVE_OPEN_ADD_ACCOUNT_SETTING");
                    Intent intentA08 = AnonymousClass001.A08("android.settings.ADD_ACCOUNT_SETTINGS");
                    Context context = highFrictionRestoreIntroFragment2.getContext();
                    if (context != null) {
                        C06I c06i = highFrictionRestoreIntroFragment2.A05;
                        if (c06i == null) {
                            str3 = "secureContextHelper";
                        } else {
                            c06i.A03().A0B(context, intentA08);
                        }
                    }
                    return C0Es.A00;
                }
                str3 = "googleDriveViewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 36:
                AbstractC22357AkI.A1K(EnumC26000CMu.A0l, (EncryptedBackupsBaseFragment) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment3 = (HighFrictionRestoreIntroFragment) this.A00;
                GoogleDriveViewData googleDriveViewData6 = highFrictionRestoreIntroFragment3.A02;
                if (googleDriveViewData6 != null) {
                    GoogleDriveViewData.A06(googleDriveViewData6, "SETUP_WITH_GDRIVE_NO_GOOGLEPLAY_SERVICE_ERROR", "RESTORE_WITH_GDRIVE_NO_GOOGLEPLAY_SERVICE_ERROR");
                    C18960nH.A0F("HighFrictionRestoreIntroFragment", "Google play service is not available");
                    c4d0 = highFrictionRestoreIntroFragment3.A07;
                    if (c4d0 != null) {
                        i = 40;
                        encryptedBackupsGdriveRestoreFailureFragment = highFrictionRestoreIntroFragment3;
                        C22448Alo.A02(encryptedBackupsGdriveRestoreFailureFragment, c4d0, i);
                        return C0Es.A00;
                    }
                    str3 = "viewBoundForegroundScope";
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return C22465Am5.A00(((CV2) this.A00).A04);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C6N c6n = ((C24367Bee) this.A00).A02.A00;
                CXh cXh = c6n.A01;
                if (cXh != null) {
                    AbstractC22355AkG.A13(c6n.requireContext(), cXh.A00, (GTB) C273418w.A0D(cXh.A08), "https://www.facebook.com/help/messenger-app/440669631343608/?ref=learn_more");
                    return C0Es.A00;
                }
                str3 = "viewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C6N c6n2 = ((C24367Bee) this.A00).A02.A00;
                CXh cXh2 = c6n2.A01;
                if (cXh2 != null) {
                    Context contextRequireContext = c6n2.requireContext();
                    AbstractC22362AkN.A15(contextRequireContext, AbstractC26378CcU.A00(contextRequireContext, EnumC25999CMt.A0Y, CJR.A02, true, false), cXh2.A0A);
                    return C0Es.A00;
                }
                str3 = "viewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new C26881Cl5((C6N) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new C26882Cl6((C6N) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C25230Bsh c25230Bsh = (C25230Bsh) this.A00;
                boolean z = c25230Bsh.A01.A06;
                C27446CvF c27446CvF = c25230Bsh.A02;
                if (z) {
                    c25714C6l = c27446CvF.A00;
                    i2 = 2132022142;
                    i3 = 2132022141;
                    i4 = 2132022139;
                    i5 = 2132022140;
                    c29686DwfA01 = C29686Dwf.A01(c25714C6l, 40);
                    function0A01 = C29308DqX.A00;
                    C25714C6l.A02(c25714C6l, c29686DwfA01, function0A01, i2, i3, i4, i5);
                    return C0Es.A00;
                }
                C25714C6l c25714C6l2 = c27446CvF.A00;
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = c25714C6l2.A03;
                if (encryptedBackupsSettingFragmentViewData != null) {
                    Context contextRequireContext2 = c25714C6l2.requireContext();
                    if (AbstractC22357AkI.A0V(encryptedBackupsSettingFragmentViewData.A08).A0F()) {
                        AbstractC93754aD.A0c(encryptedBackupsSettingFragmentViewData.A0H).A0B(contextRequireContext2, C18N.A0E(contextRequireContext2, EbPasskeySetupActivity.class));
                    }
                    return C0Es.A00;
                }
                str3 = "viewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 44:
                C25714C6l c25714C6l3 = ((C25230Bsh) this.A00).A02.A00;
                if (c25714C6l3.A03 != null) {
                    c25714C6l3.requireContext();
                    if (c25714C6l3.A00 == null) {
                        str3 = "fbUserSession";
                    }
                    return C0Es.A00;
                }
                str3 = "viewData";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 45:
                C25714C6l c25714C6l4 = ((C25230Bsh) this.A00).A02.A00;
                D9I d9i = c25714C6l4.A04;
                if (d9i != null) {
                    Integer num = C0RG.A0N;
                    EnumC25999CMt enumC25999CMtA01 = C25714C6l.A01(c25714C6l4);
                    C24750yX.A0G(num, 0);
                    Long lA01 = D9I.A01(d9i, num);
                    d9i.A00 = lA01;
                    if (lA01 != null) {
                        long jLongValue = lA01.longValue();
                        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(d9i.A02);
                        String string = enumC25999CMtA01.toString();
                        AbstractC22355AkG.A1T(userFlowLoggerA0O, string, jLongValue, false);
                        d9i.A08("ENTRY_POINT", string);
                    }
                    EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData2 = c25714C6l4.A03;
                    str3 = "viewData";
                    if (encryptedBackupsSettingFragmentViewData2 != null) {
                        str = "fbUserSession";
                        if (AbstractC22359AkK.A1a(encryptedBackupsSettingFragmentViewData2.A0R)) {
                            FbUserSession fbUserSession = c25714C6l4.A00;
                            if (fbUserSession != null) {
                                C25714C6l.A02(c25714C6l4, C29677DwW.A00(c25714C6l4, fbUserSession, 48), C29686Dwf.A01(c25714C6l4, 41), 2132025807, 2132025803, 2132025798, 2132025801);
                                return C0Es.A00;
                            }
                            C24750yX.A0O(str);
                        } else {
                            D9I d9i2 = c25714C6l4.A04;
                            if (d9i2 != null) {
                                d9i2.A07("SETTINGS_TOGGLE_ENABLED");
                                D9I d9i3 = c25714C6l4.A04;
                                if (d9i3 != null) {
                                    d9i3.A03();
                                    EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData3 = c25714C6l4.A03;
                                    if (encryptedBackupsSettingFragmentViewData3 != null) {
                                        c25714C6l4.requireContext();
                                        FbUserSession fbUserSession2 = c25714C6l4.A00;
                                        if (fbUserSession2 != null) {
                                            encryptedBackupsSettingFragmentViewData3.A04(fbUserSession2);
                                            return C0Es.A00;
                                        }
                                        C24750yX.A0O(str);
                                    }
                                }
                            }
                        }
                        throw C0RU.createAndThrow();
                    }
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0O("messageExpirationLogger");
                throw C0RU.createAndThrow();
            case 46:
                C25714C6l c25714C6l5 = ((C25230Bsh) this.A00).A02.A00;
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData4 = c25714C6l5.A03;
                if (encryptedBackupsSettingFragmentViewData4 == null) {
                    str = "viewData";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                Context contextRequireContext3 = c25714C6l5.requireContext();
                AbstractC272018e.A05(147782);
                FbUserSession fbUserSession3 = encryptedBackupsSettingFragmentViewData4.A01;
                C29309DqY c29309DqY = C29309DqY.A00;
                C24750yX.A0G(fbUserSession3, 0);
                C26399Ccq.A00(contextRequireContext3, fbUserSession3, "passkey", c29309DqY);
                return C0Es.A00;
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            default:
                ((C25230Bsh) this.A00).A02.A00();
                return C0Es.A00;
            case 49:
                c25714C6l = ((C25230Bsh) this.A00).A02.A00;
                C27643CzE c27643CzE = c25714C6l.A01;
                str3 = "settingFlowLogger";
                if (c27643CzE != null) {
                    EnumC25999CMt enumC25999CMtA012 = C25714C6l.A01(c25714C6l);
                    UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(c27643CzE.A06);
                    long j = c27643CzE.A04;
                    String string2 = enumC25999CMtA012.toString();
                    AbstractC22355AkG.A1T(userFlowLoggerA0O2, string2, j, false);
                    AbstractC93744aC.A0O(c27643CzE.A06).flowAnnotateWithCrucialData(j, "ENTRY_POINT", string2);
                    C27643CzE c27643CzE2 = c25714C6l.A01;
                    if (c27643CzE2 != null) {
                        AbstractC93744aC.A0O(c27643CzE2.A06).flowMarkPoint(c27643CzE2.A04, "OPTOUT_BACKUP_SETTINGS_TOGGLE");
                        i2 = 2132022186;
                        i3 = 2132022185;
                        i4 = 2132022184;
                        i5 = 2132022183;
                        c29686DwfA01 = C29686Dwf.A01(c25714C6l, 36);
                        function0A01 = C29686Dwf.A01(c25714C6l, 37);
                        C25714C6l.A02(c25714C6l, c29686DwfA01, function0A01, i2, i3, i4, i5);
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
        }
    }
}
