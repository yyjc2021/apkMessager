package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.B3w, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23327B3w extends C62082rd {
    public static final String __redex_internal_original_name = "CodecAvatarSurveyFragment";
    public LithoView A00;
    public InterfaceC22204Ahd A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C0K4 A04;

    public C23327B3w() {
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, new C187138rF(new C187138rF(this, 16), 17));
        C08O c08oA1G = AbstractC93734aB.A1G(C23140Axr.class);
        this.A04 = AbstractC22352AkD.A0C(new C187138rF(c0k4A00, 18), new C90W(28, c0k4A00, this), new C90W(27, null, c0k4A00), c08oA1G);
        this.A03 = AbstractC22354AkF.A0W(this);
        this.A02 = C18P.A0L(this);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A01 = AbstractC26573Cfw.A00(context);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-633806185);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e01d5, viewGroup, false);
        getParentFragmentManager().A1P("CODEC_AVATAR_SURVEY_ON_SHOW_SURVEY", Bundle.EMPTY);
        C24750yX.A0F(viewInflate);
        C0DX.A08(-2137454192, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-736921944);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(2066964974, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = (LithoView) requireView().requireViewById(R.id._name_removed__res_0x7f0b0585);
        DGJ.A01(getViewLifecycleOwner(), ((C23140Axr) this.A04.getValue()).A00, this, 31);
    }
}
