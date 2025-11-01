package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class B5P extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcEnhancedCreationInitialDescriptionFragment";
    public LithoView A00;
    public AbstractC27651CzM A01;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C0K4 A06 = C29693Dwm.A01(C0RG.A0C, this, 48);
    public final C273418w A04 = AbstractC22354AkF.A0R();
    public final C45441zC A05 = new C45441zC(C18O.A0Z());
    public final C0K4 A07 = AbstractC22352AkD.A0C(C29693Dwm.A02(this, 49), C29682Dwb.A01(this, 0), C29692Dwl.A00(this, null, 4), AbstractC22355AkG.A10());
    public final C273418w A02 = AbstractC22354AkF.A0G();

    public static final C2ON A01(B5P b5p) {
        Bundle bundle = b5p.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("UgcCreationInitialDescriptionFragment.entry_point") : null;
        if (serializable instanceof C2ON) {
            return (C2ON) serializable;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1820872866);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A00 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(753604514, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1009608681);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(1947062344, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-976994018);
        super.onResume();
        View view = this.mView;
        if (view != null) {
            view.requestFocus();
        }
        C0DX.A08(856086534, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        AbstractC27651CzM abstractC27651CzM;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        C0K4 c0k4 = this.A06;
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        C0K4 c0k42 = this.A07;
        this.A01 = new C0C(contextRequireContext, c0x0A09, A01(this), fbUserSessionA0C, interfaceC875145mA00, EnumC25885CIf.A02, AbstractC22353AkE.A0Z(c0k42), "UgcCreationInitialDescriptionFragment.listener_key", B5F.__redex_internal_original_name);
        c0k4.getValue();
        C27855DAk.A00(400887964);
        AbstractC22353AkE.A0Z(c0k42).A01 = A01(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && (string = bundle2.getString("UgcCreationInitialDescriptionFragment.creation_type")) != null) {
            ViewModel viewModelA0J = AbstractC22353AkE.A0J(c0k42);
            C22550AnU.A0D(viewModelA0J, string, ViewModelKt.getViewModelScope(viewModelA0J), 5);
            AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(c0k42);
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(aiBotCreationViewModelA0Z.A05);
            C28061Ce c28061Ce = AbstractC28041Cc.A0B;
            String strBGH = fbSharedPreferencesA0B.BGH(c28061Ce.A06("ugc_ai_bot_draft_persona_id"));
            if (C18O.A06(C273418w.A0B(aiBotCreationViewModelA0Z.A05), c28061Ce.A06("ugc_ai_bot_draft_persona_id_store_timestamp")) > C273418w.A01(aiBotCreationViewModelA0Z.A06) - TimeUnit.DAYS.toMillis(30L) && C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(aiBotCreationViewModelA0Z.A03), aiBotCreationViewModelA0Z.A02), 72341650291695002L) && strBGH != null && strBGH.length() != 0 && (abstractC27651CzM = this.A01) != null) {
                C0C c0c = (C0C) abstractC27651CzM;
                C93784aG c93784aG = c0c.A0C;
                Context context = c0c.A00;
                C23061AwO c23061AwOA04 = c93784aG.A04(context);
                AbstractC22355AkG.A14(context.getResources(), c23061AwOA04, 2132018494);
                AbstractC22354AkF.A13(context.getResources(), c23061AwOA04, 2132018491);
                c23061AwOA04.A0G(new DBV(strBGH, c0c, 0), context.getResources().getString(2132018493));
                DDF.A00(c23061AwOA04, context.getResources().getString(2132018492), c0c, 9);
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA04.A0L();
                C56332fO c56332fOA08 = AbstractC27651CzM.A08(c0c);
                if (C0JZ.A00(c56332fOA08)) {
                    AbstractC22352AkD.A1B(c56332fOA08, "enhanced_creation_drafts_alert_shown");
                    c56332fOA08.Beo();
                }
                dialogInterfaceC37358HogA0L.show();
            }
            AbstractC22353AkE.A0Z(c0k42).A0L(this, string);
        }
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 44);
        DA3 da3A0X = AbstractC22358AkJ.A0X(this.A04);
        c0k4.getValue();
        String strA08 = AiBotCreationViewModel.A08(c0k42);
        C2ON c2onA01 = A01(this);
        String strA07 = AiBotCreationViewModel.A07(c0k42);
        C62112rg c62112rgA02 = DA3.A02(da3A0X);
        if (c62112rgA02.isSampled()) {
            if (strA07 == null) {
                AbstractC22352AkD.A1D(c62112rgA02, "ai_custom_creation_screen_shown");
            } else {
                AbstractC22352AkD.A1D(c62112rgA02, "enhanced_creation_description_screen_shown");
                AbstractC22362AkN.A1I(c62112rgA02, strA07);
            }
            AbstractC22363AkO.A18(c2onA01, c62112rgA02, strA08);
        }
    }
}
