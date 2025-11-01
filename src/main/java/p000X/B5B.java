package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;

/* loaded from: classes6.dex */
public final class B5B extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcAudienceSelectionFragment";
    public InterfaceC875145m A00;
    public C34820Gfu A01;
    public LithoView A02;
    public AbstractC27651CzM A03;
    public final C273418w A05 = AbstractC22354AkF.A0V(this);
    public final C0K4 A07 = C29693Dwm.A01(C0RG.A0C, this, 12);
    public final C0K4 A08 = AbstractC22352AkD.A0C(C29693Dwm.A02(this, 13), C29693Dwm.A02(this, 15), new C22532AnB(43, null, this), AbstractC22355AkG.A10());
    public final C0K4 A09 = AbstractC22352AkD.A0C(C29693Dwm.A02(this, 14), C29693Dwm.A02(this, 16), new C22532AnB(44, null, this), AbstractC93734aB.A1G(C23108AxF.class));
    public final C273418w A04 = AbstractC22354AkF.A0G();
    public final C273418w A06 = AbstractC22354AkF.A0R();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-101575023);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(contextRequireContext);
        this.A02 = lithoViewA0N;
        frameLayoutA08.addView(lithoViewA0N);
        C0DX.A08(-1937735479, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-564482115);
        super.onDestroyView();
        C34820Gfu c34820Gfu = this.A01;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        this.A02 = null;
        C0DX.A08(-884352979, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A07);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        InterfaceC875145m interfaceC875145m = this.A00;
        if (interfaceC875145m == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(this.A08);
        this.A03 = new C0C(contextRequireContext, c0x0A09, aiBotCreationViewModelA0Z != null ? aiBotCreationViewModelA0Z.A01 : null, fbUserSessionA0C, interfaceC875145m, EnumC25885CIf.A02, aiBotCreationViewModelA0Z, "UgcAudienceSelectionFragment.listener_key", __redex_internal_original_name);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 27);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 29);
    }
}
