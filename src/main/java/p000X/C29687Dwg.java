package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.emoji.plugins.chaining.threadviewlifecycle.EmojiChainingThreadViewLifecycle;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.entrypoints.PinReminderBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.entrypoints.PinReminderEducationFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderConfirmFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderSetupFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinResetEducationFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsGDriveSetupFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGDriveRestoreFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dwg */
/* loaded from: classes6.dex */
public final class C29687Dwg extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1517$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29687Dwg(Object obj, int i) {
        super(0);
        this.f1517$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C29687Dwg(obj, i));
    }

    public static C29687Dwg A01(Object obj, int i) {
        return new C29687Dwg(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x040d  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        String str2;
        String str3;
        String str4;
        EncryptedBackupsGDriveRestoreFragment encryptedBackupsGDriveRestoreFragment;
        EnumC26000CMu enumC26000CMu;
        C47829Mow c47829Mow;
        Activity activity;
        AbstractC27805D5f abstractC27805D5f;
        String strA00;
        String strA002;
        List list;
        switch (this.f1517$t) {
            case 0:
            case 1:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 2:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle != null) {
                    return bundle.getStringArrayList("msplit_participant_names");
                }
                return null;
            case 3:
                C27120CpC c27120CpC = (C27120CpC) this.A00;
                c47829Mow = (C47829Mow) AbstractC272018e.A05(131712);
                activity = c27120CpC.A00;
                abstractC27805D5f = null;
                strA00 = "data_combination_detail";
                strA002 = AbstractC76793hO.A00(624);
                NMy.A00(activity, abstractC27805D5f, c47829Mow, strA00, strA002, abstractC27805D5f, abstractC27805D5f, abstractC27805D5f);
                return C0Es.A00;
            case 4:
                C27121CpD c27121CpD = (C27121CpD) this.A00;
                c47829Mow = (C47829Mow) AbstractC272018e.A05(131712);
                activity = c27121CpD.A00;
                abstractC27805D5f = null;
                strA00 = AbstractC44809L6o.A00(416);
                strA002 = "privacy_setting";
                NMy.A00(activity, abstractC27805D5f, c47829Mow, strA00, strA002, abstractC27805D5f, abstractC27805D5f, abstractC27805D5f);
                return C0Es.A00;
            case 5:
                C27122CpE c27122CpE = (C27122CpE) this.A00;
                Intent intent = new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H(AbstractC93724aA.A00(79)));
                intent.setFlags(268435456);
                ((C06I) C272118f.A01(3)).A06().A0B(c27122CpE.A00, intent);
                return C0Es.A00;
            case 6:
                return AbstractC22358AkJ.A0u(((EmojiChainingThreadViewLifecycle) this.A00).A02, 100284);
            case 7:
                return Boolean.valueOf(((C24808Bll) this.A00).A0A);
            case 8:
            case 16:
            case 26:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return this.A00;
            case 9:
            case 12:
            case 17:
            case 20:
            case 27:
            case 44:
                return AbstractC22353AkE.A0t(this.A00);
            case 10:
            case 13:
            case 18:
            case 21:
            case 28:
            case 45:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 11:
                AbstractC272018e.A05(82173);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                Application applicationA07 = AbstractC22355AkG.A07(baseMigBottomSheetDialogFragment);
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSession = baseMigBottomSheetDialogFragment.fbUserSession;
                C18P.A1I(applicationA07, fbUserSession);
                C23074Awf c23074Awf = new C23074Awf();
                c23074Awf.savedStateRegistry = baseMigBottomSheetDialogFragment.getSavedStateRegistry();
                c23074Awf.lifecycle = baseMigBottomSheetDialogFragment.getLifecycle();
                c23074Awf.A00 = applicationA07;
                c23074Awf.A01 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23074Awf;
            case 14:
                return ((Fragment) this.A00).requireParentFragment();
            case 15:
                AbstractC272018e.A05(82173);
                BaseFragment baseFragment = (BaseFragment) this.A00;
                Application applicationA072 = AbstractC22355AkG.A07(baseFragment);
                FbUserSession fbUserSessionA1b = baseFragment.A1b();
                C18P.A1I(applicationA072, fbUserSessionA1b);
                C23074Awf c23074Awf2 = new C23074Awf();
                c23074Awf2.savedStateRegistry = baseFragment.getSavedStateRegistry();
                c23074Awf2.lifecycle = baseFragment.getLifecycle();
                c23074Awf2.A00 = applicationA072;
                c23074Awf2.A01 = fbUserSessionA1b;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23074Awf2;
            case 19:
                AbstractC272018e.A05(147752);
                BaseFragment baseFragment2 = (BaseFragment) this.A00;
                Application applicationA073 = AbstractC22355AkG.A07(baseFragment2);
                FbUserSession fbUserSessionA1b2 = baseFragment2.A1b();
                C24750yX.A0G(applicationA073, 1);
                C23159AyB c23159AyB = new C23159AyB(applicationA073);
                c23159AyB.A00 = applicationA073;
                c23159AyB.A01 = fbUserSessionA1b2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23159AyB;
            case 22:
                return ((Fragment) this.A00).requireParentFragment();
            case 23:
                AbstractC272018e.A05(147752);
                BaseFragment baseFragment3 = (BaseFragment) this.A00;
                Application applicationA074 = AbstractC22355AkG.A07(baseFragment3);
                FbUserSession fbUserSessionA1b3 = baseFragment3.A1b();
                C24750yX.A0G(applicationA074, 1);
                C23159AyB c23159AyB2 = new C23159AyB(applicationA074);
                c23159AyB2.A00 = applicationA074;
                c23159AyB2.A01 = fbUserSessionA1b3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23159AyB2;
            case 24:
                AbstractC272018e.A05(67911);
                return new C471725o(((C27382Cty) this.A00).A00, FbInjector.A00());
            case 25:
                GoogleAuthController googleAuthController = (GoogleAuthController) this.A00;
                googleAuthController.A00 = null;
                googleAuthController.A02 = null;
                return C0Es.A00;
            case 29:
                GoogleDriveViewData.A05(((GDriveSetupRestoreFragment) this.A00).A1b(), "GDRIVE_ERROR_DIALOG_CLICK_OK");
                return C0Es.A00;
            case 30:
                GDriveSetupRestoreFragment gDriveSetupRestoreFragment = (GDriveSetupRestoreFragment) this.A00;
                GoogleDriveViewData.A05(gDriveSetupRestoreFragment.A1b(), "GDRIVE_ERROR_DIALOG_CLICK_MORE_OPTION");
                if (!(gDriveSetupRestoreFragment instanceof EncryptedBackupsGDriveSetupFragment)) {
                    str3 = "GDriveSetupRestoreFragment";
                    str4 = "More option PIN selected click is called from non-NUX flow";
                    C18960nH.A0E(str3, str4);
                    return C0Es.A00;
                }
                EncryptedBackupsGDriveSetupFragment encryptedBackupsGDriveSetupFragment = (EncryptedBackupsGDriveSetupFragment) gDriveSetupRestoreFragment;
                String str5 = EnumC26000CMu.A0a.key;
                DMU dmu = encryptedBackupsGDriveSetupFragment.A00;
                if (dmu == null) {
                    str = "setupFlowLogger";
                } else {
                    dmu.A09("SETUP_WITH_GDRIVE_MORE_OPTIONS_BUTTON_TAP");
                    if (encryptedBackupsGDriveSetupFragment.A01 != null) {
                        AbstractC22358AkJ.A13(Bundle.EMPTY, encryptedBackupsGDriveSetupFragment.A1a(), encryptedBackupsGDriveSetupFragment, str5);
                        return C0Es.A00;
                    }
                    str = "intentBuilder";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 31:
                GDriveSetupRestoreFragment gDriveSetupRestoreFragment2 = (GDriveSetupRestoreFragment) this.A00;
                AbstractC22356AkH.A0T(gDriveSetupRestoreFragment2.A1b().A0H).A08("RESTORE_WITH_GDRIVE_OPEN_ADD_ACCOUNT_SETTING");
                Intent intentA08 = AnonymousClass001.A08("android.settings.ADD_ACCOUNT_SETTINGS");
                Context context = gDriveSetupRestoreFragment2.getContext();
                if (context != null) {
                    C06I c06i = gDriveSetupRestoreFragment2.A0E;
                    if (c06i == null) {
                        str = "secureContextHelper";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    c06i.A03().A0B(context, intentA08);
                }
                return C0Es.A00;
            case 32:
                GDriveSetupRestoreFragment gDriveSetupRestoreFragment3 = (GDriveSetupRestoreFragment) this.A00;
                AbstractC26031CPa abstractC26031CPa = (AbstractC26031CPa) gDriveSetupRestoreFragment3.A0G.getValue();
                if (!(gDriveSetupRestoreFragment3 instanceof EncryptedBackupsGDriveRestoreFragment)) {
                    str3 = "GDriveSetupRestoreFragment";
                    str4 = "next restore option is called from non-Restore flow";
                    C18960nH.A0E(str3, str4);
                    return C0Es.A00;
                }
                encryptedBackupsGDriveRestoreFragment = (EncryptedBackupsGDriveRestoreFragment) gDriveSetupRestoreFragment3;
                C24750yX.A0G(abstractC26031CPa, 0);
                if (abstractC26031CPa.equals(C3p.A00)) {
                    enumC26000CMu = EnumC26000CMu.A0o;
                } else if (abstractC26031CPa.equals(C25681C3o.A00)) {
                    encryptedBackupsGDriveRestoreFragment.A1b().A0G();
                    enumC26000CMu = EnumC26000CMu.A07;
                } else {
                    enumC26000CMu = EnumC26000CMu.A0l;
                }
                EncryptedBackupsGDriveRestoreFragment.A02(encryptedBackupsGDriveRestoreFragment, enumC26000CMu.key);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                GDriveSetupRestoreFragment gDriveSetupRestoreFragment4 = (GDriveSetupRestoreFragment) this.A00;
                AbstractC272018e.A05(147779);
                C27850D9t c27850D9t = new C27850D9t(gDriveSetupRestoreFragment4.A1a());
                gDriveSetupRestoreFragment4.A0C = c27850D9t;
                return c27850D9t.A03(CLB.A03, AbstractC22361AkM.A1W(gDriveSetupRestoreFragment4));
            case 34:
                return new C28118DMq((GDriveSetupRestoreFragment) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new C26830CkF((GDriveSetupRestoreFragment) this.A00);
            case 36:
                CVO cvo = ((GDriveSetupRestoreFragment) this.A00).A0B;
                if (cvo == null) {
                    str = "ebRestoreMoreOptionViewData";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                CPT cpt = (CPT) AbstractC22357AkI.A0U(cvo.A04).A04.getValue();
                if (cpt instanceof C469324p) {
                    C469324p c469324p = (C469324p) cpt;
                    Set set = c469324p.A00;
                    boolean z = c469324p.A01;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    if ((!AbstractC22357AkI.A0V(cvo.A02).A0E()) && set.contains(CLS.A0F)) {
                        arrayListA0t.add(CKL.A06);
                    }
                    C273418w.A0G(cvo.A01);
                    FbUserSession fbUserSession2 = cvo.A00;
                    CLS cls = CLS.A08;
                    if (set.contains(cls)) {
                        arrayListA0t.add(CKL.A07);
                    }
                    if (z && AbstractC22357AkI.A0V(cvo.A02).A0C()) {
                        arrayListA0t.add(CKL.A05);
                    }
                    if (set.contains(CLS.A0E)) {
                        arrayListA0t.add(CKL.A02);
                    }
                    if (set.contains(CLS.A06) && AbstractC22357AkI.A0V(cvo.A02).A0L(fbUserSession2)) {
                        arrayListA0t.add(CKL.A03);
                    }
                    if (set.contains(cls) && ((C78603ky) C273418w.A0D(cvo.A03)).A01(fbUserSession2)) {
                        arrayListA0t.add(CKL.A08);
                    }
                    list = arrayListA0t;
                    if (((C78603ky) C273418w.A0D(cvo.A03)).A01(fbUserSession2)) {
                        arrayListA0t.add(CKL.A09);
                        list = arrayListA0t;
                    }
                } else {
                    list = cvo.A05;
                }
                return Boolean.valueOf(AbstractC165607oQ.A1b(AbstractC12100Xa.A0q(list, AbstractC12100Xa.A0x(cvo.A06))));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                GDriveSetupRestoreFragment gDriveSetupRestoreFragment5 = (GDriveSetupRestoreFragment) this.A00;
                C18960nH.A0F("GDriveSetupRestoreFragment", "Google play service is not available");
                gDriveSetupRestoreFragment5.requireActivity().runOnUiThread(new RunnableC28597DdP(gDriveSetupRestoreFragment5));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                GDriveSetupRestoreFragment gDriveSetupRestoreFragment6 = (GDriveSetupRestoreFragment) this.A00;
                if (gDriveSetupRestoreFragment6 instanceof EncryptedBackupsGDriveRestoreFragment) {
                    encryptedBackupsGDriveRestoreFragment = (EncryptedBackupsGDriveRestoreFragment) gDriveSetupRestoreFragment6;
                    enumC26000CMu = EnumC26000CMu.A0N;
                    EncryptedBackupsGDriveRestoreFragment.A02(encryptedBackupsGDriveRestoreFragment, enumC26000CMu.key);
                    return C0Es.A00;
                }
                str3 = "GDriveSetupRestoreFragment";
                str4 = "show error page is called from non-Restore flow";
                C18960nH.A0E(str3, str4);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new C26831CkG((GoogleDriveViewData) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return AbstractC22352AkD.A0Q();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new C26832CkH((PinReminderBottomSheetFragment) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new C26833CkI((PinReminderEducationFragment) this.A00);
            case 46:
                AbstractC272018e.A05(147756);
                PinReminderConfirmFragment pinReminderConfirmFragment = (PinReminderConfirmFragment) this.A00;
                Application applicationA075 = AbstractC22355AkG.A07(pinReminderConfirmFragment);
                FbUserSession fbUserSessionA1b4 = pinReminderConfirmFragment.A1b();
                C27645CzG c27645CzG = pinReminderConfirmFragment.A02;
                if (c27645CzG == null) {
                    str = "logger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                boolean z2 = pinReminderConfirmFragment.A04;
                C24750yX.A0G(applicationA075, 1);
                C23168AyK c23168AyK = new C23168AyK(applicationA075);
                c23168AyK.A00 = applicationA075;
                c23168AyK.A01 = fbUserSessionA1b4;
                c23168AyK.A02 = c27645CzG;
                c23168AyK.A03 = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23168AyK;
            case 47:
                return new C26834CkJ((PinReminderConfirmFragment) this.A00);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                PinReminderConfirmFragment pinReminderConfirmFragment2 = (PinReminderConfirmFragment) this.A00;
                boolean z3 = pinReminderConfirmFragment2.A04;
                str = "logger";
                C27645CzG c27645CzG2 = pinReminderConfirmFragment2.A02;
                if (z3) {
                    if (c27645CzG2 != null) {
                        c27645CzG2.A01("HIGH_FRICTION_PIN_REMINDER_NAVIGATE_BACK");
                        AbstractC22353AkE.A1A(pinReminderConfirmFragment2);
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (c27645CzG2 != null) {
                    c27645CzG2.A01("LOW_FRICTION_PIN_REMINDER_CLOSED");
                    C27645CzG c27645CzG3 = pinReminderConfirmFragment2.A02;
                    if (c27645CzG3 != null) {
                        c27645CzG3.A03("LOW", "DISMISSAL");
                        AbstractC22353AkE.A1A(pinReminderConfirmFragment2);
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
                return C0Es.A00;
            case 49:
                PinResetEducationFragment pinResetEducationFragment = (PinResetEducationFragment) this.A00;
                boolean z4 = pinResetEducationFragment.A02;
                str = "logger";
                C27645CzG c27645CzG4 = pinResetEducationFragment.A00;
                if (!z4) {
                    if (c27645CzG4 != null) {
                        str2 = "LOW_FRICTION_PIN_RESET_INTRO_RESET_PIN_TAP";
                        c27645CzG4.A01(str2);
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putString("ENTRY_POINT_KEY", EnumC25999CMt.A0P.toString());
                        bundleA0G.putString("pr_entrypoint", pinResetEducationFragment.A01);
                        if (C24750yX.areEqual(pinResetEducationFragment.A01, "fullscreen")) {
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (c27645CzG4 != null) {
                    str2 = "HIGH_FRICTION_PIN_RESET_INTRO_RESET_PIN_TAP";
                    c27645CzG4.A01(str2);
                    Bundle bundleA0G2 = C18N.A0G();
                    bundleA0G2.putString("ENTRY_POINT_KEY", EnumC25999CMt.A0P.toString());
                    bundleA0G2.putString("pr_entrypoint", pinResetEducationFragment.A01);
                    if (C24750yX.areEqual(pinResetEducationFragment.A01, "fullscreen")) {
                        PinReminderSetupFragment pinReminderSetupFragment = new PinReminderSetupFragment();
                        pinReminderSetupFragment.setArguments(pinResetEducationFragment.A1a());
                        pinResetEducationFragment.A1k(pinReminderSetupFragment, "PinResetEducationFragment");
                    } else {
                        pinResetEducationFragment.A1u(EnumC26000CMu.A0e.key, bundleA0G2);
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
                return C0Es.A00;
        }
    }
}
