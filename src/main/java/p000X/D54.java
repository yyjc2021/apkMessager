package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.defaulteb.nux.EbDefaultUpsellFragment;
import com.facebook.messaging.encryptedbackups.defaulteb.nux.EbDefaultUpsellPinHardBlockSetupFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.EotrPinCodeSetupFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmDeleteAndResetPinFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.entrypoints.PinReminderEducationFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderConfirmFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderSetupFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinResetEducationFragment;
import com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationAskQRCodeFragment;
import com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationScanFriendCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenResetBackupFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenRestoreNuxFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbResetBackupAndCreatePinFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbHardNuxSetupBackupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbNoticeSetupBackupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbNuxPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbPinSetupNuxMoreOptionFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbSecondNoticeSetupBackupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbGDriveLeakageHardNuxSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbIntroFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbInvalidPinResetFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbInvalidPinResetInterstitialFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbNewUserOnboardingOptOutSettingFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbNuxPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupNuxMoreOptionFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupNuxRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupOptOutFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbTransientAutoRestoreFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsGDriveSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsPinCreationFailureEbResetFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.GDriveHardNuxSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.GDriveIntroFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.NuxLoadingFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeWaitFragment;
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
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGDriveRestoreFragment;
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
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public final class D54 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public List A07;

    /* JADX WARN: Code restructure failed: missing block: B:1000:0x0709, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A0l, r14) != false) goto L981;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1015:0x0753, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A0F, r14) != false) goto L1016;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1038:0x07c9, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A04, r14) != false) goto L1039;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1094:0x0932, code lost:
    
        if (r13.equals(com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationScanFriendCodeFragment.class) != false) goto L1095;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1095:0x0934, code lost:
    
        r0 = p000X.EnumC26000CMu.A0W;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1097:0x093a, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(r0, r14) != false) goto L1098;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1142:0x0ad5, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A0X, r14) != false) goto L1143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1199:0x0c2d, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A0X, r14) != false) goto L1200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1276:0x0dbd, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A0a, r14) != false) goto L1277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1292:0x0e3a, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A0D, r14) != false) goto L1293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:801:0x034e, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A0W, r14) != false) goto L811;
     */
    /* JADX WARN: Code restructure failed: missing block: B:861:0x04be, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A0F, r14) != false) goto L956;
     */
    /* JADX WARN: Code restructure failed: missing block: B:864:0x04c8, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A0N, r14) != false) goto L964;
     */
    /* JADX WARN: Code restructure failed: missing block: B:942:0x060c, code lost:
    
        if (r3.contains(p000X.CLS.A0E) != false) goto L943;
     */
    /* JADX WARN: Code restructure failed: missing block: B:948:0x0626, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A09, r14) != false) goto L949;
     */
    /* JADX WARN: Code restructure failed: missing block: B:955:0x0642, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(r0, r14) == false) goto L1104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:963:0x0665, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A0N, r14) != false) goto L964;
     */
    /* JADX WARN: Code restructure failed: missing block: B:964:0x0667, code lost:
    
        p000X.C273418w.A0D(r1.A06);
     */
    /* JADX WARN: Code restructure failed: missing block: B:965:0x0672, code lost:
    
        return p000X.DAP.A01(r10, com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGdriveRestoreFailureFragment.class, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:971:0x0689, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A0o, r14) != false) goto L914;
     */
    /* JADX WARN: Code restructure failed: missing block: B:980:0x06ab, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A0l, r14) != false) goto L981;
     */
    /* JADX WARN: Code restructure failed: missing block: B:993:0x06e8, code lost:
    
        if (p000X.AbstractC22352AkD.A1Y(p000X.EnumC26000CMu.A0q, r14) != false) goto L994;
     */
    /* JADX WARN: Removed duplicated region for block: B:1100:0x0963  */
    /* JADX WARN: Removed duplicated region for block: B:1103:0x09a4  */
    /* JADX WARN: Removed duplicated region for block: B:1297:0x0e5b  */
    /* JADX WARN: Removed duplicated region for block: B:916:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:919:0x05a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C46093Lq2 A00(Bundle bundle, FbUserSession fbUserSession, D54 d54, Class cls, String str) {
        Class cls2;
        C48c c48cA02;
        C28061Ce c28061CeA00;
        int iA09;
        Class cls3;
        EnumC26000CMu enumC26000CMu;
        Class clsA01;
        EnumC26000CMu enumC26000CMu2;
        Class cls4;
        String str2;
        DAP dap;
        boolean z;
        Set setA01;
        Class cls5;
        EnumC26000CMu enumC26000CMu3;
        EnumC26000CMu enumC26000CMu4;
        C22F c22fA0U;
        boolean z2;
        C48c c48cA022;
        C28061Ce c28061Ce;
        Class cls6;
        Class cls7;
        if (C24750yX.areEqual(cls, NuxLoadingFragment.class)) {
            if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0z, str) || AbstractC22352AkD.A1Y(EnumC26000CMu.A14, str)) {
                if (AbstractC22357AkI.A0V(d54.A01).A0I(fbUserSession)) {
                    C26148CUd c26148CUd = (C26148CUd) C273418w.A0D(d54.A06);
                    C24750yX.A0G(fbUserSession, 0);
                    String str3 = "EDUCATION_SETUP_SCREEN_IMPRESSION";
                    switch (((C27546Cx8) C273418w.A0D(c26148CUd.A03)).A00(fbUserSession).ordinal()) {
                        case 0:
                            cls6 = EbIntroFragment.class;
                            break;
                        case 1:
                        case 9:
                        case 10:
                        case 11:
                            cls6 = EncryptedBackupsSetupFragment.class;
                            str3 = "SETUP_SCREEN_IMPRESSION";
                            break;
                        case 2:
                            cls6 = GDriveIntroFragment.class;
                            break;
                        case 3:
                            cls6 = GDriveHardNuxSetupFragment.class;
                            str3 = "SETUP_SCREEN_IMPRESSION";
                            break;
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        default:
                            C273418w.A0G(c26148CUd.A02);
                            cls6 = EncryptedBackupsPinCreationFailureEbResetFragment.class;
                            str3 = "RESET_INVALID_PIN_SCREEN_IMPRESSION";
                            break;
                        case 8:
                            cls6 = EbGDriveLeakageHardNuxSetupFragment.class;
                            str3 = "SETUP_SCREEN_IMPRESSION";
                            break;
                        case 12:
                            cls6 = AutoEbNoticeSetupBackupFragment.class;
                            str3 = "SETUP_SCREEN_IMPRESSION";
                            break;
                        case 13:
                            cls6 = AutoEbSecondNoticeSetupBackupFragment.class;
                            str3 = "SETUP_SCREEN_IMPRESSION";
                            break;
                        case 14:
                        case 15:
                            cls6 = AutoEbHardNuxSetupBackupFragment.class;
                            str3 = "SETUP_SCREEN_IMPRESSION";
                            break;
                        case 16:
                            C273418w.A0G(c26148CUd.A02);
                            cls6 = EncryptedBackupsSetupFragment.class;
                            str3 = "SETUP_SCREEN_IMPRESSION";
                            break;
                    }
                    C27845D9m.A01((C27845D9m) C273418w.A0D(c26148CUd.A00), "SETUP");
                    ((C27845D9m) C273418w.A0D(c26148CUd.A00)).A04(str3);
                    C273418w.A0D(c26148CUd.A01);
                    return DAP.A01(null, cls6, true);
                }
            } else {
                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A15, str)) {
                    C27769D3e c27769D3e = (C27769D3e) C273418w.A0D(d54.A05);
                    C273418w.A0D(c27769D3e.A06);
                    if (bundle.getBoolean("is_nux_flow", false)) {
                        C27845D9m.A01((C27845D9m) C273418w.A0D(c27769D3e.A04), "RESTORE");
                        ((C27845D9m) C273418w.A0D(c27769D3e.A04)).A04("RESTORE_SCREEN_IMPRESSION");
                    }
                    ((C22465Am5) C273418w.A0D(c27769D3e.A08)).A00 = null;
                    C273418w.A0D(c27769D3e.A06);
                    return DAP.A01(null, EbTransientAutoRestoreFragment.class, true);
                }
                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0X, str)) {
                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0x, str) || AbstractC22352AkD.A1Y(EnumC26000CMu.A0y, str)) {
                        CTL ctl = (CTL) C273418w.A0D(d54.A04);
                        C273418w.A0G(ctl.A01);
                        C27845D9m.A01((C27845D9m) C273418w.A0D(ctl.A00), "RESET_INVALID_PIN");
                        ((C27845D9m) C273418w.A0D(ctl.A00)).A04("RESET_INVALID_PIN_SCREEN_IMPRESSION");
                        return DAP.A01(null, EbInvalidPinResetInterstitialFragment.class, true);
                    }
                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0C, str) || AbstractC22352AkD.A1Y(EnumC26000CMu.A17, str)) {
                        A01((DAP) C273418w.A0D(d54.A02));
                        return null;
                    }
                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0P, str)) {
                        C273418w.A0D(d54.A02);
                        cls7 = EbPasskeySetupFragment.class;
                    } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0A, str)) {
                        C273418w.A0D(d54.A02);
                        cls7 = EbDefaultUpsellFragment.class;
                    } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0B, str)) {
                        C273418w.A0D(d54.A02);
                        cls7 = EbDefaultUpsellPinHardBlockSetupFragment.class;
                    } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0h, str)) {
                        C273418w.A0D(d54.A02);
                        cls7 = EbEmployeeRecoveryCodeMigrationFragment.class;
                    } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0t, str)) {
                        C273418w.A0D(d54.A02);
                        cls7 = EbProdRecoveryCodeMigrationFragment.class;
                    } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0S, str)) {
                        C273418w.A0D(d54.A02);
                        cls7 = PinReminderEducationFragment.class;
                    } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0c, str)) {
                        C273418w.A0D(d54.A02);
                        cls7 = AutoEbNoticeSetupBackupFragment.class;
                    } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0d, str)) {
                        C273418w.A0D(d54.A02);
                        cls7 = AutoEbSecondNoticeSetupBackupFragment.class;
                    } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0b, str)) {
                        C273418w.A0D(d54.A02);
                        cls7 = AutoEbHardNuxSetupBackupFragment.class;
                    }
                    return DAP.A01(bundle, cls7, true);
                }
            }
            return ((DAP) C273418w.A0D(d54.A02)).A04();
        }
        if (((C26148CUd) C273418w.A0D(d54.A06)).A04.contains(cls)) {
            C26148CUd c26148CUd2 = (C26148CUd) C273418w.A0D(d54.A06);
            C24750yX.A0G(cls, 0);
            if (cls.equals(EncryptedBackupsSetupFragment.class)) {
                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A06, str)) {
                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0s, str)) {
                        C273418w.A0D(c26148CUd2.A01);
                        return DAP.A02(EbNuxPinSetupFragment.class, false);
                    }
                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0a, str)) {
                        if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0O, str)) {
                            C273418w.A0D(c26148CUd2.A01);
                            return DAP.A02(EbNewUserOnboardingOptOutSettingFragment.class, false);
                        }
                        C273418w.A0D(c26148CUd2.A01);
                    }
                    C273418w.A0D(c26148CUd2.A01);
                    return DAP.A01(AbstractC071909t.A00(AbstractC93754aD.A1b("PREFERRED_OPTION", CK8.A04.toString())), EbSetupNuxMoreOptionFragment.class, false);
                }
                return ((DAP) C273418w.A0D(c26148CUd2.A01)).A04();
            }
            if (cls.equals(AutoEbNoticeSetupBackupFragment.class)) {
                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A06, str)) {
                    c22fA0U = AbstractC22356AkH.A0U(((DAP) C273418w.A0D(c26148CUd2.A01)).A01);
                    z2 = true;
                    c48cA022 = C22F.A02(c22fA0U);
                    c28061Ce = C1DM.A5K;
                    AbstractC22354AkF.A1X(c48cA022, AbstractC462821t.A00(c22fA0U, c28061Ce), z2);
                    return null;
                }
                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0s, str)) {
                    C273418w.A0D(c26148CUd2.A01);
                    return DAP.A02(AutoEbNuxPinSetupFragment.class, false);
                }
            } else {
                if (cls.equals(AutoEbSecondNoticeSetupBackupFragment.class)) {
                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A06, str)) {
                        c22fA0U = AbstractC22356AkH.A0U(((DAP) C273418w.A0D(c26148CUd2.A01)).A01);
                        z2 = true;
                        c48cA022 = C22F.A02(c22fA0U);
                        c28061Ce = C1DM.A5L;
                        AbstractC22354AkF.A1X(c48cA022, AbstractC462821t.A00(c22fA0U, c28061Ce), z2);
                        return null;
                    }
                } else if (!cls.equals(AutoEbHardNuxSetupBackupFragment.class)) {
                    if (cls.equals(EbSetupOptOutFragment.class)) {
                        enumC26000CMu3 = EnumC26000CMu.A0D;
                    } else {
                        if (cls.equals(AutoEbNuxPinSetupFragment.class)) {
                            if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0D, str)) {
                                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0X, str)) {
                                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0m, str)) {
                                        C273418w.A0D(c26148CUd2.A01);
                                        return DAP.A01(null, AutoEbPinSetupNuxMoreOptionFragment.class, false);
                                    }
                                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0Y, str)) {
                                        C22F c22fA0U2 = AbstractC22356AkH.A0U(((DAP) C273418w.A0D(c26148CUd2.A01)).A01);
                                        C48c c48cA023 = C22F.A02(c22fA0U2);
                                        AbstractC22362AkN.A1R(c22fA0U2, c48cA023, C1DM.A7E);
                                        AbstractC22362AkN.A1R(c22fA0U2, c48cA023, C1DM.A7N);
                                        c48cA023.commitImmediately();
                                        C22F.A04(c22fA0U2);
                                        return null;
                                    }
                                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A02, str)) {
                                        C273418w.A0D(c26148CUd2.A01);
                                        return null;
                                    }
                                }
                                C273418w.A0D(c26148CUd2.A01);
                                if (!C24750yX.areEqual(bundle.getString("nux_type", ""), "DefaultEbUpsell")) {
                                    return ((DAP) C273418w.A0D(c26148CUd2.A01)).A04();
                                }
                                return null;
                            }
                            DAP dap2 = (DAP) C273418w.A0D(c26148CUd2.A01);
                            ((C462021k) C273418w.A0D(dap2.A02)).A05();
                            A01(dap2);
                            return null;
                        }
                        if (!cls.equals(AutoEbPinSetupNuxMoreOptionFragment.class)) {
                            if (cls.equals(EbNuxPinSetupFragment.class)) {
                                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0D, str)) {
                                }
                            } else if (!cls.equals(EbSetupNuxRecoveryCodeFragment.class)) {
                                if (cls.equals(EbIntroFragment.class)) {
                                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0X, str)) {
                                        if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0s, str)) {
                                            C273418w.A0D(c26148CUd2.A01);
                                            return DAP.A01(null, EncryptedBackupsSetupFragment.class, true);
                                        }
                                    }
                                    return ((DAP) C273418w.A0D(c26148CUd2.A01)).A04();
                                }
                                if (cls.equals(GDriveIntroFragment.class)) {
                                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0X, str)) {
                                        if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0k, str)) {
                                            C273418w.A0D(c26148CUd2.A01);
                                            return DAP.A01(null, EncryptedBackupsGDriveSetupFragment.class, false);
                                        }
                                    }
                                    return ((DAP) C273418w.A0D(c26148CUd2.A01)).A04();
                                }
                                if (cls.equals(EncryptedBackupsGDriveSetupFragment.class)) {
                                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0D, str)) {
                                        if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0X, str)) {
                                            if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0Z, str)) {
                                                C273418w.A0D(c26148CUd2.A01);
                                                return DAP.A01(AbstractC071909t.A00(AbstractC93754aD.A1b("PREFERRED_OPTION", CK8.A03.toString())), EbSetupNuxMoreOptionFragment.class, false);
                                            }
                                        }
                                        return ((DAP) C273418w.A0D(c26148CUd2.A01)).A04();
                                    }
                                } else if (!cls.equals(EbSetupNuxMoreOptionFragment.class)) {
                                    if (cls.equals(GDriveHardNuxSetupFragment.class) || cls.equals(EbGDriveLeakageHardNuxSetupFragment.class)) {
                                        if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0D, str)) {
                                            if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0Z, str)) {
                                                C273418w.A0D(c26148CUd2.A01);
                                                return DAP.A01(AbstractC071909t.A00(AbstractC93754aD.A1b("PREFERRED_OPTION", CK8.A03.toString())), EbSetupNuxMoreOptionFragment.class, false);
                                            }
                                            if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0a, str)) {
                                                C273418w.A0D(c26148CUd2.A01);
                                                return DAP.A01(AbstractC071909t.A00(AbstractC93754aD.A1b("PREFERRED_OPTION", CK8.A04.toString())), EbSetupNuxMoreOptionFragment.class, false);
                                            }
                                        }
                                    } else {
                                        if (cls.equals(EncryptedBackupsPinCreationFailureEbResetFragment.class)) {
                                            if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A06, str)) {
                                                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0s, str)) {
                                                    C273418w.A0D(c26148CUd2.A01);
                                                    return DAP.A01(null, EbNuxPinSetupFragment.class, false);
                                                }
                                            }
                                            return ((DAP) C273418w.A0D(c26148CUd2.A01)).A04();
                                        }
                                        if (cls.equals(EbPasskeySetupFragment.class)) {
                                            if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0D, str) || AbstractC22352AkD.A1Y(EnumC26000CMu.A0X, str)) {
                                                DAP dap3 = (DAP) C273418w.A0D(c26148CUd2.A01);
                                                C468224d c468224dA00 = DAP.A00(dap3);
                                                dap3.A05.getValue();
                                                C468224d.A00(c468224dA00).A0G();
                                                return null;
                                            }
                                        } else if (cls.equals(EbDefaultUpsellFragment.class)) {
                                            if (AbstractC22352AkD.A1Y(EnumC26000CMu.A14, str)) {
                                                C273418w.A0D(c26148CUd2.A01);
                                                return DAP.A01(bundle, EbNuxPinSetupFragment.class, true);
                                            }
                                            enumC26000CMu4 = EnumC26000CMu.A0X;
                                        } else if (cls.equals(EbDefaultUpsellPinHardBlockSetupFragment.class)) {
                                            enumC26000CMu4 = EnumC26000CMu.A0D;
                                        } else if (cls.equals(EbNewUserOnboardingOptOutSettingFragment.class)) {
                                            enumC26000CMu3 = EnumC26000CMu.A17;
                                        }
                                    }
                                }
                            }
                            DAP dap22 = (DAP) C273418w.A0D(c26148CUd2.A01);
                            ((C462021k) C273418w.A0D(dap22.A02)).A05();
                            A01(dap22);
                            return null;
                        }
                        enumC26000CMu4 = EnumC26000CMu.A0T;
                        if (AbstractC22352AkD.A1Y(enumC26000CMu4, str)) {
                            return null;
                        }
                    }
                    if (AbstractC22352AkD.A1Y(enumC26000CMu3, str)) {
                        A01((DAP) C273418w.A0D(c26148CUd2.A01));
                        return null;
                    }
                }
                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0s, str)) {
                }
            }
            C273418w.A0D(c26148CUd2.A01);
        } else if (((C27769D3e) C273418w.A0D(d54.A05)).A0C.contains(cls)) {
            C27769D3e c27769D3e2 = (C27769D3e) C273418w.A0D(d54.A05);
            C24750yX.A0G(cls, 0);
            if (cls.equals(EbTransientAutoRestoreFragment.class)) {
                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A15, str)) {
                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A07, str) && !AbstractC22352AkD.A1Y(EnumC26000CMu.A0F, str)) {
                    }
                    dap = (DAP) C273418w.A0D(c27769D3e2.A06);
                    A01(dap);
                    return null;
                }
                Set setA012 = AbstractC22357AkI.A0U(c27769D3e2.A0B).A01();
                if (setA012 == null) {
                    C273418w.A0G(c27769D3e2.A09);
                    AbstractC22357AkI.A0U(c27769D3e2.A0B).A01();
                    AbstractC22356AkH.A0T(c27769D3e2.A07).A02(c27769D3e2.A00, "RESTORE_BACKUP_VD_SET_NOT_LOADED_IN_RESTORE_FLOW");
                    return ((DAP) C273418w.A0D(c27769D3e2.A06)).A04();
                }
                C273418w.A0D(c27769D3e2.A06);
                if (bundle.getBoolean("is_nux_flow", false)) {
                    EnumC22467Am7 enumC22467Am7A00 = C22465Am5.A00(c27769D3e2.A08);
                    if (enumC22467Am7A00 == EnumC22467Am7.A02) {
                        C273418w.A0D(c27769D3e2.A06);
                        cls5 = EbEvergreenRestoreNuxFragment.class;
                    } else if (enumC22467Am7A00.isHighFrictionRestore) {
                        C273418w.A0D(c27769D3e2.A06);
                        if (bundle.getBoolean("is_nux_flow", false)) {
                            C46093Lq2 c46093Lq2A00 = C27769D3e.A00(bundle, c27769D3e2, setA012, true);
                            if (((DAP) C273418w.A0D(c27769D3e2.A06)).A05(setA012)) {
                                AbstractC22356AkH.A0T(c27769D3e2.A07).A07(C0RG.A0u);
                                C273418w.A0D(c27769D3e2.A06);
                                cls5 = EncryptedBackupsOtcFirstGreetingFragment.class;
                            } else {
                                DAP dap4 = (DAP) C273418w.A0D(c27769D3e2.A06);
                                if (DAP.A03(dap4, setA012) && ((AbstractC22357AkI.A0V(dap4.A00).A0E() || !setA012.contains(CLS.A0F)) && !dap4.A05(setA012))) {
                                    return c46093Lq2A00;
                                }
                                C273418w.A0D(c27769D3e2.A06);
                                cls5 = HighFrictionRestoreIntroFragment.class;
                            }
                        }
                    }
                    return DAP.A02(cls5, true);
                }
                return C27769D3e.A00(bundle, c27769D3e2, setA012, true);
            }
            if (cls.equals(EbEvergreenRestoreNuxFragment.class)) {
                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A15, str)) {
                    setA01 = AbstractC22357AkI.A0U(c27769D3e2.A0B).A01();
                    if (setA01 != null) {
                        if (!bundle.equals(Bundle.EMPTY)) {
                            bundle.putBoolean("is_from_evergreen_nux", true);
                        }
                        return C27769D3e.A00(bundle, c27769D3e2, setA01, false);
                    }
                    C273418w.A0G(c27769D3e2.A09);
                    AbstractC22357AkI.A0U(c27769D3e2.A0B).A01();
                    AbstractC22356AkH.A0T(c27769D3e2.A07).A02(c27769D3e2.A00, "RESTORE_BACKUP_VD_SET_NOT_LOADED_IN_RESTORE_FLOW");
                    return ((DAP) C273418w.A0D(c27769D3e2.A06)).A04();
                }
                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0W, str)) {
                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0l, str)) {
                        C273418w.A0D(c27769D3e2.A06);
                        return DAP.A01(bundle, EbRestoreOptionsFragment.class, false);
                    }
                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0F, str)) {
                        if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0w, str)) {
                            C273418w.A0D(c27769D3e2.A06);
                            return DAP.A01(bundle, EbEvergreenResetBackupFragment.class, false);
                        }
                    }
                    dap = (DAP) C273418w.A0D(c27769D3e2.A06);
                    A01(dap);
                    return null;
                }
                C22F c22fA0U3 = AbstractC22356AkH.A0U(((DAP) C273418w.A0D(c27769D3e2.A06)).A01);
                C48c c48cA024 = C22F.A02(c22fA0U3);
                AbstractC22362AkN.A1R(c22fA0U3, c48cA024, C1DM.A6L);
                c48cA024.commitImmediately();
                return null;
            }
            if (cls.equals(EbEvergreenResetBackupFragment.class)) {
                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0W, str)) {
                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0z, str)) {
                        C273418w.A0D(c27769D3e2.A06);
                        return DAP.A02(EbResetBackupAndCreatePinFragment.class, false);
                    }
                }
                C22F c22fA0U32 = AbstractC22356AkH.A0U(((DAP) C273418w.A0D(c27769D3e2.A06)).A01);
                C48c c48cA0242 = C22F.A02(c22fA0U32);
                AbstractC22362AkN.A1R(c22fA0U32, c48cA0242, C1DM.A6L);
                c48cA0242.commitImmediately();
                return null;
            }
            if (cls.equals(EbResetBackupAndCreatePinFragment.class)) {
                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0D, str)) {
                    DAP dap5 = (DAP) C273418w.A0D(c27769D3e2.A06);
                    ((C462021k) C273418w.A0D(dap5.A02)).A05();
                    A01(dap5);
                    return null;
                }
                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0X, str)) {
                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0Y, str)) {
                        C22F c22fA0U4 = AbstractC22356AkH.A0U(((DAP) C273418w.A0D(c27769D3e2.A06)).A01);
                        C48c c48cA025 = C22F.A02(c22fA0U4);
                        AbstractC22362AkN.A1R(c22fA0U4, c48cA025, C1DM.A7E);
                        AbstractC22362AkN.A1R(c22fA0U4, c48cA025, C1DM.A7N);
                        c48cA025.commitImmediately();
                        C22F.A04(c22fA0U4);
                        return null;
                    }
                }
                return ((DAP) C273418w.A0D(c27769D3e2.A06)).A04();
            }
            if (cls.equals(HighFrictionRestoreIntroFragment.class)) {
                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A15, str)) {
                    setA01 = AbstractC22357AkI.A0U(c27769D3e2.A0B).A01();
                    if (setA01 == null) {
                        C273418w.A0G(c27769D3e2.A09);
                        AbstractC22357AkI.A0U(c27769D3e2.A0B).A01();
                        AbstractC22356AkH.A0T(c27769D3e2.A07).A02(c27769D3e2.A00, "RESTORE_BACKUP_VD_SET_NOT_LOADED_IN_RESTORE_FLOW");
                        return ((DAP) C273418w.A0D(c27769D3e2.A06)).A04();
                    }
                    return C27769D3e.A00(bundle, c27769D3e2, setA01, false);
                }
                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0l, str)) {
                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0W, str)) {
                    }
                    C468224d c468224dA002 = DAP.A00((DAP) C273418w.A0D(c27769D3e2.A06));
                    C22465Am5 c22465Am5 = (C22465Am5) C272118f.A01(82226);
                    z = c22465Am5.A01(C21n.A03).shouldFinishNuxWhenSkip;
                    C22F c22fA00 = C468224d.A00(c468224dA002);
                    FbSharedPreferences fbSharedPreferencesA03 = C22F.A03(c22fA00);
                    if (z) {
                        C28061Ce c28061Ce2 = C1DM.A6a;
                        int iAtr = fbSharedPreferencesA03.Atr(AbstractC462821t.A00(c22fA00, c28061Ce2), 0) + 1;
                        C48c c48cA026 = C22F.A02(c22fA00);
                        c48cA026.Ck8(AbstractC462821t.A00(c22fA00, c28061Ce2), iAtr);
                        c48cA026.commitImmediately();
                        C468224d.A00(c468224dA002).A0F();
                    } else {
                        C28061Ce c28061Ce3 = C1DM.A6O;
                        int iAtr2 = fbSharedPreferencesA03.Atr(AbstractC462821t.A00(c22fA00, c28061Ce3), 0) + 1;
                        C48c c48cA027 = C22F.A02(c22fA00);
                        c48cA027.Ck8(AbstractC462821t.A00(c22fA00, c28061Ce3), iAtr2);
                        c48cA027.commitImmediately();
                    }
                    C22F c22fA002 = C468224d.A00(c468224dA002);
                    long jNow = C22F.A00(c22fA002).now();
                    C48c c48cA028 = C22F.A02(c22fA002);
                    c48cA028.CkB(AbstractC462821t.A00(c22fA002, C1DM.A6Z), jNow);
                    c48cA028.commitImmediately();
                    c22465Am5.A00 = null;
                    return null;
                }
                C273418w.A0D(c27769D3e2.A06);
                cls4 = EbRestoreOptionsFragment.class;
                return DAP.A02(cls4, false);
            }
            if (cls.equals(EbRestoreRecoveryCodeFragment.class)) {
                clsA01 = C27769D3e.A01(c27769D3e2, cls, str);
                if (clsA01 == null) {
                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0F, str)) {
                        if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A07, str)) {
                            if (C24750yX.areEqual(str, "hsm_restore_reset_pin")) {
                                C273418w.A0D(c27769D3e2.A06);
                                cls4 = EncryptedBackupsResetYourRecoveryCodeFragment.class;
                                return DAP.A02(cls4, false);
                            }
                        }
                        C468224d c468224dA0022 = DAP.A00((DAP) C273418w.A0D(c27769D3e2.A06));
                        C22465Am5 c22465Am52 = (C22465Am5) C272118f.A01(82226);
                        z = c22465Am52.A01(C21n.A03).shouldFinishNuxWhenSkip;
                        C22F c22fA003 = C468224d.A00(c468224dA0022);
                        FbSharedPreferences fbSharedPreferencesA032 = C22F.A03(c22fA003);
                        if (z) {
                        }
                        C22F c22fA0022 = C468224d.A00(c468224dA0022);
                        long jNow2 = C22F.A00(c22fA0022).now();
                        C48c c48cA0282 = C22F.A02(c22fA0022);
                        c48cA0282.CkB(AbstractC462821t.A00(c22fA0022, C1DM.A6Z), jNow2);
                        c48cA0282.commitImmediately();
                        c22465Am52.A00 = null;
                        return null;
                    }
                    dap = (DAP) C273418w.A0D(c27769D3e2.A06);
                    ((C462021k) C273418w.A0D(dap.A02)).A05();
                    A01(dap);
                    return null;
                }
                C273418w.A0D(c27769D3e2.A06);
                return DAP.A02(clsA01, false);
            }
            if (cls.equals(EncryptedBackupsHsmPinCodeRestoreFragment.class)) {
                clsA01 = C27769D3e.A01(c27769D3e2, cls, str);
                if (clsA01 == null) {
                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A07, str)) {
                        if (!C24750yX.areEqual(str, "hsm_restore_success")) {
                            if (!C24750yX.areEqual(str, "hsm_restore_reset_pin")) {
                                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0o, str)) {
                                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0R, str)) {
                                        C273418w.A0D(c27769D3e2.A06);
                                        cls4 = EncryptedBackupsHsmPinTryAgainFragment.class;
                                    } else {
                                        if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0Q, str)) {
                                            if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0v, str)) {
                                                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0j, str)) {
                                                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0W, str)) {
                                                        if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0n, str)) {
                                                            AbstractC22358AkJ.A0M(c27769D3e2.A01).A0H(1, true);
                                                            Object objA0D = C273418w.A0D(c27769D3e2.A05);
                                                            Context contextA0D = C18N.A0D();
                                                            C22A c22aA0M = AbstractC22358AkJ.A0M(c27769D3e2.A01);
                                                            Object objA0D2 = C273418w.A0D(c27769D3e2.A0A);
                                                            Object objA0D3 = C273418w.A0D(c27769D3e2.A02);
                                                            AbstractC22360AkL.A0x(1, 2, c22aA0M, objA0D2, objA0D3);
                                                            c22aA0M.A0C().A04(new C27985DHh(0, contextA0D, objA0D2, objA0D, objA0D3));
                                                            C273418w.A0D(c27769D3e2.A06);
                                                            return DAP.A02(NetworkVerificationAskQRCodeFragment.class, false);
                                                        }
                                                    }
                                                    C468224d c468224dA00222 = DAP.A00((DAP) C273418w.A0D(c27769D3e2.A06));
                                                    C22465Am5 c22465Am522 = (C22465Am5) C272118f.A01(82226);
                                                    z = c22465Am522.A01(C21n.A03).shouldFinishNuxWhenSkip;
                                                    C22F c22fA0032 = C468224d.A00(c468224dA00222);
                                                    FbSharedPreferences fbSharedPreferencesA0322 = C22F.A03(c22fA0032);
                                                    if (z) {
                                                    }
                                                    C22F c22fA00222 = C468224d.A00(c468224dA00222);
                                                    long jNow22 = C22F.A00(c22fA00222).now();
                                                    C48c c48cA02822 = C22F.A02(c22fA00222);
                                                    c48cA02822.CkB(AbstractC462821t.A00(c22fA00222, C1DM.A6Z), jNow22);
                                                    c48cA02822.commitImmediately();
                                                    c22465Am522.A00 = null;
                                                    return null;
                                                }
                                                C273418w.A0D(c27769D3e2.A06);
                                                cls4 = EncryptedBackupsGDriveRestoreFragment.class;
                                            }
                                            C273418w.A0D(c27769D3e2.A06);
                                            return DAP.A02(EbRestoreRecoveryCodeFragment.class, false);
                                        }
                                        C273418w.A0D(c27769D3e2.A06);
                                        cls4 = EncryptedBackupsHsmPinDisabledFragment.class;
                                    }
                                }
                                C273418w.A0D(c27769D3e2.A06);
                                return DAP.A02(!AbstractC22357AkI.A0V(c27769D3e2.A03).A0H() ? EbOneTimeCodeWaitFragment.class : EbOneTimeCodeRestoreFragment.class, false);
                            }
                            C273418w.A0D(c27769D3e2.A06);
                            cls4 = EncryptedBackupsHsmPinResetYourPinFragment.class;
                            return DAP.A02(cls4, false);
                        }
                        dap = (DAP) C273418w.A0D(c27769D3e2.A06);
                        ((C462021k) C273418w.A0D(dap.A02)).A05();
                        A01(dap);
                        return null;
                    }
                    dap = (DAP) C273418w.A0D(c27769D3e2.A06);
                    A01(dap);
                    return null;
                }
                C273418w.A0D(c27769D3e2.A06);
                return DAP.A02(clsA01, false);
            }
            if (cls.equals(EncryptedBackupsHsmPinTryAgainFragment.class)) {
                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A07, str)) {
                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0w, str)) {
                        if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0o, str)) {
                            if (!bundle.equals(Bundle.EMPTY)) {
                                str2 = "is_from_pin_blocked";
                                bundle.putBoolean(str2, true);
                            }
                            C273418w.A0D(c27769D3e2.A06);
                            return DAP.A02(!AbstractC22357AkI.A0V(c27769D3e2.A03).A0H() ? EbOneTimeCodeWaitFragment.class : EbOneTimeCodeRestoreFragment.class, false);
                        }
                    }
                    C273418w.A0D(c27769D3e2.A06);
                    cls4 = EndOfTheRoadResetBackupUsingPinFragment.class;
                    return DAP.A02(cls4, false);
                }
                C468224d c468224dA002222 = DAP.A00((DAP) C273418w.A0D(c27769D3e2.A06));
                C22465Am5 c22465Am5222 = (C22465Am5) C272118f.A01(82226);
                z = c22465Am5222.A01(C21n.A03).shouldFinishNuxWhenSkip;
                C22F c22fA00322 = C468224d.A00(c468224dA002222);
                FbSharedPreferences fbSharedPreferencesA03222 = C22F.A03(c22fA00322);
                if (z) {
                }
                C22F c22fA002222 = C468224d.A00(c468224dA002222);
                long jNow222 = C22F.A00(c22fA002222).now();
                C48c c48cA028222 = C22F.A02(c22fA002222);
                c48cA028222.CkB(AbstractC462821t.A00(c22fA002222, C1DM.A6Z), jNow222);
                c48cA028222.commitImmediately();
                c22465Am5222.A00 = null;
                return null;
            }
            if (cls.equals(EncryptedBackupsHsmPinDisabledFragment.class)) {
                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0G, str)) {
                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A08, str)) {
                        if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A07, str)) {
                            if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0w, str)) {
                                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0o, str)) {
                                    if (!bundle.equals(Bundle.EMPTY)) {
                                        str2 = "is_from_pin_locked";
                                        bundle.putBoolean(str2, true);
                                    }
                                    C273418w.A0D(c27769D3e2.A06);
                                    return DAP.A02(!AbstractC22357AkI.A0V(c27769D3e2.A03).A0H() ? EbOneTimeCodeWaitFragment.class : EbOneTimeCodeRestoreFragment.class, false);
                                }
                            }
                            C273418w.A0D(c27769D3e2.A06);
                            cls4 = EndOfTheRoadResetBackupUsingPinFragment.class;
                            return DAP.A02(cls4, false);
                        }
                        dap = (DAP) C273418w.A0D(c27769D3e2.A06);
                        A01(dap);
                        return null;
                    }
                    C273418w.A0D(c27769D3e2.A06);
                    cls4 = EncryptedBackupsHsmPinResetYourPinFragment.class;
                    return DAP.A02(cls4, false);
                }
                C273418w.A0D(c27769D3e2.A06);
                cls4 = EncryptedBackupsOtherStepsToRestoreFragment.class;
                return DAP.A02(cls4, false);
            }
            if (cls.equals(EncryptedBackupsHsmPinResetYourPinFragment.class)) {
                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A08, str)) {
                    Set setA013 = AbstractC22357AkI.A0U(c27769D3e2.A0B).A01();
                    C273418w.A0D(c27769D3e2.A06);
                    if (setA013 != null) {
                    }
                    C273418w.A0D(c27769D3e2.A06);
                    cls4 = EncryptedBackupsOtherStepsToRestoreFragment.class;
                    return DAP.A02(cls4, false);
                }
                enumC26000CMu2 = EnumC26000CMu.A07;
            } else if (!cls.equals(EncryptedBackupsResetYourRecoveryCodeFragment.class)) {
                if (!cls.equals(EncryptedBackupsOtherStepsToRestoreFragment.class)) {
                    if (cls.equals(EncryptedBackupsGDriveRestoreFragment.class)) {
                        clsA01 = C27769D3e.A01(c27769D3e2, cls, str);
                        if (clsA01 == null) {
                        }
                        C273418w.A0D(c27769D3e2.A06);
                        return DAP.A02(clsA01, false);
                    }
                    if (cls.equals(EncryptedBackupsGdriveRestoreFailureFragment.class)) {
                        if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0w, str)) {
                        }
                        C273418w.A0D(c27769D3e2.A06);
                        cls4 = EndOfTheRoadResetBackupUsingPinFragment.class;
                    } else {
                        if (cls.equals(EncryptedBackupsOtcFirstGreetingFragment.class)) {
                            if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0o, str)) {
                                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A07, str)) {
                                }
                                C468224d c468224dA0022222 = DAP.A00((DAP) C273418w.A0D(c27769D3e2.A06));
                                C22465Am5 c22465Am52222 = (C22465Am5) C272118f.A01(82226);
                                z = c22465Am52222.A01(C21n.A03).shouldFinishNuxWhenSkip;
                                C22F c22fA003222 = C468224d.A00(c468224dA0022222);
                                FbSharedPreferences fbSharedPreferencesA032222 = C22F.A03(c22fA003222);
                                if (z) {
                                }
                                C22F c22fA0022222 = C468224d.A00(c468224dA0022222);
                                long jNow2222 = C22F.A00(c22fA0022222).now();
                                C48c c48cA0282222 = C22F.A02(c22fA0022222);
                                c48cA0282222.CkB(AbstractC462821t.A00(c22fA0022222, C1DM.A6Z), jNow2222);
                                c48cA0282222.commitImmediately();
                                c22465Am52222.A00 = null;
                                return null;
                            }
                            C273418w.A0D(c27769D3e2.A06);
                            return DAP.A02(!AbstractC22357AkI.A0V(c27769D3e2.A03).A0H() ? EbOneTimeCodeWaitFragment.class : EbOneTimeCodeRestoreFragment.class, false);
                        }
                        if (cls.equals(EbOneTimeCodeWaitFragment.class)) {
                            if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0W, str)) {
                                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0H, str)) {
                                    C273418w.A0D(c27769D3e2.A06);
                                    return DAP.A01(bundle, EbOneTimeCodeRestoreFragment.class, false);
                                }
                                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0l, str)) {
                                }
                                C273418w.A0D(c27769D3e2.A06);
                                cls4 = EbRestoreOptionsFragment.class;
                            }
                            C468224d c468224dA00222222 = DAP.A00((DAP) C273418w.A0D(c27769D3e2.A06));
                            C22465Am5 c22465Am522222 = (C22465Am5) C272118f.A01(82226);
                            z = c22465Am522222.A01(C21n.A03).shouldFinishNuxWhenSkip;
                            C22F c22fA0032222 = C468224d.A00(c468224dA00222222);
                            FbSharedPreferences fbSharedPreferencesA0322222 = C22F.A03(c22fA0032222);
                            if (z) {
                            }
                            C22F c22fA00222222 = C468224d.A00(c468224dA00222222);
                            long jNow22222 = C22F.A00(c22fA00222222).now();
                            C48c c48cA02822222 = C22F.A02(c22fA00222222);
                            c48cA02822222.CkB(AbstractC462821t.A00(c22fA00222222, C1DM.A6Z), jNow22222);
                            c48cA02822222.commitImmediately();
                            c22465Am522222.A00 = null;
                            return null;
                        }
                        if (cls.equals(EbOneTimeCodeRestoreFragment.class)) {
                            if (!C24750yX.areEqual(str, "intent_restore_success")) {
                            }
                            dap = (DAP) C273418w.A0D(c27769D3e2.A06);
                            ((C462021k) C273418w.A0D(dap.A02)).A05();
                            A01(dap);
                            return null;
                        }
                        if (cls.equals(EbRestoreOptionsFragment.class)) {
                            if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0F, str)) {
                                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0o, str)) {
                                    C273418w.A0D(c27769D3e2.A06);
                                    return DAP.A01(AbstractC071909t.A00(AbstractC93754aD.A1b("isFromRestoreMoreOptions", true)), AbstractC22357AkI.A0V(c27769D3e2.A03).A0H() ? EbOneTimeCodeWaitFragment.class : EbOneTimeCodeRestoreFragment.class, false);
                                }
                                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0v, str)) {
                                    C273418w.A0D(c27769D3e2.A06);
                                    return DAP.A01(AbstractC071909t.A00(AbstractC93754aD.A1b("isFromRestoreMoreOptions", true)), EbRestoreRecoveryCodeFragment.class, false);
                                }
                                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0r, str)) {
                                    C273418w.A0D(c27769D3e2.A06);
                                    return DAP.A01(AbstractC071909t.A00(AbstractC93754aD.A1b("isFromRestoreMoreOptions", true)), EncryptedBackupsHsmPinCodeRestoreFragment.class, false);
                                }
                                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0j, str)) {
                                    C273418w.A0D(c27769D3e2.A06);
                                    return DAP.A01(AbstractC071909t.A00(AbstractC93754aD.A1b("isFromRestoreMoreOptions", true)), EncryptedBackupsGDriveRestoreFragment.class, false);
                                }
                                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0n, str)) {
                                    C273418w.A0D(c27769D3e2.A06);
                                    return DAP.A01(AbstractC071909t.A00(AbstractC93754aD.A1b("isFromRestoreMoreOptions", true)), EbNetworkVerificationRestoreFragment.class, false);
                                }
                                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0W, str)) {
                                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A15, str)) {
                                        return null;
                                    }
                                }
                                C468224d c468224dA002222222 = DAP.A00((DAP) C273418w.A0D(c27769D3e2.A06));
                                C22465Am5 c22465Am5222222 = (C22465Am5) C272118f.A01(82226);
                                z = c22465Am5222222.A01(C21n.A03).shouldFinishNuxWhenSkip;
                                C22F c22fA00322222 = C468224d.A00(c468224dA002222222);
                                FbSharedPreferences fbSharedPreferencesA03222222 = C22F.A03(c22fA00322222);
                                if (z) {
                                }
                                C22F c22fA002222222 = C468224d.A00(c468224dA002222222);
                                long jNow222222 = C22F.A00(c22fA002222222).now();
                                C48c c48cA028222222 = C22F.A02(c22fA002222222);
                                c48cA028222222.CkB(AbstractC462821t.A00(c22fA002222222, C1DM.A6Z), jNow222222);
                                c48cA028222222.commitImmediately();
                                c22465Am5222222.A00 = null;
                                return null;
                            }
                            dap = (DAP) C273418w.A0D(c27769D3e2.A06);
                            ((C462021k) C273418w.A0D(dap.A02)).A05();
                            A01(dap);
                            return null;
                        }
                        if (cls.equals(EndOfTheRoadBackupResetFragment.class)) {
                            enumC26000CMu = EnumC26000CMu.A07;
                        } else {
                            if (cls.equals(EndOfTheRoadNoBackupsFragment.class)) {
                                bundle.putBoolean("is_eotr_flow", true);
                                if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0V, str)) {
                                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0s, str)) {
                                        C273418w.A0D(c27769D3e2.A06);
                                        return DAP.A01(bundle, EotrPinCodeSetupFragment.class, false);
                                    }
                                }
                                C468224d c468224dA0022222222 = DAP.A00((DAP) C273418w.A0D(c27769D3e2.A06));
                                C22465Am5 c22465Am52222222 = (C22465Am5) C272118f.A01(82226);
                                z = c22465Am52222222.A01(C21n.A03).shouldFinishNuxWhenSkip;
                                C22F c22fA003222222 = C468224d.A00(c468224dA0022222222);
                                FbSharedPreferences fbSharedPreferencesA032222222 = C22F.A03(c22fA003222222);
                                if (z) {
                                }
                                C22F c22fA0022222222 = C468224d.A00(c468224dA0022222222);
                                long jNow2222222 = C22F.A00(c22fA0022222222).now();
                                C48c c48cA0282222222 = C22F.A02(c22fA0022222222);
                                c48cA0282222222.CkB(AbstractC462821t.A00(c22fA0022222222, C1DM.A6Z), jNow2222222);
                                c48cA0282222222.commitImmediately();
                                c22465Am52222222.A00 = null;
                                return null;
                            }
                            if (!cls.equals(EotrPinCodeSetupFragment.class)) {
                                if (cls.equals(EbPinCodeFreshlyCreatedRestoreFragment.class)) {
                                    if (!C24750yX.areEqual(str, "hsm_restore_success")) {
                                        if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0R, str)) {
                                            C273418w.A0D(c27769D3e2.A06);
                                            return DAP.A02(EncryptedBackupsHsmPinTryAgainFragment.class, false);
                                        }
                                        if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0Q, str)) {
                                            C273418w.A0D(c27769D3e2.A06);
                                            return DAP.A02(EncryptedBackupsHsmPinDisabledFragment.class, false);
                                        }
                                    }
                                    dap = (DAP) C273418w.A0D(c27769D3e2.A06);
                                    A01(dap);
                                    return null;
                                }
                                if (cls.equals(EndOfTheRoadResetBackupUsingPinFragment.class)) {
                                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0q, str)) {
                                        C273418w.A0D(c27769D3e2.A06);
                                        return DAP.A01(bundle, HsmDeleteAndResetPinFragment.class, false);
                                    }
                                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0r, str)) {
                                        C273418w.A0D(c27769D3e2.A06);
                                        return DAP.A01(bundle, EncryptedBackupsHsmPinCodeRestoreFragment.class, false);
                                    }
                                } else if (cls.equals(NetworkVerificationAskQRCodeFragment.class)) {
                                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0W, str)) {
                                        if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0U, str)) {
                                            C273418w.A0D(c27769D3e2.A06);
                                            return DAP.A02(NetworkVerificationScanFriendCodeFragment.class, false);
                                        }
                                    }
                                    C468224d c468224dA00222222222 = DAP.A00((DAP) C273418w.A0D(c27769D3e2.A06));
                                    C22465Am5 c22465Am522222222 = (C22465Am5) C272118f.A01(82226);
                                    z = c22465Am522222222.A01(C21n.A03).shouldFinishNuxWhenSkip;
                                    C22F c22fA0032222222 = C468224d.A00(c468224dA00222222222);
                                    FbSharedPreferences fbSharedPreferencesA0322222222 = C22F.A03(c22fA0032222222);
                                    if (z) {
                                    }
                                    C22F c22fA00222222222 = C468224d.A00(c468224dA00222222222);
                                    long jNow22222222 = C22F.A00(c22fA00222222222).now();
                                    C48c c48cA02822222222 = C22F.A02(c22fA00222222222);
                                    c48cA02822222222.CkB(AbstractC462821t.A00(c22fA00222222222, C1DM.A6Z), jNow22222222);
                                    c48cA02822222222.commitImmediately();
                                    c22465Am522222222.A00 = null;
                                    return null;
                                }
                            }
                            enumC26000CMu = EnumC26000CMu.A0V;
                        }
                    }
                    return DAP.A02(cls4, false);
                }
                enumC26000CMu2 = EnumC26000CMu.A0F;
            }
            C273418w.A0D(c27769D3e2.A06);
        } else if (((CTL) C273418w.A0D(d54.A04)).A02.contains(cls)) {
            CTL ctl2 = (CTL) C273418w.A0D(d54.A04);
            C24750yX.A0G(cls, 0);
            if (cls.equals(EbInvalidPinResetInterstitialFragment.class)) {
                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0L, str)) {
                    return null;
                }
                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0X, str)) {
                    C22F c22fA004 = C468224d.A00(DAP.A00((DAP) C273418w.A0D(ctl2.A01)));
                    FbSharedPreferences fbSharedPreferencesA033 = C22F.A03(c22fA004);
                    C28061Ce c28061Ce4 = C1DM.A60;
                    long jA06 = C18O.A06(fbSharedPreferencesA033, AbstractC462821t.A00(c22fA004, c28061Ce4));
                    C48c c48cA029 = C22F.A02(c22fA004);
                    c48cA029.CkB(AbstractC462821t.A00(c22fA004, c28061Ce4), jA06 + 1);
                    c48cA029.commitImmediately();
                    c48cA02 = C22F.A02(c22fA004);
                    AbstractC22362AkN.A1R(c22fA004, c48cA02, C1DM.A61);
                    c48cA02.commitImmediately();
                    return null;
                }
                if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0x, str)) {
                    C273418w.A0G(ctl2.A01);
                    return DAP.A02(EbInvalidPinResetFragment.class, false);
                }
            } else if (cls.equals(EbInvalidPinResetFragment.class) && AbstractC22352AkD.A1Y(EnumC26000CMu.A0D, str)) {
                C468224d.A00(DAP.A00((DAP) C273418w.A0D(ctl2.A01))).A0E();
                return null;
            }
            C273418w.A0G(ctl2.A01);
        } else if (((C27133CpP) C273418w.A0D(d54.A03)).A01.contains(cls)) {
            C27133CpP c27133CpP = (C27133CpP) C273418w.A0D(d54.A03);
            C24750yX.A0G(cls, 0);
            if (!cls.equals(EbEmployeeRecoveryCodeMigrationFragment.class)) {
                if (cls.equals(EbProdRecoveryCodeMigrationFragment.class)) {
                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0s, str)) {
                        C273418w.A0D(c27133CpP.A00);
                        cls3 = EbProdRecoveryCodeMigrationPinSetupFragment.class;
                    } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0u, str)) {
                        C273418w.A0D(c27133CpP.A00);
                        cls3 = EbConfirmRecoveryCodeFragment.class;
                    }
                    return DAP.A02(cls3, false);
                }
                if (cls.equals(EbConfirmRecoveryCodeFragment.class)) {
                    if (!AbstractC22352AkD.A1Y(EnumC26000CMu.A0s, str)) {
                        if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0X, str)) {
                            C22F c22fA005 = C468224d.A00(DAP.A00((DAP) C273418w.A0D(c27133CpP.A00)));
                            c48cA02 = C22F.A02(c22fA005);
                            AbstractC22362AkN.A1R(c22fA005, c48cA02, C1DM.A6Y);
                            c28061CeA00 = AbstractC462821t.A00(c22fA005, C1DM.A6X);
                            iA09 = c22fA005.A09() + 1;
                        } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0E, str)) {
                            C22F c22fA006 = C468224d.A00(DAP.A00((DAP) C273418w.A0D(c27133CpP.A00)));
                            c48cA02 = C22F.A02(c22fA006);
                            c28061CeA00 = AbstractC462821t.A00(c22fA006, C1DM.A6X);
                            iA09 = 3;
                        }
                        c48cA02.Ck8(c28061CeA00, iA09);
                    }
                    C273418w.A0D(c27133CpP.A00);
                    cls3 = EbProdRecoveryCodeMigrationPinSetupFragment.class;
                    return DAP.A02(cls3, false);
                }
                if (cls.equals(PinReminderEducationFragment.class)) {
                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0g, str)) {
                        C273418w.A0D(c27133CpP.A00);
                        cls2 = PinReminderConfirmFragment.class;
                    } else if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0f, str)) {
                        C273418w.A0D(c27133CpP.A00);
                        cls2 = PinResetEducationFragment.class;
                    }
                    return DAP.A01(bundle, cls2, false);
                }
                if (cls.equals(PinResetEducationFragment.class)) {
                    if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0e, str)) {
                        C273418w.A0D(c27133CpP.A00);
                        cls2 = PinReminderSetupFragment.class;
                        return DAP.A01(bundle, cls2, false);
                    }
                } else if (cls.equals(PinReminderConfirmFragment.class) && AbstractC22352AkD.A1Y(EnumC26000CMu.A0f, str)) {
                    C273418w.A0D(c27133CpP.A00);
                    return DAP.A01(bundle, PinResetEducationFragment.class, false);
                }
                C273418w.A0D(c27133CpP.A00);
                c48cA02.commitImmediately();
                return null;
            }
            if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0s, str)) {
                C273418w.A0D(c27133CpP.A00);
                cls3 = EbEmployeeRecoveryCodeMigrationPinSetupFragment.class;
                return DAP.A02(cls3, false);
            }
            if (AbstractC22352AkD.A1Y(EnumC26000CMu.A0X, str)) {
                C22F c22fA007 = C468224d.A00(DAP.A00((DAP) C273418w.A0D(c27133CpP.A00)));
                c48cA02 = C22F.A02(c22fA007);
                AbstractC22362AkN.A1R(c22fA007, c48cA02, C1DM.A6K);
                c48cA02.commitImmediately();
                return null;
            }
            C273418w.A0D(c27133CpP.A00);
        }
        C24750yX.A0G(cls, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Improper NUX flow arguments: ");
        sbA0k.append(cls);
        throw AnonymousClass001.A0P(C18P.A0n(", ", str, sbA0k));
        C273418w.A0D(d54.A02);
        C24750yX.A0G(cls, 0);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Improper NUX flow arguments: ");
        sbA0k2.append(cls);
        throw AnonymousClass001.A0P(C18P.A0n(", ", str, sbA0k2));
    }

    public static void A01(DAP dap) {
        C468224d.A00(DAP.A00(dap)).A0F();
    }

    public final C46093Lq2 A02(Bundle bundle, Fragment fragment, String str) {
        int iA1Y = AbstractC22357AkI.A1Y(bundle);
        List list = this.A07;
        Class<?> cls = fragment.getClass();
        Object[] objArr = new Object[iA1Y];
        if (list.contains(cls)) {
            return A00(bundle, this.A00, this, cls, str);
        }
        throw C18O.A0T("currentFragment is not a part of NUX flow", objArr);
    }

    public final boolean A03() {
        DAP dap = (DAP) C273418w.A0D(this.A02);
        if (!AbstractC22357AkI.A0V(dap.A00).A0G()) {
            return false;
        }
        C468224d c468224dA00 = DAP.A00(dap);
        return AbstractC22357AkI.A0V(c468224dA00.A03).A0G() && !C468224d.A00(c468224dA00).A0N();
    }
}
