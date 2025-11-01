package com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.blockstore.setup.BlockStoreSetupManager;
import com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet.EbUpsellPinSetupFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.viewstate.ViewState;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbResetBackupAndCreatePinFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbNuxPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbNuxPinSetupFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbEmployeeRecoveryCodeMigrationPinSetupFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbProdRecoveryCodeMigrationPinSetupFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.bottomsheet.Web2MobileOnboardingSuccessBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment.Web2MobileOnboardingPinSetupFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC069908w;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC26376CcS;
import p000X.AbstractC272018e;
import p000X.AbstractC42681u7;
import p000X.AbstractC462821t;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1DM;
import p000X.C22684Apk;
import p000X.C22F;
import p000X.C23061AwO;
import p000X.C23D;
import p000X.C24750yX;
import p000X.C27130CpM;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27349Ct9;
import p000X.C27535Cwr;
import p000X.C27634Cz1;
import p000X.C27645CzG;
import p000X.C27856DAm;
import p000X.C29671DwQ;
import p000X.C29688Dwh;
import p000X.C29835DzG;
import p000X.C29966E3h;
import p000X.C462021k;
import p000X.C462621r;
import p000X.C468224d;
import p000X.C48c;
import p000X.C57162hE;
import p000X.C93814aK;
import p000X.CJT;
import p000X.CLG;
import p000X.Cw6;
import p000X.D0O;
import p000X.D0U;
import p000X.DDF;
import p000X.DGL;
import p000X.DJE;
import p000X.DMO;
import p000X.DMR;
import p000X.E6X;
import p000X.EnumC25999CMt;
import p000X.EnumC26000CMu;
import p000X.InterfaceC09350Kg;
import p000X.NL1;
import p000X.RunnableC28720Dfh;
import p000X.RunnableC28721Dfi;

