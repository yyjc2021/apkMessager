package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class B58 extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcBotCreationProfileStatusToggleFragment";
    public InterfaceC875145m A00;
    public LithoView A01;
    public final C273418w A02 = AbstractC22354AkF.A0V(this);
    public final C0K4 A03 = C29682Dwb.A00(C0RG.A0C, this, 27);
    public final C0K4 A04 = AbstractC22352AkD.A0C(C29682Dwb.A01(this, 28), C29682Dwb.A01(this, 29), C29692Dwl.A00(this, null, 13), AbstractC22355AkG.A10());

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1570958784);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A01 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(-699427563, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1052256644);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(1196944816, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = AbstractC44921yC.A00(view);
        C29037Dlz.A01(this, AbstractC22355AkG.A0E(this), 9);
    }
}
