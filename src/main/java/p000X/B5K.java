package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelKt;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public class B5K extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcAiBotPickerFragment";
    public LithoView A00;
    public E9H A01;
    public C07 A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C27213Cqi A05;
    public final C0K4 A06;
    public final C0K4 A07;

    public B5K() {
        Integer num = C0RG.A0C;
        this.A06 = C22424AlO.A00(num, this, 22);
        C22424AlO c22424AlO = new C22424AlO(this, 27);
        C0K4 c0k4A00 = C22424AlO.A00(num, new C22424AlO(this, 23), 24);
        this.A07 = AbstractC22352AkD.A0C(new C22424AlO(c0k4A00, 25), c22424AlO, new C22532AnB(32, null, c0k4A00), AbstractC93734aB.A1G(C23099Ax6.class));
        this.A04 = C273318u.A00(82349);
        this.A03 = AbstractC22354AkF.A0V(this);
        C272118f.A01(66034);
        this.A05 = C18N.A1X(C1CO.A05(this.A06.getValue()), 72340211478172143L) ? (C27213Cqi) AbstractC272018e.A05(66324) : null;
    }

    public C2ON A1X() {
        String string;
        Bundle bundle = this.mArguments;
        if (bundle == null || (string = bundle.getString("arg_entry_point")) == null) {
            return null;
        }
        return C2ON.valueOf(string);
    }

    public C07 A1Y(InterfaceC875145m interfaceC875145m, String str) {
        AbstractC93754aD.A1K(interfaceC875145m, str);
        return new C07(requireContext(), AbstractC22352AkD.A09(this), A1X(), AbstractC165607oQ.A0C(this.A06), interfaceC875145m, this.A01, (D9J) null, "UgcAiBotPickerFragment.listener_key", str);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        E9H e9h;
        super.onActivityResult(i, i2, intent);
        Bundle bundle = this.mArguments;
        if (bundle != null && bundle.getBoolean("arg_should_redirect_to_creation") && i == 35986 && i2 == 4918 && (e9h = this.A01) != null) {
            e9h.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-856304395);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A00 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(1441184196, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1864528656);
        Bundle bundle = this.mArguments;
        if (bundle != null && bundle.getBoolean("arg_finish_activty_on_close")) {
            AbstractC22359AkK.A1C(this);
        }
        super.onDestroy();
        DAQ.A05.A04(C0RG.A0C, null);
        C273418w c273418w = AbstractC26674Chi.A00;
        C24750yX.A0G(this.A06.getValue(), 0);
        C34781ei.A02(AbstractC22357AkI.A0P(AbstractC26674Chi.A00));
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 0);
        C273418w.A0C(DAQ.A04).markerEnd(283782991, AbstractC26262CaX.A00(num));
        C0DX.A08(14601828, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1551525034);
        super.onDestroyView();
        this.A00 = null;
        ((C23099Ax6) this.A07.getValue()).A01();
        C0DX.A08(2053472226, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1574907672);
        super.onPause();
        ((C23099Ax6) this.A07.getValue()).A01();
        C0DX.A08(623855648, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1553956825);
        super.onResume();
        View view = this.mView;
        if (view != null) {
            view.requestFocus();
        }
        View view2 = this.mView;
        if (view2 != null) {
            AbstractC22363AkO.A10(view2);
        }
        DAQ.A00(283782488);
        C0K4 c0k4 = this.A07;
        ((C23099Ax6) c0k4.getValue()).A02(getViewLifecycleOwner());
        C23099Ax6 c23099Ax6 = (C23099Ax6) c0k4.getValue();
        getViewLifecycleOwner();
        if (AbstractC22357AkI.A0P(c23099Ax6.A02).A19(c23099Ax6.A01)) {
            C22672ApY.A03(c23099Ax6, ViewModelKt.getViewModelScope(c23099Ax6), 15);
        }
        C0DX.A08(-3066568, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        String str = this.mTag;
        if (str == null) {
            str = __redex_internal_original_name;
        }
        this.A02 = A1Y(interfaceC875145mA00, str);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 12);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || !bundle2.getBoolean("arg_should_redirect_to_creation") || this.A01 == null) {
            D9J d9j = (D9J) C273418w.A0D(this.A04);
            this.A06.getValue();
            d9j.A0A(A1X(), false);
        }
    }
}
