package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.customthreads.threadsettings.nicknames.SetNicknameLiveDialogFragment;
import com.facebook.messaging.graph.plugins.lifecycle.contextualprofile.ContextualProfileObserverImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.ProfilePopoverFragment;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVt extends C62082rd implements InterfaceC83863v3, InterfaceC83873v4 {
    public static final String __redex_internal_original_name = "ProfileFragment";
    public Context A01;
    public FbUserSession A04;
    public C34678GdW A05;
    public ThreadSummary A06;
    public C33867FxG A07;
    public G8N A09;
    public C134876Uj A0A;
    public C34410GQa A0B;
    public LithoView A0D;
    public C32899FeL A0E;
    public C32848FdI A0F;
    public final C0M4 A0K = C271918d.A00(49374);
    public final C0M4 A0N = ECF.A0V(this, 66203);
    public final C0M4 A0M = C271818c.A00(65687);
    public final C0M4 A0L = new C27801Bb(this, 68269);
    public final C0M4 A0J = new C27801Bb(this, 100125);
    public final C0M4 A0I = C271918d.A00(100126);
    public final C0M4 A0H = C271818c.A00(16437);
    public final C0M4 A0P = C271918d.A00(100163);
    public final C0M4 A0G = C271818c.A00(100075);
    public final C52082Sn A0O = new C52082Sn();
    public boolean A0C = false;
    public int A00 = 0;
    public AbstractC89334Eq A03 = new C30471EOy(this, 8);
    public Bundle A02 = C18N.A0G();
    public EBN A08 = new C35254Gon(this, 2);

    public static ProfileFragmentParams A01(EVt eVt) {
        Bundle bundle = eVt.mArguments;
        if (bundle == null) {
            return null;
        }
        return (ProfileFragmentParams) bundle.getParcelable("profile_fragment_params");
    }

    public static User A02(EVt eVt) {
        ProfileFragmentParams profileFragmentParamsA01 = A01(eVt);
        Preconditions.checkNotNull(profileFragmentParamsA01, "profileFragmentParams should never be null");
        return profileFragmentParamsA01.A00();
    }

    public static void A03(EVt eVt) {
        C33867FxG c33867FxG = eVt.A07;
        if (c33867FxG != null) {
            ProfilePopoverFragment profilePopoverFragment = c33867FxG.A00;
            EVt eVt2 = profilePopoverFragment.A00;
            Preconditions.checkNotNull(eVt2);
            if (eVt2.A0C) {
                profilePopoverFragment.A04 = false;
            }
            profilePopoverFragment.A1S();
        }
        eVt.A0F.A00();
    }

    public static void A04(EVt eVt, User user, Integer num) throws NumberFormatException {
        ThreadKey threadKey;
        if (C2TH.A08(eVt.A06)) {
            C272118f.A01(100340);
            ThreadSummary threadSummary = eVt.A06;
            long jA0w = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? 0L : threadKey.A0w();
            if (num.intValue() != 0) {
                FbUserSession fbUserSession = eVt.A04;
                Preconditions.checkNotNull(fbUserSession);
                Long lValueOf = Long.valueOf(jA0w);
                boolean zA09 = ((C113355Tl) eVt.A0P.get()).A09(eVt.A06);
                long j = Long.parseLong(user.A17);
                C24750yX.A0G(fbUserSession, 0);
                C30185ECc.A0A(fbUserSession, lValueOf, null, AbstractC22360AkL.A0u(j), ECL.A0D(zA09), 40, 1, 26, 11, 1);
                return;
            }
            FbUserSession fbUserSession2 = eVt.A04;
            Preconditions.checkNotNull(fbUserSession2);
            Long lValueOf2 = Long.valueOf(jA0w);
            boolean zA092 = ((C113355Tl) eVt.A0P.get()).A09(eVt.A06);
            long j2 = Long.parseLong(user.A17);
            C24750yX.A0G(fbUserSession2, 0);
            C30185ECc.A07(fbUserSession2, lValueOf2, 9, j2, zA092);
        }
    }

    public static void A05(EVt eVt, String str) {
        if (eVt.A07 != null) {
            eVt.A0C = true;
            eVt.A0I.get();
            Context context = eVt.A01;
            String str2 = A02(eVt).A17;
            ProfileFragmentParams profileFragmentParamsA01 = A01(eVt);
            Preconditions.checkNotNull(profileFragmentParamsA01, "profileFragmentParams should never be null");
            C34225GDi c34225GDiA00 = GPY.A00(context, profileFragmentParamsA01.A01(), AbstractC165597oP.A00(691), str2);
            c34225GDiA00.A02 = str;
            C34225GDi.A00(eVt, c34225GDiA00);
            ProfilePopoverFragment profilePopoverFragment = eVt.A07.A00;
            EVt eVt2 = profilePopoverFragment.A00;
            Preconditions.checkNotNull(eVt2);
            if (eVt2.A0C) {
                profilePopoverFragment.A04 = false;
            }
            profilePopoverFragment.A1S();
        }
        eVt.A0F.A00();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = ECJ.A09(this);
        this.A05 = (C34678GdW) AbstractC165617oR.A0l(this, 100157);
        this.A0A = (C134876Uj) AbstractC272018e.A05(68278);
        this.A0B = (C34410GQa) AbstractC22356AkH.A0l(this, 100121);
        this.A0E = (C32899FeL) C1C7.A04(this.A04, 100120);
        this.A09 = (G8N) AbstractC22356AkH.A0l(this, 82513);
        this.A01 = requireContext();
        C0M4 c0m4 = this.A0K;
        ((C145286qN) c0m4.get()).A0A(this.A01);
        setRetainInstance(true);
        A1T(((C145286qN) c0m4.get()).A0A);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A06 = ECF.A0o(bundle2, "profile_ts_data_model_params");
        }
        C33667FtV c33667FtV = (C33667FtV) C1Y5.A00("com_facebook_messaging_profile_plugins_interfaces_lifecycle_ContextualProfileLifecycleInterfaceSpec", "Lifecycle", new Object[]{this.A04});
        C32848FdI c32848FdI = new C32848FdI();
        c32848FdI.A00 = c33667FtV;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0F = c32848FdI;
    }

    @Override // p000X.InterfaceC83873v4
    public Map AYu() {
        HashMap mapA0w = AnonymousClass001.A0w();
        ProfileFragmentParams profileFragmentParamsA01 = A01(this);
        if (profileFragmentParamsA01 != null) {
            mapA0w.put("viewee_id", profileFragmentParamsA01.A00().A17);
        }
        return mapA0w;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "messenger_contextual_profile";
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        if (fragment instanceof SetNicknameLiveDialogFragment) {
            SetNicknameLiveDialogFragment setNicknameLiveDialogFragment = (SetNicknameLiveDialogFragment) fragment;
            setNicknameLiveDialogFragment.A03 = new C35062Gjt(this);
            setNicknameLiveDialogFragment.A02 = new C35060Gjr(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1240471640);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e067b);
        ViewGroup viewGroup2 = (ViewGroup) viewA0C.requireViewById(R.id._name_removed__res_0x7f0b121a);
        FbUserSession fbUserSession = this.A04;
        Preconditions.checkNotNull(fbUserSession);
        if (bundle != null) {
            this.A02 = bundle.getBundle("profile_bundle_key");
        }
        ProfileFragmentParams profileFragmentParamsA01 = A01(this);
        if (profileFragmentParamsA01 != null && profileFragmentParamsA01.A00() != null) {
            C0M4 c0m4 = this.A0K;
            C145286qN c145286qN = (C145286qN) c0m4.get();
            C2Sd c2SdA01 = C145286qN.A01(null, c145286qN.A01, new C34960GiD(fbUserSession, this, profileFragmentParamsA01), c145286qN);
            c2SdA01.A2X(this.A0O);
            new C41681s6(this.A01);
            C479929i c479929i = new C479929i();
            c2SdA01.A0p(C0CS.A01(this.A01, ((HTD) C272118f.A01(67301)).A07()));
            c2SdA01.A2S(c479929i);
            c2SdA01.A2T(c479929i);
            c2SdA01.A2U(c479929i);
            c2SdA01.A2R(this.A03);
            c2SdA01.A2P(new C1520479l());
            c2SdA01.A2a(true);
            LithoView lithoViewA04 = ((C145286qN) c0m4.get()).A04(c2SdA01.A2N());
            this.A0D = lithoViewA04;
            viewGroup2.addView(lithoViewA04);
        }
        C0DX.A08(388845859, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBundle("profile_bundle_key", this.A02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C34073G3j c34073G3j = this.A0F.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c34073G3j.A03;
        c1ye.A05("messaging.profile.lifecycle.ContextualProfileLifecycleInterfaceSpec", "onProfileViewCreated");
        try {
            if (C34073G3j.A00(c34073G3j)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.lifecycle.contextualprofile.ContextualProfileObserverImplementation", "onProfileViewCreated");
                try {
                    try {
                        ContextualProfileObserverImplementation contextualProfileObserverImplementation = c34073G3j.A02;
                        ((C181108fd) C273418w.A0D(contextualProfileObserverImplementation.A01)).A03("contact_share_cta_profile_success", null);
                        ((C181108fd) C273418w.A0D(contextualProfileObserverImplementation.A01)).A01(null);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
