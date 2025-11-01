package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class B5S extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcEnhancedCreationAvatarFragment";
    public LithoView A00;
    public AbstractC27651CzM A01;
    public MigColorScheme A02;
    public InterfaceC875145m A03;
    public final C273418w A06 = AbstractC22354AkF.A0V(this);
    public final C273418w A05 = AbstractC22354AkF.A0G();
    public final C0K4 A08 = C29693Dwm.A01(C0RG.A0C, this, 45);
    public final C0K4 A09 = AbstractC22352AkD.A0C(C29693Dwm.A02(this, 46), C29693Dwm.A02(this, 47), C29692Dwl.A00(this, null, 3), AbstractC22355AkG.A10());
    public final C273418w A07 = AbstractC22354AkF.A0R();
    public final AbstractC36459HTy A04 = new C22713AqE(this, 0);

    public static final void A01(B5S b5s, String str, String str2) {
        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
        Context context = b5s.getContext();
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        C23061AwO c23061AwOA04 = c93784aGA0l.A04(context);
        c23061AwOA04.A0J(str2);
        c23061AwOA04.A0F(new DDF(b5s, 3), AbstractC22363AkO.A0k(c23061AwOA04, b5s, str));
        AbstractC22355AkG.A17(c23061AwOA04);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(674657629);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A00 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(1659897105, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1438536681);
        C27855DAk.A01.A04(C0RG.A0C);
        this.A00 = null;
        super.onDestroyView();
        C0DX.A08(-1493197041, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        View currentFocus;
        int iA02 = C0DX.A02(150788713);
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
            AbstractC22363AkO.A10(currentFocus);
            currentFocus.clearFocus();
        }
        C0DX.A08(-1247196672, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC22363AkO.A11(view);
        this.A02 = AbstractC22361AkM.A0W(this);
        this.A03 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        C0K4 c0k4 = this.A08;
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        InterfaceC875145m interfaceC875145m = this.A03;
        if (interfaceC875145m == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        C0K4 c0k42 = this.A09;
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(c0k42);
        this.A01 = new C0C(contextRequireContext, c0x0A09, aiBotCreationViewModelA0Z != null ? aiBotCreationViewModelA0Z.A01 : null, fbUserSessionA0C, interfaceC875145m, EnumC25885CIf.A02, aiBotCreationViewModelA0Z, "UgcEnhancedCreationAvatarFragment.listener_key", __redex_internal_original_name);
        C27855DAk c27855DAk = C27855DAk.A01;
        c0k4.getValue();
        EnumC25960CLg enumC25960CLg = EnumC25960CLg.A02;
        String string = enumC25960CLg.toString();
        C23896BPy c23896BPy = AbstractC22353AkE.A0Z(c0k42).A07;
        if (c23896BPy == null) {
            throw AnonymousClass001.A0O();
        }
        c27855DAk.A05(string, String.valueOf(AbstractC27814D5p.A02(c23896BPy, enumC25960CLg)));
        C0M4 c0m4 = this.A05.A00;
        if (C18N.A1X(AbstractC22359AkK.A0k(AbstractC22355AkG.A0R(c0m4), c0k4.getValue()), 72341650290908558L)) {
            c0k4.getValue();
            c27855DAk.A05(string, EnumC25960CLg.A07.toString());
            AiBotCreationViewModel aiBotCreationViewModelA0Z2 = AbstractC22353AkE.A0Z(c0k42);
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            while (!AbstractC22355AkG.A1a(null, aiBotCreationViewModelA0Z2.A0T)) {
            }
            C29038Dm0.A00(viewLifecycleOwner, aiBotCreationViewModelA0Z2, ViewModelKt.getViewModelScope(aiBotCreationViewModelA0Z2), 26);
        } else {
            c0k4.getValue();
            C27855DAk.A00(400895045);
            AiBotCreationViewModel.A0B(getViewLifecycleOwner(), AbstractC22353AkE.A0Z(c0k42), false);
        }
        C23896BPy c23896BPy2 = AbstractC22353AkE.A0Z(c0k42).A07;
        if (c23896BPy2 == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC42681u7.A02(null, null, new C29013Dl9(this, null, AbstractC27814D5p.A00(c23896BPy2, enumC25960CLg), AnonymousClass001.A01(AbstractC22353AkE.A0Z(c0k42).A0Y.getValue()), 2), AbstractC22355AkG.A0E(this), 3);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 42);
        C0M4 c0m42 = this.A07.A00;
        DA3 da3 = (DA3) c0m42.get();
        C2ON c2onA01 = AiBotCreationViewModel.A01(c0k42);
        String strA08 = AiBotCreationViewModel.A08(c0k42);
        String strA07 = AiBotCreationViewModel.A07(c0k42);
        C24750yX.A0G(strA07, 2);
        C1NF c1nf = (C1NF) C273418w.A03(da3.A00);
        C1OD c1od = C1OD.A02;
        C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "gen_ai_studio_msgr_creation_client_event");
        if (c62112rgA00.isSampled()) {
            AbstractC22363AkO.A17(c2onA01, c62112rgA00, strA07, "enhanced_creation_avatar_screen_shown", strA08);
        }
        if (AbstractC22355AkG.A0R(c0m4).A1E(AbstractC165607oQ.A0C(c0k4))) {
            DA3 da32 = (DA3) c0m42.get();
            c0k4.getValue();
            C2ON c2onA012 = AiBotCreationViewModel.A01(c0k42);
            String strA082 = AiBotCreationViewModel.A08(c0k42);
            String strA072 = AiBotCreationViewModel.A07(c0k42);
            C24750yX.A0G(strA072, 3);
            C62112rg c62112rgA002 = C1NF.A00((C1NF) C273418w.A03(da32.A00), c1od, "gen_ai_studio_msgr_creation_client_event");
            if (c62112rgA002.isSampled()) {
                AbstractC22363AkO.A17(c2onA012, c62112rgA002, strA072, "enhanced_creation_avatar_screen_upload_image_shown", strA082);
            }
        }
        if (C18N.A1X(AbstractC22359AkK.A0k(AbstractC22355AkG.A0R(c0m4), c0k4.getValue()), 72341650291301780L)) {
            DA3 da33 = (DA3) c0m42.get();
            C2ON c2onA013 = AiBotCreationViewModel.A01(c0k42);
            String strA083 = AiBotCreationViewModel.A08(c0k42);
            String strA073 = AiBotCreationViewModel.A07(c0k42);
            C24750yX.A0G(strA073, 2);
            C62112rg c62112rgA003 = C1NF.A00((C1NF) C273418w.A03(da33.A00), c1od, "gen_ai_studio_msgr_creation_client_event");
            if (c62112rgA003.isSampled()) {
                AbstractC22363AkO.A17(c2onA013, c62112rgA003, strA073, "enhanced_creation_avatar_screen_crop_image_shown", strA083);
            }
        }
    }
}
