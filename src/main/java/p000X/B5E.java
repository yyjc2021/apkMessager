package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes6.dex */
public final class B5E extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcAiBotPickerSeeAllFragment";
    public LithoView A00;
    public C07 A01;
    public E9H A02;
    public final C273418w A03;
    public final C0K4 A04;
    public final C0K4 A05;

    public B5E() {
        Integer num = C0RG.A0C;
        this.A04 = C22424AlO.A00(num, this, 28);
        C22424AlO c22424AlO = new C22424AlO(this, 33);
        C0K4 c0k4A00 = C22424AlO.A00(num, new C22424AlO(this, 29), 30);
        this.A05 = AbstractC22352AkD.A0C(new C22424AlO(c0k4A00, 31), c22424AlO, new C22532AnB(33, null, c0k4A00), AbstractC93734aB.A1G(C23085Awq.class));
        this.A03 = AbstractC22354AkF.A0V(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C23085Awq c23085Awq;
        LifecycleOwner viewLifecycleOwner;
        Object value;
        boolean z;
        boolean z2;
        boolean z3;
        List list;
        C4D0 viewModelScope;
        int i;
        Object value2;
        boolean z4;
        boolean z5;
        boolean z6;
        List list2;
        int iA02 = C0DX.A02(-345551389);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        frameLayoutA08.setClickable(true);
        LithoView lithoView = new LithoView(contextRequireContext, (AttributeSet) null);
        this.A00 = lithoView;
        frameLayoutA08.addView(lithoView);
        Bundle bundle2 = this.mArguments;
        String string = bundle2 != null ? bundle2.getString("UgcAiBotPickerSeeAllFragment.section_id") : null;
        Bundle bundle3 = this.mArguments;
        String string2 = bundle3 != null ? bundle3.getString("UgcAiBotPickerSeeAllFragment.section_name") : null;
        Bundle bundle4 = this.mArguments;
        Serializable serializable = bundle4 != null ? bundle4.getSerializable("UgcAiBotPickerSeeAllFragment.query_type") : null;
        if (serializable == EnumC56809SWr.YOUR_AIS) {
            c23085Awq = (C23085Awq) this.A05.getValue();
            viewLifecycleOwner = getViewLifecycleOwner();
            C0WC c0wc = c23085Awq.A04;
            do {
                value2 = c0wc.getValue();
                BTG btg = (BTG) value2;
                z4 = btg.A01;
                z5 = btg.A03;
                z6 = btg.A04;
                list2 = (List) btg.A00;
                C24750yX.A0G(list2, 4);
            } while (!c0wc.AH4(value2, new BTG(list2, true, z4, z5, z6)));
            viewModelScope = ViewModelKt.getViewModelScope(c23085Awq);
            i = 30;
        } else {
            if (serializable != EnumC56809SWr.CONTINUE_CHATTING) {
                if (string != null) {
                    ((C23085Awq) this.A05.getValue()).A00(getViewLifecycleOwner(), string);
                }
                if (string2 != null) {
                    this.A04.getValue();
                    DAQ.A00(283786096);
                    DAQ.A02("page_name", string2, 283786096);
                }
                C0DX.A08(2018889714, iA02);
                return frameLayoutA08;
            }
            c23085Awq = (C23085Awq) this.A05.getValue();
            viewLifecycleOwner = getViewLifecycleOwner();
            C0WC c0wc2 = c23085Awq.A04;
            do {
                value = c0wc2.getValue();
                BTG btg2 = (BTG) value;
                z = btg2.A01;
                z2 = btg2.A03;
                z3 = btg2.A04;
                list = (List) btg2.A00;
                C24750yX.A0G(list, 4);
            } while (!c0wc2.AH4(value, new BTG(list, true, z, z2, z3)));
            viewModelScope = ViewModelKt.getViewModelScope(c23085Awq);
            i = 27;
        }
        AbstractC42681u7.A02(null, null, new C22390Akq(viewLifecycleOwner, c23085Awq, null, i), viewModelScope, 3);
        if (string2 != null) {
        }
        C0DX.A08(2018889714, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-11009542);
        super.onDestroyView();
        this.A00 = null;
        ((C23085Awq) this.A05.getValue()).A03.A01.A00 = null;
        DAQ.A05.A03(C0RG.A0C);
        C0DX.A08(38266427, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1004934880);
        super.onResume();
        View view = this.mView;
        if (view != null) {
            view.requestFocus();
        }
        C0DX.A08(1240427483, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        View view2 = this.mView;
        if (view2 != null) {
            AbstractC22363AkO.A11(view2);
        }
        Bundle bundle2 = this.mArguments;
        Serializable serializable = bundle2 != null ? bundle2.getSerializable("UgcAiBotPickerSeeAllFragment.entry_point") : null;
        this.A02 = (serializable instanceof C2ON ? serializable : null) == C2ON.A0Y ? new C28049DJu(this) : null;
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A04);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        Bundle bundle3 = this.mArguments;
        this.A01 = new C07(contextRequireContext, c0x0A09, AbstractC22356AkH.A0H(bundle3 != null ? bundle3.getSerializable("UgcAiBotPickerSeeAllFragment.entry_point") : null), fbUserSessionA0C, interfaceC875145mA00, this.A02, (D9J) null, "UgcAiBotPickerSeeAllFragment.listener_key", __redex_internal_original_name);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 14);
    }
}
