package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.litho.LithoView;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class B5O extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UGCAiSearchFragment";
    public LithoView A00;
    public C07 A01;
    public final C273418w A04;
    public final InterfaceC30140EAa A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C273418w A02 = AbstractC22354AkF.A0G();

    public B5O() {
        Integer num = C0RG.A0C;
        this.A06 = C22424AlO.A00(num, this, 17);
        C22424AlO c22424AlO = new C22424AlO(this, 21);
        C0K4 c0k4A00 = C22424AlO.A00(num, new C22424AlO(this, 18), 19);
        this.A07 = AbstractC22352AkD.A0C(new C22424AlO(c0k4A00, 20), c22424AlO, new C22532AnB(31, null, c0k4A00), AbstractC93734aB.A1G(C23100Ax7.class));
        this.A04 = C273318u.A00(82349);
        this.A05 = new DQF(this, 0);
    }

    public static final C2ON A01(B5O b5o) {
        Bundle bundle = b5o.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("UGCAiSearchFragment.entry_point") : null;
        if (serializable instanceof C2ON) {
            return (C2ON) serializable;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1717923763);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A00 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(56441047, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(938698547);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(-672895405, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1935538595);
        super.onResume();
        View view = this.mView;
        if (view != null) {
            view.requestFocus();
        }
        C0DX.A08(-985757023, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        View view2 = this.mView;
        if (view2 != null) {
            AbstractC22363AkO.A10(view2);
        }
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        this.A01 = new C07(requireContext(), AbstractC22352AkD.A09(this), A01(this), AbstractC165607oQ.A0C(this.A06), interfaceC875145mA00, (E9H) null, (D9J) C273418w.A0D(this.A04), "UGCAiSearchFragment.listener_key", __redex_internal_original_name);
        ((C23100Ax7) this.A07.getValue()).A01(getViewLifecycleOwner());
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 8);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 10);
    }
}
