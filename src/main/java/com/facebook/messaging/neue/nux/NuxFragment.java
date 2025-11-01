package com.facebook.messaging.neue.nux;

import android.content.Context;
import android.hardware.Camera;
import android.os.Bundle;
import android.os.Parcel;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;
import com.facebook.contacts.upload.ContactsUploadRunner;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.analytics.navigation.NavigationLogs;
import com.facebook.messaging.neue.nux.messenger.NeuNuxLoggedInPasswordResetFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxCaaLoginSaveCredentialsFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxContactImportFragment;
import com.facebook.messaging.neue.nux.messenger.NuxAccountSwitchCompleteFragment;
import com.facebook.messaging.neue.nux.phoneconfirmation.ConfirmPhoneFragment;
import com.facebook.messaging.neue.nux.phoneconfirmation.RequestCodeFragment;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxCameraFragment;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.meta.foa.cds.CdsOpenScreenDismissCallback;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import p000X.AA4;
import p000X.AbstractC165617oR;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC47560MkQ;
import p000X.AbstractC47565MkV;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnimationAnimationListenerC48833Nbk;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.AnonymousClass469;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C106444zJ;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C125865w9;
import p000X.C186188pa;
import p000X.C18N;
import p000X.C18O;
import p000X.C1DO;
import p000X.C1EO;
import p000X.C1ER;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27428Cuv;
import p000X.C28051Cd;
import p000X.C30721Ph;
import p000X.C34820Gfu;
import p000X.C37931kS;
import p000X.C39045IfH;
import p000X.C44818L6z;
import p000X.C46212Ltp;
import p000X.C46964MYj;
import p000X.C47676MmM;
import p000X.C47773Mnx;
import p000X.C48098Mtf;
import p000X.C48099Mtg;
import p000X.C48403N2z;
import p000X.C48672NGb;
import p000X.C4MQ;
import p000X.C51p;
import p000X.C865641e;
import p000X.ECH;
import p000X.ECJ;
import p000X.EnumC174368Cd;
import p000X.EnumC44982LFw;
import p000X.EnumC46611MHt;
import p000X.GD0;
import p000X.HXU;
import p000X.InterfaceC17960lN;
import p000X.L7U;
import p000X.L7Y;
import p000X.LFq;
import p000X.LG4;
import p000X.LL8;
import p000X.MJ6;
import p000X.MJA;
import p000X.MSV;
import p000X.N1H;
import p000X.N3U;
import p000X.NDR;
import p000X.NMC;
import p000X.NON;
import p000X.NQE;
import p000X.QPG;
import p000X.QV5;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NuxFragment extends AbstractNavigableFragment {
    public FbUserSession A00;
    public N3U A01;
    public NMC A02;
    public NQE A03;

    @Override // p000X.C62082rd
    public final void A1S(Bundle bundle) {
        this.A02 = (NMC) C272118f.A01(132367);
        this.A03 = (NQE) AbstractC22356AkH.A0l(this, 132370);
        this.A01 = (N3U) AbstractC165617oR.A0l(this, 132369);
        this.A00 = ECJ.A09(this);
        if (bundle == null) {
            this.A02.A03(A1b());
        }
        A1c(bundle);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put("step", A1b());
        N3U.A00(this.A01, "nux_screen_opened", builderA0O.build());
    }

    public NavigationLogs A1a() {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        Bundle bundle = this.mArguments;
        Preconditions.checkNotNull(bundle);
        NavigationLogs navigationLogs = (NavigationLogs) bundle.getParcelable("navigation_logs");
        if (navigationLogs != null) {
            builderA0O.putAll(navigationLogs.A00);
        }
        return AbstractC44813L6s.A0J(builderA0O, A1b(), "dest_module");
    }

    public String A1b() {
        return this instanceof NeuNuxLoggedInPasswordResetFragment ? "logged_in_password_reset" : this instanceof NeueNuxCaaLoginSaveCredentialsFragment ? "caa_login_save_credentials" : this instanceof NeueNuxContactImportFragment ? "contact_import" : this instanceof PartialNuxCameraFragment ? "take_profile_picture" : this instanceof RequestCodeFragment ? "request_code" : this instanceof ConfirmPhoneFragment ? "confirm_phone" : "account_switch_complete";
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1c(Bundle bundle) {
        int i;
        if (this instanceof NeuNuxLoggedInPasswordResetFragment) {
            NeuNuxLoggedInPasswordResetFragment neuNuxLoggedInPasswordResetFragment = (NeuNuxLoggedInPasswordResetFragment) this;
            Context context = neuNuxLoggedInPasswordResetFragment.getContext();
            context.getClass();
            HXU.A00(context);
            String strA0j = AbstractC44810L6p.A0j(AbstractC44812L6r.A0P());
            int iAxU = (int) ((C4MQ) C273418w.A0D(((C47676MmM) AbstractC272018e.A05(132403)).A00)).AxU(C1DO.A07, 18583034999738191L);
            FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
            String strBGH = fbSharedPreferencesA0W.BGH(AbstractC47560MkQ.A00);
            if (strBGH == null) {
                strBGH = "";
            }
            String strBGH2 = fbSharedPreferencesA0W.BGH(AbstractC47560MkQ.A01);
            String str = strBGH2 != null ? strBGH2 : "";
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("is_open_through_router", "false");
            mapA0w.put("device_id", strA0j);
            AnonymousClass001.A1E("offline_experiment_group", mapA0w, iAxU);
            mapA0w.put("event_request_id", strBGH);
            mapA0w.put("waterfall_id", str);
            mapA0w.put("is_from_qp", AnonymousClass001.A0K());
            String strA0j2 = AbstractC44811L6q.A0j(mapA0w);
            HashMap mapA0w2 = AnonymousClass001.A0w();
            mapA0w2.put("server_params", strA0j2);
            NeuNuxLoggedInPasswordResetFragment.C01621 c01621 = new CdsOpenScreenDismissCallback() { // from class: com.facebook.messaging.neue.nux.messenger.NeuNuxLoggedInPasswordResetFragment.1
                public C01621() {
                }

                @Override // com.meta.foa.cds.CdsOpenScreenDismissCallback
                public void C0y(int i2) {
                    NeuNuxLoggedInPasswordResetFragment.this.A1e(null, null);
                }

                @Override // android.os.Parcelable
                public int describeContents() {
                    return 0;
                }

                @Override // android.os.Parcelable
                public void writeToParcel(Parcel parcel, int i2) {
                }
            };
            MJA mja = LG4.A0Y;
            MJ6 mj6 = LG4.A0a;
            Integer num = C0RG.A0C;
            EnumEntries enumEntries = LFq.A01;
            L7Y.A00(context, AbstractC36438HSt.A0a(L7U.A02(mja, mj6, EnumC44982LFw.A06, c01621, num)), null, null, null, "com.bloks.www.caa.ar.reset_password", null, AnonymousClass001.A0t(), AnonymousClass001.A0w(), AnonymousClass001.A0w(), mapA0w2, 0, 32, false);
            return;
        }
        if (this instanceof NeueNuxContactImportFragment) {
            NeueNuxContactImportFragment neueNuxContactImportFragment = (NeueNuxContactImportFragment) this;
            if (bundle != null) {
                neueNuxContactImportFragment.A09 = AbstractC44810L6p.A1S(bundle, "isBloksScreenOpened");
            }
            neueNuxContactImportFragment.A00 = ECJ.A09(neueNuxContactImportFragment);
            neueNuxContactImportFragment.A02 = (ContactsUploadRunner) AbstractC272018e.A05(98683);
            neueNuxContactImportFragment.A05 = (N3U) AbstractC272018e.A07(neueNuxContactImportFragment.requireContext(), 132369);
            neueNuxContactImportFragment.A01 = (NDR) AbstractC272018e.A05(98682);
            neueNuxContactImportFragment.A03 = (C48403N2z) AbstractC272018e.A05(98685);
            neueNuxContactImportFragment.A07 = (C51p) AbstractC272018e.A05(49243);
            neueNuxContactImportFragment.A06 = (MSV) AbstractC272018e.A07(neueNuxContactImportFragment.requireContext(), 132371);
            AA4 aa4 = (AA4) C272118f.A01(69507);
            aa4.A00(CallerContext.A06(NeueNuxContactImportFragment.class), C01892.contact_upload_light);
            aa4.A00(CallerContext.A06(NeueNuxContactImportFragment.class), C01892.contact_upload_dark);
            return;
        }
        if (!(this instanceof PartialNuxCameraFragment)) {
            if (this instanceof ConfirmPhoneFragment) {
                ConfirmPhoneFragment confirmPhoneFragment = (ConfirmPhoneFragment) this;
                confirmPhoneFragment.A03 = ECJ.A09(confirmPhoneFragment);
                confirmPhoneFragment.A0A = (C106444zJ) AbstractC272018e.A05(49228);
                confirmPhoneFragment.A04 = (C27428Cuv) AbstractC272018e.A05(82517);
                confirmPhoneFragment.A07 = (N3U) AbstractC165617oR.A0l(confirmPhoneFragment, 132369);
                confirmPhoneFragment.A0B = (C46964MYj) AbstractC165617oR.A0l(confirmPhoneFragment, 132358);
                confirmPhoneFragment.A02 = (InputMethodManager) AbstractC22356AkH.A0l(confirmPhoneFragment, 131209);
                confirmPhoneFragment.A08 = (GD0) AbstractC165617oR.A0l(confirmPhoneFragment, 100969);
                confirmPhoneFragment.A06 = (C46212Ltp) AbstractC272018e.A05(132700);
                confirmPhoneFragment.A0C = (C125865w9) AbstractC22356AkH.A0l(confirmPhoneFragment, 49309);
                LL8 ll8A01 = LL8.A01(confirmPhoneFragment.getActivity().BH4(), "confirm_phone");
                confirmPhoneFragment.A05 = ll8A01;
                N1H.A00(ll8A01, confirmPhoneFragment, 6);
                ll8A01.A1S(new C34820Gfu(confirmPhoneFragment.getContext(), 2132029718));
                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) confirmPhoneFragment.A0J.get();
                confirmPhoneFragment.A01 = bundle != null ? bundle.getLong("last_clock_time", interfaceC17960lN.now()) : interfaceC17960lN.now();
                return;
            }
            if (this instanceof NuxAccountSwitchCompleteFragment) {
                NuxAccountSwitchCompleteFragment nuxAccountSwitchCompleteFragment = (NuxAccountSwitchCompleteFragment) this;
                nuxAccountSwitchCompleteFragment.A00 = ECJ.A09(nuxAccountSwitchCompleteFragment);
                nuxAccountSwitchCompleteFragment.A02 = (C48099Mtg) AbstractC272018e.A07(nuxAccountSwitchCompleteFragment.requireContext(), 132375);
                nuxAccountSwitchCompleteFragment.A03 = new C44818L6z(nuxAccountSwitchCompleteFragment, 19);
                C0M4 c0m4 = nuxAccountSwitchCompleteFragment.A05;
                if (((C37931kS) c0m4.get()).A0B()) {
                    nuxAccountSwitchCompleteFragment.A1e(null, null);
                    AbstractC44810L6p.A0J(nuxAccountSwitchCompleteFragment.A06).A09(EnumC46611MHt.A0V);
                } else if (((C37931kS) c0m4.get()).A0C()) {
                    nuxAccountSwitchCompleteFragment.A1e(null, null);
                    C37931kS c37931kS = (C37931kS) c0m4.get();
                    AnonymousClass066.A00(nuxAccountSwitchCompleteFragment.A00);
                    c37931kS.A07(EnumC46611MHt.A1M);
                }
                C48099Mtg c48099Mtg = nuxAccountSwitchCompleteFragment.A02;
                CallerContext callerContext = NuxAccountSwitchCompleteFragment.A08;
                FbUserSession fbUserSession = nuxAccountSwitchCompleteFragment.A00;
                AnonymousClass066.A00(fbUserSession);
                C0M4 c0m42 = c48099Mtg.A01;
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m42);
                C28051Cd c28051Cd = C30721Ph.A03;
                if (C18N.A1W(fbSharedPreferencesA0Q, c28051Cd)) {
                    C1ER c1erA00 = C1EO.A00(C18N.A0G(), fbUserSession, callerContext, (BlueServiceOperationFactory) c48099Mtg.A00.get(), "get_dbl_nonce", -1456261841);
                    c1erA00.A0A = true;
                    C1ER.A00(c1erA00, true);
                }
                AbstractC93754aD.A1G(C18N.A0Q(c0m42), c28051Cd);
                return;
            }
            return;
        }
        PartialNuxCameraFragment partialNuxCameraFragment = (PartialNuxCameraFragment) this;
        partialNuxCameraFragment.A0B = ECJ.A09(partialNuxCameraFragment);
        partialNuxCameraFragment.A0O = (AnonymousClass469) C272118f.A01(16434);
        partialNuxCameraFragment.A0K = (N3U) AbstractC165617oR.A0l(partialNuxCameraFragment, 132369);
        partialNuxCameraFragment.A0C = (NON) AbstractC165617oR.A0l(partialNuxCameraFragment, 132743);
        partialNuxCameraFragment.A0H = AbstractC36435HSq.A0s(675);
        partialNuxCameraFragment.A0N = (C113465Tw) AbstractC272018e.A05(49282);
        partialNuxCameraFragment.A0G = (C186188pa) AbstractC272018e.A05(65538);
        partialNuxCameraFragment.A0D = (QPG) AbstractC165617oR.A0l(partialNuxCameraFragment, 115382);
        partialNuxCameraFragment.A0I = AbstractC93734aB.A0L(partialNuxCameraFragment.A0B, 132673);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        partialNuxCameraFragment.A0A = alphaAnimation;
        alphaAnimation.setDuration(300L);
        partialNuxCameraFragment.A0A.setInterpolator(new LinearInterpolator());
        partialNuxCameraFragment.A0A.setAnimationListener(new AnimationAnimationListenerC48833Nbk(partialNuxCameraFragment, 1));
        C113475Ty c113475Ty = new C113475Ty(partialNuxCameraFragment.A0N);
        c113475Ty.A09(C865641e.A00());
        c113475Ty.A03();
        c113475Ty.A02();
        c113475Ty.A0A(new C39045IfH(partialNuxCameraFragment, 3));
        partialNuxCameraFragment.A0M = c113475Ty;
        NON non = partialNuxCameraFragment.A0C;
        AnonymousClass066.A00(non);
        C47773Mnx c47773Mnx = new C47773Mnx(partialNuxCameraFragment);
        non.A00.A01();
        non.A05 = c47773Mnx;
        NON non2 = partialNuxCameraFragment.A0C;
        AnonymousClass066.A00(non2);
        Context contextRequireContext = partialNuxCameraFragment.requireContext();
        if (!non2.A0D) {
            AbstractC44812L6r.A1G(contextRequireContext);
            C48672NGb c48672NGb = non2.A02;
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            int numberOfCameras = Camera.getNumberOfCameras();
            int i2 = 0;
            while (true) {
                if (i2 >= numberOfCameras) {
                    i2 = -1;
                    break;
                }
                try {
                    Camera.getCameraInfo(i2, cameraInfo);
                } catch (RuntimeException unused) {
                }
                if (cameraInfo.facing == 1) {
                    break;
                } else {
                    i2++;
                }
            }
            c48672NGb.A02 = i2;
            Camera.CameraInfo cameraInfo2 = new Camera.CameraInfo();
            int numberOfCameras2 = Camera.getNumberOfCameras();
            int i3 = 0;
            while (true) {
                if (i3 >= numberOfCameras2) {
                    i3 = -1;
                    break;
                }
                try {
                    Camera.getCameraInfo(i3, cameraInfo2);
                } catch (RuntimeException unused2) {
                }
                if (cameraInfo2.facing == 0) {
                    break;
                } else {
                    i3++;
                }
            }
            c48672NGb.A00 = i3;
            c48672NGb.A0A = TriState.UNSET;
            int iAtr = c48672NGb.A0D.Atr(AbstractC47565MkV.A00, -1);
            if (iAtr >= 0) {
                i = (iAtr == 1 && QV5.A00(contextRequireContext.getPackageManager()).contains(EnumC174368Cd.FRONT)) ? c48672NGb.A02 : c48672NGb.A00;
                c48672NGb.A01 = i;
                non2.A03.A0E = c48672NGb;
                if (c48672NGb.A00 == -1) {
                    boolean z = c48672NGb.A02 == -1;
                    non2.A0C = z;
                    non2.A0D = true;
                }
            } else {
                i = c48672NGb.A00;
                if (i < 0) {
                }
                c48672NGb.A01 = i;
                non2.A03.A0E = c48672NGb;
                if (c48672NGb.A00 == -1) {
                }
            }
        }
        partialNuxCameraFragment.A0L = ((C51p) AbstractC272018e.A05(49243)).A00(partialNuxCameraFragment.getActivity());
    }

    public void A1d(Bundle bundle, String str, String str2) {
        NMC nmc = this.A02;
        String strA1b = A1b();
        nmc.A02(strA1b);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put("source_module", strA1b);
        if (str2 != null) {
            builderA0O.put("clickpoint", str2);
        }
        ImmutableMap immutableMapBuild = builderA0O.build();
        NavigationLogs navigationLogs = new NavigationLogs();
        navigationLogs.A00 = immutableMapBuild;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A1Y(this.A03.A0E(this.A00, new C48098Mtf(bundle, this, navigationLogs, str)));
    }

    public void A1e(String str, String str2) {
        A1d(null, str, str2);
    }
}
