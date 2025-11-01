package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.preference.Preference;
import android.text.style.ForegroundColorSpan;
import android.view.GestureDetector;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.defaulteb.nux.EbDefaultUpsellPinHardBlockSetupFragment;
import com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.viewstate.ViewState;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderSetupFragment;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.bottomsheet.fragment.EbIrbProgressBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.displayqrcode.p044ui.NetworkVerificationDisplayQrCodeFragment;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.scanqrcode.p045ui.NetworkVerificationEnterOtcFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenRestoreNuxFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbNuxPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbPinSetupNuxMoreOptionFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbNuxPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSettingPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupMoreOptionFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupNuxMoreOptionFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupNuxRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupOptOutFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupSettingRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsGDriveSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.viewdata.NuxLoadingViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.EbOneTimeCodeGenerateFlowViewData;
import com.facebook.messaging.encryptedbackups.passkey.devoptions.EbPasskeyDeveloperActivity;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGDriveRestoreFragment;
import com.facebook.messaging.encryptedbackups.setting.infiniteretroactivebackups.activity.EbIrbSettingsActivity;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3h */
/* loaded from: classes6.dex */
public final class C29966E3h extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1558$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29966E3h(Object obj, int i) {
        super(1);
        this.f1558$t = i;
        this.A00 = obj;
    }

    public static C29966E3h A00(Object obj, int i) {
        return new C29966E3h(obj, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:809:0x07f7, code lost:
    
        if (r0 != null) goto L822;
     */
    /* JADX WARN: Code restructure failed: missing block: B:821:0x081b, code lost:
    
        if (r3.A01 == null) goto L810;
     */
    /* JADX WARN: Code restructure failed: missing block: B:822:0x081d, code lost:
    
        p000X.AbstractC22358AkJ.A13(android.os.Bundle.EMPTY, r3.A1b(), r3, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:833:0x0873, code lost:
    
        if (p000X.C24750yX.areEqual(r12, p000X.C35.A00) != false) goto L477;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:515:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:772:0x070d A[PHI: r0
      0x070d: PHI (r0v425 android.app.Activity) = (r0v203 android.app.Activity), (r0v443 android.app.Activity) binds: [B:771:0x0706, B:505:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:891:0x0aa1  */
    /* JADX WARN: Removed duplicated region for block: B:901:0x0ae6  */
    /* JADX WARN: Type inference failed for: r12v19, types: [X.CKQ, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v95, types: [X.1GB, X.Bc3] */
    /* JADX WARN: Type inference failed for: r2v78, types: [com.facebook.messaging.encryptedbackups.nux.fragment.EbNuxPinSetupFragment] */
    /* JADX WARN: Type inference failed for: r3v26, types: [com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupOptOutFragment] */
    /* JADX WARN: Type inference failed for: r3v45, types: [com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupMoreOptionFragment] */
    /* JADX WARN: Type inference failed for: r4v30, types: [com.facebook.messaging.encryptedbackups.basefragment.BaseFragment] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C0DK c0dk;
        ForegroundColorSpan foregroundColorSpan;
        Function1 function1;
        String str;
        LithoView lithoView;
        C26T c26tA00;
        CharSequence charSequenceA00;
        String str2;
        boolean z;
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog;
        NuxLoadingViewData nuxLoadingViewData;
        CKW ckw;
        EbNuxPinSetupFragment ebNuxPinSetupFragment;
        EnumC26000CMu enumC26000CMu;
        EbNuxPinSetupFragment ebNuxPinSetupFragment2;
        String str3;
        int i;
        int i2;
        int i3;
        int i4;
        C29671DwQ c29671DwQA00;
        int i5;
        NL1 nl1;
        Activity activityA1R;
        String str4;
        AbstractNavigableFragment ebSetupOptOutFragment;
        String str5;
        BaseFragment baseFragment;
        C27640CzA c27640CzA;
        FragmentActivity fragmentActivityRequireActivity;
        C29671DwQ c29671DwQA002;
        BaseFragment baseFragment2;
        View view;
        LithoView lithoView2;
        C24205Bc2 c24205Bc2;
        String str6;
        Function1 function12;
        String str7;
        long jA07;
        UserFlowLogger userFlowLoggerA0O;
        String str8;
        boolean z2;
        C469324p c469324p;
        Set set;
        C469324p c469324p2;
        C27349Ct9 c27349Ct9;
        C27645CzG c27645CzG;
        String str9;
        EbDefaultUpsellPinHardBlockSetupFragment ebDefaultUpsellPinHardBlockSetupFragment;
        Object value;
        String str10;
        String str11;
        C27645CzG c27645CzG2;
        EbSetupRecoveryCodeFragment ebSetupRecoveryCodeFragment;
        switch (this.f1558$t) {
            case 0:
                Preference preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Passkey playground");
                preferenceA0A.setSummary("Opens EB passkey developer playground");
                preferenceA0A.setIntent(C18N.A0E((Context) this.A00, EbPasskeyDeveloperActivity.class));
                return C0Es.A00;
            case 1:
                CIq cIq = (CIq) obj;
                C24750yX.A0G(cIq, 0);
                GDriveSetupRestoreFragment gDriveSetupRestoreFragment = (GDriveSetupRestoreFragment) this.A00;
                gDriveSetupRestoreFragment.A1b().A0K(cIq);
                gDriveSetupRestoreFragment.A1i(false);
                return C0Es.A00;
            case 2:
                CPP cpp = (CPP) obj;
                GDriveSetupRestoreFragment gDriveSetupRestoreFragment2 = (GDriveSetupRestoreFragment) this.A00;
                C24750yX.A0F(cpp);
                if (cpp instanceof C1h) {
                    GDriveSetupRestoreFragment.A01(gDriveSetupRestoreFragment2);
                    C4D0 c4d0 = gDriveSetupRestoreFragment2.A0F;
                    if (c4d0 != null) {
                        C29046Dm8.A00(cpp, gDriveSetupRestoreFragment2, c4d0, 47);
                    }
                    str = "viewBoundBackgroundScope";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (cpp instanceof C1j) {
                    GDriveSetupRestoreFragment.A01(gDriveSetupRestoreFragment2);
                } else if (cpp instanceof C1m) {
                    if (gDriveSetupRestoreFragment2 instanceof EncryptedBackupsGDriveSetupFragment) {
                        EncryptedBackupsGDriveSetupFragment encryptedBackupsGDriveSetupFragment = (EncryptedBackupsGDriveSetupFragment) gDriveSetupRestoreFragment2;
                        encryptedBackupsGDriveSetupFragment.A1f();
                        String str12 = EnumC26000CMu.A0D.key;
                        if (encryptedBackupsGDriveSetupFragment.A01 != null) {
                            AbstractC22358AkJ.A13(Bundle.EMPTY, encryptedBackupsGDriveSetupFragment.A1a(), encryptedBackupsGDriveSetupFragment, str12);
                        }
                        str = "intentBuilder";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    gDriveSetupRestoreFragment2.A1f();
                    activityA1R = gDriveSetupRestoreFragment2.getActivity();
                    if (activityA1R != null) {
                        activityA1R.finish();
                    }
                } else if (cpp instanceof C1k) {
                    if (gDriveSetupRestoreFragment2 instanceof EncryptedBackupsGDriveRestoreFragment) {
                        EncryptedBackupsGDriveRestoreFragment encryptedBackupsGDriveRestoreFragment = (EncryptedBackupsGDriveRestoreFragment) gDriveSetupRestoreFragment2;
                        encryptedBackupsGDriveRestoreFragment.A1b().A0F();
                        encryptedBackupsGDriveRestoreFragment.A1b().A0I();
                        EncryptedBackupsGDriveRestoreFragment.A02(encryptedBackupsGDriveRestoreFragment, EnumC26000CMu.A0F.key);
                    } else {
                        gDriveSetupRestoreFragment2.A1b().A0F();
                        gDriveSetupRestoreFragment2.A1b().A0I();
                        activityA1R = gDriveSetupRestoreFragment2.getActivity();
                        if (activityA1R != null) {
                        }
                    }
                } else if (!(cpp instanceof C1i)) {
                    if (cpp instanceof C1g) {
                        gDriveSetupRestoreFragment2.A1h(((C1g) cpp).A00);
                    } else {
                        if (!(cpp instanceof C1l)) {
                            throw C18N.A16();
                        }
                        gDriveSetupRestoreFragment2.A1e();
                    }
                }
                return C0Es.A00;
            case 3:
                PinReminderSetupFragment pinReminderSetupFragment = (PinReminderSetupFragment) this.A00;
                boolean zA04 = C27856DAm.A04(pinReminderSetupFragment);
                pinReminderSetupFragment.A02 = zA04;
                boolean z3 = pinReminderSetupFragment.A03;
                str = "logger";
                C27645CzG c27645CzG3 = pinReminderSetupFragment.A00;
                if (z3) {
                    if (zA04) {
                        if (c27645CzG3 != null) {
                            str10 = "HIGH_FRICTION_PIN_RESET_CONFIRM_IMPRESSION";
                            c27645CzG3.A01(str10);
                            if (pinReminderSetupFragment.A02) {
                            }
                        }
                    } else if (c27645CzG3 != null) {
                        str11 = "HIGH_FRICTION_PIN_RESET_CREATE_IMPRESSION";
                        c27645CzG3.A01(str11);
                        c27645CzG2 = pinReminderSetupFragment.A00;
                        if (c27645CzG2 != null) {
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (zA04) {
                    if (c27645CzG3 != null) {
                        str10 = "LOW_FRICTION_PIN_RESET_CONFIRM_IMPRESSION";
                        c27645CzG3.A01(str10);
                        if (pinReminderSetupFragment.A02) {
                        }
                    }
                } else if (c27645CzG3 != null) {
                    str11 = "LOW_FRICTION_PIN_RESET_CREATE_IMPRESSION";
                    c27645CzG3.A01(str11);
                    c27645CzG2 = pinReminderSetupFragment.A00;
                    if (c27645CzG2 != null) {
                        AbstractC93744aC.A0O(c27645CzG2.A01).flowAnnotate(c27645CzG2.A00, "FROM_PIN_MISMATCH", pinReminderSetupFragment.A01);
                        if (pinReminderSetupFragment.A02) {
                            pinReminderSetupFragment.A01 = true;
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
                return C0Es.A00;
            case 4:
            case 5:
                C0WC c0wc = ((HsmPinCodeSetupBaseFragment) ((DMO) ((C25204BsG) this.A00).A04).A00).A1p().A0K;
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, AbstractC22360AkL.A0m(value)));
                return C0Es.A00;
            case 6:
                if (obj instanceof C25666C1y) {
                    ((HsmPinCodeSetupBaseFragment) this.A00).A1u();
                }
                return C0Es.A00;
            case 7:
                if (obj instanceof ViewState.LockedOutError) {
                    ((HsmPinCodeRestoreFragment) this.A00).A1q();
                }
                ebSetupRecoveryCodeFragment = (BaseFragment) this.A00;
                ebSetupRecoveryCodeFragment.A1g();
                return C0Es.A00;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 34:
            default:
                ebSetupRecoveryCodeFragment = (BaseFragment) this.A00;
                ebSetupRecoveryCodeFragment.A1g();
                return C0Es.A00;
            case 13:
                if (C24750yX.areEqual(obj, C1z.A00)) {
                    ((HsmPinCodeSetupBaseFragment) this.A00).A1w();
                } else if (obj instanceof C25666C1y) {
                    HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment = (HsmPinCodeSetupBaseFragment) this.A00;
                    if (hsmPinCodeSetupBaseFragment instanceof EbNuxPinSetupFragment) {
                        ?? r2 = (EbNuxPinSetupFragment) hsmPinCodeSetupBaseFragment;
                        c27349Ct9 = r2.A00;
                        ebDefaultUpsellPinHardBlockSetupFragment = r2;
                    } else if (hsmPinCodeSetupBaseFragment instanceof PinReminderSetupFragment) {
                        PinReminderSetupFragment pinReminderSetupFragment2 = (PinReminderSetupFragment) hsmPinCodeSetupBaseFragment;
                        boolean z4 = pinReminderSetupFragment2.A03;
                        str = "logger";
                        boolean z5 = pinReminderSetupFragment2.A02;
                        if (z4) {
                            if (z5) {
                                c27645CzG = pinReminderSetupFragment2.A00;
                                if (c27645CzG != null) {
                                    str9 = "HIGH_FRICTION_PIN_RESET_CONFIRM_FAILURE";
                                    c27645CzG.A01(str9);
                                }
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                            }
                        } else if (z5) {
                            c27645CzG = pinReminderSetupFragment2.A00;
                            if (c27645CzG != null) {
                                str9 = "LOW_FRICTION_PIN_RESET_CONFIRM_FAILURE";
                                c27645CzG.A01(str9);
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                    } else if (hsmPinCodeSetupBaseFragment instanceof EbDefaultUpsellPinHardBlockSetupFragment) {
                        EbDefaultUpsellPinHardBlockSetupFragment ebDefaultUpsellPinHardBlockSetupFragment2 = (EbDefaultUpsellPinHardBlockSetupFragment) hsmPinCodeSetupBaseFragment;
                        c27349Ct9 = ebDefaultUpsellPinHardBlockSetupFragment2.A00;
                        ebDefaultUpsellPinHardBlockSetupFragment = ebDefaultUpsellPinHardBlockSetupFragment2;
                    }
                    if (c27349Ct9 == null) {
                        str = "nuxPinSetupViewData";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    EnumC25916CJo enumC25916CJo = ((C27546Cx8) C273418w.A0D(c27349Ct9.A07)).A00(ebDefaultUpsellPinHardBlockSetupFragment.A1b()).type;
                    if (enumC25916CJo == EnumC25916CJo.A02 || enumC25916CJo == EnumC25916CJo.A03 || enumC25916CJo == EnumC25916CJo.A04) {
                        if (c27349Ct9.A00) {
                            C0M4 c0m4 = c27349Ct9.A06.A00;
                            AbstractC22353AkE.A0b(c0m4).A09("SETUP_HARD_NUX_PIN_ERROR_SKIP");
                            AbstractC22353AkE.A0b(c0m4).A08("SETUP_HARD_NUX_PIN_ERROR_SKIP");
                            C0M4 c0m42 = c27349Ct9.A04.A00;
                            ((C22G) c0m42.get()).A00(c27349Ct9.A01, 2132018599);
                            ((C22G) c0m42.get()).A01(c27349Ct9.A02, CJT.A02);
                        }
                        c27349Ct9.A00 = true;
                    }
                } else if (obj != null) {
                    throw C18N.A16();
                }
                return C0Es.A00;
            case 14:
                CPT cpt = (CPT) obj;
                C27562Cxb c27562Cxb = (C27562Cxb) this.A00;
                C22G c22gA0G = AbstractC22357AkI.A0G(c27562Cxb.A0A);
                MutableLiveData mutableLiveData = (MutableLiveData) c27562Cxb.A0L.getValue();
                C24750yX.A0F(cpt);
                c22gA0G.A00(mutableLiveData, (AbstractC22357AkI.A0V(c27562Cxb.A09).A0C() && ((((z2 = cpt instanceof C469324p)) && (c469324p2 = (C469324p) cpt) != null && c469324p2.A01) || "true".equals(System.getProperty(AnonymousClass000.A00(128))))) ? (!z2 || (c469324p = (C469324p) cpt) == null || (set = c469324p.A00) == null || !set.contains(CLS.A0E)) ? CJQ.A03 : CJQ.A04 : CJQ.A02);
                return C0Es.A00;
            case 15:
                EbIrbProgressBottomSheetFragment ebIrbProgressBottomSheetFragment = ((C24356BeT) this.A00).A02.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C27128CpK c27128CpK = (C27128CpK) C273418w.A0D(ebIrbProgressBottomSheetFragment.A01);
                AbstractC93744aC.A0O(c27128CpK.A01).flowMarkPoint(c27128CpK.A00, "IRB_STATUS_BOTTOMSHEET_CTA_CLICK");
                C23077Awi c23077Awi = ebIrbProgressBottomSheetFragment.A00;
                if (c23077Awi == null) {
                    str = "viewModel";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                Context baseContext = c23077Awi.A00.getBaseContext();
                C24750yX.A0F(baseContext);
                String string = EnumC25999CMt.A0E.toString();
                C24750yX.A0I(baseContext, string);
                Intent intentA0E = C18N.A0E(baseContext, EbIrbSettingsActivity.class);
                intentA0E.putExtra("entry_point_key", string);
                AbstractC22362AkN.A15(baseContext, intentA0E, c23077Awi.A03);
                ebIrbProgressBottomSheetFragment.A0z();
                return C0Es.A00;
            case 16:
                jA07 = AnonymousClass001.A07(obj);
                userFlowLoggerA0O = AbstractC93744aC.A0O(((C27845D9m) this.A00).A03);
                str8 = "FROM_RECREATE_STATE";
                userFlowLoggerA0O.flowAnnotate(jA07, str8, true);
                return C0Es.A00;
            case 17:
                jA07 = AnonymousClass001.A07(obj);
                userFlowLoggerA0O = AbstractC93744aC.A0O(((C27845D9m) this.A00).A03);
                str8 = "FROM_TABLE_DROP";
                userFlowLoggerA0O.flowAnnotate(jA07, str8, true);
                return C0Es.A00;
            case 18:
                ?? r12 = (CKQ) obj;
                switch (AbstractC22359AkK.A03(r12)) {
                    case 0:
                        str7 = "Not eligible auto onboarding meta-owned EB";
                        C18960nH.A0F("EncryptedBackupsMetaOwnedHelpers", str7);
                        function12 = (Function1) this.A00;
                        str6 = r12;
                        function12.invoke(str6);
                        return C0Es.A00;
                    case 1:
                    case 8:
                        function12 = (Function1) this.A00;
                        str6 = r12;
                        function12.invoke(str6);
                        return C0Es.A00;
                    case 2:
                        str7 = "Failed auto onboarding meta-owned EB: No backups present";
                        C18960nH.A0F("EncryptedBackupsMetaOwnedHelpers", str7);
                        function12 = (Function1) this.A00;
                        str6 = r12;
                        function12.invoke(str6);
                        return C0Es.A00;
                    case 3:
                        str7 = "Failed auto onboarding meta-owned EB: Backup is not meta-owned";
                        C18960nH.A0F("EncryptedBackupsMetaOwnedHelpers", str7);
                        function12 = (Function1) this.A00;
                        str6 = r12;
                        function12.invoke(str6);
                        return C0Es.A00;
                    case 4:
                        str7 = "Failed auto onboarding meta-owned EB: Mailbox error";
                        C18960nH.A0F("EncryptedBackupsMetaOwnedHelpers", str7);
                        function12 = (Function1) this.A00;
                        str6 = r12;
                        function12.invoke(str6);
                        return C0Es.A00;
                    case 5:
                        str7 = "Failed auto onboarding meta-owned EB: Failed to fetch status";
                        C18960nH.A0F("EncryptedBackupsMetaOwnedHelpers", str7);
                        function12 = (Function1) this.A00;
                        str6 = r12;
                        function12.invoke(str6);
                        return C0Es.A00;
                    case 6:
                        str7 = "Failed auto onboarding meta-owned EB: No recovery code available";
                        C18960nH.A0F("EncryptedBackupsMetaOwnedHelpers", str7);
                        function12 = (Function1) this.A00;
                        str6 = r12;
                        function12.invoke(str6);
                        return C0Es.A00;
                    case 7:
                        str7 = "Failed auto onboarding meta-owned EB: Could not add device to backup";
                        C18960nH.A0F("EncryptedBackupsMetaOwnedHelpers", str7);
                        function12 = (Function1) this.A00;
                        str6 = r12;
                        function12.invoke(str6);
                        return C0Es.A00;
                    default:
                        throw C18N.A16();
                }
            case 19:
                C30600EVo c30600EVo = (C30600EVo) this.A00;
                str = "contentView";
                if (c30600EVo.A1X().A02.getValue() == EnumC25915CJn.A03) {
                    LithoView lithoView3 = c30600EVo.A01;
                    if (lithoView3 != null) {
                        FbUserSession fbUserSession = c30600EVo.A00;
                        if (fbUserSession != null) {
                            MigColorScheme migColorScheme = c30600EVo.A03;
                            if (migColorScheme != null) {
                                C26842CkS c26842CkS = new C26842CkS(c30600EVo);
                                ?? c24206Bc3 = new C24206Bc3();
                                c24206Bc3.A00 = fbUserSession;
                                c24206Bc3.A02 = migColorScheme;
                                c24206Bc3.A01 = c26842CkS;
                                c24205Bc2 = c24206Bc3;
                                lithoView2 = lithoView3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView2.A11(c24205Bc2);
                                return C0Es.A00;
                            }
                            str = "colorScheme";
                        }
                        str = "fbUserSession";
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                boolean z6 = true;
                if (c30600EVo.A1X().A02.getValue() == EnumC25915CJn.A05) {
                    z6 = false;
                    C30600EVo.A06(c30600EVo, z6);
                } else {
                    if (c30600EVo.A1X().A02.getValue() != EnumC25915CJn.A02) {
                        if (c30600EVo.A1X().A02.getValue() == EnumC25915CJn.A04) {
                            LithoView lithoView4 = c30600EVo.A01;
                            if (lithoView4 != null) {
                                FbUserSession fbUserSession2 = c30600EVo.A00;
                                if (fbUserSession2 != null) {
                                    MigColorScheme migColorScheme2 = c30600EVo.A03;
                                    if (migColorScheme2 != null) {
                                        C26843CkT c26843CkT = new C26843CkT(c30600EVo);
                                        C24205Bc2 c24205Bc22 = new C24205Bc2();
                                        c24205Bc22.A00 = fbUserSession2;
                                        c24205Bc22.A02 = migColorScheme2;
                                        c24205Bc22.A01 = c26843CkT;
                                        c24205Bc2 = c24205Bc22;
                                        lithoView2 = lithoView4;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        lithoView2.A11(c24205Bc2);
                                    }
                                    str = "colorScheme";
                                }
                                str = "fbUserSession";
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        z6 = false;
                    }
                    C30600EVo.A06(c30600EVo, z6);
                }
                return C0Es.A00;
            case 20:
                C23933BRk c23933BRk = (C23933BRk) obj;
                NetworkVerificationDisplayQrCodeFragment networkVerificationDisplayQrCodeFragment = (NetworkVerificationDisplayQrCodeFragment) this.A00;
                C24750yX.A0F(c23933BRk);
                LithoView lithoViewA1c = networkVerificationDisplayQrCodeFragment.A1c();
                FbUserSession fbUserSessionA1b = networkVerificationDisplayQrCodeFragment.A1b();
                MigColorScheme migColorSchemeA1f = networkVerificationDisplayQrCodeFragment.A1f();
                C26845CkV c26845CkV = new C26845CkV(networkVerificationDisplayQrCodeFragment);
                C24750yX.A0G(c23933BRk, 3);
                C24358BeV c24358BeV = new C24358BeV();
                c24358BeV.A00 = fbUserSessionA1b;
                c24358BeV.A03 = migColorSchemeA1f;
                c24358BeV.A02 = c23933BRk;
                c24358BeV.A01 = c26845CkV;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoViewA1c.A11(c24358BeV);
                if (c23933BRk.A04 && (view = networkVerificationDisplayQrCodeFragment.mView) != null) {
                    C93834aM c93834aM = networkVerificationDisplayQrCodeFragment.A00;
                    if (c93834aM == null) {
                        str = "snackbar";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    c93834aM.A01(null, view, networkVerificationDisplayQrCodeFragment.A1f(), new CHO(networkVerificationDisplayQrCodeFragment, 0), C18N.A0t(networkVerificationDisplayQrCodeFragment.requireContext(), 2132029036), null, 0);
                }
                return C0Es.A00;
            case 21:
                BSk bSk = (BSk) obj;
                NetworkVerificationEnterOtcFragment networkVerificationEnterOtcFragment = (NetworkVerificationEnterOtcFragment) this.A00;
                C24750yX.A0F(bSk);
                NetworkVerificationEnterOtcFragment.A07(bSk, networkVerificationEnterOtcFragment);
                return C0Es.A00;
            case 22:
                return Boolean.valueOf(((GestureDetector) this.A00).onTouchEvent(AbstractC22355AkG.A0M(obj).A00()));
            case 23:
                String strA00 = AbstractC22355AkG.A0P(obj).A00();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                int length = strA00.length();
                for (int i6 = 0; i6 < length; i6++) {
                    char cCharAt = strA00.charAt(i6);
                    if (D0Q.A01(cCharAt)) {
                        sbA0k.append(cCharAt);
                    }
                }
                String string2 = sbA0k.toString();
                Function1 function13 = ((C25128Bqv) this.A00).A0B;
                function12 = function13;
                str6 = string2;
                if (function13 != null) {
                    function12.invoke(str6);
                }
                return C0Es.A00;
            case 24:
                Function0 function0 = ((C25128Bqv) this.A00).A0A;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case 25:
                EbSetupRecoveryCodeFragment ebSetupRecoveryCodeFragment2 = ((C24674Bjb) this.A00).A02.A00;
                EbSetupRecoveryCodeFragment.A09(ebSetupRecoveryCodeFragment2, "GENERATE_NEW_RECOVERY_CODE_CONTINUE_BUTTON_CLICK", "SETUP_ADVANCED_SETUP_40DIGIT_CODE_SETUP_CONFIRMATION");
                i = 2132031487;
                i2 = 2132031486;
                i3 = 2132031485;
                i4 = 2132031484;
                c29671DwQA00 = C29671DwQ.A00(ebSetupRecoveryCodeFragment2, 48);
                i5 = 49;
                baseFragment2 = ebSetupRecoveryCodeFragment2;
                baseFragment2.A1m(c29671DwQA00, C29671DwQ.A00(baseFragment2, i5), i, i2, i3, i4);
                return C0Es.A00;
            case 26:
                EbSetupRecoveryCodeFragment ebSetupRecoveryCodeFragment3 = ((C24674Bjb) this.A00).A02.A00;
                EbSetupRecoveryCodeFragment.A09(ebSetupRecoveryCodeFragment3, "GENERATE_NEW_RECOVERY_CODE_COPY_CODE", "SETUP_ADVANCED_SETUP_40DIGIT_CODE_SETUP_COPY_CODE");
                EbSetupRecoveryCodeFragment.A07(ebSetupRecoveryCodeFragment3);
                return C0Es.A00;
            case 27:
                CIq cIq2 = (CIq) obj;
                C24750yX.A0G(cIq2, 0);
                EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment = (EbEvergreenRestoreNuxFragment) this.A00;
                GoogleDriveViewData googleDriveViewData = ebEvergreenRestoreNuxFragment.A02;
                if (googleDriveViewData == null) {
                    str = "googleDriveViewData";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                googleDriveViewData.A0K(cIq2);
                EbEvergreenRestoreNuxFragment.A08(ebEvergreenRestoreNuxFragment, false);
                return C0Es.A00;
            case 28:
                CPP cpp2 = (CPP) obj;
                if (cpp2 instanceof C1k) {
                    EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment2 = (EbEvergreenRestoreNuxFragment) this.A00;
                    AbstractC22363AkO.A13(ebEvergreenRestoreNuxFragment2);
                    GoogleDriveViewData googleDriveViewData2 = ebEvergreenRestoreNuxFragment2.A02;
                    str = "googleDriveViewData";
                    if (googleDriveViewData2 != null) {
                        googleDriveViewData2.A0F();
                        GoogleDriveViewData googleDriveViewData3 = ebEvergreenRestoreNuxFragment2.A02;
                        if (googleDriveViewData3 != null) {
                            googleDriveViewData3.A0I();
                            ebEvergreenRestoreNuxFragment2.A1i();
                            AbstractC22354AkF.A1S(EnumC26000CMu.A0F, ebEvergreenRestoreNuxFragment2);
                            return C0Es.A00;
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (cpp2 instanceof C1h) {
                    EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment3 = (EbEvergreenRestoreNuxFragment) this.A00;
                    C4D0 c4d02 = ebEvergreenRestoreNuxFragment3.A05;
                    if (c4d02 != null) {
                        C22458Aly.A03(cpp2, ebEvergreenRestoreNuxFragment3, c4d02, 2);
                    }
                    str = "viewBoundBackgroundScope";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (cpp2 instanceof C1g) {
                    EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment4 = (EbEvergreenRestoreNuxFragment) this.A00;
                    String str13 = ((C1g) cpp2).A00;
                    ebEvergreenRestoreNuxFragment4.A1g();
                    str = "errorDialogHandler";
                    if (ebEvergreenRestoreNuxFragment4.A1e().A0B()) {
                        c27640CzA = ebEvergreenRestoreNuxFragment4.A00;
                        if (c27640CzA != null) {
                            ebEvergreenRestoreNuxFragment4.A1b();
                            fragmentActivityRequireActivity = ebEvergreenRestoreNuxFragment4.requireActivity();
                            c29671DwQA002 = C29671DwQ.A00(ebEvergreenRestoreNuxFragment4, 17);
                            c27640CzA.A04(fragmentActivityRequireActivity, c29671DwQA002);
                        }
                    } else {
                        AbstractC165627oS.A0L().A05(ebEvergreenRestoreNuxFragment4);
                        C27640CzA c27640CzA2 = ebEvergreenRestoreNuxFragment4.A00;
                        if (c27640CzA2 != null) {
                            c27640CzA2.A03(ebEvergreenRestoreNuxFragment4.requireActivity(), str13, C29671DwQ.A00(ebEvergreenRestoreNuxFragment4, 18));
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (cpp2 instanceof C1l) {
                    EbEvergreenRestoreNuxFragment ebEvergreenRestoreNuxFragment5 = (EbEvergreenRestoreNuxFragment) this.A00;
                    ebEvergreenRestoreNuxFragment5.A1g();
                    str = "errorDialogHandler";
                    if (ebEvergreenRestoreNuxFragment5.A1e().A0B()) {
                        c27640CzA = ebEvergreenRestoreNuxFragment5.A00;
                        if (c27640CzA != null) {
                            ebEvergreenRestoreNuxFragment5.A1b();
                            fragmentActivityRequireActivity = ebEvergreenRestoreNuxFragment5.requireActivity();
                            c29671DwQA002 = C29671DwQ.A00(ebEvergreenRestoreNuxFragment5, 19);
                            c27640CzA.A04(fragmentActivityRequireActivity, c29671DwQA002);
                        }
                    } else {
                        AbstractC165627oS.A0L().A05(ebEvergreenRestoreNuxFragment5);
                        C27640CzA c27640CzA3 = ebEvergreenRestoreNuxFragment5.A00;
                        if (c27640CzA3 != null) {
                            c27640CzA3.A02(ebEvergreenRestoreNuxFragment5.requireActivity(), AbstractC22354AkF.A0x(ebEvergreenRestoreNuxFragment5, 2132023073), AbstractC22354AkF.A0x(ebEvergreenRestoreNuxFragment5, 2132023101), C29671DwQ.A00(ebEvergreenRestoreNuxFragment5, 20));
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
                ebSetupRecoveryCodeFragment = (BaseFragment) this.A00;
                ebSetupRecoveryCodeFragment.A1g();
                return C0Es.A00;
            case 29:
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment = (EncryptedBackupsBaseFragment) this.A00;
                C24750yX.A0F(obj);
                C24750yX.A0G(obj, 0);
                if ((obj instanceof C2y) || (obj instanceof C2x)) {
                    encryptedBackupsBaseFragment.A1g();
                } else if (obj instanceof C2v) {
                    encryptedBackupsBaseFragment.A1l(AbstractC22354AkF.A0x(encryptedBackupsBaseFragment, 2132022122), AbstractC22354AkF.A0x(encryptedBackupsBaseFragment, 2132022120), AbstractC22354AkF.A0x(encryptedBackupsBaseFragment, 2132022123), AbstractC22354AkF.A0x(encryptedBackupsBaseFragment, 2132022121), C29671DwQ.A00(encryptedBackupsBaseFragment, 31), C29671DwQ.A00(encryptedBackupsBaseFragment, 32));
                } else {
                    if (!(obj instanceof C2w)) {
                        throw C18N.A16();
                    }
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putBoolean("reset_pin", true);
                    bundleA0G.putBoolean("from_setting", false);
                    encryptedBackupsBaseFragment.A1t(bundleA0G, EnumC26000CMu.A0x);
                }
                return C0Es.A00;
            case 30:
                CIs cIs = (CIs) obj;
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment2 = (EncryptedBackupsBaseFragment) this.A00;
                C24750yX.A0F(cIs);
                C24750yX.A0G(cIs, 0);
                int iOrdinal = cIs.ordinal();
                if (iOrdinal == 0) {
                    AbstractC22354AkF.A1S(EnumC26000CMu.A17, encryptedBackupsBaseFragment2);
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    encryptedBackupsBaseFragment2.A1h();
                    C23061AwO c23061AwOA0c = AbstractC22360AkL.A0c(encryptedBackupsBaseFragment2);
                    c23061AwOA0c.A0M(2132029117);
                    c23061AwOA0c.A05(2132029116);
                    DDF.A04(c23061AwOA0c, encryptedBackupsBaseFragment2, 74, 2132029118);
                    DDF.A02(c23061AwOA0c, encryptedBackupsBaseFragment2, 75, 2132022183);
                }
                return C0Es.A00;
            case 31:
                CJT cjt = (CJT) obj;
                if (cjt != null) {
                    int iOrdinal2 = cjt.ordinal();
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            if (iOrdinal2 == 3) {
                                EbNuxPinSetupFragment ebNuxPinSetupFragment3 = (EbNuxPinSetupFragment) this.A00;
                                ebNuxPinSetupFragment3.A1i();
                                enumC26000CMu = EnumC26000CMu.A02;
                                ebNuxPinSetupFragment2 = ebNuxPinSetupFragment3;
                                str3 = enumC26000CMu.key;
                                break;
                            }
                        } else {
                            EbNuxPinSetupFragment ebNuxPinSetupFragment4 = (EbNuxPinSetupFragment) this.A00;
                            boolean zA24 = ebNuxPinSetupFragment4.A24();
                            ebNuxPinSetupFragment = ebNuxPinSetupFragment4;
                            if (!zA24) {
                                ebNuxPinSetupFragment4.A1y();
                            }
                        }
                    } else {
                        EbNuxPinSetupFragment ebNuxPinSetupFragment5 = (EbNuxPinSetupFragment) this.A00;
                        ebNuxPinSetupFragment5.A20();
                        ebNuxPinSetupFragment = ebNuxPinSetupFragment5;
                    }
                    ebNuxPinSetupFragment.A1i();
                    enumC26000CMu = EnumC26000CMu.A0D;
                    ebNuxPinSetupFragment2 = ebNuxPinSetupFragment;
                    str3 = enumC26000CMu.key;
                }
                return C0Es.A00;
            case 32:
                Number number = (Number) obj;
                if (number != null) {
                    Fragment fragment = (Fragment) this.A00;
                    AbstractC165607oQ.A1G(fragment.requireContext(), fragment.getString(number.intValue()), 1);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                CKG ckg = (CKG) obj;
                if (ckg != null) {
                    switch (ckg.ordinal()) {
                        case 0:
                            EbSetupMoreOptionFragment.A07((EbSetupMoreOptionFragment) this.A00, true);
                            return C0Es.A00;
                        case 1:
                            EbSetupMoreOptionFragment ebSetupMoreOptionFragment = (EbSetupMoreOptionFragment) this.A00;
                            if (ebSetupMoreOptionFragment instanceof EbSetupNuxMoreOptionFragment) {
                                ebSetupOptOutFragment = new EbNuxPinSetupFragment();
                            } else if (ebSetupMoreOptionFragment instanceof AutoEbPinSetupNuxMoreOptionFragment) {
                                ebSetupOptOutFragment = new AutoEbNuxPinSetupFragment();
                            } else {
                                ebSetupOptOutFragment = new EbSettingPinSetupFragment();
                                AbstractC22362AkN.A19(ebSetupOptOutFragment, "from_setting", Boolean.valueOf(ebSetupMoreOptionFragment.A09));
                            }
                            str5 = "Pin_Setup";
                            baseFragment = ebSetupMoreOptionFragment;
                            baseFragment.A1k(ebSetupOptOutFragment, str5);
                            return C0Es.A00;
                        case 2:
                            BaseFragment baseFragment3 = (BaseFragment) this.A00;
                            ebSetupOptOutFragment = new EbSetupOptOutFragment();
                            str5 = "OptOutWarningScreen";
                            baseFragment = baseFragment3;
                            baseFragment.A1k(ebSetupOptOutFragment, str5);
                            return C0Es.A00;
                        case 3:
                            EbSetupMoreOptionFragment ebSetupMoreOptionFragment2 = (EbSetupMoreOptionFragment) this.A00;
                            ebSetupOptOutFragment = ebSetupMoreOptionFragment2 instanceof EbSetupNuxMoreOptionFragment ? new EbSetupNuxRecoveryCodeFragment() : new EbSetupRecoveryCodeFragment();
                            str5 = "40DigitCodeGenerator";
                            baseFragment = ebSetupMoreOptionFragment2;
                            baseFragment.A1k(ebSetupOptOutFragment, str5);
                            return C0Es.A00;
                        case 4:
                            ?? r3 = (EbSetupMoreOptionFragment) this.A00;
                            str3 = EnumC26000CMu.A0T.key;
                            nl1 = r3.A05;
                            ebNuxPinSetupFragment2 = r3;
                            break;
                        case 5:
                            ((BaseFragment) this.A00).A1j();
                            return C0Es.A00;
                    }
                }
                throw C18N.A16();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                CIq cIq3 = (CIq) obj;
                C24750yX.A0G(cIq3, 0);
                EbSetupMoreOptionFragment ebSetupMoreOptionFragment3 = (EbSetupMoreOptionFragment) this.A00;
                C27371Cte c27371Cte = ebSetupMoreOptionFragment3.A04;
                if (c27371Cte == null) {
                    AbstractC22352AkD.A11();
                    throw C0RU.createAndThrow();
                }
                int iOrdinal3 = cIq3.ordinal();
                if (iOrdinal3 == 1) {
                    str4 = "AUTO_RETRY_AFTER_INTERNAL_ERROR";
                } else {
                    if (iOrdinal3 != 0) {
                        throw C18N.A16();
                    }
                    str4 = "AUTO_RETRY_AFTER_NO_GDRIVE_PERMISSION";
                }
                C27371Cte.A00(c27371Cte, str4);
                EbSetupMoreOptionFragment.A07(ebSetupMoreOptionFragment3, false);
                return C0Es.A00;
            case 36:
                if (!(obj instanceof C1m)) {
                    if (obj instanceof C1h) {
                        EbSetupMoreOptionFragment ebSetupMoreOptionFragment4 = (EbSetupMoreOptionFragment) this.A00;
                        C4D0 c4d03 = ebSetupMoreOptionFragment4.A07;
                        if (c4d03 != null) {
                            C22458Aly.A03(obj, ebSetupMoreOptionFragment4, c4d03, 4);
                        }
                        str = "viewBoundBackgroundScope";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    ebSetupRecoveryCodeFragment = (BaseFragment) this.A00;
                    ebSetupRecoveryCodeFragment.A1g();
                    return C0Es.A00;
                }
                EbSetupMoreOptionFragment ebSetupMoreOptionFragment5 = (EbSetupMoreOptionFragment) this.A00;
                AbstractC22363AkO.A13(ebSetupMoreOptionFragment5);
                if (!(ebSetupMoreOptionFragment5 instanceof EbSetupNuxMoreOptionFragment)) {
                    ebSetupMoreOptionFragment5.A1i();
                    activityA1R = ebSetupMoreOptionFragment5.A1R();
                    activityA1R.finish();
                    return C0Es.A00;
                }
                EbSetupNuxMoreOptionFragment ebSetupNuxMoreOptionFragment = (EbSetupNuxMoreOptionFragment) ebSetupMoreOptionFragment5;
                String str14 = EnumC26000CMu.A0D.key;
                if (ebSetupNuxMoreOptionFragment.A00 != null) {
                    AbstractC22358AkJ.A13(Bundle.EMPTY, ebSetupNuxMoreOptionFragment.A1b(), ebSetupNuxMoreOptionFragment, str14);
                    return C0Es.A00;
                }
                str = "intentBuilder";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (C24750yX.areEqual(obj, C36.A00)) {
                    ?? r32 = (EbSetupOptOutFragment) this.A00;
                    r32.A1i();
                    r32.A1d().A09("SETUP_ADVANCED_SETUP_LOCAL_STORAGE_SETUP_SUCCESS");
                    r32.A1d().A05(CLG.A03);
                    str3 = EnumC26000CMu.A0D.key;
                    nl1 = r32.A02;
                    ebNuxPinSetupFragment2 = r32;
                    break;
                } else {
                    if (C24750yX.areEqual(obj, C33.A00)) {
                        BaseFragment baseFragment4 = (BaseFragment) this.A00;
                        i = 2132018599;
                        i2 = 2132018597;
                        i3 = 2132018600;
                        i4 = 2132018598;
                        c29671DwQA00 = C29671DwQ.A00(baseFragment4, 43);
                        i5 = 44;
                        baseFragment2 = baseFragment4;
                        baseFragment2.A1m(c29671DwQA00, C29671DwQ.A00(baseFragment2, i5), i, i2, i3, i4);
                        return C0Es.A00;
                    }
                    break;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                EbSetupRecoveryCodeFragment ebSetupRecoveryCodeFragment4 = (EbSetupRecoveryCodeFragment) this.A00;
                if (C24750yX.areEqual(obj, C37.A00)) {
                    EbSetupRecoveryCodeFragment.A09(ebSetupRecoveryCodeFragment4, "GENERATE_NEW_RECOVERY_CODE_API_FAILURE", "SETUP_ADVANCED_SETUP_40DIGIT_CODE_SETUP_API_FAILURE");
                    ebSetupRecoveryCodeFragment4.A1m(C29671DwQ.A00(ebSetupRecoveryCodeFragment4, 47), C29677DwW.A00(ebSetupRecoveryCodeFragment4, C29671DwQ.A00(ebSetupRecoveryCodeFragment4, 45), 32), 2132018599, 2132018597, 2132018600, 2132018598);
                    ebSetupRecoveryCodeFragment = ebSetupRecoveryCodeFragment4;
                } else if (C24750yX.areEqual(obj, C3B.A00)) {
                    if (ebSetupRecoveryCodeFragment4 instanceof EbSetupSettingRecoveryCodeFragment) {
                        ebSetupRecoveryCodeFragment4.A1o();
                        ebSetupRecoveryCodeFragment4.A1i();
                        if (ebSetupRecoveryCodeFragment4.A04) {
                            C27127CpJ c27127CpJ = ebSetupRecoveryCodeFragment4.A00;
                            if (c27127CpJ == null) {
                                str = "generateRecoveryCodeFlowLogger";
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                            }
                            Long l = c27127CpJ.A00;
                            if (l != null) {
                                AbstractC22360AkL.A1A(c27127CpJ.A01, l.longValue());
                                c27127CpJ.A00 = null;
                            }
                        }
                    } else {
                        if (ebSetupRecoveryCodeFragment4 instanceof EbSetupNuxRecoveryCodeFragment) {
                            EbSetupNuxRecoveryCodeFragment ebSetupNuxRecoveryCodeFragment = (EbSetupNuxRecoveryCodeFragment) ebSetupRecoveryCodeFragment4;
                            ebSetupNuxRecoveryCodeFragment.A1o();
                            ebSetupNuxRecoveryCodeFragment.A1i();
                            String str15 = EnumC26000CMu.A0D.key;
                            if (ebSetupNuxRecoveryCodeFragment.A00 != null) {
                                AbstractC22358AkJ.A13(Bundle.EMPTY, ebSetupNuxRecoveryCodeFragment.A1b(), ebSetupNuxRecoveryCodeFragment, str15);
                                ebSetupRecoveryCodeFragment = ebSetupRecoveryCodeFragment4;
                            }
                            str = "intentBuilder";
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        ebSetupRecoveryCodeFragment4.A1o();
                        AbstractC22363AkO.A13(ebSetupRecoveryCodeFragment4);
                    }
                    ebSetupRecoveryCodeFragment4.A1R().finish();
                    ebSetupRecoveryCodeFragment = ebSetupRecoveryCodeFragment4;
                } else {
                    ebSetupRecoveryCodeFragment = ebSetupRecoveryCodeFragment4;
                    if (C24750yX.areEqual(obj, C39.A00)) {
                        boolean z7 = ebSetupRecoveryCodeFragment4.A03;
                        ebSetupRecoveryCodeFragment = ebSetupRecoveryCodeFragment4;
                        if (!z7) {
                            ebSetupRecoveryCodeFragment4.A03 = true;
                            EbSetupRecoveryCodeFragment.A07(ebSetupRecoveryCodeFragment4);
                            ebSetupRecoveryCodeFragment = ebSetupRecoveryCodeFragment4;
                        }
                    }
                }
                ebSetupRecoveryCodeFragment.A1g();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                nuxLoadingViewData = (NuxLoadingViewData) this.A00;
                C27845D9m.A02(NuxLoadingViewData.A01(nuxLoadingViewData), "REFRESH_VD_SET_END", 17);
                C468924k c468924k = (C468924k) C273418w.A0D(nuxLoadingViewData.A0A);
                FbUserSession fbUserSession3 = nuxLoadingViewData.A00;
                if (c468924k.A00(fbUserSession3, AbstractC22357AkI.A0U(nuxLoadingViewData.A0I).A01)) {
                    C27845D9m.A02(C27845D9m.A00(NuxLoadingViewData.A01(nuxLoadingViewData), nuxLoadingViewData, "RESTORE"), AbstractC26223CZf.A00(AbstractC22357AkI.A0U(nuxLoadingViewData.A0I).A01), 12);
                    C27845D9m.A02(NuxLoadingViewData.A01(nuxLoadingViewData), "STATUS_RESTORE_INVALID_PIN", 17);
                    ckw = CKW.A0B;
                } else {
                    if (!((C468824j) C273418w.A0D(nuxLoadingViewData.A0E)).A06(NuxLoadingViewData.A00(nuxLoadingViewData))) {
                        C21y c21y = (C21y) C273418w.A0D(nuxLoadingViewData.A03);
                        C21y.A04(c21y);
                        if (AbstractC22359AkK.A1Y(((InterfaceC89114Dn) c21y.A0G.getValue()).BeV())) {
                            NuxLoadingViewData.A0B(nuxLoadingViewData);
                            return C0Es.A00;
                        }
                        if (AbstractC22356AkH.A0U(nuxLoadingViewData.A0B).A0O(fbUserSession3) || !AbstractC22356AkH.A0U(nuxLoadingViewData.A0B).A0N()) {
                            C27845D9m.A02(C27845D9m.A00(NuxLoadingViewData.A01(nuxLoadingViewData), nuxLoadingViewData, "RESTORE"), "STATUS_RESTORE", 17);
                            ckw = CKW.A0G;
                        }
                        NuxLoadingViewData.A09(nuxLoadingViewData);
                        return C0Es.A00;
                    }
                    C27845D9m.A02(C27845D9m.A00(NuxLoadingViewData.A01(nuxLoadingViewData), nuxLoadingViewData, "EMPLOYEE_RC_MIGRATION"), "STATUS_EMPLOYEE_RC_MIGRATION", 17);
                    ckw = CKW.A07;
                }
                NuxLoadingViewData.A06(ckw, nuxLoadingViewData);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                NuxLoadingViewData nuxLoadingViewData2 = (NuxLoadingViewData) this.A00;
                C27845D9m.A02(NuxLoadingViewData.A01(nuxLoadingViewData2), "REFRESH_VD_SET_END", 17);
                if (((C468824j) C273418w.A0D(nuxLoadingViewData2.A0E)).A06(NuxLoadingViewData.A00(nuxLoadingViewData2))) {
                    C27845D9m.A02(C27845D9m.A00(NuxLoadingViewData.A01(nuxLoadingViewData2), nuxLoadingViewData2, "EMPLOYEE_RC_MIGRATION"), "STATUS_EMPLOYEE_RC_MIGRATION", 17);
                    NuxLoadingViewData.A06(CKW.A07, nuxLoadingViewData2);
                } else {
                    NuxLoadingViewData.A0C(nuxLoadingViewData2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Set set2 = (Set) obj;
                C24750yX.A0G(set2, 0);
                nuxLoadingViewData = (NuxLoadingViewData) this.A00;
                ((C468824j) C273418w.A0D(nuxLoadingViewData.A0E)).A04(NuxLoadingViewData.A00(nuxLoadingViewData));
                C468924k c468924k2 = (C468924k) C273418w.A0D(nuxLoadingViewData.A0A);
                FbUserSession fbUserSession4 = nuxLoadingViewData.A00;
                if (c468924k2.A00(fbUserSession4, AbstractC22357AkI.A0U(nuxLoadingViewData.A0I).A01)) {
                    C27845D9m.A02(C27845D9m.A00(NuxLoadingViewData.A01(nuxLoadingViewData), nuxLoadingViewData, "RESET_INVALID_PIN"), AbstractC26223CZf.A00(AbstractC22357AkI.A0U(nuxLoadingViewData.A0I).A01), 12);
                    C27845D9m.A02(NuxLoadingViewData.A01(nuxLoadingViewData), "STATUS_RESET_INVALID_PIN", 17);
                    ckw = CKW.A0A;
                } else if (((C24o) C273418w.A0D(nuxLoadingViewData.A0C)).A00(fbUserSession4, set2)) {
                    C27845D9m.A00(NuxLoadingViewData.A01(nuxLoadingViewData), nuxLoadingViewData, "PASSKEY_UPSELL").A04("STATUS_ON_BOARDED");
                    ckw = CKW.A0D;
                } else if (((C468824j) C273418w.A0D(nuxLoadingViewData.A0E)).A07(NuxLoadingViewData.A00(nuxLoadingViewData), set2)) {
                    C27845D9m.A02(C27845D9m.A00(NuxLoadingViewData.A01(nuxLoadingViewData), nuxLoadingViewData, "RC_MIGRATION"), "STATUS_RC_MIGRATION", 17);
                    ckw = CKW.A0F;
                } else {
                    if (!((C462021k) C273418w.A0D(nuxLoadingViewData.A0D)).A06(NuxLoadingViewData.A00(nuxLoadingViewData), set2)) {
                        if (!(!AbstractC12100Xa.A0y(CLS.A00, set2).isEmpty())) {
                            C18960nH.A0E("NuxLoadingViewData", "[noNux] device already onboarded but user don't have any portable recovery method");
                        }
                        NuxLoadingViewData.A09(nuxLoadingViewData);
                        return C0Es.A00;
                    }
                    C27845D9m.A00(NuxLoadingViewData.A01(nuxLoadingViewData), nuxLoadingViewData, "STATUS_PIN_REMINDER_HIGH_RISK").A04("STATUS_PIN_REMINDER_HIGH_RISK");
                    ckw = CKW.A0E;
                }
                NuxLoadingViewData.A06(ckw, nuxLoadingViewData);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((CancellationSignal) this.A00).cancel();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c0dk = (C0DK) obj;
                C24750yX.A0G(c0dk, 0);
                foregroundColorSpan = new ForegroundColorSpan(AbstractC165627oS.A0o(((C27611CyZ) this.A00).A05).Amk());
                function1 = C29837DzI.A00;
                c0dk.A05(foregroundColorSpan, 33);
                C0DK c0dk2 = (C0DK) function1.invoke(c0dk);
                c0dk2.A01();
                return c0dk2;
            case 44:
                c0dk = (C0DK) obj;
                C24750yX.A0G(c0dk, 0);
                foregroundColorSpan = new ForegroundColorSpan(AbstractC165627oS.A0o(((C27611CyZ) this.A00).A05).Amk());
                function1 = C29838DzJ.A00;
                c0dk.A05(foregroundColorSpan, 33);
                C0DK c0dk22 = (C0DK) function1.invoke(c0dk);
                c0dk22.A01();
                return c0dk22;
            case 45:
                AbstractC27081CoY abstractC27081CoY = (AbstractC27081CoY) obj;
                C27611CyZ c27611CyZ = (C27611CyZ) this.A00;
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog2 = c27611CyZ.A01;
                if (dialogInterfaceC37358Hog2 == null) {
                    str = "confirmationDialog";
                } else {
                    EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData = c27611CyZ.A03;
                    str = "viewData";
                    if (ebOneTimeCodeGenerateFlowViewData != null) {
                        if (ebOneTimeCodeGenerateFlowViewData.A03.getValue() instanceof C3K) {
                            if (!dialogInterfaceC37358Hog2.isShowing()) {
                                dialogInterfaceC37358Hog2.show();
                            }
                        } else if (dialogInterfaceC37358Hog2.isShowing()) {
                            dialogInterfaceC37358Hog2.dismiss();
                        }
                        if (abstractC27081CoY instanceof C3L) {
                            lithoView = c27611CyZ.A07;
                            charSequenceA00 = "";
                            str2 = null;
                            z = true;
                        } else if (abstractC27081CoY instanceof C3D) {
                            lithoView = c27611CyZ.A07;
                            charSequenceA00 = ((C0DK) A00(c27611CyZ, 43).invoke(AbstractC165637oT.A0H(c27611CyZ.A04))).A00();
                            str2 = null;
                            z = false;
                        } else {
                            if (abstractC27081CoY instanceof C3M) {
                                lithoView = c27611CyZ.A07;
                                c26tA00 = c27611CyZ.A00(C18N.A0t(c27611CyZ.A04, 2132023111), ((C3M) abstractC27081CoY).A02, false);
                                lithoView.A11(c26tA00);
                            }
                            dialogInterfaceC37358Hog = c27611CyZ.A00;
                            if (dialogInterfaceC37358Hog != null) {
                                str = "codeDialog";
                            } else {
                                EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData2 = c27611CyZ.A03;
                                if (ebOneTimeCodeGenerateFlowViewData2 != null) {
                                    C23J c23j = ebOneTimeCodeGenerateFlowViewData2.A03;
                                    if ((c23j.getValue() instanceof C3M) || (c23j.getValue() instanceof C3L) || (c23j.getValue() instanceof C3D)) {
                                        if (!dialogInterfaceC37358Hog.isShowing()) {
                                            dialogInterfaceC37358Hog.show();
                                        }
                                    } else if (dialogInterfaceC37358Hog.isShowing()) {
                                        dialogInterfaceC37358Hog.dismiss();
                                    }
                                    return C0Es.A00;
                                }
                            }
                        }
                        c26tA00 = c27611CyZ.A00(charSequenceA00, str2, z);
                        lithoView.A11(c26tA00);
                        dialogInterfaceC37358Hog = c27611CyZ.A00;
                        if (dialogInterfaceC37358Hog != null) {
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 46:
                if (AnonymousClass001.A1U(obj)) {
                    C27611CyZ c27611CyZ2 = (C27611CyZ) this.A00;
                    C26857Ckh c26857Ckh = c27611CyZ2.A02;
                    if (c26857Ckh != null) {
                        c26857Ckh.A00.finishAndRemoveTask();
                    }
                    c27611CyZ2.A02 = null;
                }
                return C0Es.A00;
            case 47:
                C27480Cvp c27480CvpA0I = AbstractC22356AkH.A0I(obj);
                Object obj2 = this.A00;
                c27480CvpA0I.A00(C22602AoL.A01(obj2, 43));
                C27833D8q.A00(c27480CvpA0I, D5F.class, new C22476AmG(25, obj2, c27480CvpA0I));
                C27833D8q.A00(c27480CvpA0I, D5L.class, new C22476AmG(26, obj2, c27480CvpA0I));
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractC22356AkH.A0I(obj).A00(C22602AoL.A01(this.A00, 44));
                return C0Es.A00;
            case 49:
                C27480Cvp c27480CvpA0I2 = AbstractC22356AkH.A0I(obj);
                Object obj3 = this.A00;
                c27480CvpA0I2.A00(C22602AoL.A01(obj3, 45));
                C27833D8q.A00(c27480CvpA0I2, C23893BPv.class, C22602AoL.A01(c27480CvpA0I2, 46));
                C27833D8q.A00(c27480CvpA0I2, D5H.class, new C22476AmG(27, obj3, c27480CvpA0I2));
                C27833D8q.A00(c27480CvpA0I2, D5G.class, new C22476AmG(28, obj3, c27480CvpA0I2));
                return C0Es.A00;
        }
    }
}
