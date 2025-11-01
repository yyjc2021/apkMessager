package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.nux.AiBotNuxBottomsheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.meta.metaai.aistudio.immersivethread.view.NetworkImageView;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B6C extends C62082rd implements C4H5 {
    public static final String __redex_internal_original_name = "AiBotImmersiveActiveFragment";
    public final C0K4 aiThreadIdentifier$delegate;
    public NetworkImageView backgroundImageView;
    public FbFrameLayout composerContainer;
    public final C0K4 composerContext$delegate;
    public final C45182LWc composerContextAttacher;
    public final C0K4 composerEventQueue$delegate;
    public LithoView composerView;
    public final InterfaceC144396ol composerVoiceHandler;
    public View contentContainer;
    public final C0K4 entryPoint$delegate;
    public final C0K4 fbUserSession$delegate;
    public C0D headerDelegate;
    public LithoView headerView;
    public final InterfaceC30097E8j inThreadEditingAiBotOptionsLauncher;
    public Cx0 keyboardInsetManager;
    public View loadingSpinner;
    public final C0K4 metaAiVoiceSessionViewModel$delegate;
    public final C273418w qplLogger$delegate;
    public LithoView rpgOverlayView;
    public Bundle savedInstanceState;
    public final C0K4 shouldOpenInActiveVoiceMode$delegate;
    public final C0K4 threadViewSource$delegate;
    public final C0K4 viewModel$delegate;
    public final C273418w colorScheme$delegate = AbstractC22354AkF.A0V(this);
    public final C273418w darkColorScheme$delegate = AbstractC22354AkF.A0W(this);
    public final C273418w aiBotGating$delegate = AbstractC22354AkF.A0G();

    public B6C() {
        Integer num = C0RG.A0C;
        this.fbUserSession$delegate = C29684Dwd.A00(num, this, 10);
        this.aiThreadIdentifier$delegate = C29684Dwd.A00(num, this, 6);
        this.entryPoint$delegate = C29684Dwd.A00(num, this, 9);
        this.threadViewSource$delegate = C29684Dwd.A00(num, this, 20);
        this.shouldOpenInActiveVoiceMode$delegate = C29684Dwd.A00(num, this, 13);
        this.composerEventQueue$delegate = AnonymousClass016.A00(num, C29182DoT.A00);
        this.composerContext$delegate = C29684Dwd.A00(num, this, 8);
        this.composerContextAttacher = new C45182LWc(this, 1);
        this.inThreadEditingAiBotOptionsLauncher = C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(this.aiBotGating$delegate), AbstractC165607oQ.A0C(this.fbUserSession$delegate)), 72341650292415907L) ? new C28360DWd(this) : null;
        C29684Dwd c29684DwdA01 = C29684Dwd.A01(this, 11);
        C0K4 c0k4A00 = C29684Dwd.A00(num, C29684Dwd.A01(this, 14), 15);
        this.metaAiVoiceSessionViewModel$delegate = AbstractC22352AkD.A0C(C29684Dwd.A01(c0k4A00, 16), c29684DwdA01, C29692Dwl.A00(c0k4A00, null, 24), AbstractC93734aB.A1G(C23154Ay6.class));
        C29684Dwd c29684DwdA012 = C29684Dwd.A01(this, 21);
        C0K4 c0k4A002 = C29684Dwd.A00(num, C29684Dwd.A01(this, 17), 18);
        this.viewModel$delegate = AbstractC22352AkD.A0C(C29684Dwd.A01(c0k4A002, 19), c29684DwdA012, C29692Dwl.A00(c0k4A002, null, 25), AbstractC93734aB.A1G(C23156Ay8.class));
        this.composerVoiceHandler = new DWY(this);
        this.qplLogger$delegate = AbstractC22358AkJ.A0R(this.fbUserSession$delegate, 82613);
    }

    public static final void A01(Fragment fragment, B6C b6c, String str) {
        boolean zA1O = AnonymousClass001.A1O(b6c.getChildFragmentManager().A0T());
        C0A7 c0a7A0H = AbstractC22360AkL.A0H(b6c);
        c0a7A0H.A0F(zA1O ? 0 : R.anim._name_removed__res_0x7f010056, R.anim._name_removed__res_0x7f010057, R.anim._name_removed__res_0x7f010056, R.anim._name_removed__res_0x7f010057);
        c0a7A0H.A0S(fragment, str, R.id._name_removed__res_0x7f0b0080);
        c0a7A0H.A0G = true;
        c0a7A0H.A0X(str);
        c0a7A0H.A07();
    }

    public static final void A02(BTS bts, B6C b6c) {
        Number number = (Number) bts.A01;
        if (number != null) {
            int iLongValue = (int) number.longValue();
            LithoView lithoView = b6c.rpgOverlayView;
            if (lithoView != null) {
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b6c.colorScheme$delegate);
                C24750yX.A0G(migColorSchemeA0o, 2);
                C24177Bba c24177Bba = new C24177Bba();
                c24177Bba.A01 = iLongValue;
                c24177Bba.A02 = migColorSchemeA0o;
                c24177Bba.A00 = 5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A10(c24177Bba);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(B6C b6c) {
        boolean z;
        b6c.getChildFragmentManager().A1M(new DG6(b6c, 0), b6c, "game_result");
        C2ON c2on = (C2ON) b6c.entryPoint$delegate.getValue();
        Object value = b6c.threadViewSource$delegate.getValue();
        AiThreadIdentifier aiThreadIdentifier = new AiThreadIdentifier(C23156Ay8.A00(b6c).A03, ((AiThreadIdentifier) b6c.aiThreadIdentifier$delegate.getValue()).A01);
        boolean zA0Q = C24750yX.A0Q(0, c2on, value);
        C23330B3z c23330B3z = new C23330B3z();
        AbstractC22362AkN.A1B(c23330B3z, "arg_immersive_thread_view_source", value, C18N.A17("arg_thread_identifier", aiThreadIdentifier), C18N.A17("arg_entry_point", c2on.name()));
        A01(c23330B3z, b6c, "EmbodimentFragment");
        C23156Ay8 c23156Ay8A0Q = AbstractC22355AkG.A0Q(b6c);
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23156Ay8A0Q.A05);
        C2ON c2on2 = c23156Ay8A0Q.A00;
        String strA04 = C23156Ay8.A04(c23156Ay8A0Q);
        String strA03 = C23156Ay8.A03(c23156Ay8A0Q);
        String strA05 = C23156Ay8.A05(c23156Ay8A0Q);
        String str = ((AiBotImmersiveRepository) C273418w.A0D(c23156Ay8A0Q.A04)).A06;
        boolean z2 = !C23156Ay8.A01(c23156Ay8A0Q).A04.A0U;
        boolean z3 = !C23156Ay8.A01(c23156Ay8A0Q).A04.A0Q;
        C23924BRb c23924BRbA02 = C23156Ay8.A02(c23156Ay8A0Q);
        if (c23924BRbA02 != null) {
            z = c23924BRbA02.A0e == zA0Q;
        }
        boolean zA1Y = AbstractC22360AkL.A1Y(C23156Ay8.A02(c23156Ay8A0Q), zA0Q ? 1 : 0);
        long jA02 = C27862DAx.A02(strA04);
        long jA01 = C27862DAx.A01(strA03);
        if (strA03 == null) {
            strA05 = null;
        }
        C27862DAx.A05(c2on2, c27862DAxA0N, Long.valueOf(jA02), Long.valueOf(jA01), "voice_screen_shown", strA05, str, C27862DAx.A04(zA0Q, z, zA1Y), AbstractC165637oT.A0z("new_speaker_state", z3 ? "on" : "off", C18N.A17("agent_index", null), C18N.A17("new_mic_state", z2 ? "on" : "off")), 0);
        LithoView lithoView = b6c.composerView;
        if (lithoView != null) {
            lithoView.clearFocus();
        }
    }

    public static final void A04(B6C b6c) {
        boolean z;
        if (b6c.getChildFragmentManager().A0a("EmbodimentFragment") == null) {
            z = false;
        } else {
            b6c.getChildFragmentManager().A0v();
            z = true;
        }
        Fragment fragmentA0a = b6c.getChildFragmentManager().A0a(C34231dc.__redex_internal_original_name);
        if (fragmentA0a != null) {
            C0A7 c0a7A0H = AbstractC22360AkL.A0H(b6c);
            c0a7A0H.A0N(fragmentA0a);
            c0a7A0H.A07();
            AbstractC22355AkG.A0Q(b6c).A09();
            return;
        }
        Context contextRequireContext = b6c.requireContext();
        ThreadKey threadKey = C23156Ay8.A00(b6c).A03;
        EnumC28021Bz enumC28021Bz = (EnumC28021Bz) b6c.threadViewSource$delegate.getValue();
        boolean z2 = C23156Ay8.A00(b6c).A07;
        C23924BRb c23924BRb = C23156Ay8.A00(b6c).A01;
        C03R c03r = c23924BRb != null ? c23924BRb.A0W : null;
        C23924BRb c23924BRb2 = C23156Ay8.A00(b6c).A01;
        final C29692Dwl c29692DwlA00 = C29692Dwl.A00(b6c, AbstractC27699D0j.A01(contextRequireContext, threadKey, null, enumC28021Bz, c03r, c23924BRb2 != null ? c23924BRb2.A0V : null, z2, true, false, true), 23);
        if (!z) {
            c29692DwlA00.invoke();
            return;
        }
        View view = b6c.mView;
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: X.Dd2
                public static final String __redex_internal_original_name = "AiBotImmersiveActiveFragment$sam$java_lang_Runnable$0";

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    c29692DwlA00.invoke();
                }
            }, 300L);
        }
    }

    @Override // p000X.C4H5
    public void ARf(ComposerEvent composerEvent) {
        C24750yX.A0G(composerEvent, 0);
        ((C143526nJ) this.composerEventQueue$delegate.getValue()).ARc(composerEvent);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        A1T(this.composerContextAttacher);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1379309827);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e005b, viewGroup, false);
        AbstractC22364AkP.A0q(viewInflate, this.colorScheme$delegate.A00);
        this.savedInstanceState = bundle;
        this.headerView = (LithoView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0081);
        this.contentContainer = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0082);
        this.backgroundImageView = (NetworkImageView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0a41);
        this.loadingSpinner = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0083);
        this.composerContainer = (FbFrameLayout) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b007e);
        C0DX.A08(1262730913, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1253035338);
        super.onDestroyView();
        Cx0 cx0 = this.keyboardInsetManager;
        if (cx0 != null) {
            C6HL.A03((C28170DOu) cx0.A04.getValue());
            View view = cx0.A01;
            if (view != null) {
                C6HL.A00(view);
            }
            cx0.A01 = null;
        }
        this.keyboardInsetManager = null;
        this.headerView = null;
        this.composerContainer = null;
        this.composerView = null;
        this.rpgOverlayView = null;
        this.headerDelegate = null;
        this.backgroundImageView = null;
        this.contentContainer = null;
        this.loadingSpinner = null;
        C81093pf c81093pfA0O = AbstractC22357AkI.A0O(this.qplLogger$delegate);
        c81093pfA0O.A0D("user_left_surface");
        c81093pfA0O.A0A(C0RG.A0C);
        A1U(this.composerContextAttacher);
        C0DX.A08(1341725712, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(732768998);
        super.onPause();
        C23156Ay8 c23156Ay8A0Q = AbstractC22355AkG.A0Q(this);
        if (c23156Ay8A0Q.A07.A00()) {
            AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) C273418w.A0D(c23156Ay8A0Q.A04);
            String strA0g = C18O.A0g(C23156Ay8.A01(c23156Ay8A0Q).A03);
            AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = aiBotImmersiveRepository.A05;
            C24750yX.A0C(FbInjector.A02);
            aiBotImmersivePreviewFetchService.A0D(aiBotImmersiveRepository.A00, strA0g);
        }
        C0DX.A08(-61033223, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(471657003);
        super.onResume();
        ViewModel viewModelA0J = AbstractC22353AkE.A0J(this.viewModel$delegate);
        C29037Dlz.A01(viewModelA0J, ViewModelKt.getViewModelScope(viewModelA0J), 25);
        C0DX.A08(-649122369, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fb  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        boolean z2;
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (AbstractC93744aC.A1S(this)) {
            NetworkImageView networkImageView = this.backgroundImageView;
            if (networkImageView != null) {
                networkImageView.A04 = true;
            }
        } else {
            View view2 = this.contentContainer;
            if (view2 != null) {
                Cx0 cx0 = new Cx0();
                this.keyboardInsetManager = cx0;
                cx0.A01 = view2;
                C6HL.A02((C28170DOu) cx0.A04.getValue());
                C6HL.A01(view2, false);
                C0B9.A00(view2, new DG1(cx0, 0));
            }
        }
        LithoView lithoView = this.headerView;
        if (lithoView != null) {
            this.headerDelegate = new C0D(lithoView, this);
        }
        this.rpgOverlayView = (LithoView) view.requireViewById(R.id._name_removed__res_0x7f0b1360);
        if (!((C27641CzB) AbstractC272018e.A05(82525)).A03(AbstractC165607oQ.A0C(this.fbUserSession$delegate))) {
            z = C18P.A1Z(this.shouldOpenInActiveVoiceMode$delegate) ? false : true;
        }
        if (C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(this.aiBotGating$delegate), AbstractC165607oQ.A0C(this.fbUserSession$delegate)), 72340890083596423L)) {
            ViewModel viewModelA0J = AbstractC22353AkE.A0J(this.viewModel$delegate);
            C29037Dlz.A01(viewModelA0J, ViewModelKt.getViewModelScope(viewModelA0J), 25);
        }
        if (z) {
            C29037Dlz.A01(this, AbstractC22355AkG.A0D(this), 20);
        }
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.fbUserSession$delegate);
        ThreadKey threadKey = ((AiThreadIdentifier) this.aiThreadIdentifier$delegate.getValue()).A00;
        Context contextRequireContext = requireContext();
        boolean z3 = C23156Ay8.A00(this).A07;
        C2ON c2on = (C2ON) this.entryPoint$delegate.getValue();
        C0X0 parentFragmentManager = getParentFragmentManager();
        C81093pf c81093pfA0O = AbstractC22357AkI.A0O(this.qplLogger$delegate);
        C22430AlU c22430AlU = new C22430AlU(3, this, z);
        C29684Dwd c29684DwdA01 = C29684Dwd.A01(this, 12);
        C24750yX.A0G(fbUserSessionA0C, 0);
        C18O.A1M(threadKey, 1, c2on);
        C24750yX.A0G(c81093pfA0O, 7);
        C27641CzB c27641CzB = (C27641CzB) AbstractC272018e.A05(82525);
        String property = System.getProperty("allowNux");
        if (property != null) {
            z2 = property.equals("false");
        }
        if (!EndToEnd.isRunningEndToEndTest() || !z2) {
            if (!z3) {
                str = c27641CzB.A02(contextRequireContext, "AI_STUDIO_ENGAGEMENT_NUX_CONSENT") ? "AI_STUDIO_VOICE_NUX_CONSENT" : "AI_STUDIO_CREATION_NUX_CONSENT";
            }
            if (!c27641CzB.A02(contextRequireContext, str)) {
                if (parentFragmentManager.A0a("AiBotNuxBottomsheetFragment") instanceof AiBotNuxBottomsheetFragment) {
                    return;
                }
                c81093pfA0O.A0D("nux_shown");
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                AbstractC26273Cai.A00(parentFragmentManager, c2on, null, new AiBotNuxBottomsheetFragment(), CKV.A0G, threadKey, c27641CzB.A00(fbUserSessionA0C), z3 ? "AI_STUDIO_VOICE_NUX_CONSENT" : "AI_STUDIO_ENGAGEMENT_NUX_CONSENT", new C36642Har(1, c27641CzB, contextRequireContext, c22430AlU, z3), c29684DwdA01, false, c27641CzB.A03(fbUserSessionA0C), true);
                return;
            }
        }
        c22430AlU.invoke();
    }
}