/* loaded from: classes6.dex */
public abstract class HsmPinCodeSetupBaseFragment extends BaseFragment {
    public InputMethodManager A00;
    public C93814aK A01;
    public E6X A02;
    public C27856DAm A03;
    public DMR A04;
    public C468224d A05;
    public C462621r A06;
    public Cw6 A07;
    public C23D A08;
    public D0U A09;
    public boolean A0A;
    public final C57162hE A0B = AbstractC22352AkD.A0Q();

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1A() {
        super.A1A();
        A21();
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1J() {
        A1o().A05(-1);
        super.A1J();
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A03 = D0O.A00(requireContext(), BaseFragment.A02(this, 82215), (C27535Cwr) C272118f.A01(this instanceof EbProdRecoveryCodeMigrationPinSetupFragment ? 82206 : this instanceof EbEmployeeRecoveryCodeMigrationPinSetupFragment ? 82205 : this instanceof Web2MobileOnboardingPinSetupFragment ? 82207 : ((this instanceof EbResetBackupAndCreatePinFragment) || (this instanceof EbUpsellPinSetupFragment)) ? 82204 : 82201));
        C27856DAm c27856DAmA1p = A1p();
        C27856DAm.A01(c27856DAmA1p);
        if (bundle != null) {
            String string = bundle.getString("currentScreenPin");
            if (string == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c27856DAmA1p.A0G = string;
            c27856DAmA1p.A03.setValue(AbstractC22356AkH.A0h(bundle, "attemptsCount"));
            String string2 = bundle.getString("initStagePin");
            if (string2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c27856DAmA1p.A0H = string2;
            Object objA01 = AbstractC069908w.A01(bundle, ViewState.class, "viewState");
            if (objA01 != null) {
                c27856DAmA1p.A04.setValue(objA01);
            }
            c27856DAmA1p.A05.setValue(AbstractC22355AkG.A0m(bundle, "isInConfirmationStage"));
            c27856DAmA1p.A0K.D60(AbstractC22356AkH.A0h(bundle, "keyUserClickedPinInput"));
        }
        A1p().A0F = A1q();
        Cw6 cw6 = (Cw6) AbstractC272018e.A05(82213);
        C24750yX.A0G(cw6, 0);
        this.A07 = cw6;
        this.A00 = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
        this.A02 = new DMO(this, 1);
        this.A01 = AbstractC22359AkK.A0K().A00(requireContext());
        this.A05 = (C468224d) AbstractC272018e.A05(82185);
        this.A08 = (C23D) C272118f.A01(67221);
        DMR dmrA0a = AbstractC22359AkK.A0a();
        C24750yX.A0G(dmrA0a, 0);
        this.A04 = dmrA0a;
        D0U d0u = (D0U) AbstractC272018e.A05(69401);
        C24750yX.A0G(d0u, 0);
        this.A09 = d0u;
        C462621r c462621r = (C462621r) C272118f.A01(67922);
        C24750yX.A0G(c462621r, 0);
        this.A06 = c462621r;
    }

    public final C93814aK A1o() {
        C93814aK c93814aK = this.A01;
        if (c93814aK != null) {
            return c93814aK;
        }
        C24750yX.A0O("viewOrientationLockHelper");
        throw C0RU.createAndThrow();
    }

    public final C27856DAm A1p() {
        C27856DAm c27856DAm = this.A03;
        if (c27856DAm != null) {
            return c27856DAm;
        }
        AbstractC22352AkD.A11();
        throw C0RU.createAndThrow();
    }

    public EnumC25999CMt A1q() {
        if (this instanceof AutoEbNuxPinSetupFragment) {
            return EnumC25999CMt.A0B;
        }
        if (this instanceof EbResetBackupAndCreatePinFragment) {
            return EnumC25999CMt.A0L;
        }
        if (this instanceof EbUpsellPinSetupFragment) {
            return EnumC25999CMt.A04;
        }
        Bundle bundle = this.mArguments;
        EnumC25999CMt enumC25999CMtA00 = AbstractC26376CcS.A00(bundle != null ? bundle.getString("ENTRY_POINT_KEY") : null);
        return enumC25999CMtA00 == null ? EnumC25999CMt.A0f : enumC25999CMtA00;
    }

    public void A1r() {
        Cw6 cw6 = this.A07;
        if (cw6 == null) {
            C24750yX.A0O("secureAuthListener");
            throw C0RU.createAndThrow();
        }
        C27634Cz1 c27634Cz1 = (C27634Cz1) C273418w.A0D(cw6.A00);
        Long l = c27634Cz1.A00;
        if (l != null) {
            long jLongValue = l.longValue();
            AbstractC93744aC.A0O(c27634Cz1.A01).flowMarkPoint(jLongValue, "EXIT_WITH_BACK_BUTTON");
            AbstractC93744aC.A0O(c27634Cz1.A01).flowEndCancel(jLongValue, CancelReason.USER_CANCELLED);
        }
    }

    public void A1s() {
        if (this instanceof Web2MobileOnboardingPinSetupFragment) {
            A1z();
            List listA11 = AbstractC22353AkE.A11(this.mFragmentManager);
            C24750yX.A0F(listA11);
            if (!listA11.isEmpty()) {
                C0A7 c0a7A0H = AbstractC22353AkE.A0H(this);
                Iterator it = listA11.iterator();
                while (it.hasNext()) {
                    c0a7A0H.A0L((Fragment) it.next());
                }
                c0a7A0H.A06();
            }
            new Web2MobileOnboardingSuccessBottomSheetFragment().A0x(this.mFragmentManager, "Web2MobileOnboardingPinSetupFragment");
            return;
        }
        if (!(this instanceof EbResetBackupAndCreatePinFragment)) {
            if (this instanceof PinReminderSetupFragment) {
                A1z();
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.setResult(-1);
                }
            } else if (!(this instanceof EbUpsellPinSetupFragment)) {
                A1z();
            }
            A1R().finish();
            return;
        }
        A1z();
    }

    public void A1t() {
        C27645CzG c27645CzG;
        String str;
        if (this instanceof PinReminderSetupFragment) {
            PinReminderSetupFragment pinReminderSetupFragment = (PinReminderSetupFragment) this;
            boolean z = pinReminderSetupFragment.A03;
            boolean z2 = pinReminderSetupFragment.A02;
            if (z) {
                c27645CzG = pinReminderSetupFragment.A00;
                if (z2) {
                    if (c27645CzG != null) {
                        str = "HIGH_FRICTION_PIN_RESET_CONFIRM_ENTRY_ATTEMPT";
                        c27645CzG.A01(str);
                        return;
                    }
                    C24750yX.A0O("logger");
                    throw C0RU.createAndThrow();
                }
                if (c27645CzG != null) {
                    str = "HIGH_FRICTION_PIN_RESET_CREATE_ENTRY_ATTEMPT";
                    c27645CzG.A01(str);
                    return;
                }
                C24750yX.A0O("logger");
                throw C0RU.createAndThrow();
            }
            c27645CzG = pinReminderSetupFragment.A00;
            if (z2) {
                if (c27645CzG != null) {
                    str = "LOW_FRICTION_PIN_RESET_CONFIRM_ATTEMPT";
                    c27645CzG.A01(str);
                    return;
                }
                C24750yX.A0O("logger");
                throw C0RU.createAndThrow();
            }
            if (c27645CzG != null) {
                str = "LOW_FRICTION_PIN_RESET_CREATE_ATTEMPT";
                c27645CzG.A01(str);
                return;
            }
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
    }

    public void A1u() {
        if (this instanceof EbResetBackupAndCreatePinFragment) {
            C27130CpM c27130CpM = A1p().A0D;
            UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c27130CpM.A01);
            long j = c27130CpM.A00;
            userFlowLoggerA0O.flowMarkPoint(j, "PIN_CODE_SETUP_FAIL");
            AbstractC93744aC.A0O(c27130CpM.A01).flowEndFail(j, "PIN_CODE_SETUP_FAIL", null);
            return;
        }
        if (this instanceof HsmDeleteAndResetPinFragment) {
            C27130CpM c27130CpM2 = A1p().A0D;
            UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(c27130CpM2.A01);
            long j2 = c27130CpM2.A00;
            userFlowLoggerA0O2.flowMarkPoint(j2, "PIN_CODE_SETUP_FAIL");
            AbstractC93744aC.A0O(c27130CpM2.A01).flowEndFail(j2, "PIN_CODE_SETUP_FAIL", null);
        }
    }

    public void A1v() {
        if (this instanceof EbResetBackupAndCreatePinFragment) {
            C27130CpM c27130CpM = A1p().A0D;
            UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c27130CpM.A01);
            long j = c27130CpM.A00;
            userFlowLoggerA0O.flowMarkPoint(j, "SETUP_PIN_CODE_SETUP_SKIP_CLICK");
            AbstractC93744aC.A0O(c27130CpM.A01).flowEndCancel(j, "SETUP_PIN_CODE_SETUP_SKIP_CLICK", null);
            return;
        }
        if (this instanceof HsmDeleteAndResetPinFragment) {
            C27130CpM c27130CpM2 = A1p().A0D;
            UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(c27130CpM2.A01);
            long j2 = c27130CpM2.A00;
            userFlowLoggerA0O2.flowMarkPoint(j2, "SETUP_PIN_CODE_SETUP_SKIP_CLICK");
            AbstractC93744aC.A0O(c27130CpM2.A01).flowEndCancel(j2, "SETUP_PIN_CODE_SETUP_SKIP_CLICK", null);
        }
    }

    public void A1w() {
        AbstractC165607oQ.A1D(requireContext(), this instanceof HsmDeleteAndResetPinFragment ? 2132022307 : 2132023638, 0);
        Cw6 cw6 = this.A07;
        if (cw6 == null) {
            C24750yX.A0O("secureAuthListener");
            throw C0RU.createAndThrow();
        }
        cw6.A00();
        A20();
        A1s();
    }

    public void A1x() {
        A1z();
        AbstractC22353AkE.A1A(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1y() {
        String str;
        String str2;
        EnumC26000CMu enumC26000CMu;
        if (this instanceof EbNuxPinSetupFragment) {
            EbNuxPinSetupFragment ebNuxPinSetupFragment = (EbNuxPinSetupFragment) this;
            ebNuxPinSetupFragment.A1i();
            boolean zA24 = ebNuxPinSetupFragment.A24();
            str = "nuxPinSetupViewData";
            C27349Ct9 c27349Ct9 = ebNuxPinSetupFragment.A00;
            if (zA24) {
                if (c27349Ct9 != null) {
                    boolean zA242 = ebNuxPinSetupFragment.A24();
                    FbUserSession fbUserSessionA1b = ebNuxPinSetupFragment.A1b();
                    Context contextRequireContext = ebNuxPinSetupFragment.requireContext();
                    MigColorScheme migColorSchemeA1f = ebNuxPinSetupFragment.A1f();
                    C29671DwQ c29671DwQA00 = C29671DwQ.A00(ebNuxPinSetupFragment, 34);
                    if (zA242) {
                        AbstractC22357AkI.A0T(c27349Ct9.A06).A09("DEFAULT_EB_UPSELL_PIN_SKIP_CLICK");
                        AbstractC42681u7.A02(null, null, new C22684Apk(fbUserSessionA1b, c27349Ct9, migColorSchemeA1f, c29671DwQA00, contextRequireContext, (InterfaceC09350Kg) null, 17), AbstractC93754aD.A10(), 3);
                        return;
                    }
                    return;
                }
            } else if (c27349Ct9 != null) {
                if (c27349Ct9.A02.getValue() == CJT.A02) {
                    ebNuxPinSetupFragment.A1u();
                    enumC26000CMu = EnumC26000CMu.A0Y;
                } else {
                    ebNuxPinSetupFragment.A1v();
                    enumC26000CMu = EnumC26000CMu.A0X;
                }
                String str3 = enumC26000CMu.key;
                if (ebNuxPinSetupFragment.A01 != null) {
                    AbstractC22358AkJ.A13(ebNuxPinSetupFragment.A1a(), ebNuxPinSetupFragment.A1b(), ebNuxPinSetupFragment, str3);
                    return;
                }
                str = "intentBuilder";
            }
        } else {
            if (!(this instanceof EotrPinCodeSetupFragment)) {
                if (this instanceof PinReminderSetupFragment) {
                    PinReminderSetupFragment pinReminderSetupFragment = (PinReminderSetupFragment) this;
                    str = "logger";
                    if (pinReminderSetupFragment.A03) {
                        if (!pinReminderSetupFragment.A03) {
                        }
                        Context contextRequireContext2 = pinReminderSetupFragment.requireContext();
                        pinReminderSetupFragment.A1h();
                        MigColorScheme migColorSchemeA1f2 = pinReminderSetupFragment.A1f();
                        C24750yX.A0I(contextRequireContext2, migColorSchemeA1f2);
                        C23061AwO c23061AwO = new C23061AwO(contextRequireContext2, migColorSchemeA1f2);
                        AbstractC22354AkF.A12(contextRequireContext2, c23061AwO, 2132030530);
                        AbstractC22354AkF.A11(contextRequireContext2, c23061AwO, 2132030528);
                        DDF.A01(c23061AwO, contextRequireContext2.getString(2132020935), pinReminderSetupFragment, 68);
                        DDF.A00(c23061AwO, contextRequireContext2.getString(2132023265), pinReminderSetupFragment, 69);
                        AbstractC22355AkG.A17(c23061AwO);
                        return;
                    }
                    boolean z = pinReminderSetupFragment.A02;
                    C27645CzG c27645CzG = pinReminderSetupFragment.A00;
                    if (z) {
                        if (c27645CzG != null) {
                            str2 = "LOW_FRICTION_PIN_RESET_CONFIRM_NAVIGATE_SKIP";
                            c27645CzG.A01(str2);
                        }
                    } else if (c27645CzG != null) {
                        str2 = "LOW_FRICTION_PIN_RESET_CREATE_NAVIGATE SKIP";
                        c27645CzG.A01(str2);
                    }
                    if (!pinReminderSetupFragment.A03) {
                        C27645CzG c27645CzG2 = pinReminderSetupFragment.A00;
                        if (c27645CzG2 != null) {
                            c27645CzG2.A01("LOW_FRICTION_SKIP_DIALOGUE_IMPRESSION");
                        }
                    }
                    Context contextRequireContext22 = pinReminderSetupFragment.requireContext();
                    pinReminderSetupFragment.A1h();
                    MigColorScheme migColorSchemeA1f22 = pinReminderSetupFragment.A1f();
                    C24750yX.A0I(contextRequireContext22, migColorSchemeA1f22);
                    C23061AwO c23061AwO2 = new C23061AwO(contextRequireContext22, migColorSchemeA1f22);
                    AbstractC22354AkF.A12(contextRequireContext22, c23061AwO2, 2132030530);
                    AbstractC22354AkF.A11(contextRequireContext22, c23061AwO2, 2132030528);
                    DDF.A01(c23061AwO2, contextRequireContext22.getString(2132020935), pinReminderSetupFragment, 68);
                    DDF.A00(c23061AwO2, contextRequireContext22.getString(2132023265), pinReminderSetupFragment, 69);
                    AbstractC22355AkG.A17(c23061AwO2);
                    return;
                }
                return;
            }
            HsmDeleteAndResetPinFragment hsmDeleteAndResetPinFragment = (HsmDeleteAndResetPinFragment) this;
            C27856DAm c27856DAmA1p = hsmDeleteAndResetPinFragment.A1p();
            C29688Dwh c29688DwhA01 = C29688Dwh.A01(hsmDeleteAndResetPinFragment, 8);
            c27856DAmA1p.A0C.A00("SETUP_PIN_CODE_SETUP_SKIP_CLICK");
            c29688DwhA01.invoke();
            EnumC26000CMu enumC26000CMu2 = EnumC26000CMu.A0V;
            Bundle bundle = Bundle.EMPTY;
            C24750yX.A0G(bundle, 1);
            NL1 nl1 = hsmDeleteAndResetPinFragment.A00;
            if (nl1 != null) {
                Intent intentA02 = nl1.A02(bundle, hsmDeleteAndResetPinFragment.A1b(), hsmDeleteAndResetPinFragment, enumC26000CMu2.toString(), hsmDeleteAndResetPinFragment.A1n());
                if (intentA02 != null) {
                    hsmDeleteAndResetPinFragment.A1Y(intentA02);
                    return;
                }
                return;
            }
            str = "intentBuilder";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A1z() {
        View viewFindViewWithTag = A1c().findViewWithTag("HsmPinSetupComponent-pinInput");
        if (viewFindViewWithTag != null) {
            if (A1e().A08()) {
                viewFindViewWithTag.post(new RunnableC28720Dfh(viewFindViewWithTag, this));
                return;
            }
            InputMethodManager inputMethodManager = this.A00;
            if (inputMethodManager == null) {
                C24750yX.A0O("inputMethodManager");
                throw C0RU.createAndThrow();
            }
            inputMethodManager.hideSoftInputFromWindow(viewFindViewWithTag.getWindowToken(), 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A20() {
        C23D c23d;
        String str;
        if (A1e().A0P(A1b())) {
            C468224d c468224d = this.A05;
            if (c468224d != null) {
                C468224d.A00(c468224d).A0E();
                A1p().A0C.A00("PIN_CREATION_ERROR_VOLUNTARY_RESET_FINISHED");
                c23d = this.A08;
                if (c23d == null) {
                }
            }
            str = "availabilityProvider";
        } else {
            c23d = this.A08;
            if (c23d == null) {
                if (C18N.A1X(AbstractC93744aC.A0L(c23d.A00), 36324024481240178L)) {
                    C468224d c468224d2 = this.A05;
                    if (c468224d2 != null) {
                        C22F c22fA00 = C468224d.A00(c468224d2);
                        C48c c48cA02 = C22F.A02(c22fA00);
                        c48cA02.Ck8(AbstractC462821t.A00(c22fA00, C1DM.A6X), 3);
                        c48cA02.commitImmediately();
                    }
                    str = "availabilityProvider";
                }
                if ((this instanceof HsmDeleteAndResetPinFragment) || (this instanceof EbResetBackupAndCreatePinFragment)) {
                    C27130CpM c27130CpM = A1p().A0D;
                    CLG clg = CLG.A05;
                    UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c27130CpM.A01);
                    long j = c27130CpM.A00;
                    userFlowLoggerA0O.flowMarkPoint(j, "PIN_CODE_SETUP_SUCCESS");
                    AbstractC93744aC.A0O(c27130CpM.A01).flowAnnotateWithCrucialData(j, "SETUP_TYPE", clg.toString());
                    AbstractC93744aC.A0O(c27130CpM.A01).flowEndSuccess(j);
                }
                if (A1q() != EnumC25999CMt.A0h) {
                    C27535Cwr c27535Cwr = A1p().A0C;
                    if (!c27535Cwr.A00) {
                        c27535Cwr.A02.A05(CLG.A05);
                    }
                }
                EnumC25999CMt enumC25999CMtA1q = A1q();
                EnumC25999CMt enumC25999CMt = EnumC25999CMt.A0P;
                C462021k c462021k = (C462021k) BaseFragment.A03(this, 82261);
                if (enumC25999CMtA1q != enumC25999CMt) {
                    c462021k.A05();
                } else if (C462021k.A02(c462021k).A0A()) {
                    C462021k.A01(c462021k).A0A();
                }
                if (!A22()) {
                    C27856DAm c27856DAmA1p = A1p();
                    BlockStoreSetupManager blockStoreSetupManager = (BlockStoreSetupManager) C273418w.A0D(c27856DAmA1p.A07);
                    EnumC25999CMt enumC25999CMt2 = c27856DAmA1p.A0F;
                    if (enumC25999CMt2 == null) {
                        str = "entryPoint";
                    } else {
                        blockStoreSetupManager.A04(enumC25999CMt2, C29835DzG.A00);
                    }
                }
                A1i();
                return;
            }
            str = "endgameGatingUtil";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A21() {
        View viewFindViewWithTag;
        if ((this instanceof EbUpsellPinSetupFragment) || (viewFindViewWithTag = A1c().findViewWithTag("HsmPinSetupComponent-pinInput")) == null) {
            return;
        }
        if (A1e().A08() && !viewFindViewWithTag.hasFocus()) {
            viewFindViewWithTag.post(new RunnableC28721Dfi(viewFindViewWithTag, this));
            return;
        }
        InputMethodManager inputMethodManager = this.A00;
        if (inputMethodManager == null) {
            C24750yX.A0O("inputMethodManager");
            throw C0RU.createAndThrow();
        }
        inputMethodManager.showSoftInput(viewFindViewWithTag, 1);
    }

    public boolean A22() {
        Bundle bundle = this.mArguments;
        if (bundle != null) {
            return bundle.getBoolean("reset_pin");
        }
        return false;
    }

    public boolean Bqr() {
        A1p().A0C.A00("SETUP_PIN_CODE_SETUP_BACK_CLICK");
        A1z();
        C27856DAm c27856DAmA1p = A1p();
        C29688Dwh c29688DwhA01 = C29688Dwh.A01(this, 17);
        boolean zA1U = AbstractC22359AkK.A1U(c27856DAmA1p.A05);
        C27535Cwr c27535Cwr = c27856DAmA1p.A0C;
        if (zA1U) {
            c27535Cwr.A00("SETUP_PIN_CODE_SETUP_CONFIRM_CANCEL_CLICK");
            C27856DAm.A01(c27856DAmA1p);
            return true;
        }
        c27535Cwr.A00("SETUP_PIN_CODE_SETUP_CANCEL_CLICK");
        c29688DwhA01.invoke();
        return false;
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1385956061);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        A1c().setImportantForAutofill(8);
        LithoView lithoViewA1c = A1c();
        C0DX.A08(261596913, iA05);
        return lithoViewA1c;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        C27856DAm c27856DAmA1p = A1p();
        bundle.putString("currentScreenPin", c27856DAmA1p.A0G);
        bundle.putInt("attemptsCount", AnonymousClass001.A01(c27856DAmA1p.A03.getValue()));
        bundle.putString("initStagePin", c27856DAmA1p.A0H);
        bundle.putParcelable("viewState", (Parcelable) c27856DAmA1p.A04.getValue());
        bundle.putBoolean("isInConfirmationStage", AbstractC22359AkK.A1U(c27856DAmA1p.A05));
        bundle.putInt("keyUserClickedPinInput", AnonymousClass001.A01(c27856DAmA1p.A0K.getValue()));
        super.onSaveInstanceState(bundle);
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        DGL.A00(this, A1p().A03, C29966E3h.A00(this, 10), 58);
        DGL.A00(this, A1p().A04, C29966E3h.A00(this, 11), 58);
        DGL.A00(this, A1p().A05, C29966E3h.A00(this, 12), 58);
        DGL.A00(this, AbstractC22359AkK.A0F(A1p().A0J), C29966E3h.A00(this, 13), 58);
        A1g();
        A1c().A03 = new DJE(this, 2);
        C27856DAm c27856DAmA1p = A1p();
        if (this instanceof HsmPinCodeSetupFragment) {
            HsmPinCodeSetupFragment hsmPinCodeSetupFragment = (HsmPinCodeSetupFragment) this;
            str = hsmPinCodeSetupFragment instanceof Web2MobileOnboardingPinSetupFragment ? "Web2MobileOnboardingPinSetupFragment" : hsmPinCodeSetupFragment instanceof AutoEbNuxPinSetupFragment ? "AutoEbNuxPinSetupFragment" : hsmPinCodeSetupFragment instanceof EbResetBackupAndCreatePinFragment ? "EbResetBackupAndCreatePinFragment" : "HsmPinCodeSetupFragment";
        } else {
            str = this instanceof EbProdRecoveryCodeMigrationPinSetupFragment ? "EbProdRecoveryCodeMigrationPinSetupFragment" : this instanceof EbEmployeeRecoveryCodeMigrationPinSetupFragment ? "EbRecoveryCodeMigrationPinSetupFragment" : "EbUpsellPinSetupFragment";
        }
        C27535Cwr c27535Cwr = c27856DAmA1p.A0C;
        c27535Cwr.A00("SETUP_PIN_CODE_SETUP_SCREEN");
        if (c27535Cwr.A00) {
            return;
        }
        c27535Cwr.A02.A0A(str);
    }
}
