package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbLinearLayout;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B5Y extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "SelectAvatarImageFragment";
    public DialogInterfaceC37358Hog A00;
    public C34820Gfu A01;
    public CEU A02;
    public AbstractC27651CzM A03;
    public ViewGroup A04;
    public InterfaceC875145m A05;
    public LithoView A06;
    public FbLinearLayout A07;
    public final C273418w A0A = AbstractC22354AkF.A0V(this);
    public final D3J A0C = (D3J) AbstractC272018e.A05(82690);
    public final C0K4 A0D = C29693Dwm.A01(C0RG.A0C, this, 31);
    public final C273418w A09 = AbstractC93734aB.A0W();
    public final C0K4 A0E = AbstractC22352AkD.A0C(C29693Dwm.A02(this, 39), C29693Dwm.A02(this, 40), C29692Dwl.A00(this, null, 1), AbstractC22355AkG.A10());
    public final Handler A0F = AnonymousClass001.A09();
    public final C273418w A0B = AbstractC22354AkF.A0R();
    public final C273418w A08 = AbstractC22354AkF.A0G();

    public static final void A01(B5Y b5y) {
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog;
        if (C18N.A1X(AbstractC22359AkK.A0k(AbstractC22357AkI.A0P(b5y.A08), b5y.A0D.getValue()), 72341650292088222L)) {
            b5y.A0F.removeCallbacksAndMessages(null);
            if (!C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(b5y.A08), b5y.A0D.getValue()), 72341650292088222L) || (dialogInterfaceC37358Hog = b5y.A00) == null) {
                return;
            }
            dialogInterfaceC37358Hog.dismiss();
        }
    }

    public static final void A02(B5Y b5y) {
        C0M4 c0m4 = b5y.A08.A00;
        C34781ei c34781eiA0R = AbstractC22355AkG.A0R(c0m4);
        C0K4 c0k4 = b5y.A0D;
        if (C18N.A1X(AbstractC22359AkK.A0k(c34781eiA0R, c0k4.getValue()), 72341650292088222L)) {
            b5y.A0F.postDelayed(new RunnableC28571Dcz(b5y), C18N.A0B(AbstractC22359AkK.A0k(AbstractC22355AkG.A0R(c0m4), c0k4.getValue()), 72623125268727062L));
        }
    }

    public static final void A03(B5Y b5y, int i, int i2) {
        if (!b5y.isAdded() || b5y.getContext() == null) {
            return;
        }
        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
        String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(b5y), i);
        String strA0k2 = AbstractC93744aC.A0k(AbstractC93744aC.A05(b5y), i2);
        C273418w.A07(b5y.A09).A06(new RunnableC28845Dhi(AbstractC22355AkG.A0V(b5y, c93784aGA0l), b5y, strA0k2, strA0k));
    }

    public static final void A04(B5Y b5y, boolean z) {
        Boolean boolA00;
        CEU ceu = b5y.A02;
        boolean zBooleanValue = (ceu == null || (boolA00 = ceu.A00()) == null) ? false : boolA00.booleanValue();
        LithoView lithoView = b5y.A06;
        C41681s6 c41681s6 = lithoView != null ? lithoView.A0A : null;
        String string = b5y.getString(z ? 2132023702 : 2132023701);
        C24750yX.A0F(string);
        LithoView lithoView2 = b5y.A06;
        if (lithoView2 != null) {
            C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
            c93934aXA05.A2S(2132023703);
            DBA dbaA00 = DBA.A00();
            C0M4 c0m4 = b5y.A0A.A00;
            dbaA00.A0B(AbstractC22354AkF.A0i(c0m4));
            dbaA00.A0C(string);
            dbaA00.A05 = zBooleanValue;
            dbaA00.A01 = new DS2(0, b5y, z);
            DBA.A04(c93934aXA05, dbaA00);
            c93934aXA05.A2P();
            C28261DSh.A03(c93934aXA05, b5y, 10);
            c93934aXA05.A2a(false);
            c93934aXA05.A2T(AbstractC22354AkF.A0i(c0m4));
            AbstractC22355AkG.A1M(lithoView2, c93934aXA05);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-717028369);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0059, false);
        C0DX.A08(-722958991, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-918802794);
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 0);
        AbstractC26261CaW.A00(num, 400888951);
        super.onDestroyView();
        this.A04 = null;
        this.A06 = null;
        this.A07 = null;
        this.A02 = null;
        C0DX.A08(389071897, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        View currentFocus;
        int iA02 = C0DX.A02(-1881815894);
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
            AbstractC22363AkO.A10(currentFocus);
            currentFocus.clearFocus();
        }
        C0DX.A08(-1304611229, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC22363AkO.A11(view);
        this.A05 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        C0K4 c0k4 = this.A0D;
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        InterfaceC875145m interfaceC875145m = this.A05;
        if (interfaceC875145m == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        C0K4 c0k42 = this.A0E;
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(c0k42);
        this.A03 = new C0C(contextRequireContext, c0x0A09, aiBotCreationViewModelA0Z != null ? aiBotCreationViewModelA0Z.A01 : null, fbUserSessionA0C, interfaceC875145m, EnumC25885CIf.A02, aiBotCreationViewModelA0Z, "SelectAvatarImageFragment.listener_key", __redex_internal_original_name);
        this.A04 = (ViewGroup) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0591);
        this.A06 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0c9f);
        this.A07 = (FbLinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0923);
        ViewGroup viewGroup = this.A04;
        if (viewGroup != null) {
            C18P.A11(viewGroup, AbstractC165627oS.A0o(this.A0A));
        }
        Context contextRequireContext2 = requireContext();
        FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c0k4);
        boolean zA1a = AbstractC22357AkI.A1a(fbUserSessionA0C2);
        CEU ceu = new CEU(contextRequireContext2, null, 0);
        ceu.A00 = this;
        ceu.A01 = fbUserSessionA0C2;
        ceu.A03 = C273318u.A00(49243);
        ceu.A02 = C273318u.A00(546);
        ceu.A05 = new FbFrameLayout(contextRequireContext2);
        ceu.setOrientation(zA1a ? 1 : 0);
        ceu.addView(ceu.A05, -1, -1);
        ceu.A05.setVisibility(0);
        FbFrameLayout fbFrameLayout = ceu.A05;
        AbstractC22364AkP.A0B(fbFrameLayout).setBackground(null);
        C147906v1 c147906v1 = new C147906v1(MediaPickerEnvironment.A0Q);
        c147906v1.A07 = false;
        c147906v1.A0L = zA1a;
        c147906v1.A04 = AbstractC22354AkF.A0s();
        c147906v1.A06 = false;
        c147906v1.A0H = zA1a;
        c147906v1.A0N = false;
        c147906v1.A0O = false;
        c147906v1.A0J = zA1a;
        c147906v1.A0M = false;
        c147906v1.A03 = 2132018985;
        C41999JtV c41999JtVA0d = ((HTL) C273418w.A0D(ceu.A02)).A0d(fbFrameLayout, fbUserSessionA0C2, new MediaPickerEnvironment(c147906v1), C6HV.A0C);
        c41999JtVA0d.A05();
        c41999JtVA0d.A0R = new DO2(ceu);
        try {
            InterfaceC165107nL interfaceC165107nLA01 = ((C51p) C273418w.A0D(ceu.A03)).A01(ceu.A00);
            ceu.A06 = interfaceC165107nLA01;
            c41999JtVA0d.A0A(interfaceC165107nLA01);
        } catch (IllegalArgumentException unused) {
        }
        c41999JtVA0d.A0Q = new C28148DNy(ceu);
        c41999JtVA0d.A08(fbUserSessionA0C2);
        ceu.A04 = c41999JtVA0d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = ceu;
        ceu.A0A = C29967E3i.A00(this, 16);
        ceu.A09 = C29693Dwm.A02(this, 36);
        ceu.A08 = C29693Dwm.A02(this, 37);
        ceu.A07 = C29693Dwm.A02(this, 38);
        AbstractC22355AkG.A15(ceu, -1);
        FbLinearLayout fbLinearLayout = this.A07;
        if (fbLinearLayout != null) {
            fbLinearLayout.addView(this.A02);
        }
        A04(this, false);
        DA3 da3A0X = AbstractC22358AkJ.A0X(this.A0B);
        String strA08 = AiBotCreationViewModel.A08(c0k42);
        C2ON c2onA01 = AiBotCreationViewModel.A01(c0k42);
        String strA07 = AiBotCreationViewModel.A07(c0k42);
        C62112rg c62112rgA02 = DA3.A02(da3A0X);
        if (c62112rgA02.isSampled()) {
            AbstractC22363AkO.A17(c2onA01, c62112rgA02, strA07, "image_upload_media_picker_shown", strA08);
        }
    }
}
