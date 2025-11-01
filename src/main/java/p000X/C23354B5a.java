package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.litho.LithoView;

/* renamed from: X.B5a, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23354B5a extends C62082rd implements C0LR, C4AH {
    public static final String __redex_internal_original_name = "UgcContentSettingsFragment";
    public LithoView A00;
    public final C273418w A01;
    public final C273418w A02;
    public final InterfaceC36401HRb A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final C0K4 A06;

    public C23354B5a() {
        Integer num = C0RG.A0C;
        this.A04 = C22424AlO.A00(num, this, 41);
        this.A05 = C22424AlO.A00(num, this, 42);
        this.A06 = C22424AlO.A00(num, this, 43);
        this.A01 = AbstractC22354AkF.A0V(this);
        this.A02 = AbstractC22354AkF.A0R();
        this.A03 = C28261DSh.A00(this, 4);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        DA3 da3A0X = AbstractC22358AkJ.A0X(this.A02);
        this.A04.getValue();
        String strA0w = AbstractC22356AkH.A0w(this.A05.getValue());
        C56332fO c56332fOA01 = DA3.A01(da3A0X);
        if (!C0JZ.A00(c56332fOA01)) {
            return false;
        }
        AbstractC22352AkD.A1B(c56332fOA01, "settings_content_back_button_clicked");
        AbstractC22356AkH.A18(c56332fOA01, AbstractC18180ln.A0g(strA0w));
        return false;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 19);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1800848438);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A00 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(428238984, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-97694998);
        this.A00 = null;
        super.onDestroyView();
        C0DX.A08(-861574102, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 19);
    }
}
