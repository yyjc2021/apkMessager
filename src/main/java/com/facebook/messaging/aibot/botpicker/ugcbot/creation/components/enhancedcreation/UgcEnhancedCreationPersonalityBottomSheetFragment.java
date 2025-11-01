package com.facebook.messaging.aibot.botpicker.ugcbot.creation.components.enhancedcreation;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.io.Serializable;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22362AkN;
import p000X.AbstractC22363AkO;
import p000X.AbstractC27651CzM;
import p000X.AnonymousClass001;
import p000X.C0C;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18O;
import p000X.C22615AoZ;
import p000X.C24459Bg8;
import p000X.C24750yX;
import p000X.C29067Dmc;
import p000X.C29682Dwb;
import p000X.C29692Dwl;
import p000X.EnumC25885CIf;
import p000X.EnumC25886CIg;
import p000X.InterfaceC34511e5;
import p000X.InterfaceC875145m;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class UgcEnhancedCreationPersonalityBottomSheetFragment extends BaseMigBottomSheetDialogFragment implements InterfaceC34511e5 {
    public InterfaceC875145m A00;
    public LithoView A01;
    public AbstractC27651CzM A02;
    public MigColorScheme A03;
    public final C0K4 A04 = AbstractC22352AkD.A0C(C29682Dwb.A01(this, 7), C29682Dwb.A01(this, 8), C29692Dwl.A00(this, null, 7), AbstractC22355AkG.A10());

    @Override // p000X.InterfaceC34511e5
    public void Cxn(InterfaceC875145m interfaceC875145m) {
        C24750yX.A0G(interfaceC875145m, 0);
        this.A00 = interfaceC875145m;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1756574159);
        super.onCreate(bundle);
        this.A03 = AbstractC22362AkN.A0k(this);
        C0DX.A08(-1926827466, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        View currentFocus;
        int iA02 = C0DX.A02(572637309);
        super.onDestroyView();
        FragmentActivity activity = getActivity();
        if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
            AbstractC22363AkO.A10(currentFocus);
            currentFocus.clearFocus();
        }
        this.A01 = null;
        C0DX.A08(1587715901, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        View currentFocus;
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        FragmentActivity activity = getActivity();
        if (activity == null || (currentFocus = activity.getCurrentFocus()) == null) {
            return;
        }
        AbstractC22363AkO.A11(currentFocus);
        currentFocus.clearFocus();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.fbUserSession;
        C0X0 c0x0 = this.mFragmentManager;
        if (c0x0 == null) {
            throw AnonymousClass001.A0O();
        }
        InterfaceC875145m interfaceC875145m = this.A00;
        if (interfaceC875145m == null) {
            str = "contentViewManager";
        } else {
            AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(this.A04);
            this.A02 = new C0C(contextRequireContext, c0x0, aiBotCreationViewModelA0Z != null ? aiBotCreationViewModelA0Z.A01 : null, fbUserSession, interfaceC875145m, EnumC25885CIf.A02, aiBotCreationViewModelA0Z, "UgcEnhancedCreationPersonalityBottomSheetFragment.listener_key", "UgcEnhancedCreationPersonalityBottomSheetFragment");
            LithoView lithoView = this.A01;
            if (lithoView == null) {
                return;
            }
            FbUserSession fbUserSession2 = this.fbUserSession;
            MigColorScheme migColorScheme = this.A03;
            if (migColorScheme != null) {
                Serializable serializable = requireArguments().getSerializable("UgcEnhancedCreationPersonalityBottomSheetFragment.input_pill_type");
                C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.aibot.botpicker.ugcbot.creation.uistate.PersonalityPillType");
                EnumC25886CIg enumC25886CIg = (EnumC25886CIg) serializable;
                C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this, 16);
                C29067Dmc c29067Dmc = new C29067Dmc(this, 1);
                C18O.A1L(fbUserSession2, 1, enumC25886CIg);
                C24459Bg8 c24459Bg8 = new C24459Bg8();
                c24459Bg8.A00 = fbUserSession2;
                c24459Bg8.A02 = migColorScheme;
                c24459Bg8.A01 = enumC25886CIg;
                c24459Bg8.A03 = c22615AoZA0w;
                c24459Bg8.A04 = c29067Dmc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c24459Bg8);
                return;
            }
            str = "colorScheme";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
